package wh1;

import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BallInfo f392018d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f392019e;

    public c(b bVar, BallInfo ballInfo) {
        this.f392019e = bVar;
        this.f392018d = ballInfo;
    }

    @Override // java.lang.Runnable
    public void run() {
        BallInfo ballInfo = this.f392018d;
        b bVar = this.f392019e;
        bVar.getClass();
        try {
            int iIndexOf = bVar.f392012h.indexOf(ballInfo);
            if (iIndexOf < 0 || iIndexOf >= bVar.f392012h.size()) {
                return;
            }
            bVar.notifyItemChanged(iIndexOf, "");
        } catch (Exception e16) {
            m2.n("MicroMsg.FloatBallMenuAdapter", e16, "doUpdateBallButton exception", new Object[0]);
        }
    }
}
