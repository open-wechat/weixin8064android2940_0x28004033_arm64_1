package com.tencent.mm.ui.chatting.gallery;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.ui.base.WxImageView;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class m2 implements com.tencent.mm.sdk.platformtools.k6 {

    /* renamed from: d */
    public Bitmap f189124d = null;

    /* renamed from: e */
    public boolean f189125e = false;

    /* renamed from: f */
    public final /* synthetic */ String f189126f;

    /* renamed from: g */
    public final /* synthetic */ int f189127g;

    /* renamed from: h */
    public final /* synthetic */ n2 f189128h;

    public m2(n2 n2Var, String str, int i16) {
        this.f189128h = n2Var;
        this.f189126f = str;
        this.f189127g = i16;
    }

    @Override // com.tencent.mm.sdk.platformtools.k6
    public boolean a() {
        View view;
        n2 n2Var = this.f189128h;
        if (n2Var.f189179m != null) {
            String str = this.f189126f;
            if (!TextUtils.isEmpty(str)) {
                try {
                    if (n2Var.f189175f.containsKey(str)) {
                        int iIntValue = ((Integer) n2Var.f189175f.get(str)).intValue();
                        WeakReference weakReference = (WeakReference) n2Var.f189174e.get(iIntValue);
                        if (weakReference != null && (view = (View) weakReference.get()) != null && (view instanceof WxImageView)) {
                            String str2 = (String) n2Var.f189178i.get(iIntValue);
                            this.f189125e = true;
                            n2Var.f189189w.post(new l2(this, view, str2));
                            return true;
                        }
                    }
                    ((w1) n2Var.f189179m).getClass();
                    this.f189124d = w1.r(str);
                    return true;
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ImageGalleryLazyLoader", "try to load Bmp fail: %s", e16.getMessage());
                    this.f189124d = null;
                }
            }
        }
        return false;
    }

    @Override // com.tencent.mm.sdk.platformtools.k6
    public boolean b() {
        int byteCount;
        n2 n2Var = this.f189128h;
        n2Var.f189190x = false;
        if (!this.f189125e) {
            HashMap map = n2Var.f189175f;
            String str = this.f189126f;
            if (map.containsKey(str)) {
                int iIntValue = ((Integer) map.get(str)).intValue();
                if (n2Var.f189179m != null || n2Var.f189180n == 0) {
                    n2Var.a(iIntValue, this.f189124d);
                } else {
                    n2Var.f189177h.put(iIntValue, this.f189124d);
                }
            }
            n2Var.g(str, this.f189124d);
            n2Var.c(this.f189127g, this.f189124d);
            Object[] objArr = new Object[1];
            Bitmap bitmap = this.f189124d;
            if (bitmap == null || bitmap.isRecycled()) {
                byteCount = 0;
            } else {
                byteCount = bitmap.getByteCount();
                if (byteCount < 0) {
                    throw new IllegalStateException("Negative size: " + bitmap);
                }
            }
            objArr[0] = Integer.valueOf(byteCount);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryLazyLoader", "bmp size : %s", objArr);
            this.f189124d = null;
        }
        n2Var.f();
        return false;
    }
}
