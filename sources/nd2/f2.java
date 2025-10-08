package nd2;

import com.tencent.rtmp.TXLiveConstants;
import tw4.g4;
import tw4.o4;

/* loaded from: classes.dex */
public final class f2 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public static final f2 f310152d = new f2();

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        if (g4Var.z()) {
            g4Var.f(TXLiveConstants.PLAY_ERR_NET_DISCONNECT, "-2301");
            g4Var.f(-2304, "-2304");
            g4Var.f(TXLiveConstants.PLAY_ERR_STREAM_SWITCH_FAIL, "-2307");
            g4Var.f(TXLiveConstants.PLAY_WARNING_RECONNECT, "2103_404");
            g4Var.f(1003, "2103_1003");
        }
    }
}
