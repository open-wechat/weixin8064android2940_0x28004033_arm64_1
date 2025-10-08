package d74;

import com.tencent.mm.plugin.thumbplayer.view.ThumbPlayerVideoView;
import com.tencent.mm.pluginsdk.ui.tools.s3;

/* loaded from: classes4.dex */
public final class x0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ThumbPlayerVideoView f208645d;

    public x0(ThumbPlayerVideoView thumbPlayerVideoView) {
        this.f208645d = thumbPlayerVideoView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ThumbPlayerVideoView thumbPlayerVideoView = this.f208645d;
        thumbPlayerVideoView.f164615y = null;
        s3 s3Var = thumbPlayerVideoView.f164607q.f208635a;
        if (s3Var != null) {
            s3Var.k(701, 0);
        }
    }
}
