package oq3;

import com.tencent.mm.plugin.sight.decode.ui.VideoPlayView;

/* loaded from: classes4.dex */
public class y implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ VideoPlayView f321452d;

    public y(VideoPlayView videoPlayView) {
        this.f321452d = videoPlayView;
    }

    @Override // java.lang.Runnable
    public void run() {
        d dVar = this.f321452d.f152762n;
        if (dVar != null) {
            dVar.setIsPlay(false);
        }
    }
}
