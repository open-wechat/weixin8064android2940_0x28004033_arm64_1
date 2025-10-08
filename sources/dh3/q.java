package dh3;

import android.content.DialogInterface;
import com.tencent.mm.plugin.radar.ui.RadarMemberView;

/* loaded from: classes13.dex */
public final class q implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RadarMemberView f211565d;

    public q(RadarMemberView radarMemberView) {
        this.f211565d = radarMemberView;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        RadarMemberView radarMemberView = this.f211565d;
        com.tencent.mm.ui.widget.dialog.g0 g0Var = radarMemberView.f145774y;
        if (g0Var != null) {
            g0Var.dismiss();
        }
        radarMemberView.f145774y = null;
    }
}
