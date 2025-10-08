package ii1;

import android.graphics.Point;
import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.ball.model.BallSizeAndPosInfo;
import com.tencent.mm.plugin.ball.view.ContentFloatBallView;
import com.tencent.mm.sdk.platformtools.m2;
import ji1.g0;

/* loaded from: classes13.dex */
public final class w implements c75.u {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f270238d;

    public w(z zVar) {
        this.f270238d = zVar;
    }

    @Override // c75.u
    public void G(View itemView, c75.c cVar, int i16) {
        a data = (a) cVar;
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(data, "data");
        StringBuilder sb6 = new StringBuilder("onItemClickListener onClick position: ");
        sb6.append(i16);
        sb6.append(", size:");
        z zVar = this.f270238d;
        sb6.append(zVar.f270246i.size());
        sb6.append(", isExpanded:");
        sb6.append(z.B);
        m2.j("MicroMsg.FloatBall.FloatBallRecyclerViewHelperV2", sb6.toString(), null);
        ContentFloatBallView contentFloatBallView = zVar.f270243f;
        BallInfo ballInfo = data.f270188d;
        if (contentFloatBallView != null) {
            contentFloatBallView.E(ballInfo);
        }
        kotlin.jvm.internal.o.g(ballInfo, "ballInfo");
        View viewB = g0.f280179a.b(itemView);
        if (viewB != null) {
            int[] iArr = new int[2];
            viewB.getLocationOnScreen(iArr);
            int i17 = iArr[0];
            int i18 = iArr[1];
            int width = viewB.getWidth();
            int height = viewB.getHeight();
            g0.f280180b = new ji1.c(ballInfo, new BallSizeAndPosInfo(new Point(width, height), new Point(i17, i18)));
            m2.j("MicroMsg.FloatBallViewUtils", "updateBallViewPosition position: (" + i17 + ", " + i18 + "), size: (" + width + ", " + height + ')', null);
        }
        if (ballInfo.f87638h == null) {
            ((zh1.x) ((oh5.n) zVar.f270248n).getValue()).b0(ballInfo);
        }
        ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).ma(1);
    }
}
