package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget;

import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;

/* loaded from: classes10.dex */
public class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public WeakReference f155932d = new WeakReference(null);

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f155933e;

    public t(u uVar, d dVar) {
        this.f155933e = uVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        View view;
        u uVar = this.f155933e;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController$SurfaceThumbJob");
        try {
            u.f(uVar);
            Object[] objArr = new Object[6];
            objArr[0] = Integer.valueOf(uVar.hashCode());
            objArr[1] = Integer.valueOf(hashCode());
            u.f(uVar);
            Boolean bool = Boolean.TRUE;
            objArr[2] = bool;
            SnsMethodCalculate.markStartTimeMs("access$2500", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
            WeakReference weakReference = uVar.f155941h;
            SnsMethodCalculate.markEndTimeMs("access$2500", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
            objArr[3] = Boolean.valueOf(weakReference == null);
            objArr[4] = Boolean.valueOf(this.f155932d.get() == null);
            SnsMethodCalculate.markStartTimeMs("access$2600", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
            SnsMethodCalculate.markEndTimeMs("access$2600", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
            objArr[5] = bool;
            m2.s("MicroMsg.SightPlayController", "#0x%x-#0x%x want draw thumb, but surface status error, surface null ? %B, thumb bgView null ? %B, thumb null ? %B, mask null ? %B", objArr);
            SnsMethodCalculate.markStartTimeMs("access$2600", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
            SnsMethodCalculate.markEndTimeMs("access$2600", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
            Bitmap bitmap = (Bitmap) this.f155932d.get();
            SnsMethodCalculate.markStartTimeMs("access$2500", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
            WeakReference weakReference2 = uVar.f155941h;
            SnsMethodCalculate.markEndTimeMs("access$2500", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
            if (weakReference2 != null) {
                SnsMethodCalculate.markStartTimeMs("access$2500", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
                WeakReference weakReference3 = uVar.f155941h;
                SnsMethodCalculate.markEndTimeMs("access$2500", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
                view = (View) weakReference3.get();
            } else {
                view = null;
            }
            if (view != null && bitmap != null && !bitmap.isRecycled()) {
                view.post(new s(this, view, bitmap));
                SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController$SurfaceThumbJob");
                return;
            }
            Object[] objArr2 = new Object[2];
            objArr2[0] = Boolean.valueOf(view == null);
            objArr2[1] = Boolean.valueOf(bitmap == null);
            m2.e("MicroMsg.SightPlayController", "bgView:%B, thumb:%B", objArr2);
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController$SurfaceThumbJob");
        } catch (Exception e16) {
            m2.n("MicroMsg.SightPlayController", e16, "", new Object[0]);
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController$SurfaceThumbJob");
        }
    }
}
