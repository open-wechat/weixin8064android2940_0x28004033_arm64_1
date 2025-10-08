package to2;

import com.tencent.mm.sdk.platformtools.x8;
import g32.u3;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.z43;

/* loaded from: classes8.dex */
public final class x extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f366405d;

    /* renamed from: e, reason: collision with root package name */
    public int f366406e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f366407f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c0 f366408g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.d0 f366409h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.d0 f366410i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(c0 c0Var, kotlin.jvm.internal.d0 d0Var, kotlin.jvm.internal.d0 d0Var2, Continuation continuation) {
        super(2, continuation);
        this.f366408g = c0Var;
        this.f366409h = d0Var;
        this.f366410i = d0Var2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        x xVar = new x(this.f366408g, this.f366409h, this.f366410i, continuation);
        xVar.f366407f = obj;
        return xVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objM311constructorimpl;
        c0 c0Var;
        Object objA;
        c0 c0Var2;
        oh5.f0 f0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f366406e;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                c0Var = this.f366408g;
                kotlin.jvm.internal.d0 d0Var = this.f366409h;
                kotlin.jvm.internal.d0 d0Var2 = this.f366410i;
                Result.Companion companion = Result.INSTANCE;
                u3 u3Var = new u3(d0Var.f292773d, d0Var2.f292773d);
                this.f366407f = c0Var;
                this.f366405d = c0Var;
                this.f366406e = 1;
                objA = ch0.h.a(u3Var, 0L, null, this, 3, null);
                if (objA == aVar) {
                    return aVar;
                }
                c0Var2 = c0Var;
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c0 c0Var3 = (c0) this.f366405d;
                c0Var2 = (c0) this.f366407f;
                ResultKt.throwOnFailure(obj);
                c0Var = c0Var3;
                objA = obj;
            }
            c0Var.f366176e = (z43) objA;
            z43 z43Var = c0Var2.f366176e;
            if (z43Var != null) {
                if (x8.K0(z43Var.f415729d)) {
                    c0Var2.f366176e = null;
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.GlobalLocationVM", "Get Location Fail", null);
                } else {
                    String str = z43Var.f415730e;
                    if (str == null) {
                        str = "";
                    }
                    z43Var.f415730e = str;
                    String str2 = z43Var.f415731f;
                    if (str2 == null) {
                        str2 = "";
                    }
                    z43Var.f415731f = str2;
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.GlobalLocationVM", "Get Location " + z43Var.f415729d + ' ' + z43Var.f415730e + ' ' + z43Var.f415731f, null);
                }
                f0Var = f0Var2;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.GlobalLocationVM", "Get Location Fail", null);
            }
            objM311constructorimpl = Result.m311constructorimpl(f0Var2);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
        if (thM314exceptionOrNullimpl != null) {
            com.tencent.mm.sdk.platformtools.m2.n("Finder.GlobalLocationVM", thM314exceptionOrNullimpl, "", new Object[0]);
        }
        return f0Var2;
    }
}
