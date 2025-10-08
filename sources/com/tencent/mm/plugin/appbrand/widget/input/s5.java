package com.tencent.mm.plugin.appbrand.widget.input;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.appbrand.page.cb;
import com.tencent.mm.plugin.appbrand.page.ua;
import com.tencent.mm.plugin.appbrand.page.za;

/* loaded from: classes8.dex */
public class s5 implements cb {

    /* renamed from: f, reason: collision with root package name */
    public static final View.OnTouchListener f86392f = new q5();

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.page.p5 f86393d;

    /* renamed from: e, reason: collision with root package name */
    public final o f86394e;

    public s5(com.tencent.mm.plugin.appbrand.page.p5 p5Var) {
        this.f86393d = p5Var;
        this.f86394e = new o(p5Var);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.cb
    public void a(ua uaVar) {
        if (uaVar == ua.MODAL || uaVar == ua.ACTION_SHEET) {
            q1.c(this.f86393d, null);
        }
    }

    public void b(za zaVar) {
        ViewGroup viewGroup = (ViewGroup) zaVar.getContentView();
        o oVar = this.f86394e;
        viewGroup.setOnTouchListener(new r5(this, oVar, new h5(oVar)));
    }

    @Override // com.tencent.mm.plugin.appbrand.page.fa
    public void d(int i16, int i17, int i18, int i19, View view) {
        this.f86394e.d(i16, i17, i18, i19, view);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.cb
    public ViewGroup getContainer() {
        return this.f86394e;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.k8
    public void i(int i16) {
        this.f86394e.setTranslationY(i16);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.ca
    public void j(boolean z16, int i16, int i17, int i18, int i19) {
        this.f86394e.j(z16, i16, i17, i18, i19);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.cb
    public void l(za zaVar) {
        if (zaVar.getContentView() == null) {
            return;
        }
        ((ViewGroup) zaVar.getContentView()).setOnTouchListener(f86392f);
    }
}
