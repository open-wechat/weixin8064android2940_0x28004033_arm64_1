package dh3;

import android.content.DialogInterface;
import com.tencent.mm.plugin.radar.ui.RadarSearchUI;

/* loaded from: classes10.dex */
public final class s implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RadarSearchUI f211568d;

    public s(RadarSearchUI radarSearchUI) {
        this.f211568d = radarSearchUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
        RadarSearchUI radarSearchUI = this.f211568d;
        pp4.u.g(radarSearchUI);
        radarSearchUI.f145778g = true;
        radarSearchUI.finish();
    }
}
