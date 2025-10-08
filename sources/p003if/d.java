package p003if;

import com.tencent.luggage.xweb_ext.extendplugin.component.video.TextureImageViewLikeImpl;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import t81.g1;

/* loaded from: classes8.dex */
public class d implements y0 {

    /* renamed from: a, reason: collision with root package name */
    public final float f269632a;

    /* renamed from: b, reason: collision with root package name */
    public final float f269633b;

    /* renamed from: c, reason: collision with root package name */
    public final WeakReference f269634c;

    public d(g1 g1Var, TextureImageViewLikeImpl textureImageViewLikeImpl) {
        f fVar = g1Var.f362298a;
        float f16 = fVar.F1;
        this.f269632a = f16;
        float f17 = fVar.G1;
        this.f269633b = f17;
        m2.j("MicroMsg.AppBrand.TextureScaleLogic", "<init>, originWidthScale: %f, originHeightScale: %f", Float.valueOf(f16), Float.valueOf(f17));
        this.f269634c = new WeakReference(textureImageViewLikeImpl);
    }
}
