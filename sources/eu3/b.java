package eu3;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import zt3.c;
import zt3.d;

/* loaded from: classes4.dex */
public class b extends zt3.b {

    /* renamed from: b, reason: collision with root package name */
    public int f224060b;

    public b(Context context) {
        super(context);
        this.f224060b = 0;
    }

    @Override // zt3.b, zt3.c
    public boolean a(View view, int i16, SnsInfo snsInfo, d dVar) {
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.material.AdActionMaterialClickWrapper");
        this.f224060b = i16;
        boolean zA = super.a(view, i16, snsInfo, dVar);
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.material.AdActionMaterialClickWrapper");
        return zA;
    }

    @Override // zt3.b
    public c d(SnsInfo snsInfo, d dVar) {
        ADInfo adInfo;
        c aVar;
        SnsMethodCalculate.markStartTimeMs("makeActionImpl", "com.tencent.mm.plugin.sns.ad.timeline.clicker.material.AdActionMaterialClickWrapper");
        SnsMethodCalculate.markStartTimeMs("makeActionImpl", "com.tencent.mm.plugin.sns.ad.timeline.clicker.material.AdActionMaterialClickWrapper");
        c cVar = null;
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("makeActionImpl", "com.tencent.mm.plugin.sns.ad.timeline.clicker.material.AdActionMaterialClickWrapper");
        } else {
            try {
                adInfo = snsInfo.getAdInfo(this.f224060b);
            } catch (Throwable unused) {
            }
            if (adInfo == null) {
                SnsMethodCalculate.markEndTimeMs("makeActionImpl", "com.tencent.mm.plugin.sns.ad.timeline.clicker.material.AdActionMaterialClickWrapper");
            } else {
                int i16 = adInfo.adActionType;
                if (i16 == 10) {
                    aVar = new fu3.c();
                    SnsMethodCalculate.markEndTimeMs("makeActionImpl", "com.tencent.mm.plugin.sns.ad.timeline.clicker.material.AdActionMaterialClickWrapper");
                } else {
                    if (i16 == 11) {
                        aVar = new fu3.a();
                        SnsMethodCalculate.markEndTimeMs("makeActionImpl", "com.tencent.mm.plugin.sns.ad.timeline.clicker.material.AdActionMaterialClickWrapper");
                    }
                    SnsMethodCalculate.markEndTimeMs("makeActionImpl", "com.tencent.mm.plugin.sns.ad.timeline.clicker.material.AdActionMaterialClickWrapper");
                }
                cVar = aVar;
            }
        }
        SnsMethodCalculate.markEndTimeMs("makeActionImpl", "com.tencent.mm.plugin.sns.ad.timeline.clicker.material.AdActionMaterialClickWrapper");
        return cVar;
    }
}
