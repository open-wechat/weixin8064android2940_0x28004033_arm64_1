package at0;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.c0;
import kotlinx.coroutines.flow.h0;
import kotlinx.coroutines.flow.m0;
import kotlinx.coroutines.x0;
import ls0.g6;
import ls0.j6;
import ls0.l7;
import ls0.o6;
import ls0.pc;
import ls0.r6;
import oh5.f0;

/* loaded from: classes6.dex */
public final class d extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f9040d;

    /* renamed from: e */
    public /* synthetic */ Object f9041e;

    /* renamed from: f */
    public final /* synthetic */ m f9042f;

    /* renamed from: g */
    public final /* synthetic */ String f9043g;

    /* renamed from: h */
    public final /* synthetic */ String f9044h;

    /* renamed from: i */
    public final /* synthetic */ di5.l f9045i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(m mVar, String str, String str2, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f9042f = mVar;
        this.f9043g = str;
        this.f9044h = str2;
        this.f9045i = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        d dVar = new d(this.f9042f, this.f9043g, this.f9044h, this.f9045i, continuation);
        dVar.f9041e = obj;
        return dVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.flow.j jVarB;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f9040d;
        f0 f0Var = f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            c0 c0Var = new c0();
            l7 l7Var = this.f9042f.f9076g;
            di5.l lVar = this.f9045i;
            if (l7Var == null) {
                m2.j("MicroMsg.Maas.MaasSdkApiFlutterPlugin", "recreateCreation: movieSessionManager is null", null);
                Result.Companion companion = Result.INSTANCE;
                lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(Boolean.FALSE)));
                return f0Var;
            }
            String str = this.f9043g;
            boolean z16 = str.length() == 0;
            String str2 = this.f9044h;
            if (z16) {
                if (str2.length() == 0) {
                    str2 = null;
                }
                jVarB = pc.b("222", new g6(l7Var, str2), new j6(l7Var), false);
            } else {
                if (str2.length() == 0) {
                    str2 = null;
                }
                jVarB = pc.b("221", new o6(str, l7Var, str2), new r6(l7Var), false);
            }
            h0 h0Var = new h0(new m0(jVarB, new a(lVar, c0Var, null)), new b(c0Var, lVar, null));
            c cVar = c.f9039d;
            this.f9040d = 1;
            if (h0Var.a(cVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0Var;
    }
}
