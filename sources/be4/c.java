package be4;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.plugin.voip_cs.ui.VoipCSMainUI;
import pp4.u;

/* loaded from: classes3.dex */
public class c implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VoipCSMainUI f14827d;

    public c(VoipCSMainUI voipCSMainUI) {
        this.f14827d = voipCSMainUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        h70.j jVar = (h70.j) n0.c(h70.j.class);
        AppCompatActivity context = this.f14827d.getContext();
        ((g70.f) jVar).getClass();
        u.g(context);
    }
}
