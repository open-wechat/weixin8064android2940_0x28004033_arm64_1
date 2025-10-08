package ch3;

import bv4.n0;
import com.tencent.mm.plugin.radar.ui.RadarViewController;
import com.tencent.mm.pluginsdk.model.lbs.Location;
import com.tencent.rtmp.TXLiveConstants;
import j50.x;

/* loaded from: classes13.dex */
public final class v implements ru0.c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f23876d;

    public v(w wVar) {
        this.f23876d = wVar;
    }

    @Override // ru0.c
    public final boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
        Location location;
        w wVar = this.f23876d;
        if (wVar.f23880g || (location = wVar.f23881h) != null) {
            return false;
        }
        q qVar = wVar.f23877d;
        if (z16) {
            ((RadarViewController) qVar).i(true, location);
            int i17 = (int) d17;
            ((i50.u) ((x) n0.c(x.class))).aa(TXLiveConstants.PLAY_EVT_PLAY_END, f16, f17, i17);
            wVar.f23881h = new Location(f17, f16, i17, i16, "", "");
            wVar.f23890t.c(0L, 0L);
        } else {
            ((RadarViewController) qVar).i(false, location);
            wVar.g();
        }
        return false;
    }
}
