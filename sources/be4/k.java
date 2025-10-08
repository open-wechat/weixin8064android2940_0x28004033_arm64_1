package be4;

import android.content.DialogInterface;
import com.tencent.mm.plugin.voip_cs.ui.VoipCSMainUI;

/* loaded from: classes13.dex */
public class k implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VoipCSMainUI f14834d;

    public k(VoipCSMainUI voipCSMainUI) {
        this.f14834d = voipCSMainUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        this.f14834d.M6(0);
    }
}
