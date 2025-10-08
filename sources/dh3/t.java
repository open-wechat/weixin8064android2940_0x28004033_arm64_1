package dh3;

import android.content.DialogInterface;
import com.tencent.mm.plugin.radar.ui.RadarSearchUI;

/* loaded from: classes10.dex */
public final class t implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RadarSearchUI f211573d;

    public t(RadarSearchUI radarSearchUI) {
        this.f211573d = radarSearchUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        RadarSearchUI radarSearchUI = this.f211573d;
        radarSearchUI.f145778g = true;
        radarSearchUI.finish();
    }
}
