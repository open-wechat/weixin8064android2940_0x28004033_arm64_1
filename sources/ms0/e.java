package ms0;

import com.tencent.mm.autogen.mmdata.rpt.MaaSCreationReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes6.dex */
public final class e extends l implements p {

    /* renamed from: d */
    public int f306475d;

    /* renamed from: e */
    public final /* synthetic */ q2 f306476e;

    /* renamed from: f */
    public final /* synthetic */ int f306477f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(q2 q2Var, int i16, Continuation continuation) {
        super(2, continuation);
        this.f306476e = q2Var;
        this.f306477f = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f306476e, this.f306477f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f306475d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            q2 q2Var = this.f306476e;
            if (q2Var != null) {
                this.f306475d = 1;
                if (((b3) q2Var).S(this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        MaaSCreationReportStruct maaSCreationReportStruct = f.f306480c;
        maaSCreationReportStruct.f56066d = maaSCreationReportStruct.b("sessionKey", a.f306465a, true);
        maaSCreationReportStruct.f56067e = a.f306466b;
        int i17 = this.f306477f;
        maaSCreationReportStruct.f56075m = i17;
        m2.j("MaasReport24946", "report creationResult: " + i17, null);
        maaSCreationReportStruct.k();
        f.f306480c = new MaaSCreationReportStruct();
        return f0.f319900a;
    }
}
