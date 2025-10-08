package vi2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import java.util.Map;

/* loaded from: classes2.dex */
public final class f1 implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g1 f382236a;

    public f1(g1 g1Var) {
        this.f382236a = g1Var;
    }

    @Override // tq1.a
    public final Map b(String str) {
        String sessionId;
        String str2;
        TextView textView;
        oh5.l[] lVarArr = new oh5.l[3];
        fk2.k2 k2Var = fk2.k2.f230402a;
        FinderFeedReportObject finderFeedReportObject = fk2.k2.f230403b;
        String str3 = "";
        if (finderFeedReportObject == null || (sessionId = finderFeedReportObject.getSessionId()) == null) {
            sessionId = "";
        }
        oh5.l lVar = new oh5.l("finder_post_sessionid", sessionId);
        boolean z16 = false;
        lVarArr[0] = lVar;
        FinderFeedReportObject finderFeedReportObject2 = fk2.k2.f230403b;
        lVarArr[1] = new oh5.l("enter_scene", finderFeedReportObject2 != null ? Integer.valueOf(finderFeedReportObject2.getEnterScene()) : "");
        g1 g1Var = this.f382236a;
        View view = g1Var.f382251d;
        if (view != null && (textView = (TextView) view.findViewById(R.id.u2f)) != null && textView.getVisibility() == 0) {
            z16 = true;
        }
        if (z16 && (str2 = g1Var.f382259o) != null) {
            str3 = str2;
        }
        lVarArr[2] = new oh5.l("cover_link_title", str3);
        return ph5.c1.k(lVarArr);
    }
}
