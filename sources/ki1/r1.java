package ki1;

import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.ball.view.FloatMenuView;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes13.dex */
public class r1 implements fi1.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FloatMenuView f289854a;

    public r1(FloatMenuView floatMenuView) {
        this.f289854a = floatMenuView;
    }

    @Override // fi1.e
    public void a(BallInfo ballInfo) {
        int i16 = FloatMenuView.I;
        Iterator it = ((CopyOnWriteArraySet) this.f289854a.f88176q).iterator();
        while (it.hasNext()) {
            ((com.tencent.mm.plugin.ball.ui.d) ((fi1.f) it.next())).a(ballInfo);
        }
    }

    @Override // fi1.e
    public void b(BallInfo ballInfo, int i16) {
        FloatMenuView.b(this.f289854a, ballInfo, i16);
    }
}
