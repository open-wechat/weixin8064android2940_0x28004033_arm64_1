package l32;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.plugin.finder.assist.r7;
import com.tencent.mm.ui.widget.dialog.i1;
import j42.o0;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import sf2.v0;
import wq4.om2;
import wq4.ss0;

/* loaded from: classes2.dex */
public final class u extends z12.g {

    /* renamed from: f */
    public final /* synthetic */ w f295589f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(w wVar, AppCompatActivity appCompatActivity) {
        super(appCompatActivity);
        this.f295589f = wVar;
    }

    @Override // z12.g
    public void e(i1 bottomSheet) {
        kotlin.jvm.internal.o.g(bottomSheet, "bottomSheet");
        w wVar = this.f295589f;
        wVar.E.getClass();
        if (!(this instanceof qi2.t)) {
            bottomSheet.f198464n = new l(wVar, bottomSheet);
        }
        om2 om2VarB3 = w.B3(wVar);
        if (om2VarB3 != null) {
            bottomSheet.f198477u = new o(wVar, om2VarB3);
        }
        bottomSheet.f198479v = new p(wVar, bottomSheet);
    }

    @Override // z12.g
    public void f() {
        w wVar = this.f295589f;
        ss0 ss0Var = wVar.f295591d;
        long j16 = ss0Var != null ? ss0Var.getLong(0) : 0L;
        Activity context = wVar.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        String str = String.format("https://weixin110.qq.com/security/readtemplate?t=weixin_report/w_type&scene=%d&id=%s", Arrays.copyOf(new Object[]{85, ah0.v.t(j16)}, 2));
        kotlin.jvm.internal.o.f(str, "format(...)");
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
    }

    @Override // z12.g
    public int g() {
        return 0;
    }

    @Override // z12.g
    public void h(Context context, View menuView, int i16, MenuItem menuItem) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(menuView, "menuView");
        kotlin.jvm.internal.o.g(menuItem, "menuItem");
        o0.e(menuView, "finder_forward_menu_complaint", 0, 0, false, false, null, new q(this.f295589f), 62, null);
    }

    @Override // z12.g
    public void i(Context context, View menuView, int i16, MenuItem menuItem) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(menuView, "menuView");
        kotlin.jvm.internal.o.g(menuItem, "menuItem");
        o0.e(menuView, "finder_forward_share_to_chat", 0, 0, false, false, null, new r(this.f295589f), 62, null);
    }

    @Override // z12.g
    public void j(Context context, View menuView, int i16, MenuItem menuItem) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(menuView, "menuView");
        kotlin.jvm.internal.o.g(menuItem, "menuItem");
        o0.e(menuView, "finder_forward_menu_fav", 0, 0, false, false, null, new s(this.f295589f), 62, null);
    }

    @Override // z12.g
    public void k(Context context, View menuView, int i16, MenuItem menuItem) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(menuView, "menuView");
        kotlin.jvm.internal.o.g(menuItem, "menuItem");
        o0.e(menuView, "finder_forward_share_to_sns", 0, 0, false, false, null, new t(this.f295589f), 62, null);
    }

    @Override // z12.g
    public void p() {
        w wVar = this.f295589f;
        om2 om2VarB3 = w.B3(wVar);
        if (om2VarB3 != null) {
            r7.f97042a.r(wVar.getContext(), om2VarB3, (56 & 4) != 0 ? false : false, (56 & 8) != 0 ? false : false, (56 & 16) != 0 ? null : null, (56 & 32) != 0 ? null : null);
        }
    }

    @Override // z12.g
    public void q() {
        w wVar = this.f295589f;
        om2 om2VarB3 = w.B3(wVar);
        if (om2VarB3 != null) {
            v0 v0Var = v0.f355628a;
            ss0 ss0Var = wVar.f295591d;
            Activity context = wVar.getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            v0.a(v0Var, ss0Var, om2VarB3, (AppCompatActivity) context, null, null, 24, null);
        }
    }

    @Override // z12.g
    public void r() {
        w wVar = this.f295589f;
        om2 om2VarB3 = w.B3(wVar);
        if (om2VarB3 != null) {
            r7.f97042a.t(wVar.getContext(), om2VarB3, false);
        }
    }

    @Override // z12.g
    public void s() {
        super.s();
        w wVar = this.f295589f;
        Iterator it = ((com.tencent.mm.pluginsdk.forward.m) wVar.E).Ba().iterator();
        while (it.hasNext()) {
            Map mapC3 = wVar.C3((String) it.next());
            if (mapC3 != null) {
                ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).gc("quick_forward_avatar", "view_exp", mapC3, 1, false);
            }
        }
    }
}
