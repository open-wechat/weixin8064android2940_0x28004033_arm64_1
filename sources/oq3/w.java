package oq3;

import com.tencent.mm.plugin.sight.decode.ui.VideoPlayView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class w implements e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VideoPlayView f321450d;

    public w(VideoPlayView videoPlayView) {
        this.f321450d = videoPlayView;
    }

    @Override // oq3.e
    public void a(int i16) {
        m2.j("MicroMsg.VideoPlayView", "onSeek time " + i16, null);
        double d16 = (double) i16;
        VideoPlayView videoPlayView = this.f321450d;
        videoPlayView.f152763o = d16;
        videoPlayView.f152761m.f(d16);
        videoPlayView.f152767s.removeCallbacks(videoPlayView.F);
        videoPlayView.f152767s.postDelayed(videoPlayView.F, 3000L);
    }

    @Override // oq3.e
    public void b() {
        VideoPlayView videoPlayView = this.f321450d;
        videoPlayView.f152767s.removeCallbacks(videoPlayView.F);
        videoPlayView.g();
    }

    @Override // oq3.e
    public void d(int i16) {
    }
}
