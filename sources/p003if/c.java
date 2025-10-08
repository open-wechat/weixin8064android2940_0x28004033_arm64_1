package p003if;

import com.tencent.luggage.xweb_ext.extendplugin.component.video.TextureImageViewLikeImpl;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f269627d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f269628e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f269629f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d f269630g;

    public c(d dVar, boolean z16, float f16, float f17) {
        this.f269630g = dVar;
        this.f269627d = z16;
        this.f269628e = f16;
        this.f269629f = f17;
    }

    @Override // java.lang.Runnable
    public void run() {
        TextureImageViewLikeImpl textureImageViewLikeImpl = (TextureImageViewLikeImpl) this.f269630g.f269634c.get();
        if (textureImageViewLikeImpl == null) {
            m2.j("MicroMsg.AppBrand.TextureScaleLogic", "onTextureScale#ui, textureImageViewLike already release", null);
        } else if (this.f269627d) {
            textureImageViewLikeImpl.setTextureViewWidthWeight(this.f269628e);
        } else {
            textureImageViewLikeImpl.setTextureViewHeightWeight(this.f269629f);
        }
    }
}
