package xq2;

import com.tencent.pigeon.mega_video.MegaVideoPlayerTextureInfo;
import com.tencent.thumbplayer.api.ITPPlayer;
import io.flutter.view.TextureRegistry;
import java.lang.ref.WeakReference;
import pp2.ma;
import rd5.t0;

/* loaded from: classes12.dex */
public final class n0 implements ma {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextureRegistry.SurfaceTextureEntry f427024d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WeakReference f427025e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MegaVideoPlayerTextureInfo f427026f;

    public n0(TextureRegistry.SurfaceTextureEntry surfaceTextureEntry, WeakReference weakReference, MegaVideoPlayerTextureInfo megaVideoPlayerTextureInfo) {
        this.f427024d = surfaceTextureEntry;
        this.f427025e = weakReference;
        this.f427026f = megaVideoPlayerTextureInfo;
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void F(String str, String str2) {
        ((t0) t0.f344539d).B(new c0(this.f427025e, this.f427026f, str2));
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void H5(String str, String str2, Boolean bool) {
        ((t0) t0.f344539d).B(new k0(this.f427025e, this.f427026f, str2, bool));
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void J(String str, String str2, int i16, int i17) {
        ((t0) t0.f344539d).B(new y(this.f427025e, this.f427026f, str2, i16, i17));
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void M(String str, String str2, String str3, int i16, int i17) {
        ((t0) t0.f344539d).B(new u(this.f427025e, this.f427026f, str2, str3, i16, i17));
        this.f427024d.release();
    }

    @Override // pp2.ma
    public void b3(int i16, int i17) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void g2(String str, String str2, boolean z16) {
        ((t0) t0.f344539d).B(new m0(this.f427025e, this.f427026f, str2));
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void h(String str, String str2) {
        ((t0) t0.f344539d).B(new g0(this.f427025e, this.f427026f, str2));
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void i2(String str, String str2) {
        ((t0) t0.f344539d).B(new e0(this.f427025e, this.f427026f, str2));
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void k(String str, String str2) {
        ((t0) t0.f344539d).B(new i0(this.f427025e, this.f427026f, str2));
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void n(String str, String str2) {
        ((t0) t0.f344539d).B(new a0(this.f427025e, this.f427026f, str2));
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void onSeekComplete(ITPPlayer iTPPlayer) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void r3(String str, String str2, int i16, int i17, int i18) {
        ((t0) t0.f344539d).B(new w(this.f427025e, this.f427026f, str2, i16, i17, i18));
    }
}
