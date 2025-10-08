package c82;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.rz3;
import xh0.w;

/* loaded from: classes13.dex */
public final class b extends xh0.a {

    /* renamed from: d */
    public final /* synthetic */ e f20826d;

    /* renamed from: e */
    public final /* synthetic */ rz3 f20827e;

    /* renamed from: f */
    public final /* synthetic */ long f20828f;

    /* renamed from: g */
    public final /* synthetic */ long f20829g;

    public b(e eVar, rz3 rz3Var, long j16, long j17) {
        this.f20826d = eVar;
        this.f20827e = rz3Var;
        this.f20828f = j16;
        this.f20829g = j17;
    }

    @Override // com.tencent.rtmp.ITXLivePlayListener
    public void onNetStatus(Bundle bundle) {
    }

    @Override // xh0.a, com.tencent.rtmp.ITXLivePlayListener
    public void onPlayEvent(int i16, Bundle bundle) {
        super.onPlayEvent(i16, bundle);
        e eVar = this.f20826d;
        if (i16 == -2304) {
            m2.j(eVar.f13022e, "preloadStartLivePlayer playEventErrors: " + i16, null);
            e.B(eVar, i16);
            return;
        }
        if (i16 == 2003) {
            m2.j(eVar.f13022e, "preloadStartLivePlayer onPlayEvent EVT_PLAY_VIEW_CHANGED_FIRST_I_FRAME", null);
            return;
        }
        if (i16 == 2009) {
            m2.j(eVar.f13022e, "preloadStartLivePlayer onPlayEvent PLAY_EVT_CHANGE_RESOLUTION", null);
            e.A(eVar, bundle);
            return;
        }
        if (i16 != 2103) {
            return;
        }
        m2.j(eVar.f13022e, "preloadStartLivePlayer playEventErrors: " + i16, null);
        w wVar = eVar.f20841z;
        if (wVar != null) {
            g82.b.f236753a.c("preloadStartLivePlayer", wVar, this.f20827e, eVar.C(this.f20828f, this.f20829g));
        }
    }
}
