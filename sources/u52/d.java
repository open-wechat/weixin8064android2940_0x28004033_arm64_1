package u52;

import android.content.Context;
import android.view.Surface;
import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes8.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final Context f370092a;

    /* renamed from: b, reason: collision with root package name */
    public final Surface f370093b;

    /* renamed from: c, reason: collision with root package name */
    public final String f370094c;

    /* renamed from: d, reason: collision with root package name */
    public final c0 f370095d;

    public d(Context context, FinderObject finderObject, Surface surface, int i16, int i17) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f370092a = context;
        this.f370093b = surface;
        this.f370094c = "ShopWindowPreviewForWeApp";
        this.f370095d = new c0(context, finderObject, surface, i16, i17);
    }
}
