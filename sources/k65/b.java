package k65;

import android.opengl.GLES20;

/* loaded from: classes13.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f286623d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f286624e;

    public b(c cVar, int i16, float f16) {
        this.f286623d = i16;
        this.f286624e = f16;
    }

    @Override // java.lang.Runnable
    public void run() {
        GLES20.glUniform1f(this.f286623d, this.f286624e);
    }
}
