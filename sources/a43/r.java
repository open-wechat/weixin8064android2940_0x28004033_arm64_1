package a43;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.ITXLivePlayListener;

/* loaded from: classes12.dex */
public final class r implements ITXLivePlayListener {

    /* renamed from: d */
    public final /* synthetic */ v f963d;

    public r(v vVar) {
        this.f963d = vVar;
    }

    @Override // com.tencent.rtmp.ITXLivePlayListener
    public void onNetStatus(Bundle bundle) {
    }

    @Override // com.tencent.rtmp.ITXLivePlayListener
    public void onPlayEvent(int i16, Bundle bundle) {
        if (i16 == 2012) {
            return;
        }
        StringBuilder sb6 = new StringBuilder("onPlayEvent, event: ");
        sb6.append(i16);
        sb6.append(", playId: ");
        v vVar = this.f963d;
        sb6.append(vVar.f968b);
        m2.j("MicroMsg.MBFinderLivePlayerItem", sb6.toString(), null);
        if (i16 == 2003) {
            v.a(vVar, "onLiveFirstFrame");
        } else if (i16 == 2006) {
            v.a(vVar, "onLiveEnd");
        } else {
            if (i16 != 2103) {
                return;
            }
            v.a(vVar, "onLiveWarningReconnect");
        }
    }
}
