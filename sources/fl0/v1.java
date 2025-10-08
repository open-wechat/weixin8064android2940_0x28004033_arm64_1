package fl0;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public final class v1 {

    /* renamed from: a, reason: collision with root package name */
    public final int f231209a;

    /* renamed from: b, reason: collision with root package name */
    public final long f231210b = System.currentTimeMillis();

    /* renamed from: c, reason: collision with root package name */
    public final List f231211c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public long f231212d;

    public v1(int i16) {
        this.f231209a = i16;
    }

    public final float a(long j16) {
        float f16 = this.f231212d * 10 * 100.0f;
        long j17 = j16 - this.f231210b;
        if (j17 < 1) {
            j17 = 1;
        }
        return f16 / j17;
    }
}
