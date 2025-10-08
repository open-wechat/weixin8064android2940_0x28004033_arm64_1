package com.tencent.mm.ui.conversation;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.plugin.dbbackup.DBRecoveryUI;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class g6 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ q5 f194814d;

    public g6(q5 q5Var) {
        this.f194814d = q5Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        q5 q5Var = this.f194814d;
        q5Var.f195127e.dismiss();
        Intent intent = new Intent(q5Var.f195134o, (Class<?>) DBRecoveryUI.class);
        intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        Activity activity = q5Var.f195134o;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/ui/conversation/InitHelper$5", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activity.startActivity((Intent) arrayList.get(0));
        ie0.a.f(activity, "com/tencent/mm/ui/conversation/InitHelper$5", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
