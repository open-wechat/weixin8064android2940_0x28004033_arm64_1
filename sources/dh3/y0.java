package dh3;

import android.content.DialogInterface;
import com.tencent.mm.plugin.radar.ui.RadarViewController;
import com.tencent.mm.sdk.platformtools.l2;

/* loaded from: classes13.dex */
public final class y0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RadarViewController f211591d;

    public y0(RadarViewController radarViewController) {
        this.f211591d = radarViewController;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        l2.c(this.f211591d.getContext());
    }
}
