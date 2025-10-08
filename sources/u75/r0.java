package u75;

import android.util.SparseArray;
import com.tencent.pigeon.voipmp.ILinkVoIPRenderFlutterFeature;
import io.flutter.view.TextureRegistry;

/* loaded from: classes12.dex */
public final class r0 {

    /* renamed from: a, reason: collision with root package name */
    public final ILinkVoIPRenderFlutterFeature f371143a;

    /* renamed from: b, reason: collision with root package name */
    public final TextureRegistry f371144b;

    /* renamed from: c, reason: collision with root package name */
    public final c4 f371145c;

    /* renamed from: d, reason: collision with root package name */
    public final SparseArray f371146d;

    /* renamed from: e, reason: collision with root package name */
    public final SparseArray f371147e;

    public r0(ILinkVoIPRenderFlutterFeature flutterFeatureHandler, TextureRegistry textureRegistry, c4 iLinkVoIPRenderLogic) {
        kotlin.jvm.internal.o.g(flutterFeatureHandler, "flutterFeatureHandler");
        kotlin.jvm.internal.o.g(textureRegistry, "textureRegistry");
        kotlin.jvm.internal.o.g(iLinkVoIPRenderLogic, "iLinkVoIPRenderLogic");
        this.f371143a = flutterFeatureHandler;
        this.f371144b = textureRegistry;
        this.f371145c = iLinkVoIPRenderLogic;
        this.f371146d = new SparseArray();
        this.f371147e = new SparseArray();
        iLinkVoIPRenderLogic.f370887i = new n0(this);
    }
}
