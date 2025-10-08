package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;

/* loaded from: classes13.dex */
public class j implements Runnable {

    /* renamed from: d */
    public volatile boolean f155918d = false;

    /* renamed from: e */
    public i f155919e;

    /* renamed from: f */
    public final /* synthetic */ u f155920f;

    public j(u uVar) {
        this.f155920f = uVar;
        m2.j("MicroMsg.SightPlayController", "make sure drawJob alive", null);
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController$DrawJob");
        if (this.f155918d) {
            m2.e("MicroMsg.SightPlayController", "#0x%x-#0x%x match stop draw", Integer.valueOf(this.f155920f.hashCode()), Integer.valueOf(hashCode()));
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController$DrawJob");
            return;
        }
        u uVar = this.f155920f;
        Map map = u.E;
        SnsMethodCalculate.markStartTimeMs("access$3600", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
        Bitmap bitmap = uVar.f155940g;
        SnsMethodCalculate.markEndTimeMs("access$3600", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController");
        uVar.x(bitmap);
        if (u.b(this.f155920f) == 0) {
            aw0.m2.Fa(this.f155919e, 0L);
        } else {
            long jCurrentTimeMillis = this.f155920f.f155939f - (System.currentTimeMillis() - u.b(this.f155920f));
            if (jCurrentTimeMillis > 0) {
                aw0.m2.Fa(this.f155919e, jCurrentTimeMillis);
            } else {
                aw0.m2.Fa(this.f155919e, 0L);
            }
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController$DrawJob");
    }
}
