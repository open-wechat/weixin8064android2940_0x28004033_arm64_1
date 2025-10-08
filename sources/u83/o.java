package u83;

import android.graphics.Bitmap;
import android.graphics.Point;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes9.dex */
public final class o implements s83.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c93.d f371522a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Point f371523b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s83.c f371524c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f371525d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f371526e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f371527f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f371528g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f371529h;

    public o(c93.d dVar, Point point, s83.c cVar, Bitmap bitmap, boolean z16, float f16, boolean z17, boolean z18) {
        this.f371522a = dVar;
        this.f371523b = point;
        this.f371524c = cVar;
        this.f371525d = bitmap;
        this.f371526e = z16;
        this.f371527f = f16;
        this.f371528g = z17;
        this.f371529h = z18;
    }

    @Override // s83.b
    public void onComplete(boolean z16) {
        if (z16) {
            ah0.v.V(new n(this.f371523b, this.f371524c, this.f371525d, this.f371526e, this.f371527f, this.f371522a, this.f371528g, this.f371529h));
        } else {
            m2.j("MicroMsg.MultiTaskFBSwipeTransformationHelper", "doTransform, convertToTranslucent not complete", null);
            x3.h(new m(this.f371522a));
        }
    }
}
