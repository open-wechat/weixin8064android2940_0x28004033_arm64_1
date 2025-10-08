package g10;

import aw0.b3;
import aw0.t2;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import gb0.i1;
import hb0.v0;
import java.security.NoSuchAlgorithmException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import p53.t0;

/* loaded from: classes3.dex */
public final class e0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f234923d;

    /* renamed from: e */
    public final /* synthetic */ t2 f234924e;

    /* renamed from: f */
    public final /* synthetic */ v0 f234925f;

    /* renamed from: g */
    public final /* synthetic */ String f234926g;

    /* renamed from: h */
    public final /* synthetic */ String f234927h;

    /* renamed from: i */
    public final /* synthetic */ kotlin.jvm.internal.h0 f234928i;

    /* renamed from: m */
    public final /* synthetic */ i8 f234929m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(t2 t2Var, v0 v0Var, String str, String str2, kotlin.jvm.internal.h0 h0Var, i8 i8Var, Continuation continuation) {
        super(2, continuation);
        this.f234924e = t2Var;
        this.f234925f = v0Var;
        this.f234926g = str;
        this.f234927h = str2;
        this.f234928i = h0Var;
        this.f234929m = i8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e0(this.f234924e, this.f234925f, this.f234926g, this.f234927h, this.f234928i, this.f234929m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws NoSuchAlgorithmException {
        String strH;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f234923d;
        String str = this.f234926g;
        v0 v0Var = this.f234925f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            t2 t2Var = this.f234924e;
            String strF = t2Var.f();
            String strG = t2Var.g();
            int i17 = t2Var.f9983t;
            int i18 = t2Var.f9976m;
            ((i1) v0Var).da(this.f234926g, null, i18, this.f234927h, strF, i17, strG, 43, t2Var.E, "", t2Var.f9977n, t2Var.f9981r, null, t2Var.N, false, -1L, t2Var.Q, t2Var.R);
            ((i1) v0Var).getClass();
            t2 t2VarG = b3.g(str);
            kotlin.jvm.internal.h0 h0Var = this.f234928i;
            if (!x8.K0((String) h0Var.f292782d) && t2VarG != null) {
                i8 i8VarN = sn0.g0.U0.n(this.f234927h, t2VarG.f9977n);
                bv4.m mVarC = n0.c(t0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                String strG5 = t0.G5((t0) mVarC, null, v55.w.f378982g, (String) h0Var.f292782d, false, 8, null);
                if (w6.k(strG5)) {
                    if (i8VarN != null) {
                        bv4.m mVarC2 = n0.c(dp4.m.class);
                        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                        strH = dp4.m.gd((dp4.m) mVarC2, i8VarN, false, 2, null);
                    } else {
                        strH = v55.t.f378974a.h(v55.m.f378937g, this.f234927h, t2Var.f9977n, true);
                    }
                    if (!kotlin.jvm.internal.o.b(strG5, strH)) {
                        w6.c(strG5, strH);
                        w6.h(strG5);
                    }
                }
                ((i1) v0Var).da(this.f234926g, (String) h0Var.f292782d, i18, this.f234927h, strF, i17, strG, 43, t2Var.E, "", t2Var.f9977n, t2Var.f9981r, null, t2Var.N, true, t2VarG.f9977n, t2Var.Q, t2Var.R);
                i8 i8Var = this.f234929m;
                if (i8Var != null) {
                    o0 o0Var = p1.f293216c;
                    d0 d0Var = new d0(i8Var, i8VarN, null);
                    this.f234923d = 1;
                    if (kotlinx.coroutines.l.g(o0Var, d0Var, this) == aVar) {
                        return aVar;
                    }
                }
            }
            return oh5.f0.f319900a;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ((i1) v0Var).getClass();
        b3.N(str);
        return oh5.f0.f319900a;
    }
}
