package wc2;

import com.tencent.mm.sdk.platformtools.m2;
import md2.t4;
import md2.y4;
import oh5.f0;
import org.json.JSONException;
import zd2.m5;
import zd2.p5;
import zd2.q5;

/* loaded from: classes.dex */
public final class o extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ q f390506d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(q qVar) {
        super(1);
        this.f390506d = qVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        q qVar = this.f390506d;
        vc2.a aVar = qVar.f390508h;
        if (zBooleanValue) {
            uc2.s.f372115a.b(t4.f304216t, qVar.f390511n);
            y4.f304305a.e(qVar.f390511n);
            m2.j("RestrictConsumeLicensePanel", "updateQuotaToastConfig reachAmountQuota: " + qVar.f390511n, null);
            ((q5) ((uc2.r) aVar).S0().a(q5.class)).f444026n.postValue(p5.f444001a);
        } else {
            ((q5) ((uc2.r) aVar).S0().a(q5.class)).f444026n.postValue(m5.f443943a);
        }
        if (zBooleanValue) {
            qVar.a();
        }
        return f0.f319900a;
    }
}
