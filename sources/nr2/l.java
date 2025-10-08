package nr2;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes14.dex */
public final class l implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f313467d;

    public l(v vVar) {
        this.f313467d = vVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        ((rd5.t0) rd5.t0.f344539d).B(new k(this.f313467d));
        f fVarA = y.f313530d.a().f313533b.a(this.f313467d.f313517i);
        return !kotlin.jvm.internal.o.b(Long.valueOf(fVarA.f313439a), Long.valueOf(fVarA.f313441c));
    }
}
