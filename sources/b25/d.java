package b25;

import android.content.Context;
import com.tencent.mm.modelimage.c2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.y1;
import com.tencent.mm.vfs.w6;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import nt0.s9;
import org.json.JSONException;
import vj.u7;
import yo.s0;
import yo.t0;

/* loaded from: classes3.dex */
public final class d extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f11366d;

    /* renamed from: e, reason: collision with root package name */
    public int f11367e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f11368f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f11369g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f11370h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f11371i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ w f11372m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f11373n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Context f11374o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(String str, String str2, long j16, long j17, w wVar, boolean z16, Context context, Continuation continuation) {
        super(2, continuation);
        this.f11368f = str;
        this.f11369g = str2;
        this.f11370h = j16;
        this.f11371i = j17;
        this.f11372m = wVar;
        this.f11373n = z16;
        this.f11374o = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f11368f, this.f11369g, this.f11370h, this.f11371i, this.f11372m, this.f11373n, this.f11374o, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        vq.b bVarAa;
        String str;
        Object objA;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f11367e;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            String strD1 = this.f11368f;
            if (y1.g(strD1)) {
                ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
                strD1 = c2.ya().d1(strD1);
                kotlin.jvm.internal.o.f(strD1, "exportToJpgAndGetFullPath(...)");
            }
            String str2 = strD1;
            vq.b bVarAa2 = ((br.q) ((u7) bv4.n0.c(u7.class))).aa("check_file");
            if (bVarAa2 == null || (bVarAa = ((br.q) ((u7) bv4.n0.c(u7.class))).aa("check_permission")) == null) {
                return f0Var;
            }
            String strA = mt4.c.a("jpg");
            m2.j("C2CLiveExporter", "exportPath: " + strA + " destCoverPath: " + str2, null);
            u7 u7Var = (u7) bv4.n0.c(u7.class);
            bVarAa.b(bVarAa2);
            String str3 = this.f11369g;
            kotlin.jvm.internal.o.d(strA);
            str = strA;
            t0 t0Var = new t0(str3, str2, strA, this.f11370h, null, 16, null);
            this.f11366d = str;
            this.f11367e = 1;
            ((br.q) u7Var).getClass();
            objA = oo.b.f321161a.a(bVarAa, t0Var, this);
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 == 2) {
                    ResultKt.throwOnFailure(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str4 = (String) this.f11366d;
            ResultKt.throwOnFailure(obj);
            str = str4;
            objA = obj;
        }
        s0 s0Var = (s0) objA;
        m2.j("C2CLiveExporter", "cost " + (System.currentTimeMillis() - this.f11371i) + ", result: " + s0Var.f438063a + " code:" + s0Var.f438064b, null);
        w wVar = this.f11372m;
        com.tencent.mm.ui.chatting.gallery.n0.R(str, null, wVar.f11436a);
        yy0.x0.f440511a.b(w6.q(str), s9.u(wVar.f11436a.G));
        if (!this.f11373n) {
            return f0Var;
        }
        o0 o0Var = p1.f293214a;
        f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
        c cVar = new c(s0Var, this.f11374o, null);
        this.f11366d = null;
        this.f11367e = 2;
        return kotlinx.coroutines.l.g(f3Var, cVar, this) == aVar ? aVar : f0Var;
    }
}
