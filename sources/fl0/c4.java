package fl0;

import com.tencent.mm.matrix.battery.ProcessTracker$ProcessCallStats;

/* loaded from: classes10.dex */
public final class c4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f231033d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c4(long j16, int i16) {
        super(1);
        this.f231033d = j16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        long j16 = this.f231033d;
        long j17 = j16 - 600000;
        long j18 = ((ProcessTracker$ProcessCallStats) obj).f64688i;
        return Boolean.valueOf(j17 <= j18 && j18 <= j16);
    }
}
