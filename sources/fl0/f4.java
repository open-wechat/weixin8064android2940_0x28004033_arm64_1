package fl0;

import com.tencent.mm.matrix.battery.ProcessTracker$ProcessCallStats;

/* loaded from: classes10.dex */
public final class f4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f231057d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f231058e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f4(long j16, long j17) {
        super(1);
        this.f231057d = j16;
        this.f231058e = j17;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        long j16 = ((ProcessTracker$ProcessCallStats) obj).f64688i;
        return Boolean.valueOf(this.f231057d <= j16 && j16 <= this.f231058e);
    }
}
