package ao0;

import com.tencent.maas.model.time.MJTime;

/* loaded from: classes6.dex */
public final class w extends MJTime {

    /* renamed from: d, reason: collision with root package name */
    public final long f8229d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(long j16, MJTime time) {
        super(time.getFlicks());
        kotlin.jvm.internal.o.g(time, "time");
        this.f8229d = j16;
    }

    public Object clone() {
        return super.clone();
    }
}
