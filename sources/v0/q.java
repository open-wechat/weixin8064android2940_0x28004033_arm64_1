package v0;

import j1.d5;
import j1.r4;

/* loaded from: classes12.dex */
public final class q implements d5 {

    /* renamed from: d, reason: collision with root package name */
    public final v2 f377581d;

    /* renamed from: e, reason: collision with root package name */
    public final j1.u2 f377582e;

    /* renamed from: f, reason: collision with root package name */
    public v f377583f;

    /* renamed from: g, reason: collision with root package name */
    public long f377584g;

    /* renamed from: h, reason: collision with root package name */
    public long f377585h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f377586i;

    public q(v2 typeConverter, Object obj, v vVar, long j16, long j17, boolean z16) {
        kotlin.jvm.internal.o.g(typeConverter, "typeConverter");
        this.f377581d = typeConverter;
        this.f377582e = r4.c(obj, null, 2, null);
        this.f377583f = vVar != null ? w.a(vVar) : r.c(typeConverter, obj);
        this.f377584g = j16;
        this.f377585h = j17;
        this.f377586i = z16;
    }

    @Override // j1.d5
    public Object getValue() {
        return this.f377582e.getValue();
    }

    public String toString() {
        return "AnimationState(value=" + getValue() + ", velocity=" + ((w2) this.f377581d).f377645b.invoke(this.f377583f) + ", isRunning=" + this.f377586i + ", lastFrameTimeNanos=" + this.f377584g + ", finishedTimeNanos=" + this.f377585h + ')';
    }

    public /* synthetic */ q(v2 v2Var, Object obj, v vVar, long j16, long j17, boolean z16, int i16, kotlin.jvm.internal.i iVar) {
        this(v2Var, obj, (i16 & 4) != 0 ? null : vVar, (i16 & 8) != 0 ? Long.MIN_VALUE : j16, (i16 & 16) != 0 ? Long.MIN_VALUE : j17, (i16 & 32) != 0 ? false : z16);
    }
}
