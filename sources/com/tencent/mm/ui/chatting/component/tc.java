package com.tencent.mm.ui.chatting.component;

import android.view.View;
import wq4.f96;

/* loaded from: classes7.dex */
public class tc implements com.tencent.mm.plugin.newtips.model.a {

    /* renamed from: d, reason: collision with root package name */
    public final View f188127d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f188128e = false;

    /* renamed from: f, reason: collision with root package name */
    public final int f188129f;

    /* renamed from: g, reason: collision with root package name */
    public final String f188130g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ tb f188131h;

    public tc(tb tbVar, int i16, String str, com.tencent.mm.ui.wa waVar) {
        this.f188131h = tbVar;
        this.f188127d = new View(tbVar.f186947d.g());
        this.f188129f = i16;
        this.f188130g = str;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public String getPath() {
        return this.f188130g;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public View h() {
        return this.f188127d;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean i(boolean z16) {
        this.f188128e = z16;
        this.f188131h.f186947d.f315264l.updateOptionMenuRedDot(this.f188129f, z16);
        return true;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean j(boolean z16) {
        return com.tencent.mm.plugin.newtips.model.i.l(z16, this);
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean k(boolean z16, f96 f96Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public void l(boolean z16, com.tencent.mm.plugin.newtips.model.q qVar) {
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean m(boolean z16, f96 f96Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean n(boolean z16, f96 f96Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean o(boolean z16) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public void p(com.tencent.mm.plugin.newtips.model.q qVar, boolean z16) {
        com.tencent.mm.plugin.newtips.model.i.b(this, qVar, z16);
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean q(boolean z16, f96 f96Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean r() {
        return false;
    }
}
