package ng;

import android.content.Context;
import android.graphics.Rect;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import com.tencent.magicbrush.MBRuntime;

/* loaded from: classes8.dex */
public class j extends SurfaceView implements r, SurfaceHolder.Callback {

    /* renamed from: d */
    public final View f311021d;

    /* renamed from: e */
    public final y f311022e;

    /* renamed from: f */
    public t f311023f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f311021d = this;
        this.f311022e = y.SurfaceView;
        getHolder().addCallback(this);
    }

    public void a(SurfaceHolder holder, boolean z16) {
        Object surfaceTexture;
        kotlin.jvm.internal.o.g(holder, "holder");
        t tVar = this.f311023f;
        if (tVar != null) {
            if (getSurfaceTexture() == null) {
                surfaceTexture = holder.getSurface();
            } else {
                surfaceTexture = getSurfaceTexture();
                kotlin.jvm.internal.o.d(surfaceTexture);
            }
            kotlin.jvm.internal.o.f(surfaceTexture, "when (getSurfaceTexture(\u2026-> getSurfaceTexture()!!}");
            tVar.a(surfaceTexture, z16);
        }
    }

    public void d(boolean z16, int i16, di5.l callback, MBRuntime runtime) {
        kotlin.jvm.internal.o.g(callback, "callback");
        kotlin.jvm.internal.o.g(runtime, "runtime");
        callback.invoke(Boolean.TRUE);
    }

    @Override // ng.r
    public Object getSurface() {
        return q.a(this);
    }

    public Object getSurfaceTexture() {
        return null;
    }

    @Override // ng.r
    public View getThisView() {
        return this.f311021d;
    }

    @Override // ng.r
    public y getViewType() {
        return this.f311022e;
    }

    @Override // ng.r
    public void onDestroy() {
    }

    @Override // ng.r
    public void setSurfaceListener(t tVar) {
        this.f311023f = tVar;
    }

    public void surfaceChanged(SurfaceHolder holder, int i16, int i17, int i18) {
        Object surfaceTexture;
        kotlin.jvm.internal.o.g(holder, "holder");
        t tVar = this.f311023f;
        if (tVar != null) {
            if (getSurfaceTexture() == null) {
                surfaceTexture = holder.getSurface();
            } else {
                surfaceTexture = getSurfaceTexture();
                kotlin.jvm.internal.o.d(surfaceTexture);
            }
            kotlin.jvm.internal.o.f(surfaceTexture, "when (getSurfaceTexture(\u2026-> getSurfaceTexture()!!}");
            tVar.c(surfaceTexture, i17, i18);
        }
    }

    public void surfaceCreated(SurfaceHolder holder) {
        Object surfaceTexture;
        kotlin.jvm.internal.o.g(holder, "holder");
        Rect surfaceFrame = holder.getSurfaceFrame();
        t tVar = this.f311023f;
        if (tVar != null) {
            if (getSurfaceTexture() == null) {
                surfaceTexture = holder.getSurface();
            } else {
                surfaceTexture = getSurfaceTexture();
                kotlin.jvm.internal.o.d(surfaceTexture);
            }
            Object obj = surfaceTexture;
            kotlin.jvm.internal.o.f(obj, "when (getSurfaceTexture(\u2026-> getSurfaceTexture()!!}");
            s.a(tVar, obj, surfaceFrame.width(), surfaceFrame.height(), false, false, 16, null);
        }
    }

    public void surfaceDestroyed(SurfaceHolder holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        a(holder, false);
    }
}
