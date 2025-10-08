package com.tencent.mm.plugin.wallet_core.id_verify;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes7.dex */
public final class e0 implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RealnameVerifySelectGuardianUI f169347a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f169348b;

    public e0(RealnameVerifySelectGuardianUI realnameVerifySelectGuardianUI, String str) {
        this.f169347a = realnameVerifySelectGuardianUI;
        this.f169348b = str;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public final void a(boolean z16, String str, int i16) {
        String username = this.f169348b;
        kotlin.jvm.internal.o.f(username, "$username");
        x xVar = RealnameVerifySelectGuardianUI.F;
        RealnameVerifySelectGuardianUI realnameVerifySelectGuardianUI = this.f169347a;
        realnameVerifySelectGuardianUI.getClass();
        if (z16) {
            if (!(username.length() == 0)) {
                if (realnameVerifySelectGuardianUI.getIntent().getBooleanExtra("under_age_verify_from_liteapp", false)) {
                    String stringExtra = realnameVerifySelectGuardianUI.getIntent().getStringExtra("under_age_session_id");
                    if (stringExtra == null) {
                        stringExtra = "";
                    }
                    if (str == null) {
                        str = "";
                    }
                    pf4.i iVar = new pf4.i(username, stringExtra, str);
                    AppCompatActivity context = realnameVerifySelectGuardianUI.getContext();
                    iVar.f200547m = true;
                    iVar.f200549o = context;
                    iVar.j().K(new f0(realnameVerifySelectGuardianUI, username));
                } else {
                    String stringExtra2 = realnameVerifySelectGuardianUI.getIntent().getStringExtra("under_age_session_id");
                    if (stringExtra2 == null) {
                        stringExtra2 = "";
                    }
                    if (str == null) {
                        str = "";
                    }
                    pf4.h hVar = new pf4.h(username, stringExtra2, str);
                    AppCompatActivity context2 = realnameVerifySelectGuardianUI.getContext();
                    hVar.f200547m = true;
                    hVar.f200549o = context2;
                    hVar.j().K(new d0(realnameVerifySelectGuardianUI, username));
                }
            }
        }
        realnameVerifySelectGuardianUI.hideVKB();
    }
}
