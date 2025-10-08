package l52;

import android.app.Activity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.fa;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class s0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f295975d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f295976e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p1 f295977f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f295978g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f295979h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f295980i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f295981m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ fa f295982n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f295983o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(Activity activity, p1 p1Var, boolean z16, kotlin.jvm.internal.c0 c0Var, boolean z17, boolean z18, fa faVar, boolean z19, Continuation continuation) {
        super(2, continuation);
        this.f295976e = activity;
        this.f295977f = p1Var;
        this.f295978g = z16;
        this.f295979h = c0Var;
        this.f295980i = z17;
        this.f295981m = z18;
        this.f295982n = faVar;
        this.f295983o = z19;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s0(this.f295976e, this.f295977f, this.f295978g, this.f295979h, this.f295980i, this.f295981m, this.f295982n, this.f295983o, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objB;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f295975d;
        p1 p1Var = this.f295977f;
        boolean z16 = true;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                md2.e eVar = md2.e.f304000a;
                Activity activity = this.f295976e;
                String string = activity.getString(R.string.gu_);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                String strA = po4.a.a();
                kotlin.jvm.internal.o.f(strA, "getMessageChannelIdUse(...)");
                this.f295975d = 1;
                objB = eVar.b(activity, 32, string, false, true, strA, 20000L, "finderfloatpermission", this);
                if (objB == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objB = obj;
            }
            com.tencent.mm.plugin.finder.assist.w0 w0Var = (com.tencent.mm.plugin.finder.assist.w0) objB;
            if (w0Var instanceof com.tencent.mm.plugin.finder.assist.u0) {
                p1 p1Var2 = this.f295977f;
                boolean z17 = this.f295978g;
                boolean z18 = this.f295979h.f292771d;
                boolean z19 = this.f295980i;
                boolean z26 = this.f295981m;
                fa faVar = this.f295982n;
                boolean z27 = this.f295983o;
                o0 o0Var = p1.L;
                p1Var2.L2(z17, z18, z19, z26, faVar, z27);
            } else {
                if (!(w0Var instanceof com.tencent.mm.plugin.finder.assist.t0)) {
                    z16 = w0Var instanceof com.tencent.mm.plugin.finder.assist.s0;
                }
                if (z16) {
                    o0 o0Var2 = p1.L;
                    p1Var.U2();
                } else if (w0Var instanceof com.tencent.mm.plugin.finder.assist.v0) {
                    m2.j("FinderVideoPassive", "ShowWarningAlert timeout", null);
                    o0 o0Var3 = p1.L;
                    p1Var.U2();
                }
            }
        } catch (Throwable th6) {
            o0 o0Var4 = p1.L;
            p1Var.U2();
            m2.j("FinderVideoPassive", "coroutine cancel throw: " + th6.getMessage(), th6);
        }
        return oh5.f0.f319900a;
    }
}
