package ls0;

import android.opengl.GLES20;

/* loaded from: classes13.dex */
public final class u2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f300042d;

    public u2(int i16) {
        this.f300042d = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16;
        if (w2.f300108m == null || (i16 = this.f300042d) <= 0) {
            return;
        }
        GLES20.glDeleteTextures(1, new int[]{i16}, 0);
    }
}
