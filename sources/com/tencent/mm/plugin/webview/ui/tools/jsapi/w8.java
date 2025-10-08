package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.Context;
import android.content.Intent;
import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.bind.ui.BindMContactUI;
import com.tencent.mm.ui.MMFragmentActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class w8 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f175396d;

    /* renamed from: e, reason: collision with root package name */
    public int f175397e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b9 f175398f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175399g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w8(b9 b9Var, gj4.y2 y2Var, Continuation continuation) {
        super(2, continuation);
        this.f175398f = b9Var;
        this.f175399g = y2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w8(this.f175398f, this.f175399g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.tencent.mm.ui.widget.dialog.r3] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.tencent.mm.ui.widget.dialog.r3] */
    /* JADX WARN: Type inference failed for: r3v9 */
    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        com.tencent.mm.ui.widget.dialog.r3 r3VarP;
        ?? r26 = "MicroMsg.PrivateCommonApiHandler";
        uh5.a aVar = uh5.a.f373049d;
        ?? r36 = this.f175397e;
        oh5.f0 f0Var = oh5.f0.f319900a;
        gj4.y2 y2Var = this.f175399g;
        b9 b9Var = this.f175398f;
        try {
            try {
                if (r36 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Context context = b9Var.f174895a.f175432d;
                    r3VarP = tw4.e1.P(context, context.getString(R.string.f46545yv), b9Var.f174895a.f175432d.getString(R.string.ggd), true, false, null);
                    com.tencent.mm.modelsimple.j jVar = com.tencent.mm.modelsimple.j.f67207a;
                    this.f175396d = r3VarP;
                    this.f175397e = 1;
                    if (jVar.a(this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (r36 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r3VarP = (com.tencent.mm.ui.widget.dialog.r3) this.f175396d;
                    ResultKt.throwOnFailure(obj);
                }
                r3VarP.dismiss();
                Context context2 = b9Var.f174895a.f175432d;
                r26 = context2 instanceof MMFragmentActivity;
                r36 = 0;
                r36 = 0;
                MMFragmentActivity mMFragmentActivity = r26 != 0 ? (MMFragmentActivity) context2 : null;
                if (mMFragmentActivity != null) {
                    dr.g0 g0Var = (dr.g0) bv4.n0.c(dr.g0.class);
                    v8 v8Var = new v8(mMFragmentActivity, b9Var, y2Var);
                    cr.b0 b0Var = (cr.b0) g0Var;
                    b0Var.getClass();
                    String str = (String) rg0.j1.u().d().l(6, null);
                    if (nt0.w1.u() && !com.tencent.mm.sdk.platformtools.x8.K0(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("AffiliatedAcctForgetPwdUrl"))) {
                        c01.b.c(mMFragmentActivity, ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("AffiliatedAcctForgetPwdUrl"), 0, true);
                    } else if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SetPwdServiceSetPwdService", "has not bind mobile", null);
                        Intent intent = new Intent(mMFragmentActivity, (Class<?>) BindMContactUI.class);
                        intent.putExtra("bind_scene", 4);
                        intent.putExtra("bind_scene", 4);
                        tw4.e1.B(mMFragmentActivity, mMFragmentActivity.getString(R.string.f48607hx4), "", mMFragmentActivity.getString(R.string.ail), mMFragmentActivity.getString(R.string.f46319sg), true, new cr.u(b0Var, mMFragmentActivity, intent, v8Var), new cr.v(b0Var, v8Var));
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SetPwdServiceSetPwdService", "has bind mobile", null);
                        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(mMFragmentActivity);
                        String string = mMFragmentActivity.getString(R.string.f46799ax4);
                        String string2 = mMFragmentActivity.getString(R.string.f46797ax2, str);
                        String string3 = mMFragmentActivity.getString(R.string.f46798ax3);
                        String string4 = mMFragmentActivity.getString(R.string.f46796ax1);
                        String string5 = mMFragmentActivity.getString(R.string.f46319sg);
                        r1Var.t(string);
                        r1Var.g(string2);
                        com.tencent.mm.ui.widget.dialog.a aVar2 = r1Var.f198587a.f198396b;
                        aVar2.f198340x = string3;
                        aVar2.f198341y = string4;
                        aVar2.f198342z = string5;
                        cr.x xVar = new cr.x(b0Var, mMFragmentActivity, str, v8Var);
                        cr.z zVar = new cr.z(b0Var, mMFragmentActivity, v8Var);
                        cr.a0 a0Var = new cr.a0(b0Var, v8Var);
                        aVar2.I = xVar;
                        aVar2.f198314J = zVar;
                        aVar2.K = a0Var;
                        r1Var.o();
                        Button button = (Button) r1Var.f198589c.findViewById(R.id.jl8);
                        if (button != null) {
                            button.setTextColor(mMFragmentActivity.getResources().getColor(R.color.f35550f3));
                        }
                    }
                }
                return f0Var;
            } catch (ch0.j e16) {
                com.tencent.mm.sdk.platformtools.m2.n(r26, e16, "", new Object[0]);
                tl.a aVarB = tl.a.b(e16.f23799g);
                if (aVarB != null) {
                    com.tencent.mm.sdk.platformtools.m2.j(r26, "summertips errCode[%d], showType[%d], url[%s], desc[%s]", new Integer(e16.f23798f), new Integer(aVarB.f365353c), aVarB.f365351a, aVarB.f365352b);
                    tw4.e1.F(b9Var.f174895a.f175432d, aVarB.f365352b, aVarB.f365354d, false, new t8(b9Var, y2Var));
                }
                r36.dismiss();
                return f0Var;
            }
        } catch (Throwable th6) {
            r36.dismiss();
            throw th6;
        }
    }
}
