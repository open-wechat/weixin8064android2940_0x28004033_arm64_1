package k65;

import android.opengl.GLES20;

/* loaded from: classes13.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f286621d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f286622e;

    public a(c cVar, int i16, int i17) {
        this.f286621d = i16;
        this.f286622e = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        GLES20.glUniform1i(this.f286621d, this.f286622e);
    }
}
