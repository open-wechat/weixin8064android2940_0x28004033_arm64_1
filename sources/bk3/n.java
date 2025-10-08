package bk3;

import android.graphics.Rect;
import android.text.TextPaint;
import android.text.TextUtils;
import com.tencent.mm.plugin.recordvideo.ui.editor.MusicLrcView;

/* loaded from: classes12.dex */
public final class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicLrcView f16846d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f16847e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f16848f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r f16849g;

    public n(MusicLrcView musicLrcView, di5.l lVar, int i16, r rVar) {
        this.f16846d = musicLrcView;
        this.f16847e = lVar;
        this.f16848f = i16;
        this.f16849g = rVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MusicLrcView musicLrcView = this.f16846d;
        TextPaint paint = musicLrcView.getPaint();
        Rect rect = new Rect();
        String string = musicLrcView.getText().toString();
        paint.getTextBounds(string, 0, string.length(), rect);
        rect.width();
        musicLrcView.getWidth();
        if (rect.width() < musicLrcView.getWidth()) {
            this.f16849g.getClass();
            musicLrcView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
            musicLrcView.setMarqueeRepeatLimit(-1);
            musicLrcView.d(false, -1);
            return;
        }
        musicLrcView.setEllipsize(null);
        di5.l lVar = this.f16847e;
        if (lVar != null) {
            lVar.invoke(musicLrcView);
        }
        musicLrcView.d(true, this.f16848f);
    }
}
