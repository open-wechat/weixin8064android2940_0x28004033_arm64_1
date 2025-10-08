package y24;

import android.content.DialogInterface;
import com.tencent.mm.plugin.subapp.ui.voicereminder.RemindDialog;
import q24.l;

/* loaded from: classes7.dex */
public class c implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RemindDialog f428821d;

    public c(RemindDialog remindDialog) {
        this.f428821d = remindDialog;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        l lVarAa = l.aa();
        RemindDialog remindDialog = this.f428821d;
        if (lVarAa != null) {
            lVarAa.ma(remindDialog.f162539d);
        }
        remindDialog.finish();
    }
}
