package xh0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.ui.TXCloudVideoView;
import wq4.b02;

/* loaded from: classes11.dex */
public final class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f423665d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TXCloudVideoView f423666e;

    public o(t tVar, TXCloudVideoView tXCloudVideoView) {
        this.f423665d = tVar;
        this.f423666e = tXCloudVideoView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        t tVar = this.f423665d;
        b02 b02Var = tVar.K;
        oh5.g gVar = tVar.f423674J;
        TXCloudVideoView tXCloudVideoView = this.f423666e;
        if (b02Var != null) {
            b02Var.set(5, Integer.valueOf((((Number) ((oh5.n) gVar).getValue()).intValue() <= 0 || tXCloudVideoView.getWidth() <= 0 || tXCloudVideoView.getHeight() <= 0 || ((Number) ((oh5.n) gVar).getValue()).intValue() / 5 < tXCloudVideoView.getWidth() * tXCloudVideoView.getHeight()) ? 0 : 1));
        }
        String strB = tVar.f423676e.b();
        StringBuilder sb6 = new StringBuilder("BaseLiveTXPlayer update isSmallScale=");
        b02 b02Var2 = tVar.K;
        sb6.append(b02Var2 != null ? Integer.valueOf(b02Var2.getInteger(5)) : null);
        sb6.append(", screenArea=");
        sb6.append(((Number) ((oh5.n) gVar).getValue()).intValue());
        sb6.append(", view width=");
        sb6.append(tXCloudVideoView.getWidth());
        sb6.append(", height=");
        sb6.append(tXCloudVideoView.getHeight());
        m2.j(strB, sb6.toString(), null);
    }
}
