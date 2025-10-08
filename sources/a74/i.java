package a74;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
import com.tencent.mm.plugin.thumbplayer.render.MMTextureViewRender;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class i implements TextureView.SurfaceTextureListener {

    /* renamed from: d */
    public final /* synthetic */ MMTextureViewRender f1494d;

    public i(MMTextureViewRender mMTextureViewRender) {
        this.f1494d = mMTextureViewRender;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surface, int i16, int i17) {
        o.g(surface, "surface");
        MMTextureViewRender mMTextureViewRender = this.f1494d;
        m2.j(mMTextureViewRender.getLogTag(), "onSurfaceTextureAvailable surface:" + surface + " [" + i16 + ", " + i17 + "] listener:" + mMTextureViewRender.f164510e, null);
        mMTextureViewRender.getClass();
        a aVar = mMTextureViewRender.f164510e;
        if (aVar != null) {
            aVar.c(surface);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
        o.g(surface, "surface");
        MMTextureViewRender mMTextureViewRender = this.f1494d;
        a aVar = mMTextureViewRender.f164510e;
        boolean zA = aVar != null ? aVar.a(surface) : true;
        m2.j(mMTextureViewRender.getLogTag(), "onSurfaceTextureDestroyed surface:" + surface + " result:" + zA + " listener:" + mMTextureViewRender.f164510e, null);
        return zA;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i16, int i17) {
        o.g(surface, "surface");
        MMTextureViewRender mMTextureViewRender = this.f1494d;
        m2.j(mMTextureViewRender.getLogTag(), "onSurfaceTextureSizeChanged surface:" + surface + " [" + i16 + ", " + i17 + "] listener:" + mMTextureViewRender.f164510e, null);
        a aVar = mMTextureViewRender.f164510e;
        if (aVar != null) {
            aVar.b(surface, i16, i17);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surface) {
        o.g(surface, "surface");
        a aVar = this.f1494d.f164510e;
        if (aVar != null) {
            aVar.d(surface);
        }
    }
}
