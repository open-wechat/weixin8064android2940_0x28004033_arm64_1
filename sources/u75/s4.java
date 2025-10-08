package u75;

import com.tencent.pigeon.voipmp.RingtoneInfo;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class s4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f371171d;

    /* renamed from: e, reason: collision with root package name */
    public int f371172e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o6 f371173f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f371174g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f371175h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s4(o6 o6Var, String str, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f371173f = o6Var;
        this.f371174g = str;
        this.f371175h = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s4(this.f371173f, this.f371174g, this.f371175h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objM311constructorimpl;
        Object objB;
        di5.l lVar;
        yq4.f0 f0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f371172e;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        di5.l lVar2 = this.f371175h;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                o6 o6Var = this.f371173f;
                String str = this.f371174g;
                Result.Companion companion = Result.INSTANCE;
                com.tencent.mm.plugin.voip.model.g2 g2Var = o6Var.K;
                this.f371171d = lVar2;
                this.f371172e = 1;
                g2Var.getClass();
                objB = tl3.f0.b(str, true, this);
                if (objB == aVar) {
                    return aVar;
                }
                lVar = lVar2;
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                lVar = (di5.l) this.f371171d;
                ResultKt.throwOnFailure(obj);
                objB = obj;
            }
            cm3.i iVar = (cm3.i) objB;
            Integer num = null;
            if (iVar.f25288m == cm3.g.f25272g) {
                lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(null)));
            } else {
                Result.Companion companion2 = Result.INSTANCE;
                String str2 = iVar.f25286k;
                String str3 = iVar.f25283h;
                String str4 = iVar.f25285j;
                yq4.n0 n0Var = iVar.f25281f;
                if (n0Var != null && (f0Var = n0Var.f438785e) != null) {
                    num = new Integer(f0Var.f438727n);
                }
                lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(new RingtoneInfo(str2, str3, str4, (num != null && num.intValue() == 0) ? "qq_music" : (num != null && num.intValue() == 1) ? "qq_music_vip" : "", iVar.f25290o, iVar.f25291p))));
            }
            objM311constructorimpl = Result.m311constructorimpl(f0Var2);
        } catch (Throwable th6) {
            Result.Companion companion3 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
        if (thM314exceptionOrNullimpl != null) {
            lVar2.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(thM314exceptionOrNullimpl))));
        }
        return f0Var2;
    }
}
