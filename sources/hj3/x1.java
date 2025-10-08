package hj3;

import android.widget.Scroller;
import com.tencent.mm.plugin.recordvideo.ui.editor.MusicLrcView;

/* loaded from: classes12.dex */
public final class x1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MusicLrcView f262260d;

    /* renamed from: e */
    public final /* synthetic */ int f262261e;

    /* renamed from: f */
    public final /* synthetic */ int f262262f;

    public x1(MusicLrcView musicLrcView, int i16, int i17) {
        this.f262260d = musicLrcView;
        this.f262261e = i16;
        this.f262262f = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MusicLrcView musicLrcView = this.f262260d;
        Scroller scroller = musicLrcView.f146813e;
        kotlin.jvm.internal.o.d(scroller);
        scroller.startScroll(musicLrcView.f146816h, 0, this.f262261e, 0, this.f262262f);
        musicLrcView.invalidate();
    }
}
