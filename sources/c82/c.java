package c82;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import xh0.w;

/* loaded from: classes13.dex */
public final class c extends xh0.a {

    /* renamed from: d */
    public final /* synthetic */ e f20830d;

    /* renamed from: e */
    public final /* synthetic */ boolean f20831e;

    /* renamed from: f */
    public final /* synthetic */ l f20832f;

    /* renamed from: g */
    public final /* synthetic */ di5.a f20833g;

    public c(e eVar, boolean z16, l lVar, di5.a aVar) {
        this.f20830d = eVar;
        this.f20831e = z16;
        this.f20832f = lVar;
        this.f20833g = aVar;
    }

    @Override // com.tencent.rtmp.ITXLivePlayListener
    public void onNetStatus(Bundle bundle) {
    }

    @Override // xh0.a, com.tencent.rtmp.ITXLivePlayListener
    public void onPlayEvent(int i16, Bundle bundle) {
        super.onPlayEvent(i16, bundle);
        di5.a aVar = this.f20833g;
        l lVar = this.f20832f;
        e eVar = this.f20830d;
        if (i16 == -2304) {
            m2.j(eVar.f13022e, "switchInLiveRoom playEventErrors: " + i16, null);
            e.B(eVar, i16);
            eVar.D("playEventErrors", lVar, aVar);
            return;
        }
        if (i16 == 2009) {
            m2.j(eVar.f13022e, "switchInLiveRoom onPlayEvent PLAY_EVT_CHANGE_RESOLUTION", null);
            e.A(eVar, bundle);
            eVar.D("onPlayEvent PLAY_EVT_CHANGE_RESOLUTION", lVar, aVar);
            return;
        }
        if (i16 != 2033) {
            if (i16 != 2103) {
                return;
            }
            m2.j(eVar.f13022e, "switchInLiveRoom playEventErrors: " + i16, null);
            w wVar = eVar.f20841z;
            if (wVar != null) {
                g82.b.f236753a.c("switchInLiveRoom", wVar, eVar.a().f432729m, eVar.C(eVar.a().f432755b, eVar.a().f432756c));
                return;
            }
            return;
        }
        boolean z16 = bundle != null ? bundle.getBoolean("fromCustomRender") : false;
        String str = eVar.f13022e;
        StringBuilder sb6 = new StringBuilder("switchInLiveRoom onPlayEvent EVT_PLAY_VIEW_CHANGED_FIRST_I_FRAME  isCustomRender: ");
        boolean z17 = this.f20831e;
        sb6.append(z17);
        sb6.append(" fromCustomRender: ");
        sb6.append(z16);
        m2.j(str, sb6.toString(), null);
        if (!z17 || z16) {
            eVar.f20837v = true;
            eVar.D("onPlayEvent", lVar, aVar);
        }
    }
}
