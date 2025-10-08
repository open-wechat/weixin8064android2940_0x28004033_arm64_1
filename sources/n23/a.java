package n23;

import android.content.Context;
import android.view.Surface;
import android.view.View;
import com.tencent.magicbrush.MBRuntime;
import com.tencent.magicbrush.MagicBrush;
import com.tencent.magicbrush.ui.MagicBrushView;
import com.tencent.mm.sdk.platformtools.m2;
import ng.y;

/* loaded from: classes8.dex */
public final class a implements ng.r {

    /* renamed from: d, reason: collision with root package name */
    public ng.t f308335d;

    /* renamed from: e, reason: collision with root package name */
    public Surface f308336e;

    /* renamed from: f, reason: collision with root package name */
    public final MagicBrushView f308337f;

    public a(Context context, MagicBrush magicBrush) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(magicBrush, "magicBrush");
        MagicBrushView magicBrushView = new MagicBrushView(context, this);
        magicBrushView.setEnableTouchEvent(false);
        magicBrushView.setMagicBrush(magicBrush);
        this.f308337f = magicBrushView;
    }

    @Override // ng.r
    public void d(boolean z16, int i16, di5.l callback, MBRuntime runtime) {
        kotlin.jvm.internal.o.g(callback, "callback");
        kotlin.jvm.internal.o.g(runtime, "runtime");
        callback.invoke(Boolean.FALSE);
    }

    @Override // ng.r
    public Object getSurface() {
        return this.f308336e;
    }

    @Override // ng.r
    public View getThisView() {
        return this.f308337f;
    }

    @Override // ng.r
    public y getViewType() {
        return y.SurfaceView;
    }

    @Override // ng.r
    public void onDestroy() {
        m2.j("MicroMsg.MBRendererView", "onDestroy() called", null);
        this.f308336e = null;
        this.f308335d = null;
    }

    @Override // ng.r
    public void setSurfaceListener(ng.t tVar) {
        m2.j("MicroMsg.MBRendererView", "setSurfaceListener() called with: l = " + tVar, null);
        this.f308335d = tVar;
    }
}
