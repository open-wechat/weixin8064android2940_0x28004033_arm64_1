package sb0;

import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.WCFeedTopicActionReportStruct;

@cv4.b
/* loaded from: classes15.dex */
public class y1 extends bv4.w implements tb0.t0 {
    public void aa(View view, int i16, int i17, String str, String str2, int i18, String str3, String str4, int i19, String str5, long j16) {
        WCFeedTopicActionReportStruct wCFeedTopicActionReportStruct = new WCFeedTopicActionReportStruct();
        wCFeedTopicActionReportStruct.f59133d = i16;
        wCFeedTopicActionReportStruct.f59134e = i17;
        wCFeedTopicActionReportStruct.f59135f = wCFeedTopicActionReportStruct.b("FeedAuthorUsername", str, true);
        wCFeedTopicActionReportStruct.f59136g = wCFeedTopicActionReportStruct.b("FeedID", str2, true);
        wCFeedTopicActionReportStruct.f59137h = i18;
        wCFeedTopicActionReportStruct.f59138i = wCFeedTopicActionReportStruct.b("CreatedCommentID", str3, true);
        wCFeedTopicActionReportStruct.f59139j = wCFeedTopicActionReportStruct.b("SessionID", str4, true);
        wCFeedTopicActionReportStruct.f59140k = i19;
        wCFeedTopicActionReportStruct.f59141l = wCFeedTopicActionReportStruct.b("QueryKey", str5, true);
        wCFeedTopicActionReportStruct.f59142m = j16;
        wCFeedTopicActionReportStruct.k();
        mh4.e3.m(wCFeedTopicActionReportStruct);
    }
}
