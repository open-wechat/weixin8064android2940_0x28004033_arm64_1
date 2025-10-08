package wc2;

import com.tencent.mm.sdk.platformtools.m2;
import md2.t4;
import md2.y4;
import oh5.f0;
import org.json.JSONException;
import zd2.k5;
import zd2.m5;
import zd2.p5;
import zd2.q5;

/* loaded from: classes.dex */
public final class k extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f390492d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(n nVar) {
        super(1);
        this.f390492d = nVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        n nVar = this.f390492d;
        vc2.a aVar = nVar.f390495h;
        if (zBooleanValue) {
            uc2.s sVar = uc2.s.f372115a;
            t4 t4Var = t4.f304207h;
            uc2.r rVar = (uc2.r) aVar;
            k5 k5Var = (k5) ((q5) rVar.S0().a(q5.class)).f444021f.getValue();
            sVar.a(t4Var, k5Var != null ? k5Var.f443886b : 0L);
            k5 k5Var2 = nVar.f390504t;
            long j16 = k5Var2 != null ? k5Var2.f443886b : 0L;
            m2.j("RestrictConsumeDialogWidget", "handleFaceVerifyResult: " + j16, null);
            y4.f304305a.e(j16);
            ((q5) rVar.S0().a(q5.class)).f444026n.postValue(p5.f444001a);
        } else {
            ((q5) ((uc2.r) aVar).S0().a(q5.class)).f444026n.postValue(m5.f443943a);
        }
        return f0.f319900a;
    }
}
