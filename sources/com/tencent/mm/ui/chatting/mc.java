package com.tencent.mm.ui.chatting;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import wq4.f96;

/* loaded from: classes7.dex */
public class mc implements com.tencent.mm.plugin.newtips.model.a {

    /* renamed from: d, reason: collision with root package name */
    public final String f189764d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f189765e;

    /* renamed from: f, reason: collision with root package name */
    public final LinearLayout f189766f;

    /* renamed from: g, reason: collision with root package name */
    public final lc f189767g;

    public mc(Context context, String str, lc lcVar) {
        this.f189764d = str;
        this.f189765e = context;
        this.f189767g = lcVar;
        this.f189766f = new LinearLayout(context);
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public String getPath() {
        return this.f189764d;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public View h() {
        return this.f189766f;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean i(boolean z16) {
        Boolean boolValueOf = Boolean.valueOf(z16);
        String str = this.f189764d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShowRedDotCompoent", "menuKey:%s\uff0cshow\uff1a%s", str, boolValueOf);
        this.f189767g.a(z16, str);
        return true;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean j(boolean z16) {
        return false;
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
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean q(boolean z16, f96 f96Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean r() {
        return true;
    }
}
