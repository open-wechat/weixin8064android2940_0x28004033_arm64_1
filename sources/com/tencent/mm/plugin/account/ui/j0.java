package com.tencent.mm.plugin.account.ui;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Process;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.events.BackupProcessMgrExitEvent;
import com.tencent.mm.sdk.platformtools.MMNativeJpeg;
import com.tencent.mm.ui.LauncherUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class j0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseLoginVoiceUI f69624d;

    public j0(BaseLoginVoiceUI baseLoginVoiceUI) {
        this.f69624d = baseLoginVoiceUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        Intent intent = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LoginHistoryUI", "db dangerous and auto logout", null);
        int i17 = BaseLoginVoiceUI.L;
        BaseLoginVoiceUI baseLoginVoiceUI = this.f69624d;
        baseLoginVoiceUI.getClass();
        com.tencent.mm.sdk.platformtools.f3.b("welcome_page_show");
        rg0.k2.a(baseLoginVoiceUI, true);
        BackupProcessMgrExitEvent backupProcessMgrExitEvent = new BackupProcessMgrExitEvent();
        backupProcessMgrExitEvent.f51340g.f213367a = false;
        backupProcessMgrExitEvent.e();
        ((com.tencent.mm.booter.notification.x) ((ed3.h) ((gd3.j) bv4.n0.c(gd3.j.class))).f220517d).e();
        baseLoginVoiceUI.finish();
        AppCompatActivity context = baseLoginVoiceUI.getContext();
        com.tencent.mm.sdk.platformtools.m2.b();
        MMNativeJpeg.Destroy();
        try {
            Intent intent2 = new Intent();
            ArrayList arrayList = LauncherUI.f185233z;
            intent = intent2.setClass(context, LauncherUI.class);
        } catch (ClassNotFoundException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LoginHistoryUI", e16, "", new Object[0]);
        }
        intent.addFlags(67108864);
        intent.putExtra("absolutely_exit_pid", Process.myPid());
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/account/ui/BaseLoginVoiceUI", "exitApplication", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/account/ui/BaseLoginVoiceUI", "exitApplication", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
