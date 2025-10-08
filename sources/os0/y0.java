package os0;

import com.tencent.maas.instamovie.MJMovieSessionState;
import com.tencent.maas.instamovie.base.MJError;
import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import ls0.l7;
import ls0.n7;
import ls0.pc;

/* loaded from: classes6.dex */
public final class y0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f322089d;

    /* renamed from: e, reason: collision with root package name */
    public Object f322090e;

    /* renamed from: f, reason: collision with root package name */
    public Object f322091f;

    /* renamed from: g, reason: collision with root package name */
    public long f322092g;

    /* renamed from: h, reason: collision with root package name */
    public int f322093h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ MaasSdkUIC f322094i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f322095m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f322096n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ long f322097o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(MaasSdkUIC maasSdkUIC, kotlinx.coroutines.q qVar, String str, long j16, Continuation continuation) {
        super(2, continuation);
        this.f322094i = maasSdkUIC;
        this.f322095m = qVar;
        this.f322096n = str;
        this.f322097o = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y0(this.f322094i, this.f322095m, this.f322096n, this.f322097o, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((y0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        l7 l7Var;
        kotlinx.coroutines.q qVar;
        String str;
        long j16;
        String str2;
        long j17;
        l7 l7Var2;
        long j18;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f322093h;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            l7Var = this.f322094i.f65677d;
            if (l7Var != null) {
                boolean zI = l7Var.i();
                qVar = this.f322095m;
                str = this.f322096n;
                j16 = this.f322097o;
                if (!zI) {
                    if (l7Var.f299793a.getCurrentState() == MJMovieSessionState.Initial) {
                        str2 = str;
                        j17 = j16;
                        com.tencent.mm.sdk.platformtools.m2.j("MaasMultiTemplate.MaasSdkUIC", "callSessionSnapshotAndExportClipBundle: failed, session state, now:" + l7Var.f299793a.getCurrentState(), null);
                        MJError mJError = new MJError(-1, "movieSession state not match, " + l7Var.f299793a.getCurrentState());
                        Result.Companion companion = Result.INSTANCE;
                        ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(ResultKt.createFailure(new n7(mJError))));
                        pc.i(str2, j17, mJError, false, 0, 24, null);
                    } else {
                        this.f322089d = qVar;
                        this.f322090e = str;
                        this.f322091f = l7Var;
                        this.f322092g = j16;
                        this.f322093h = 1;
                        Object objQ = l7Var.q(this);
                        if (objQ == aVar) {
                            return aVar;
                        }
                        l7Var2 = l7Var;
                        obj = objQ;
                        j18 = j16;
                    }
                }
                l7Var.f299793a.snapshotAndExportClipbundle(new x0(qVar, str, j16));
            }
            return oh5.f0.f319900a;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        j18 = this.f322092g;
        l7Var2 = (l7) this.f322091f;
        str = (String) this.f322090e;
        qVar = (kotlinx.coroutines.q) this.f322089d;
        ResultKt.throwOnFailure(obj);
        if (((Boolean) obj).booleanValue()) {
            j16 = j18;
            l7Var = l7Var2;
            l7Var.f299793a.snapshotAndExportClipbundle(new x0(qVar, str, j16));
            return oh5.f0.f319900a;
        }
        l7Var = l7Var2;
        j17 = j18;
        str2 = str;
        com.tencent.mm.sdk.platformtools.m2.j("MaasMultiTemplate.MaasSdkUIC", "callSessionSnapshotAndExportClipBundle: failed, session state, now:" + l7Var.f299793a.getCurrentState(), null);
        MJError mJError2 = new MJError(-1, "movieSession state not match, " + l7Var.f299793a.getCurrentState());
        Result.Companion companion2 = Result.INSTANCE;
        ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(ResultKt.createFailure(new n7(mJError2))));
        pc.i(str2, j17, mJError2, false, 0, 24, null);
        return oh5.f0.f319900a;
    }
}
