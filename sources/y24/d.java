package y24;

import android.content.DialogInterface;
import com.tencent.mm.plugin.subapp.ui.voicereminder.RemindDialog;

/* loaded from: classes7.dex */
public class d implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RemindDialog f428822d;

    public d(RemindDialog remindDialog) {
        this.f428822d = remindDialog;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f428822d.finish();
    }
}
