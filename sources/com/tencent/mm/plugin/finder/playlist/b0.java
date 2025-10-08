package com.tencent.mm.plugin.finder.playlist;

import android.content.Context;
import android.content.Intent;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.assist.r7;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import wq4.om2;
import wq4.ss0;

/* loaded from: classes2.dex */
public final class b0 extends z12.g {

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f115358f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m0 f115359g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ qo4.w1 f115360h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(Context context, m0 m0Var, qo4.w1 w1Var) {
        super((AppCompatActivity) context);
        this.f115358f = context;
        this.f115359g = m0Var;
        this.f115360h = w1Var;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
    }

    @Override // z12.g
    public boolean a() {
        return this.f115359g.f115441d.f();
    }

    @Override // z12.g
    public void e(com.tencent.mm.ui.widget.dialog.i1 bottomSheet) {
        kotlin.jvm.internal.o.g(bottomSheet, "bottomSheet");
        boolean zA = a();
        Context context = this.f115358f;
        qo4.w1 w1Var = this.f115360h;
        if (zA) {
            bottomSheet.f198464n = new s(w1Var, context, bottomSheet);
        }
        m0 m0Var = this.f115359g;
        om2 om2VarG = m0.g(m0Var);
        if (om2VarG != null) {
            bottomSheet.f198477u = new v(w1Var, m0Var, context, om2VarG);
        }
        bottomSheet.f198479v = new w(w1Var, bottomSheet);
    }

    @Override // z12.g
    public void f() {
        ss0 ss0Var = this.f115359g.f115441d.h().f115392d;
        long j16 = ss0Var != null ? ss0Var.getLong(0) : 0L;
        Context context = this.f115358f;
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
        j42.o0.e(menuView, "finder_forward_menu_complaint", 0, 0, false, false, null, new x(this.f115359g), 62, null);
    }

    @Override // z12.g
    public void i(Context context, View menuView, int i16, MenuItem menuItem) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(menuView, "menuView");
        kotlin.jvm.internal.o.g(menuItem, "menuItem");
        j42.o0.e(menuView, "finder_forward_share_to_chat", 0, 0, false, false, null, new y(this.f115359g), 62, null);
    }

    @Override // z12.g
    public void j(Context context, View menuView, int i16, MenuItem menuItem) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(menuView, "menuView");
        kotlin.jvm.internal.o.g(menuItem, "menuItem");
        j42.o0.e(menuView, "finder_forward_menu_fav", 0, 0, false, false, null, new z(this.f115359g), 62, null);
    }

    @Override // z12.g
    public void k(Context context, View menuView, int i16, MenuItem menuItem) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(menuView, "menuView");
        kotlin.jvm.internal.o.g(menuItem, "menuItem");
        j42.o0.e(menuView, "finder_forward_share_to_sns", 0, 0, false, false, null, new a0(this.f115359g), 62, null);
    }

    @Override // z12.g
    public boolean l() {
        return this.f115359g.f115441d.h().f115391c;
    }

    @Override // z12.g
    public void p() {
        m0 m0Var = this.f115359g;
        om2 om2VarG = m0.g(m0Var);
        if (om2VarG != null) {
            r7.f97042a.r(this.f115358f, om2VarG, (56 & 4) != 0 ? false : m0Var.v(), (56 & 8) != 0 ? false : false, (56 & 16) != 0 ? null : null, (56 & 32) != 0 ? null : null);
        }
    }

    @Override // z12.g
    public void q() {
        m0 m0Var = this.f115359g;
        om2 om2VarG = m0.g(m0Var);
        if (om2VarG != null) {
            sf2.v0 v0Var = sf2.v0.f355628a;
            ss0 ss0Var = m0Var.f115441d.h().f115392d;
            Context context = this.f115358f;
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            sf2.v0.a(v0Var, ss0Var, om2VarG, (AppCompatActivity) context, null, null, 24, null);
        }
    }

    @Override // z12.g
    public void r() {
        m0 m0Var = this.f115359g;
        om2 om2VarG = m0.g(m0Var);
        if (om2VarG != null) {
            r7.f97042a.t(this.f115358f, om2VarG, m0Var.v());
        }
    }

    @Override // z12.g
    public void s() {
        super.s();
        List listBa = ((com.tencent.mm.pluginsdk.forward.m) this.f115360h).Ba();
        m0 m0Var = this.f115359g;
        Iterator it = listBa.iterator();
        while (it.hasNext()) {
            m0.x(m0Var, "quick_forward_avatar", false, (String) it.next(), 2, null);
        }
    }

    @Override // z12.g
    public boolean v() {
        return this.f115359g.f115441d.e();
    }
}
