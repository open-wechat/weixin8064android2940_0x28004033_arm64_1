package com.tencent.mm.plugin.wallet_core.id_verify;

import android.util.Pair;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.events.RealnameVerifyGuardianResultEvent;
import dl.rp;
import wq4.ax3;

/* loaded from: classes7.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rn0.q f169388d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f169389e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ RealnameVerifySelectGuardianUI f169390f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ax3 f169391g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(rn0.q qVar, String str, RealnameVerifySelectGuardianUI realnameVerifySelectGuardianUI, ax3 ax3Var) {
        super(1);
        this.f169388d = qVar;
        this.f169389e = str;
        this.f169390f = realnameVerifySelectGuardianUI;
        this.f169391g = ax3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Pair pairAa = ((ww.w0) rn0.d1.a()).aa(this.f169388d, "", "", this.f169389e, "", (byte[]) obj, false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealnameVerifySelectGuardianUI", "sent liteapp appmsg, result: " + pairAa.first, null);
        RealnameVerifySelectGuardianUI realnameVerifySelectGuardianUI = this.f169390f;
        realnameVerifySelectGuardianUI.setResult(-1);
        realnameVerifySelectGuardianUI.finish();
        Integer num = (Integer) pairAa.first;
        if (num == null || num.intValue() != 0) {
            x xVar = RealnameVerifySelectGuardianUI.F;
            AppCompatActivity context = realnameVerifySelectGuardianUI.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            x.a(xVar, context);
        }
        RealnameVerifyGuardianResultEvent realnameVerifyGuardianResultEvent = new RealnameVerifyGuardianResultEvent();
        Integer num2 = (Integer) pairAa.first;
        rp rpVar = realnameVerifyGuardianResultEvent.f51996g;
        if (num2 != null && num2.intValue() == 0) {
            rpVar.f214007a = 1;
            ax3 ax3Var = this.f169391g;
            rpVar.f214008b = ax3Var.f395158i;
            rpVar.f214009c = ax3Var.f395159m;
            rpVar.f214010d = ax3Var.f395160n;
        } else {
            rpVar.f214007a = 0;
        }
        return Boolean.valueOf(realnameVerifyGuardianResultEvent.e());
    }
}
