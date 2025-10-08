package hw3;

import android.content.Context;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.r2;
import com.tencent.mm.plugin.sns.storage.s2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.lang.ref.WeakReference;
import pw3.x0;
import rg0.j1;

/* loaded from: classes4.dex */
public class o implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f265495d;

    /* renamed from: e, reason: collision with root package name */
    public final AdClickActionInfo f265496e;

    /* renamed from: f, reason: collision with root package name */
    public final SnsInfo f265497f;

    /* renamed from: g, reason: collision with root package name */
    public final int f265498g;

    /* renamed from: h, reason: collision with root package name */
    public final au3.k f265499h;

    public o(p pVar, AdClickActionInfo adClickActionInfo, SnsInfo snsInfo, int i16, au3.k kVar) {
        this.f265495d = new WeakReference(pVar);
        this.f265496e = adClickActionInfo;
        this.f265497f = snsInfo;
        this.f265498g = i16;
        this.f265499h = kVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        SnsMethodCalculate.markStartTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.controller.HalfSubscribeController$SubScribeSceneEnd");
        m2.j("HalfSubscribeController", "onSceneEnd errType %d,errCode %d,errMsg %s,scene %s", Integer.valueOf(i16), Integer.valueOf(i17), str, Integer.valueOf(n1Var.getType()));
        try {
            if (n1Var instanceof vx3.j) {
                WeakReference weakReference = this.f265495d;
                if (weakReference != null && weakReference.get() != null) {
                    p pVar = (p) weakReference.get();
                    SnsMethodCalculate.markStartTimeMs("access$002", "com.tencent.mm.plugin.sns.controller.HalfSubscribeController");
                    pVar.f265500a = true;
                    SnsMethodCalculate.markEndTimeMs("access$002", "com.tencent.mm.plugin.sns.controller.HalfSubscribeController");
                    x3.h(new l(this, pVar));
                    SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.controller.HalfSubscribeController");
                    Context context = pVar.f265503d;
                    SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.controller.HalfSubscribeController");
                    int i18 = this.f265498g;
                    AdClickActionInfo adClickActionInfo = this.f265496e;
                    SnsInfo snsInfo = this.f265497f;
                    if (i16 == 0 && i17 == 0) {
                        m2.j("HalfSubscribeController", "subscribe is success", null);
                        x3.h(new m(this, context));
                        r2.k(x0.t0(snsInfo.field_snsId), String.valueOf(1));
                        bw3.c.b(snsInfo, i18, new s2(adClickActionInfo.f152847o, adClickActionInfo.f152833h, 1, 0));
                    } else {
                        m2.e("HalfSubscribeController", "subscribe is failed", null);
                        x3.h(new n(this, context));
                        bw3.c.b(snsInfo, i18, new s2(adClickActionInfo.f152847o, adClickActionInfo.f152833h, 1, -3));
                    }
                    j1.d().s(n1Var.getType(), this);
                }
                j1.d().s(n1Var.getType(), this);
                SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.controller.HalfSubscribeController$SubScribeSceneEnd");
                return;
            }
        } catch (Throwable th6) {
            m2.e("HalfSubscribeController", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.controller.HalfSubscribeController$SubScribeSceneEnd");
    }
}
