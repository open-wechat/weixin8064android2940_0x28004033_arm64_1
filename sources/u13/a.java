package u13;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Set;

/* loaded from: classes10.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Set f368953d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WeakReference f368954e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c f368955f;

    public a(c cVar, Set set, WeakReference weakReference) {
        this.f368955f = cVar;
        this.f368953d = set;
        this.f368954e = weakReference;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        try {
            for (String str : this.f368953d) {
                if (this.f368954e.get() == null || this.f368955f.f368960d) {
                    m2.j("AsyncSoundPool", "context = null or soundPool is stopped", null);
                    this.f368955f.f368957a.release();
                    this.f368955f.f368958b.clear();
                    ((HashMap) this.f368955f.f368959c).clear();
                    return;
                }
                AssetFileDescriptor assetFileDescriptorOpenFd = ((Context) this.f368954e.get()).getResources().getAssets().openFd(str);
                c cVar = this.f368955f;
                cVar.f368958b.put(str, Integer.valueOf(cVar.f368957a.load(assetFileDescriptorOpenFd, 0)));
                assetFileDescriptorOpenFd.close();
            }
        } catch (Exception e16) {
            m2.e("AsyncSoundPool", "load sound file error:" + e16.getMessage(), null);
        }
    }
}
