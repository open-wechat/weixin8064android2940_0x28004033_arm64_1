package y53;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;
import wq4.tv2;
import wq4.xn4;
import wq4.yn4;
import yy0.j1;

/* loaded from: classes4.dex */
public final class h extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f430086d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LifecycleScope f430087e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f430088f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i8 f430089g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f430090h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f430091i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ h0 f430092m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Context f430093n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Intent f430094o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, LifecycleScope lifecycleScope, boolean z16, i8 i8Var, int i16, int i17, h0 h0Var, Context context, Intent intent, Continuation continuation) {
        super(2, continuation);
        this.f430086d = iVar;
        this.f430087e = lifecycleScope;
        this.f430088f = z16;
        this.f430089g = i8Var;
        this.f430090h = i16;
        this.f430091i = i17;
        this.f430092m = h0Var;
        this.f430093n = context;
        this.f430094o = intent;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f430086d, this.f430087e, this.f430088f, this.f430089g, this.f430090h, this.f430091i, this.f430092m, this.f430093n, this.f430094o, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        h hVar = (h) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        hVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        th5.l lVar;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        xn4 xn4Var = new xn4();
        tv2 tv2Var = new tv2();
        i8 i8Var = this.f430089g;
        tv2Var.f411076d = (int) i8Var.getMsgId();
        String strG0 = i8Var.G0();
        if (strG0 == null) {
            strG0 = "";
        }
        tv2Var.f411077e = j1.i(strG0);
        String strY0 = i8Var.Y0();
        if (strY0 == null) {
            strY0 = "";
        }
        tv2Var.f411078f = j1.i(strY0);
        tv2Var.f411079g = this.f430090h;
        tv2Var.f411080h = this.f430091i;
        tv2Var.f411081i = (int) i8Var.getCreateTime();
        String str = i8Var.G;
        tv2Var.f411082m = str != null ? str : "";
        tv2Var.f411083n = i8Var.P0();
        tv2Var.f411084o = (int) i8Var.L0();
        xn4Var.f414497d = tv2Var;
        this.f430086d.getClass();
        StringBuilder sb6 = new StringBuilder("doCgi, MsgInfo: ");
        tv2 tv2Var2 = xn4Var.f414497d;
        sb6.append(tv2Var2 != null ? tv2Var2.toJSON() : null);
        m2.j("MicroMsg.SecurityMsgIntercept", sb6.toString(), null);
        com.tencent.mm.modelbase.l lVar2 = new com.tencent.mm.modelbase.l();
        lVar2.f66577d = 6999;
        lVar2.f66576c = "/cgi-bin/micromsg-bin/forwardmsgviewspam";
        lVar2.f66574a = xn4Var;
        lVar2.f66575b = new yn4();
        kotlinx.coroutines.flow.j jVarA = zt0.d.f447376a.a(lVar2.a());
        LifecycleScope lifecycleScope = this.f430087e;
        boolean z16 = this.f430088f;
        if (z16) {
            o0 o0Var = p1.f293214a;
            lVar = b0.f293133a;
        } else {
            lVar = p1.f293216c;
        }
        kotlinx.coroutines.l.d(lifecycleScope, lVar, null, new g(jVarA, this.f430092m, this.f430089g, z16, this.f430093n, this.f430094o, this.f430091i, this.f430086d, null), 2, null);
        return f0.f319900a;
    }
}
