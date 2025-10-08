package be4;

import android.content.DialogInterface;
import com.tencent.mm.plugin.voip_cs.ui.VoipCSMainUI;

/* loaded from: classes13.dex */
public class l implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VoipCSMainUI f14835d;

    public l(VoipCSMainUI voipCSMainUI) {
        this.f14835d = voipCSMainUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        this.f14835d.M6(0);
    }
}
