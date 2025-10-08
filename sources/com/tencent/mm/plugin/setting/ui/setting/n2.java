package com.tencent.mm.plugin.setting.ui.setting;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public class n2 implements s53.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f151836a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f151837b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o2 f151838c;

    public n2(o2 o2Var, com.tencent.mm.ui.widget.dialog.r3 r3Var, String str) {
        this.f151838c = o2Var;
        this.f151836a = r3Var;
        this.f151837b = str;
    }

    @Override // s53.f0
    public void a(int i16, String str, String str2) {
        this.f151836a.dismiss();
        ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).o(64, this);
        o2 o2Var = this.f151838c;
        if (i16 == 0) {
            rg0.j1.u().d().w(12291, this.f151837b);
            o2Var.f151864d.finish();
            return;
        }
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(o2Var.f151864d);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            str2 = o2Var.f151864d.getString(R.string.f45979i7);
        }
        r1Var.g(str2);
        r1Var.a(false);
        r1Var.b(new m2(this));
        r1Var.o();
    }
}
