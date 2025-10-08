package y24;

import android.content.DialogInterface;
import android.content.Intent;
import bv4.n0;
import com.tencent.mm.booter.notification.x;
import com.tencent.mm.plugin.subapp.ui.voicereminder.RemindDialog;
import com.tencent.mm.storage.d3;
import nt0.n8;
import q24.l;
import vr.v1;

/* loaded from: classes7.dex */
public class b implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RemindDialog f428820d;

    public b(RemindDialog remindDialog) {
        this.f428820d = remindDialog;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        l lVarAa = l.aa();
        RemindDialog remindDialog = this.f428820d;
        if (lVarAa != null) {
            lVarAa.ma(remindDialog.f162539d);
        }
        if (d3.y4(((x) n8.f()).f60610b)) {
            remindDialog.finish();
        } else {
            ((ur.d) ((v1) n0.c(v1.class))).f375172d.h(new Intent().putExtra("Chat_User", remindDialog.f162539d), remindDialog);
            remindDialog.finish();
        }
    }
}
