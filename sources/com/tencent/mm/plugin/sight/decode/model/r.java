package com.tencent.mm.plugin.sight.decode.model;

import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public WeakReference f152691d = new WeakReference(null);

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f152692e;

    public r(s sVar, b bVar) {
        this.f152692e = sVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        s sVar = this.f152692e;
        try {
            sVar.getClass();
            Object[] objArr = new Object[6];
            objArr[0] = Integer.valueOf(sVar.hashCode());
            objArr[1] = Integer.valueOf(hashCode());
            sVar.getClass();
            objArr[2] = true;
            objArr[3] = Boolean.valueOf(sVar.f152701i == null);
            objArr[4] = Boolean.valueOf(this.f152691d.get() == null);
            sVar.getClass();
            objArr[5] = true;
            m2.s("MicroMsg.SightPlayController", "#0x%x-#0x%x want draw thumb, but surface status error, surface null ? %B, thumb bgView null ? %B, thumb null ? %B, mask null ? %B", objArr);
            sVar.getClass();
            Bitmap bitmap = (Bitmap) this.f152691d.get();
            WeakReference weakReference = sVar.f152701i;
            View view = weakReference != null ? (View) weakReference.get() : null;
            if (view != null && bitmap != null && !bitmap.isRecycled()) {
                view.post(new q(this, view, bitmap));
                return;
            }
            Object[] objArr2 = new Object[2];
            objArr2[0] = Boolean.valueOf(view == null);
            objArr2[1] = Boolean.valueOf(bitmap == null);
            m2.e("MicroMsg.SightPlayController", "bgView:%B, thumb:%B", objArr2);
        } catch (Exception e16) {
            m2.n("MicroMsg.SightPlayController", e16, "", new Object[0]);
        }
    }
}
