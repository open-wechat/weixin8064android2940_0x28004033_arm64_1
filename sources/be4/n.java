package be4;

import android.content.DialogInterface;
import com.tencent.mm.plugin.voip_cs.ui.VoipCSMainUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import rg0.j1;

/* loaded from: classes13.dex */
public class n implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VoipCSMainUI f14837d;

    public n(VoipCSMainUI voipCSMainUI) {
        this.f14837d = voipCSMainUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) throws IllegalStateException, IOException {
        m2.j("MicroMsg.voipcs.VoipCSMainUI", " start voip by user choose continue call  in not wifi network!", null);
        j1.u().d().w(20480, Long.valueOf(System.currentTimeMillis()));
        int i17 = VoipCSMainUI.B;
        VoipCSMainUI voipCSMainUI = this.f14837d;
        if (voipCSMainUI.K6()) {
            voipCSMainUI.N6();
        }
    }
}
