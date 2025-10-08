package dh3;

import android.content.DialogInterface;
import com.tencent.mm.plugin.radar.ui.RadarMemberView;

/* loaded from: classes13.dex */
public final class r implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RadarMemberView f211566d;

    public r(RadarMemberView radarMemberView) {
        this.f211566d = radarMemberView;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        RadarMemberView radarMemberView = this.f211566d;
        com.tencent.mm.ui.widget.dialog.g0 g0Var = radarMemberView.f145774y;
        if (g0Var != null) {
            if (g0Var != null) {
                g0Var.dismiss();
            }
            radarMemberView.f145774y = null;
        }
        RadarMemberView.a(radarMemberView);
    }
}
