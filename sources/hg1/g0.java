package hg1;

import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes14.dex */
public class g0 extends i {

    /* renamed from: u, reason: collision with root package name */
    public final qg1.c0 f261346u;

    /* renamed from: v, reason: collision with root package name */
    public final qg1.d0 f261347v;

    /* renamed from: w, reason: collision with root package name */
    public final u0 f261348w;

    public g0(String str, long j16, long j17, String str2, String str3, u0 u0Var) {
        qg1.c0 c0Var = new qg1.c0();
        this.f261346u = c0Var;
        this.f261347v = new qg1.d0();
        m2.j("MicroMsg.BackupDataTagScene", "init DataTag, BakChatName:%s, startTime:%d, endTime:%d", str, Long.valueOf(j16), Long.valueOf(j17));
        c0Var.f336733d = str;
        c0Var.f336734e = j16;
        c0Var.f336735f = j17;
        c0Var.f336736g = str2;
        c0Var.f336737h = str3;
        this.f261348w = u0Var;
    }

    @Override // hg1.i
    public boolean P() {
        boolean z16;
        try {
            byte[] byteArray = this.f261346u.toByteArray();
            ConcurrentHashMap concurrentHashMap = i.f261351g;
            synchronized (concurrentHashMap) {
                int i16 = i.f261360s;
                i.f261360s = i16 + 1;
                this.f261362d = i16;
                dg1.f.a(byteArray, i16, (short) 15, this.f261363e, i.f261355n);
                e eVar = i.f261354m;
                if (eVar != null) {
                    eVar.b(this.f261362d, this.f261363e.value, 15);
                }
                concurrentHashMap.put(Integer.valueOf(this.f261362d), this);
            }
            z16 = true;
        } catch (Exception e16) {
            z16 = false;
            m2.n("MicroMsg.BackupBaseScene", e16, "req to buf fail: " + e16.toString(), new Object[0]);
        }
        if (!z16) {
            qg1.d0 d0Var = this.f261347v;
            qg1.c0 c0Var = this.f261346u;
            d0Var.f336740d = c0Var.f336733d;
            d0Var.f336741e = c0Var.f336734e;
            d0Var.f336742f = c0Var.f336735f;
            d0Var.f336743g = c0Var.f336736g;
            this.f261348w.onSceneEnd(1, -2, "doScene failed", this);
        }
        return z16;
    }

    @Override // hg1.i
    public com.tencent.mm.protobuf.f R() {
        return this.f261346u;
    }

    @Override // hg1.i
    public com.tencent.mm.protobuf.f S() {
        return this.f261347v;
    }

    @Override // hg1.i
    public void U(int i16) {
        N(0, 0, oa.b.SUCCESS);
        this.f261348w.onSceneEnd(0, 0, "", this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 15;
    }
}
