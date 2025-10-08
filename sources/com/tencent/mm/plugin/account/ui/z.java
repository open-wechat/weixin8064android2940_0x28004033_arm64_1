package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class z implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseLoginVoiceUI f69983d;

    public z(BaseLoginVoiceUI baseLoginVoiceUI, int i16) {
        this.f69983d = baseLoginVoiceUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        BaseLoginVoiceUI baseLoginVoiceUI = this.f69983d;
        w5 w5Var = baseLoginVoiceUI.f69011q;
        String str = w5Var.f69915e;
        int length = w5Var.f69917g.length;
        eo.k.c();
        String str2 = baseLoginVoiceUI.D;
        if (str2 != null) {
            str2.length();
        }
        com.tencent.mm.sdk.platformtools.x8.G1(baseLoginVoiceUI.D);
        String str3 = baseLoginVoiceUI.f69011q.f69913c;
        if (str3 != null) {
            str3.length();
        }
        com.tencent.mm.sdk.platformtools.x8.G1(baseLoginVoiceUI.f69011q.f69913c);
        w5 w5Var2 = baseLoginVoiceUI.f69011q;
        com.tencent.mm.modelsimple.v0 v0Var = new com.tencent.mm.modelsimple.v0(w5Var2.f69912b, w5Var2.f69913c, w5Var2.f69918h, baseLoginVoiceUI.f69010p.getSecImgCode(), baseLoginVoiceUI.f69010p.getSecImgSid(), baseLoginVoiceUI.f69010p.getSecImgEncryptKey(), 0, "", false, false);
        if (com.tencent.mm.sdk.platformtools.x8.K0(baseLoginVoiceUI.f69011q.f69913c) && !com.tencent.mm.sdk.platformtools.x8.K0(baseLoginVoiceUI.D)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LoginHistoryUI", "summervoice resetMd5BeforeDoSceneByVoice mAuthPwd:", com.tencent.mm.sdk.platformtools.x8.G1(baseLoginVoiceUI.D));
            v0Var.W(baseLoginVoiceUI.D);
        }
        rg0.j1.d().g(v0Var);
        BaseLoginVoiceUI baseLoginVoiceUI2 = this.f69983d;
        baseLoginVoiceUI2.f69009o = tw4.e1.P(baseLoginVoiceUI2, baseLoginVoiceUI2.getString(R.string.f46545yv), baseLoginVoiceUI.getString(R.string.gic), true, true, new y(this, v0Var));
    }
}
