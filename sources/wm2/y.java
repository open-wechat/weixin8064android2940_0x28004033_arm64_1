package wm2;

import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import fk2.k2;
import java.util.Map;
import ph5.c1;

/* loaded from: classes2.dex */
public final class y implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c0 f393669a;

    public y(c0 c0Var) {
        this.f393669a = c0Var;
    }

    @Override // tq1.a
    public final Map b(String str) {
        oh5.l[] lVarArr = new oh5.l[4];
        c0 c0Var = this.f393669a;
        boolean z16 = c0Var.f393583p;
        lVarArr[0] = new oh5.l("highlight_topic_name", z16 ? c0Var.f393582o : null);
        String str2 = z16 ? c0Var.f393582o : null;
        lVarArr[1] = new oh5.l("shoot_together_state", Integer.valueOf(str2 == null || str2.length() == 0 ? 1 : 2));
        FinderFeedReportObject finderFeedReportObject = k2.f230403b;
        lVarArr[2] = new oh5.l("finder_post_sessionid", finderFeedReportObject != null ? finderFeedReportObject.getSessionId() : null);
        FinderFeedReportObject finderFeedReportObject2 = k2.f230403b;
        lVarArr[3] = new oh5.l("enter_scene", finderFeedReportObject2 != null ? Integer.valueOf(finderFeedReportObject2.getEnterScene()) : null);
        return c1.j(lVarArr);
    }
}
