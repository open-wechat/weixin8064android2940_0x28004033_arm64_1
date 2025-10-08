package ec2;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import xh0.t;
import xh0.w;

/* loaded from: classes3.dex */
public final class c extends xh0.a {

    /* renamed from: d */
    public final w f220406d;

    /* renamed from: e */
    public final boolean f220407e;

    /* renamed from: f */
    public final hc2.b f220408f;

    public c(w player, boolean z16, hc2.b data) {
        kotlin.jvm.internal.o.g(player, "player");
        kotlin.jvm.internal.o.g(data, "data");
        this.f220406d = player;
        this.f220407e = z16;
        this.f220408f = data;
    }

    public final void a(String str) {
        m2.j("AbsTXLivePlayListener", "key: " + this.f220408f.a() + ' ' + str, null);
    }

    @Override // com.tencent.rtmp.ITXLivePlayListener
    public void onNetStatus(Bundle bundle) {
    }

    @Override // xh0.a, com.tencent.rtmp.ITXLivePlayListener
    public void onPlayEvent(int i16, Bundle bundle) {
        super.onPlayEvent(i16, bundle);
        if (i16 == -2301) {
            a("onPlayEvent PLAY_ERR_NET_DISCONNECT, non_network:" + (w4.i(a3.f181960a) == -1));
            return;
        }
        if (i16 == 1007) {
            a("onPlayEvent PUSH_EVT_FIRST_FRAME_AVAILABLE");
            return;
        }
        if (i16 == 2001) {
            a("onPlayEvent ".concat(i16 == 2004 ? "PLAY_EVT_PLAY_BEGIN" : "PLAY_EVT_CONNECT_SUCC"));
            return;
        }
        if (i16 != 2009) {
            if (i16 == 2033) {
                a("receive EVT_PLAY_VIEW_CHANGED_FIRST_I_FRAME");
                return;
            } else {
                if (i16 != 2103) {
                    return;
                }
                a("onPlayEvent PLAY_WARNING_RECONNECT, non_network:" + (w4.i(a3.f181960a) == -1));
                return;
            }
        }
        int i17 = bundle != null ? bundle.getInt("EVT_PARAM1") : 0;
        int i18 = bundle != null ? bundle.getInt("EVT_PARAM2") : 0;
        t tVar = (t) this.f220406d;
        boolean z16 = this.f220407e;
        tVar.K(z16 ? 1 : 0);
        a("onPlayEvent PLAY_EVT_CHANGE_RESOLUTION, w:h=" + i17 + ':' + i18 + " videoRatioWH:" + ((i17 * 1.0f) / i18) + " isLandscape: " + z16);
    }
}
