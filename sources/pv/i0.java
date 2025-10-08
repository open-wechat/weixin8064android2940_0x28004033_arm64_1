package pv;

import com.tencent.pigeon.biz_base.BizTLPlayerInfo;
import com.tencent.thumbplayer.api.ITPPlayer;
import io.flutter.view.TextureRegistry;
import java.lang.ref.WeakReference;
import pp2.ma;

/* loaded from: classes12.dex */
public final class i0 implements ma {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextureRegistry.SurfaceTextureEntry f330888d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WeakReference f330889e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BizTLPlayerInfo f330890f;

    public i0(TextureRegistry.SurfaceTextureEntry surfaceTextureEntry, WeakReference weakReference, BizTLPlayerInfo bizTLPlayerInfo) {
        this.f330888d = surfaceTextureEntry;
        this.f330889e = weakReference;
        this.f330890f = bizTLPlayerInfo;
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void F(String str, String str2) {
        ((rd5.t0) rd5.t0.f344539d).B(new x(this.f330889e, this.f330890f, str2));
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void H5(String str, String str2, Boolean bool) {
        ((rd5.t0) rd5.t0.f344539d).B(new f0(this.f330889e, this.f330890f, str2, bool));
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void J(String str, String str2, int i16, int i17) {
        ((rd5.t0) rd5.t0.f344539d).B(new t(this.f330889e, this.f330890f, str2, i16, i17));
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void M(String str, String str2, String str3, int i16, int i17) {
        ((rd5.t0) rd5.t0.f344539d).B(new p(this.f330889e, this.f330890f, str2, str3, i16, i17));
        this.f330888d.release();
    }

    @Override // pp2.ma
    public void b3(int i16, int i17) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void g2(String str, String str2, boolean z16) {
        ((rd5.t0) rd5.t0.f344539d).B(new h0(this.f330889e, this.f330890f, str2));
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void h(String str, String str2) {
        ((rd5.t0) rd5.t0.f344539d).B(new b0(this.f330889e, this.f330890f, str2));
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void i2(String str, String str2) {
        ((rd5.t0) rd5.t0.f344539d).B(new z(this.f330889e, this.f330890f, str2));
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void k(String str, String str2) {
        ((rd5.t0) rd5.t0.f344539d).B(new d0(this.f330889e, this.f330890f, str2));
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void n(String str, String str2) {
        ((rd5.t0) rd5.t0.f344539d).B(new v(this.f330889e, this.f330890f, str2));
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void onSeekComplete(ITPPlayer iTPPlayer) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void r3(String str, String str2, int i16, int i17, int i18) {
        ((rd5.t0) rd5.t0.f344539d).B(new r(this.f330889e, this.f330890f, str2, i16, i17, i18));
    }
}
