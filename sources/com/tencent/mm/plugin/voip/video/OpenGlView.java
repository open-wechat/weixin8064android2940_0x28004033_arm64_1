package com.tencent.mm.plugin.voip.video;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import java.lang.ref.WeakReference;
import od4.a;
import od4.b;
import od4.q;
import od4.v;

/* loaded from: classes11.dex */
public class OpenGlView extends GLTextureView {

    /* renamed from: s */
    public final int f167037s;

    /* renamed from: t */
    public WeakReference f167038t;

    public OpenGlView(Context context) {
        super(context);
        this.f167037s = 1;
        this.f167037s = OpenGlRender.e();
        g(false, 0, 0);
    }

    @Override // com.tencent.mm.plugin.voip.video.GLTextureView
    public void c(SurfaceTexture surfaceTexture, int i16, int i17, int i18) {
        super.c(surfaceTexture, i16, i17, i18);
    }

    @Override // com.tencent.mm.plugin.voip.video.GLTextureView
    public void d(SurfaceTexture surfaceTexture) {
        m2.j("OpenGlView", "surfaceCreated", null);
        super.d(surfaceTexture);
        OpenGlRender openGlRender = (OpenGlRender) this.f167038t.get();
        m2.j("OpenGlRender", "%s surfaceCreated", Integer.valueOf(openGlRender.hashCode()));
        OpenGlRender.e();
        openGlRender.f167011a = true;
    }

    @Override // com.tencent.mm.plugin.voip.video.GLTextureView
    public void e(SurfaceTexture surfaceTexture) {
        OpenGlView openGlView;
        m2.j("OpenGlView", "surfaceDestroyed", null);
        OpenGlRender openGlRender = (OpenGlRender) this.f167038t.get();
        m2.j("OpenGlRender", "onSurfaceDestroyed,mRenderMode:%d", Integer.valueOf(openGlRender.f167016f));
        if (openGlRender.f167023m != null) {
            openGlRender.A = true;
            m2.j("OpenGlRender", "surfaceDestroy call detachGLContext", null);
            openGlRender.b(false);
        }
        openGlRender.f167011a = false;
        m2.j("OpenGlRender", "steve: after Uninit in onSurfaceDestroyed", null);
        openGlRender.f167013c = 0;
        openGlRender.f167014d = 0;
        WeakReference weakReference = openGlRender.f167015e;
        if (weakReference != null && (openGlView = (OpenGlView) weakReference.get()) != null) {
            m2.j("OpenGlRender", "onSurfaceDestroyed queue release renderer event", null);
            openGlView.b(new v(openGlRender));
        }
        super.e(surfaceTexture);
    }

    public void f(int i16, int i17) {
        RelativeLayout.LayoutParams layoutParams;
        if (oj.w()) {
            layoutParams = new RelativeLayout.LayoutParams((i17 * 9) / 16, i17);
            layoutParams.addRule(13);
        } else {
            layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        }
        setLayoutParams(layoutParams);
    }

    public final void g(boolean z16, int i16, int i17) {
        if (this.f167037s == 2) {
            setEGLContextFactory(new b());
            setEGLConfigChooser(new a(5, 6, 5, 0, 0, 0));
        }
    }

    public void setRenderer(OpenGlRender openGlRender) {
        this.f167038t = new WeakReference(openGlRender);
        super.setRenderer((q) openGlRender);
        setRenderMode(0);
    }

    public OpenGlView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f167037s = 1;
        this.f167037s = OpenGlRender.e();
        g(false, 0, 0);
    }
}
