package a1;

import java.util.List;
import java.util.Map;
import x0.y1;

/* loaded from: classes12.dex */
public final class k0 implements h0, o2.t0 {

    /* renamed from: a, reason: collision with root package name */
    public final i1 f241a;

    /* renamed from: b, reason: collision with root package name */
    public final int f242b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f243c;

    /* renamed from: d, reason: collision with root package name */
    public final float f244d;

    /* renamed from: e, reason: collision with root package name */
    public final List f245e;

    /* renamed from: f, reason: collision with root package name */
    public final int f246f;

    /* renamed from: g, reason: collision with root package name */
    public final int f247g;

    /* renamed from: h, reason: collision with root package name */
    public final int f248h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ o2.t0 f249i;

    public k0(i1 i1Var, int i16, boolean z16, float f16, o2.t0 measureResult, List visibleItemsInfo, int i17, int i18, int i19, boolean z17, y1 orientation, int i26) {
        kotlin.jvm.internal.o.g(measureResult, "measureResult");
        kotlin.jvm.internal.o.g(visibleItemsInfo, "visibleItemsInfo");
        kotlin.jvm.internal.o.g(orientation, "orientation");
        this.f241a = i1Var;
        this.f242b = i16;
        this.f243c = z16;
        this.f244d = f16;
        this.f245e = visibleItemsInfo;
        this.f246f = i17;
        this.f247g = i18;
        this.f248h = i19;
        this.f249i = measureResult;
    }

    @Override // a1.h0
    public int a() {
        return this.f248h;
    }

    @Override // a1.h0
    public List b() {
        return this.f245e;
    }

    @Override // o2.t0
    public Map c() {
        return this.f249i.c();
    }

    @Override // a1.h0
    public int d() {
        return this.f246f;
    }

    @Override // o2.t0
    public void e() {
        this.f249i.e();
    }

    @Override // a1.h0
    public int f() {
        return this.f247g;
    }

    @Override // o2.t0
    public int getHeight() {
        return this.f249i.getHeight();
    }

    @Override // o2.t0
    public int getWidth() {
        return this.f249i.getWidth();
    }
}
