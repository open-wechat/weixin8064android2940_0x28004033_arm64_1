package ng1;

import android.os.SystemClock;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.modelbase.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;

/* loaded from: classes14.dex */
public class j implements v0 {

    /* renamed from: m */
    public s f311106m;

    /* renamed from: n */
    public u0 f311107n;

    /* renamed from: d */
    public final Object f311100d = new Object();

    /* renamed from: e */
    public final Random f311101e = new Random();

    /* renamed from: f */
    public boolean f311102f = false;

    /* renamed from: g */
    public boolean f311103g = false;

    /* renamed from: h */
    public final List f311104h = new LinkedList();

    /* renamed from: i */
    public final HashSet f311105i = new HashSet();

    /* renamed from: o */
    public boolean f311108o = false;

    /* renamed from: p */
    public int f311109p = 0;

    public static String c(Random random) {
        StringBuilder sb6 = new StringBuilder("");
        boolean z16 = x8.f182599a;
        sb6.append(SystemClock.elapsedRealtime());
        sb6.append(random.nextDouble());
        return rj.k.g(sb6.toString().getBytes());
    }

    @Override // com.tencent.mm.modelbase.v0
    public void S(long j16, long j17, n1 n1Var) {
    }

    public void a() {
        m2.j("MicroMsg.BakPCServer", "cancel", null);
        this.f311103g = true;
        hg1.i.V(5, this.f311107n);
        this.f311106m = null;
        this.f311108o = false;
        synchronized (this.f311100d) {
            this.f311100d.notifyAll();
        }
    }

    public final void b() {
        if (!this.f311108o || this.f311103g) {
            return;
        }
        synchronized (this.f311100d) {
            if (this.f311105i.isEmpty()) {
                a.h().k().f311128q = 4;
                a.h().k().f311129r = 3;
                hg1.i.V(5, this.f311107n);
                new og1.b(5).P();
                a.h().j().f311094d++;
                s sVar = this.f311106m;
                if (sVar != null) {
                    sVar.x4();
                } else {
                    m2.j("MicroMsg.BakPCServer", "operatorCallback is null", null);
                }
                a();
                m2.j("MicroMsg.BakPCServer", "send backup finish cmd", null);
            }
        }
    }
}
