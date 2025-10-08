package nd2;

import com.tencent.rtmp.TXLiveConstants;
import tw4.g4;
import tw4.o4;

/* loaded from: classes.dex */
public final class z implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public static final z f310262d = new z();

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        if (g4Var.z()) {
            g4Var.f(1023, "\u89c2\u4f17\u7ec4\u961fbattle\u80dc");
            g4Var.f(1024, "\u89c2\u4f17\u7ec4\u961fbattle\u5e73");
            g4Var.f(1025, "\u89c2\u4f17\u72ec\u7acbbattle\u80dc");
            g4Var.f(1026, "\u89c2\u4f17\u72ec\u7acbbattle\u5e73");
            g4Var.f(1016, "\u7ec4\u961fbattle\u80dc");
            g4Var.f(1017, "\u7ec4\u961fbattle\u5e73");
            g4Var.f(1018, "\u72ec\u7acbbattle\u80dc");
            g4Var.f(TXLiveConstants.PUSH_EVT_ROOM_OUT, "\u72ec\u7acbbattle\u5e73");
            g4Var.f(TXLiveConstants.PUSH_EVT_ROOM_USERLIST, "PK\u66b4\u51fb-\u9001\u793c\u4eba\u6570");
            g4Var.f(TXLiveConstants.PUSH_EVT_ROOM_NEED_REENTER, "PK\u66b4\u51fb-PK\u503c");
            g4Var.f(TXLiveConstants.PUSH_EVT_ROOM_IN_FAILED, "PK\u66b4\u51fb-\u9001\u793c\u6570\u91cf");
        }
    }
}
