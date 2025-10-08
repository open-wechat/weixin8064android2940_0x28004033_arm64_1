package ag1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public class d0 implements hg1.e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c0 f3006a;

    public d0(c0 c0Var) {
        this.f3006a = c0Var;
    }

    public void a(boolean z16, String str, int i16, int i17) {
        long j16 = i16;
        this.f3006a.f2989a.f3070l += j16;
        hg1.i.f261357p.f261425d += j16;
        r rVar = s.f3056r;
        rVar.f3055k.addAndGet(-j16);
        rVar.f3050f.c();
        m2.j("MicroMsg.BackupFlowQueue", "releaseCacheSize [%d]", Long.valueOf(rVar.f3055k.get()));
    }
}
