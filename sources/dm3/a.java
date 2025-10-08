package dm3;

import com.tencent.mm.autogen.mmdata.rpt.RingToneHomePageActionReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.RingToneSetSceneReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.RingtoneEntranceExposureReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.ring_history_logStruct;
import gl.d4;
import kotlin.jvm.internal.o;

/* loaded from: classes14.dex */
public abstract class a {
    public static final void a(long j16, String feedId, long j17) {
        o.g(feedId, "feedId");
        ring_history_logStruct ring_history_logstruct = new ring_history_logStruct();
        ring_history_logstruct.f60240d = j16;
        ring_history_logstruct.f60241e = ring_history_logstruct.b("feedid", feedId, true);
        ring_history_logstruct.f60242f = j17;
        ring_history_logstruct.k();
    }

    public static final void b(long j16, String feedId, int i16, String str, boolean z16, boolean z17) {
        o.g(feedId, "feedId");
        RingToneHomePageActionReportStruct ringToneHomePageActionReportStruct = new RingToneHomePageActionReportStruct();
        ringToneHomePageActionReportStruct.f57098d = j16;
        ringToneHomePageActionReportStruct.f57099e = ringToneHomePageActionReportStruct.b("feedid", feedId, true);
        ringToneHomePageActionReportStruct.f57100f = i16;
        ringToneHomePageActionReportStruct.f57101g = ringToneHomePageActionReportStruct.b("tousername", str, true);
        ringToneHomePageActionReportStruct.f57103i = z16 ? 1L : 2L;
        ringToneHomePageActionReportStruct.f57104j = z17 ? 1L : 2L;
        ringToneHomePageActionReportStruct.k();
    }

    public static /* synthetic */ void c(long j16, String str, int i16, String str2, boolean z16, boolean z17, int i17, Object obj) {
        if ((i17 & 8) != 0) {
            str2 = null;
        }
        b(j16, str, i16, str2, (i17 & 16) != 0 ? false : z16, (i17 & 32) != 0 ? false : z17);
    }

    public static final void d(String feedId, long j16, long j17, long j18, int i16, String username, boolean z16, boolean z17, String toUserName, boolean z18, boolean z19, String recRequestId, boolean z26) {
        o.g(feedId, "feedId");
        o.g(username, "username");
        o.g(toUserName, "toUserName");
        o.g(recRequestId, "recRequestId");
        RingToneSetSceneReportStruct ringToneSetSceneReportStruct = new RingToneSetSceneReportStruct();
        ringToneSetSceneReportStruct.f57115d = ringToneSetSceneReportStruct.b("feedid", feedId, true);
        ringToneSetSceneReportStruct.f57116e = j16;
        ringToneSetSceneReportStruct.f57117f = j17;
        ringToneSetSceneReportStruct.f57118g = j18;
        ringToneSetSceneReportStruct.f57119h = ringToneSetSceneReportStruct.b(d4.COL_USERNAME, username, true);
        ringToneSetSceneReportStruct.f57120i = i16;
        ringToneSetSceneReportStruct.f57121j = z16 ? 1L : 2L;
        ringToneSetSceneReportStruct.f57122k = z17 ? 1L : 2L;
        ringToneSetSceneReportStruct.f57123l = ringToneSetSceneReportStruct.b("toUserName", toUserName, true);
        ringToneSetSceneReportStruct.f57124m = !z18 ? 1L : 2L;
        ringToneSetSceneReportStruct.f57125n = z19 ? 1L : 2L;
        ringToneSetSceneReportStruct.f57126o = ringToneSetSceneReportStruct.b("rec_request_id", recRequestId, true);
        ringToneSetSceneReportStruct.f57127p = z26 ? 2L : 1L;
        ringToneSetSceneReportStruct.k();
    }

    public static final void f(int i16, int i17, String wording, String username, String feedId) {
        o.g(wording, "wording");
        o.g(username, "username");
        o.g(feedId, "feedId");
        RingtoneEntranceExposureReportStruct ringtoneEntranceExposureReportStruct = new RingtoneEntranceExposureReportStruct();
        ringtoneEntranceExposureReportStruct.f57138e = i17;
        ringtoneEntranceExposureReportStruct.f57139f = ringtoneEntranceExposureReportStruct.b("wording", wording, true);
        ringtoneEntranceExposureReportStruct.f57137d = i16;
        ringtoneEntranceExposureReportStruct.f57141h = ringtoneEntranceExposureReportStruct.b("UserName", username, true);
        ringtoneEntranceExposureReportStruct.f57140g = ringtoneEntranceExposureReportStruct.b("feedid", feedId, true);
        ringtoneEntranceExposureReportStruct.k();
    }
}
