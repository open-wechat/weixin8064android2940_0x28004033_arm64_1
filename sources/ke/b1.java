package ke;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes8.dex */
public final class b1 {

    /* renamed from: a, reason: collision with root package name */
    public final long f288563a;

    /* renamed from: b, reason: collision with root package name */
    public final c1 f288564b = new c1();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f288565c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public boolean f288566d = true;

    /* renamed from: e, reason: collision with root package name */
    public int f288567e = -1;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f288568f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f288569g = new ArrayList();

    public b1(long j16) {
        this.f288563a = j16;
    }

    public final void a(int i16) {
        StringBuilder sb6 = new StringBuilder("runtimePtr:");
        long j16 = this.f288563a;
        sb6.append(j16);
        sb6.append(" firstEngine costTime: ");
        c1 c1Var = this.f288564b;
        sb6.append(c1Var.f288575b - c1Var.f288574a);
        m2.j("SkylineManager", sb6.toString(), null);
        HashMap map = this.f288565c;
        int size = map.size();
        if (size != 0) {
            long j17 = 0;
            for (c1 c1Var2 : map.values()) {
                j17 += c1Var2.f288575b - c1Var2.f288574a;
            }
            m2.j("SkylineManager", "runtimePtr:" + j16 + " otherEngine sum:" + j17 + " count:" + size + " avgTime: " + (j17 / size), null);
        }
    }
}
