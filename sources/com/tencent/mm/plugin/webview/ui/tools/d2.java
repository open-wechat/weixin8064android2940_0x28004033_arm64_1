package com.tencent.mm.plugin.webview.ui.tools;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public class d2 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f174027d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f174028e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SDKOAuthUI f174029f;

    public d2(SDKOAuthUI sDKOAuthUI, String str, boolean z16) {
        this.f174029f = sDKOAuthUI;
        this.f174027d = str;
        this.f174028e = z16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        SDKOAuthUI sDKOAuthUI = this.f174029f;
        if (!sDKOAuthUI.f173679x) {
            sDKOAuthUI.M6(-1, this.f174027d);
        }
        if (this.f174028e) {
            sDKOAuthUI.finish();
        }
    }
}
