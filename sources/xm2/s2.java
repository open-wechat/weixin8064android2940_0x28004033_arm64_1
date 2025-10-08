package xm2;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;

/* loaded from: classes10.dex */
public final class s2 implements l9 {

    /* renamed from: a, reason: collision with root package name */
    public final ImageView f425162a;

    public s2(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f425162a = new ImageView(context);
    }

    @Override // xm2.l9
    public void a(di5.a onReady, di5.a onDestroy, di5.l onSeekFrame) {
        kotlin.jvm.internal.o.g(onReady, "onReady");
        kotlin.jvm.internal.o.g(onDestroy, "onDestroy");
        kotlin.jvm.internal.o.g(onSeekFrame, "onSeekFrame");
    }

    @Override // xm2.l9
    public void destroy() {
    }

    @Override // xm2.l9
    public Bitmap getBitmap() {
        return d15.x.b(this.f425162a);
    }

    @Override // xm2.l9
    public long getCurrentPositionMs() {
        return 0L;
    }

    @Override // xm2.l9
    public View getView() {
        return this.f425162a;
    }

    @Override // xm2.l9
    public void resume() {
    }

    @Override // xm2.l9
    public void seekTo(long j16) {
    }
}
