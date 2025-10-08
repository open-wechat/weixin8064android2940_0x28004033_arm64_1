package fm3;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import kotlinx.coroutines.y3;
import oh5.f0;
import tl3.i0;

/* loaded from: classes9.dex */
public final class u extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public long f231845d;

    /* renamed from: e, reason: collision with root package name */
    public int f231846e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f231847f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ v f231848g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f231849h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f231850i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(v vVar, String str, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f231848g = vVar;
        this.f231849h = str;
        this.f231850i = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        u uVar = new u(this.f231848g, this.f231849h, this.f231850i, continuation);
        uVar.f231847f = obj;
        return uVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        x0 x0Var;
        long j16;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f231846e;
        String str = this.f231849h;
        v vVar = this.f231848g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0 x0Var2 = (x0) this.f231847f;
            boolean z16 = x8.f182599a;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long jA = v.a(vVar);
            t tVar = new t(str, vVar, this.f231850i, null);
            this.f231847f = x0Var2;
            this.f231845d = jElapsedRealtime;
            this.f231846e = 1;
            Object objC = y3.c(jA, tVar, this);
            if (objC == aVar) {
                return aVar;
            }
            x0Var = x0Var2;
            obj = objC;
            j16 = jElapsedRealtime;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j16 = this.f231845d;
            x0Var = (x0) this.f231847f;
            ResultKt.throwOnFailure(obj);
        }
        cm3.i iVarB = (cm3.i) obj;
        if (iVarB == null) {
            iVarB = cm3.l.E.b();
            m2.s("MicroMsg.RingtoneServiceHelper", "getRingBackMediaInfo timeout with " + v.a(vVar) + ", use default ringtone", null);
        }
        boolean z17 = x8.f182599a;
        vVar.f231874x = SystemClock.elapsedRealtime() - j16;
        vVar.f231854d = iVarB.f25276a;
        vVar.f231852b = iVarB;
        if (y0.h(x0Var)) {
            vVar.d(cm3.b.f25257e);
        }
        cm3.c cVar = vVar.f231855e;
        if ((cVar != null ? cVar.f25262a : null) == cm3.d.f25265d) {
            if (str != null) {
                vVar.D = str;
            }
            vVar.f231869s = System.currentTimeMillis();
            vVar.f231875y = iVarB.f25288m;
            String strQ0 = x8.q0(iVarB.f25290o);
            kotlin.jvm.internal.o.f(strQ0, "getUnsignedLongString(...)");
            vVar.f231876z = strQ0;
            vVar.B = iVarB.f25292q;
            vVar.E = i0.f365530a.b(iVarB);
            vVar.f231870t = iVarB.f25282g;
            String toUser = vVar.D;
            kotlin.jvm.internal.o.g(toUser, "toUser");
            i0.f365535f.putString(toUser, iVarB.n());
        }
        return f0.f319900a;
    }
}
