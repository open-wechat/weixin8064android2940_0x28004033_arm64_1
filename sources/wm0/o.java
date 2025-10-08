package wm0;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;

/* loaded from: classes13.dex */
public interface o {
    float[] A();

    void B(int i16);

    boolean a();

    boolean b();

    int c();

    int d();

    boolean e(Context context, boolean z16);

    int f();

    void g(float f16, float f17, int i16, int i17, long j16);

    int getFlashMode();

    boolean h(di5.l lVar);

    void i(v63.o oVar);

    void j(String str, boolean z16);

    void k(di5.l lVar);

    void l(String str, int i16);

    void m(float f16);

    Rect n(float f16, float f17, float f18, int i16, int i17);

    String o();

    void p();

    void q(SurfaceTexture surfaceTexture, boolean z16, int i16);

    void r(SurfaceTexture surfaceTexture, boolean z16, Float f16, int i16);

    void release();

    void s(boolean z16);

    void setFlashMode(int i16);

    void t(boolean z16, boolean z17, int i16);

    void u(int i16, int i17);

    void v(v63.o oVar);

    Point w(boolean z16);

    int x(int i16, int i17);

    boolean y(Rect rect, Rect rect2);

    c z();
}
