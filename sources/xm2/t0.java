package xm2;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.video.FinderFullDislikeEntryView;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.Map;

/* loaded from: classes2.dex */
public final class t0 implements tq1.a {

    /* renamed from: a */
    public final /* synthetic */ FinderFullDislikeEntryView f425192a;

    public t0(FinderFullDislikeEntryView finderFullDislikeEntryView) {
        this.f425192a = finderFullDislikeEntryView;
    }

    @Override // tq1.a
    public final Map b(String str) {
        String sessionBuffer;
        FinderItem feedObject;
        FinderObject feedObject2;
        FinderItem feedObject3;
        oh5.l[] lVarArr = new oh5.l[3];
        FinderFullDislikeEntryView finderFullDislikeEntryView = this.f425192a;
        BaseFinderFeed feed = finderFullDislikeEntryView.getFeed();
        oh5.l lVar = new oh5.l("feed_id", ah0.v.t((feed == null || (feedObject3 = feed.getFeedObject()) == null) ? 0L : feedObject3.getId()));
        int i16 = 0;
        lVarArr[0] = lVar;
        BaseFinderFeed feed2 = finderFullDislikeEntryView.getFeed();
        if (feed2 == null || (feedObject = feed2.getFeedObject()) == null || (feedObject2 = feedObject.getFeedObject()) == null || (sessionBuffer = feedObject2.getSessionBuffer()) == null) {
            sessionBuffer = "";
        }
        lVarArr[1] = new oh5.l("session_buffer", sessionBuffer);
        TextView textView = (TextView) finderFullDislikeEntryView.findViewById(R.id.onl);
        if (textView != null) {
            if (textView.getVisibility() == 0) {
                i16 = 1;
            }
        }
        lVarArr[2] = new oh5.l("if_show_function_name", Integer.valueOf(i16));
        return ph5.c1.j(lVarArr);
    }
}
