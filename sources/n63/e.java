package n63;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
import com.tencent.mm.plugin.mmplayer.render.MMTextureViewRender;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class e implements TextureView.SurfaceTextureListener {

    /* renamed from: d */
    public final /* synthetic */ MMTextureViewRender f309167d;

    public e(MMTextureViewRender mMTextureViewRender) {
        this.f309167d = mMTextureViewRender;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surface, int i16, int i17) {
        o.g(surface, "surface");
        MMTextureViewRender mMTextureViewRender = this.f309167d;
        m2.j(mMTextureViewRender.getLogTag(), "onSurfaceTextureAvailable surface:" + surface + " [" + i16 + ", " + i17 + "] listener:" + mMTextureViewRender.f139995e, null);
        mMTextureViewRender.getClass();
        a aVar = mMTextureViewRender.f139995e;
        if (aVar != null) {
            ((m63.a) aVar).l(surface);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
        boolean z16;
        o.g(surface, "surface");
        MMTextureViewRender mMTextureViewRender = this.f309167d;
        a aVar = mMTextureViewRender.f139995e;
        if (aVar != null) {
            ((m63.a) aVar).n(surface);
            z16 = false;
        } else {
            z16 = true;
        }
        m2.j(mMTextureViewRender.getLogTag(), "onSurfaceTextureDestroyed surface:" + surface + " result:" + z16 + " listener:" + mMTextureViewRender.f139995e, null);
        return z16;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i16, int i17) {
        o.g(surface, "surface");
        MMTextureViewRender mMTextureViewRender = this.f309167d;
        m2.j(mMTextureViewRender.getLogTag(), "onSurfaceTextureSizeChanged surface:" + surface + " [" + i16 + ", " + i17 + "] listener:" + mMTextureViewRender.f139995e, null);
        a aVar = mMTextureViewRender.f139995e;
        if (aVar != null) {
            ((m63.a) aVar).m(surface, i16, i17);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surface) {
        o.g(surface, "surface");
        a aVar = this.f309167d.f139995e;
    }
}
