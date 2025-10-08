package rs4;

import android.content.DialogInterface;
import com.tencent.mm.sandbox.updater.AppUpdaterUI;

/* loaded from: classes11.dex */
public class v implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ AppUpdaterUI f349335d;

    public v(AppUpdaterUI appUpdaterUI) {
        this.f349335d = appUpdaterUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        AppUpdaterUI.F6(this.f349335d, 2);
    }
}
