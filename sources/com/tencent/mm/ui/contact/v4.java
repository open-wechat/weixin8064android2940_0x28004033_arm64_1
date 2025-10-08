package com.tencent.mm.ui.contact;

import com.tencent.mm.pluginsdk.ui.MultiSelectContactView;

/* loaded from: classes7.dex */
public class v4 implements l4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MMBaseSelectContactUI f194267a;

    public v4(MMBaseSelectContactUI mMBaseSelectContactUI) {
        this.f194267a = mMBaseSelectContactUI;
    }

    @Override // com.tencent.mm.ui.contact.l4
    public void a() {
        MMBaseSelectContactUI mMBaseSelectContactUI = this.f194267a;
        MultiSelectContactView multiSelectContactView = mMBaseSelectContactUI.f193526i;
        if (multiSelectContactView != null) {
            multiSelectContactView.clearFocus();
        }
        com.tencent.mm.ui.tools.k7 k7Var = mMBaseSelectContactUI.f193527m;
        if (k7Var != null) {
            k7Var.a();
            mMBaseSelectContactUI.f193527m.b();
        }
        mMBaseSelectContactUI.f193537w.requestFocus();
        mMBaseSelectContactUI.f193537w.setVisibility(8);
    }

    @Override // com.tencent.mm.ui.contact.l4
    public void b() {
        this.f194267a.hideVKB();
    }
}
