package u83;

import android.graphics.Bitmap;
import android.graphics.Point;
import oh5.f0;

/* loaded from: classes9.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Point f371514d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s83.c f371515e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bitmap f371516f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f371517g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f371518h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ c93.d f371519i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f371520m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f371521n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(Point point, s83.c cVar, Bitmap bitmap, boolean z16, float f16, c93.d dVar, boolean z17, boolean z18) {
        super(0);
        this.f371514d = point;
        this.f371515e = cVar;
        this.f371516f = bitmap;
        this.f371517g = z16;
        this.f371518h = f16;
        this.f371519i = dVar;
        this.f371520m = z17;
        this.f371521n = z18;
    }

    @Override // di5.a
    public Object invoke() {
        Point point = this.f371514d;
        if (point != null) {
            q.f371531a.a(this.f371515e, point, this.f371516f, this.f371517g, this.f371518h, this.f371519i, this.f371520m, this.f371521n);
        } else {
            c93.d dVar = this.f371519i;
            if (dVar != null) {
                c93.d.a(dVar, 0, 1, null);
            }
        }
        return f0.f319900a;
    }
}
