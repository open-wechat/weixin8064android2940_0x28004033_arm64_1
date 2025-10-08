package oq3;

import com.tencent.mm.plugin.sight.decode.ui.VideoPlayView;

/* loaded from: classes4.dex */
public class v implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ VideoPlayView f321449d;

    public v(VideoPlayView videoPlayView) {
        this.f321449d = videoPlayView;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f321449d.c();
    }
}
