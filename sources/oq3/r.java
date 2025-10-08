package oq3;

import com.tencent.mm.plugin.sight.decode.ui.VideoPlayView;

/* loaded from: classes4.dex */
public class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f321445d;

    public r(s sVar) {
        this.f321445d = sVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        VideoPlayView videoPlayView = this.f321445d.f321446d;
        videoPlayView.i(videoPlayView.G);
    }
}
