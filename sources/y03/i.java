package y03;

import com.tencent.mm.app.q2;
import com.tencent.mm.autogen.events.ResumeOrPauseTrackRoomEvent;
import rg0.j1;

/* loaded from: classes13.dex */
public class i extends q2 {
    @Override // com.tencent.mm.app.r2
    public void onAppBackground(String str) {
        if (j1.a() && j1.b().f345558p) {
            j1.b();
            if (rg0.m.s()) {
                return;
            }
            ResumeOrPauseTrackRoomEvent resumeOrPauseTrackRoomEvent = new ResumeOrPauseTrackRoomEvent();
            resumeOrPauseTrackRoomEvent.f52056g.f214777a = false;
            resumeOrPauseTrackRoomEvent.e();
        }
    }

    @Override // com.tencent.mm.app.r2
    public void onAppForeground(String str) {
        if (j1.a() && j1.b().f345558p) {
            j1.b();
            if (rg0.m.s()) {
                return;
            }
            ResumeOrPauseTrackRoomEvent resumeOrPauseTrackRoomEvent = new ResumeOrPauseTrackRoomEvent();
            resumeOrPauseTrackRoomEvent.f52056g.f214777a = true;
            resumeOrPauseTrackRoomEvent.e();
        }
    }
}
