package os0;

import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import ls0.l7;

/* loaded from: classes6.dex */
public final class h0 extends vh5.l implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public int f321890d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f321891e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MaasSdkUIC f321892f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(String str, MaasSdkUIC maasSdkUIC, Continuation continuation) {
        super(1, continuation);
        this.f321891e = str;
        this.f321892f = maasSdkUIC;
    }

    @Override // vh5.a
    public final Continuation create(Continuation continuation) {
        return new h0(this.f321891e, this.f321892f, continuation);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return ((h0) create((Continuation) obj)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f321890d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            com.tencent.mm.sdk.platformtools.m2.j("MaasMultiTemplate.MaasSdkUIC", "switchTemplateWithBuildResult: start play " + this.f321891e, null);
            l7 l7Var = this.f321892f.f65677d;
            if (l7Var != null) {
                this.f321890d = 1;
                obj = l7.p(l7Var, null, null, this, 3, null);
                if (obj == aVar) {
                    return aVar;
                }
            }
            return oh5.f0.f319900a;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return oh5.f0.f319900a;
    }
}
