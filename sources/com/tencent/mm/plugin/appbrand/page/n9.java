package com.tencent.mm.plugin.appbrand.page;

import android.view.View;

/* loaded from: classes6.dex */
public class n9 implements com.tencent.xweb.g1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p9 f81818a;

    public n9(p9 p9Var) {
        this.f81818a = p9Var;
    }

    @Override // com.tencent.xweb.g1
    public void d(int i16, int i17, int i18, int i19, View view) {
        p9 p9Var = this.f81818a;
        fa faVar = p9Var.f81895s;
        if (faVar != null) {
            faVar.d(i16, i17, i18, i19, view);
        }
        p9Var.f81898v.getClass();
    }

    @Override // com.tencent.xweb.g1
    public void e(int i16, int i17, boolean z16, boolean z17, View view) {
        ea eaVar = this.f81818a.f81897u;
        if (eaVar != null) {
            eaVar.a(i16, i17, z16, z17);
        }
    }

    @Override // com.tencent.xweb.g1
    public boolean f(int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29, boolean z16, View view) {
        return false;
    }

    @Override // com.tencent.xweb.g1
    public void g(int i16) {
    }
}
