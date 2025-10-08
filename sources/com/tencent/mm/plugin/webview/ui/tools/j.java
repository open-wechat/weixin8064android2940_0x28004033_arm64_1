package com.tencent.mm.plugin.webview.ui.tools;

/* loaded from: classes6.dex */
public class j implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ CreateAvatarUI f174800d;

    public j(CreateAvatarUI createAvatarUI) {
        this.f174800d = createAvatarUI;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        CreateAvatarUI createAvatarUI = this.f174800d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CreateAvatarUI", "avatar file id get success = &s", createAvatarUI.f173543r);
        createAvatarUI.f173543r = (String) obj;
        if (createAvatarUI.f173544s) {
            a45.f fVarB = a45.f.b(createAvatarUI.f173534f);
            fVarB.f1004f = 1;
            fVarB.f1003e = 32;
            fVarB.d(createAvatarUI);
        }
    }
}
