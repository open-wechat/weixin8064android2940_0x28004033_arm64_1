package cq2;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class n1 implements d4 {

    /* renamed from: d */
    public final /* synthetic */ int f205342d;

    /* renamed from: e */
    public final /* synthetic */ fq2.c f205343e;

    /* renamed from: f */
    public final /* synthetic */ p1 f205344f;

    public n1(p1 p1Var, int i16, fq2.c cVar) {
        this.f205344f = p1Var;
        this.f205342d = i16;
        this.f205343e = cVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        m2.j("MicroMsg.SoterAuthMgrImp", "timeout: %s", Integer.valueOf(this.f205342d));
        this.f205344f.f205266d.cancel();
        this.f205343e.a(2000, -1, -1, -1);
        return false;
    }
}
