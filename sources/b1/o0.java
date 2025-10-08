package b1;

import java.util.List;
import java.util.Map;

/* loaded from: classes12.dex */
public final class o0 implements l0, o2.t0 {

    /* renamed from: a, reason: collision with root package name */
    public final w1 f10758a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10759b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f10760c;

    /* renamed from: d, reason: collision with root package name */
    public final float f10761d;

    /* renamed from: e, reason: collision with root package name */
    public final List f10762e;

    /* renamed from: f, reason: collision with root package name */
    public final int f10763f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ o2.t0 f10764g;

    public o0(w1 w1Var, int i16, boolean z16, float f16, o2.t0 measureResult, List visibleItemsInfo, int i17, int i18, int i19, boolean z17, x0.y1 orientation, int i26) {
        kotlin.jvm.internal.o.g(measureResult, "measureResult");
        kotlin.jvm.internal.o.g(visibleItemsInfo, "visibleItemsInfo");
        kotlin.jvm.internal.o.g(orientation, "orientation");
        this.f10758a = w1Var;
        this.f10759b = i16;
        this.f10760c = z16;
        this.f10761d = f16;
        this.f10762e = visibleItemsInfo;
        this.f10763f = i19;
        this.f10764g = measureResult;
    }

    @Override // b1.l0
    public int a() {
        return this.f10763f;
    }

    @Override // b1.l0
    public List b() {
        return this.f10762e;
    }

    @Override // o2.t0
    public Map c() {
        return this.f10764g.c();
    }

    @Override // o2.t0
    public void e() {
        this.f10764g.e();
    }

    @Override // o2.t0
    public int getHeight() {
        return this.f10764g.getHeight();
    }

    @Override // o2.t0
    public int getWidth() {
        return this.f10764g.getWidth();
    }
}
