package androidx.camera.core;

import android.util.SparseArray;
import androidx.camera.core.impl.ImageProxyBundle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import m3.k;
import m3.m;
import m3.p;
import ma.a;

/* loaded from: classes13.dex */
final class SettableImageProxyBundle implements ImageProxyBundle {
    private final List<Integer> mCaptureIdList;
    private String mTagBundleKey;
    final Object mLock = new Object();
    final SparseArray<k> mCompleters = new SparseArray<>();
    private final SparseArray<a> mFutureResults = new SparseArray<>();
    private final List<ImageProxy> mOwnedImageProxies = new ArrayList();
    private boolean mClosed = false;

    /* renamed from: androidx.camera.core.SettableImageProxyBundle$1 */
    public class AnonymousClass1 implements m {
        final /* synthetic */ int val$captureId;

        public AnonymousClass1(int i16) {
            i = i16;
        }

        @Override // m3.m
        public Object attachCompleter(k kVar) {
            synchronized (SettableImageProxyBundle.this.mLock) {
                SettableImageProxyBundle.this.mCompleters.put(i, kVar);
            }
            return "getImageProxy(id: " + i + ")";
        }
    }

    public SettableImageProxyBundle(List<Integer> list, String str) {
        this.mCaptureIdList = list;
        this.mTagBundleKey = str;
        setup();
    }

    private void setup() {
        synchronized (this.mLock) {
            Iterator<Integer> it = this.mCaptureIdList.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                this.mFutureResults.put(iIntValue, p.a(new m() { // from class: androidx.camera.core.SettableImageProxyBundle.1
                    final /* synthetic */ int val$captureId;

                    public AnonymousClass1(int iIntValue2) {
                        i = iIntValue2;
                    }

                    @Override // m3.m
                    public Object attachCompleter(k kVar) {
                        synchronized (SettableImageProxyBundle.this.mLock) {
                            SettableImageProxyBundle.this.mCompleters.put(i, kVar);
                        }
                        return "getImageProxy(id: " + i + ")";
                    }
                }));
            }
        }
    }

    public void addImageProxy(ImageProxy imageProxy) {
        synchronized (this.mLock) {
            if (this.mClosed) {
                return;
            }
            Integer num = (Integer) imageProxy.getImageInfo().getTagBundle().getTag(this.mTagBundleKey);
            if (num == null) {
                throw new IllegalArgumentException("CaptureId is null.");
            }
            k kVar = this.mCompleters.get(num.intValue());
            if (kVar != null) {
                this.mOwnedImageProxies.add(imageProxy);
                kVar.a(imageProxy);
            } else {
                throw new IllegalArgumentException("ImageProxyBundle does not contain this id: " + num);
            }
        }
    }

    public void close() {
        synchronized (this.mLock) {
            if (this.mClosed) {
                return;
            }
            Iterator<ImageProxy> it = this.mOwnedImageProxies.iterator();
            while (it.hasNext()) {
                it.next().close();
            }
            this.mOwnedImageProxies.clear();
            this.mFutureResults.clear();
            this.mCompleters.clear();
            this.mClosed = true;
        }
    }

    @Override // androidx.camera.core.impl.ImageProxyBundle
    public List<Integer> getCaptureIds() {
        return Collections.unmodifiableList(this.mCaptureIdList);
    }

    @Override // androidx.camera.core.impl.ImageProxyBundle
    public a getImageProxy(int i16) {
        a aVar;
        synchronized (this.mLock) {
            if (this.mClosed) {
                throw new IllegalStateException("ImageProxyBundle already closed.");
            }
            aVar = this.mFutureResults.get(i16);
            if (aVar == null) {
                throw new IllegalArgumentException("ImageProxyBundle does not contain this id: " + i16);
            }
        }
        return aVar;
    }

    public void reset() {
        synchronized (this.mLock) {
            if (this.mClosed) {
                return;
            }
            Iterator<ImageProxy> it = this.mOwnedImageProxies.iterator();
            while (it.hasNext()) {
                it.next().close();
            }
            this.mOwnedImageProxies.clear();
            this.mFutureResults.clear();
            this.mCompleters.clear();
            setup();
        }
    }
}
