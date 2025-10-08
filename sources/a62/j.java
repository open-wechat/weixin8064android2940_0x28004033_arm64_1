package a62;

import android.view.View;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.ui.wj;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class j extends f {

    /* renamed from: e */
    public final LiveRoomController f1413e;

    /* renamed from: f */
    public final e4 f1414f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(LiveRoomController hostController, View anchorView) {
        super(anchorView);
        o.g(hostController, "hostController");
        o.g(anchorView, "anchorView");
        this.f1413e = hostController;
        this.f1414f = new e4("FreeFloatMsgTip::Timer", (d4) new i(this), false);
    }

    @Override // a62.f
    public void a() {
        this.f1410d = e.f1405f;
        View view = this.f1409c;
        if (view != null) {
            wj.c(view);
        }
        this.f1414f.d();
    }
}
