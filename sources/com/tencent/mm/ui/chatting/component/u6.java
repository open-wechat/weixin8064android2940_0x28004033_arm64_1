package com.tencent.mm.ui.chatting.component;

import android.app.Activity;
import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.chat.ChatFooter;
import com.tencent.mm.repairer.config.chatting.RepairerConfigVoiceInputGuide;

/* loaded from: classes3.dex */
public final class u6 implements com.tencent.mm.pluginsdk.ui.z2 {

    /* renamed from: a */
    public final /* synthetic */ y6 f188174a;

    public u6(y6 y6Var) {
        this.f188174a = y6Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.z2
    public void a() {
        com.tencent.mm.pluginsdk.ui.chat.n7 n7Var;
        y6 y6Var = this.f188174a;
        iw0.i iVar = y6Var.f188365i;
        if (iVar != null) {
            iVar.f();
        }
        ChatFooter chatFooterJ0 = y6Var.j0();
        if (chatFooterJ0 != null && (n7Var = chatFooterJ0.f179702i2) != null) {
            n7Var.m();
        }
        d55.g gVarN0 = y6Var.n0();
        if (gVarN0 != null) {
            gVarN0.setHint("");
        }
        iw0.i iVar2 = y6Var.f188365i;
        if (iVar2 != null) {
            iVar2.f273159f = 1;
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.z2
    public void b() {
        ChatFooter chatFooterJ0 = this.f188174a.j0();
        if (chatFooterJ0 != null) {
            Button button = chatFooterJ0.f179724n;
            if (button != null) {
                button.performClick();
            }
            com.tencent.mm.pluginsdk.ui.chat.n7 n7Var = chatFooterJ0.f179702i2;
            if (n7Var == null || !n7Var.n()) {
                return;
            }
            chatFooterJ0.f179702i2.a();
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.z2
    public void c(int i16) {
        iw0.i iVar = this.f188174a.f188365i;
        if (iVar != null) {
            iVar.h(i16);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.z2
    public void d() {
        y6 y6Var = this.f188174a;
        y6Var.l0().C("show_guide", true);
        d55.g gVarN0 = y6Var.n0();
        if (gVarN0 == null) {
            return;
        }
        gVarN0.setHint("");
    }

    @Override // com.tencent.mm.pluginsdk.ui.z2
    public void e(int i16) {
        gw0.v vVar;
        iw0.i iVar = this.f188174a.f188365i;
        if (iVar == null || (vVar = iVar.f273166m) == null) {
            return;
        }
        vVar.g(i16);
    }

    @Override // com.tencent.mm.pluginsdk.ui.z2
    public void f() {
        d55.g gVarN0 = this.f188174a.n0();
        if (gVarN0 == null) {
            return;
        }
        gVarN0.setHint("");
    }

    @Override // com.tencent.mm.pluginsdk.ui.z2
    public void g(int i16) {
        Activity activityG;
        int i17;
        y6 y6Var = this.f188174a;
        iw0.i iVar = y6Var.f188365i;
        if (iVar != null) {
            iVar.e(i16);
        }
        if (!y6Var.l0().i("show_guide", false) && y6Var.u0() && qy1.d.g().c(new RepairerConfigVoiceInputGuide()) == 1) {
            d55.g gVarN0 = y6Var.n0();
            if (gVarN0 != null) {
                if (com.tencent.mm.sdk.platformtools.k2.j()) {
                    activityG = y6Var.f186947d.g();
                    kotlin.jvm.internal.o.f(activityG, "getContext(...)");
                    i17 = R.string.ob0;
                } else {
                    activityG = y6Var.f186947d.g();
                    kotlin.jvm.internal.o.f(activityG, "getContext(...)");
                    i17 = R.string.ob1;
                }
                gVarN0.setHint(activityG.getString(i17));
            }
            y6Var.f188366m = y6Var.l0().n("show_count", 0) + 1;
            y6Var.l0().x("show_count", y6Var.f188366m);
            if (y6Var.f188366m >= 3) {
                y6Var.l0().C("show_guide", true);
            }
        }
    }
}
