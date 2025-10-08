package com.tencent.mm.plugin.subapp.jdbiz;

import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public class i implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ JDRemindDialog f162226d;

    public i(JDRemindDialog jDRemindDialog) {
        this.f162226d = jDRemindDialog;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        String string;
        String string2;
        JDRemindDialog jDRemindDialog = this.f162226d;
        if (jDRemindDialog.getIntent() == null || jDRemindDialog.getIntent().getExtras() == null) {
            string = "";
            string2 = null;
        } else {
            string2 = jDRemindDialog.getIntent().getExtras().getString("alertjumpurl");
            string = jDRemindDialog.getIntent().getExtras().getString("alert_activityid");
        }
        if (string.equals(q.ga().Ca().f162238b) && q.ga().Ia()) {
            q.ga().aa();
            q.ga().da();
        }
        if (!x8.K0(string2)) {
            Intent intent = new Intent();
            intent.putExtra("rawUrl", string2);
            intent.putExtra("useJs", true);
            intent.putExtra("vertical_scroll", true);
            oq4.l.j(jDRemindDialog, "webview", ".ui.tools.WebViewUI", intent, null);
            g0.INSTANCE.c(11179, string2, q.ga().Ca().f162238b, 5);
        }
        jDRemindDialog.finish();
    }
}
