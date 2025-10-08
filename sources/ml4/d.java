package ml4;

import com.tencent.mm.plugin.ball.model.BallInfo;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public class d implements zh1.g0 {

    /* renamed from: a */
    public final /* synthetic */ long f305819a;

    public d(e eVar, long j16) {
        this.f305819a = j16;
    }

    @Override // zh1.g0
    public void a(List list) {
        String str;
        if (list == null || list.size() <= 0) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            BallInfo ballInfo = (BallInfo) it.next();
            if (ballInfo.f87634d == 3 && ballInfo.G.getInt("eventType") == 1 && (str = ballInfo.f87637g) != null) {
                if (str.startsWith("" + this.f305819a)) {
                    ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da().P(ballInfo);
                    return;
                }
            }
        }
    }
}
