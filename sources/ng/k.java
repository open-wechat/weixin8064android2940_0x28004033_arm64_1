package ng;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
import android.view.View;
import com.tencent.magicbrush.MBRuntime;

/* loaded from: classes8.dex */
public class k extends TextureView implements r, TextureView.SurfaceTextureListener {

    /* renamed from: d */
    public final View f311024d;

    /* renamed from: e */
    public t f311025e;

    /* renamed from: f */
    public final y f311026f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f311024d = this;
        super.setSurfaceTextureListener(this);
        this.f311026f = y.TextureView;
    }

    @Override // ng.r
    public void d(boolean z16, int i16, di5.l callback, MBRuntime runtime) {
        kotlin.jvm.internal.o.g(callback, "callback");
        kotlin.jvm.internal.o.g(runtime, "runtime");
        callback.invoke(Boolean.TRUE);
    }

    @Override // ng.r
    public Object getSurface() {
        return q.a(this);
    }

    @Override // ng.r
    public View getThisView() {
        return this.f311024d;
    }

    @Override // ng.r
    public y getViewType() {
        return this.f311026f;
    }

    @Override // ng.r
    public void onDestroy() {
    }

    public void onSurfaceTextureAvailable(SurfaceTexture surface, int i16, int i17) {
        kotlin.jvm.internal.o.g(surface, "surface");
        t tVar = this.f311025e;
        if (tVar != null) {
            s.a(tVar, surface, i16, i17, true, false, 16, null);
        }
    }

    public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
        kotlin.jvm.internal.o.g(surface, "surface");
        t tVar = this.f311025e;
        if (tVar != null) {
            tVar.a(surface, false);
        }
        return false;
    }

    public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i16, int i17) {
        kotlin.jvm.internal.o.g(surface, "surface");
        t tVar = this.f311025e;
        if (tVar != null) {
            tVar.c(surface, i16, i17);
        }
    }

    public void onSurfaceTextureUpdated(SurfaceTexture surface) {
        kotlin.jvm.internal.o.g(surface, "surface");
    }

    @Override // ng.r
    public void setSurfaceListener(t tVar) {
        this.f311025e = tVar;
    }
}
