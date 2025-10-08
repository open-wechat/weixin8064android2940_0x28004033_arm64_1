package cf4;

import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import wq4.kd;
import wq4.yz4;

/* loaded from: classes10.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final ge4.l f23469a;

    /* renamed from: b, reason: collision with root package name */
    public r3 f23470b;

    /* renamed from: c, reason: collision with root package name */
    public ef4.c0 f23471c;

    public u(ge4.l parameter) {
        kotlin.jvm.internal.o.g(parameter, "parameter");
        this.f23469a = parameter;
    }

    public static final void a(u uVar) {
        uVar.getClass();
        m2.j("WeCoinConsumeLogic", "cancel", null);
        uVar.e();
        uVar.f23469a.f237857e.invoke();
    }

    public static final void b(u uVar) {
        uVar.getClass();
        m2.j("WeCoinConsumeLogic", "directConsume", null);
        uVar.g();
        ge4.l lVar = uVar.f23469a;
        if (lVar.f237859g == null) {
            m2.e("WeCoinConsumeLogic", "contextBuff == null", null);
            uVar.d(new ge4.a(ge4.j.f237845d));
            return;
        }
        yz4 yz4Var = new yz4();
        try {
            yz4Var.parseFrom(lVar.f237859g);
            ff4.h.k("WeCoinConsumeLogic", yz4Var);
            kd kdVar = yz4Var.BaseResponse;
            if (kdVar == null || kdVar.f403044d == 0) {
                uVar.h(yz4Var);
                return;
            }
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.y(1581, 72);
            if (yz4Var.f415664f != null) {
                m2.j("WeCoinConsumeLogic", "consumeWeCoin intercept_info is not null", null);
                g0Var.y(1581, 77);
                ff4.h.f(lVar.f237854b, yz4Var.f415664f, new m(uVar, yz4Var));
                return;
            }
            if (kdVar.f403044d == 10003) {
                uVar.d(new ge4.a(ge4.j.f237846e));
            } else {
                uVar.d(new ge4.a(ge4.j.f237845d));
            }
        } catch (Exception e16) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1581, 72);
            m2.e("WeCoinConsumeLogic", "parse failed, exception: %s", e16.getMessage());
            uVar.d(new ge4.a(ge4.j.f237845d));
        }
    }

    public static final void c(u uVar) {
        uVar.getClass();
        m2.j("WeCoinConsumeLogic", "showConsumePanel", null);
        uVar.g();
        new bf4.e().j().s(new q(uVar));
    }

    public final void d(ge4.a aVar) {
        m2.j("WeCoinConsumeLogic", "fail", null);
        e();
        this.f23469a.f237856d.invoke(aVar);
    }

    public final void e() {
        ge4.k kVar = this.f23469a.f237858f;
        if (kVar == ge4.k.f237850e || kVar == ge4.k.f237851f) {
            r3 r3Var = this.f23470b;
            if (r3Var != null) {
                r3Var.dismiss();
            }
            this.f23470b = null;
        }
    }

    public final void f() {
        ah0.v.V(new r(this));
    }

    public final void g() {
        ge4.l lVar = this.f23469a;
        ge4.k kVar = lVar.f237858f;
        if (kVar == ge4.k.f237850e || kVar == ge4.k.f237851f) {
            FragmentActivity fragmentActivity = lVar.f237854b;
            this.f23470b = r3.g(fragmentActivity, fragmentActivity.getString(R.string.ggc), false, 3, null);
        }
    }

    public final void h(yz4 yz4Var) {
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.y(1581, 71);
        com.tencent.mm.protobuf.g gVar = yz4Var.f415662d;
        if (gVar == null) {
            g0Var.y(1581, 72);
            m2.e("WeCoinConsumeLogic", "contextByteString is null", null);
            d(new ge4.a(ge4.j.f237845d));
            return;
        }
        g0Var.y(1581, 73);
        byte[] bArrD = com.tencent.mm.network.j.f67910e.d(gVar.f181696a);
        if (bArrD != null) {
            new bf4.b(gVar, new com.tencent.mm.protobuf.g(bArrD, 0, bArrD.length)).j().s(new t(this, yz4Var));
            return;
        }
        m2.e("WeCoinConsumeLogic", "signData is null", null);
        g0Var.y(1581, 76);
        g0Var.y(1581, 75);
        d(new ge4.a(ge4.j.f237845d));
    }
}
