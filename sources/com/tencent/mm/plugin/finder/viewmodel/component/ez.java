package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.ui.component.UIComponent;
import wq4.d71;
import wq4.nk2;

/* loaded from: classes2.dex */
public class ez extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public nk2 f126271d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f126272e;

    /* renamed from: f, reason: collision with root package name */
    public final to2.l0 f126273f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ez(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f126272e = oh5.h.a(new dz(this));
        androidx.lifecycle.c1 c1VarA = d05.u.f207372a.e(dz0.w6.class).a(to2.l0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        this.f126273f = (to2.l0) c1VarA;
    }

    public String B3() {
        return "FinderEntrance";
    }

    public boolean C3() {
        boolean zF0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().f0();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotUIJumpUIC", "[isIgnore] isEnableShowEntranceRedDot=" + zF0, null);
        return !zF0;
    }

    public void D3() {
        int iC = com.tencent.mm.plugin.finder.extension.reddot.ca.f99640a.c("Finder.TlTabStateVM", ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke(), "FinderEntrance");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotUIJumpUIC", "[markHardRefresh] aliveType=" + iC, null);
        this.f126273f.A3(iC).a(to2.i0.f366252e);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateBefore(Bundle bundle) {
        String str;
        nk2 nk2Var;
        d71 d71Var;
        String string;
        com.tencent.mm.plugin.finder.extension.reddot.ra raVar = (com.tencent.mm.plugin.finder.extension.reddot.ra) ((oh5.n) this.f126272e).getValue();
        this.f126271d = raVar != null ? raVar.N : null;
        StringBuilder sb6 = new StringBuilder("enterCtrlInfoExt=");
        sb6.append(this.f126271d != null);
        sb6.append(" enter_action=");
        nk2 nk2Var2 = this.f126271d;
        sb6.append(nk2Var2 != null ? Integer.valueOf(nk2Var2.getInteger(13)) : null);
        sb6.append(" jump_config=");
        nk2 nk2Var3 = this.f126271d;
        d71 d71Var2 = nk2Var3 != null ? (d71) nk2Var3.getCustom(18) : null;
        if (d71Var2 == null) {
            str = "";
        } else {
            str = "miniapp_path=" + d71Var2.getString(1) + ", miniapp_scene=" + d71Var2.getInteger(3) + ", miniapp_username=" + d71Var2.getString(0) + "web_url=" + d71Var2.getString(2);
        }
        sb6.append(str);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotUIJumpUIC", sb6.toString(), null);
        if (C3() || (nk2Var = this.f126271d) == null || (d71Var = (d71) nk2Var.getCustom(18)) == null) {
            return;
        }
        nk2 nk2Var4 = this.f126271d;
        if (nk2Var4 != null && nk2Var4.getInteger(13) == 6) {
            String string2 = d71Var.getString(2);
            if (string2 != null) {
                if (!(string2.length() > 0)) {
                    string2 = null;
                }
                if (string2 != null) {
                    D3();
                    bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    AppCompatActivity context = getActivity();
                    kotlin.jvm.internal.o.g(context, "context");
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.ActivityRouter", "[enterWebViewForRedDot] url=".concat(string2), null);
                    Intent intent = new Intent();
                    intent.putExtra("rawUrl", string2);
                    oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
                    return;
                }
                return;
            }
            return;
        }
        nk2 nk2Var5 = this.f126271d;
        if (!(nk2Var5 != null && nk2Var5.getInteger(13) == 7) || (string = d71Var.getString(0)) == null) {
            return;
        }
        if (!(string.length() > 0)) {
            string = null;
        }
        if (string != null) {
            D3();
            com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
            AppCompatActivity context2 = getActivity();
            String string3 = d71Var.getString(1);
            String str2 = string3 != null ? string3 : "";
            int integer = d71Var.getInteger(3);
            j0Var.getClass();
            kotlin.jvm.internal.o.g(context2, "context");
            com.tencent.mm.sdk.platformtools.m2.j("Finder.ActivityRouter", "[enterWeAppForRedDot] appId=" + string + " enterPath=" + str2 + " scene=" + integer, null);
            j11.w0 w0Var = new j11.w0();
            w0Var.f275950a = string;
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            w0Var.f275960f = str2;
            w0Var.f275967k = integer;
            ((com.tencent.mm.plugin.appbrand.launching.oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ia(context2, w0Var);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ez(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f126272e = oh5.h.a(new dz(this));
        androidx.lifecycle.c1 c1VarA = d05.u.f207372a.e(dz0.w6.class).a(to2.l0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        this.f126273f = (to2.l0) c1VarA;
    }
}
