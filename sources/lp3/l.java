package lp3;

import com.tencent.mm.app.x2;

/* loaded from: classes10.dex */
public class l implements x2 {

    /* renamed from: a */
    public final /* synthetic */ n f299125a;

    public l(n nVar) {
        this.f299125a = nVar;
    }

    @Override // com.tencent.mm.app.x2
    public void a(String str) {
        d(-1, 0L, 0L, false);
    }

    @Override // com.tencent.mm.app.x2
    public void b(int i16, String str) {
        d(0, 0L, 0L, true);
    }

    @Override // com.tencent.mm.app.x2
    public void c(String str, int i16, long j16, long j17) {
        d(i16, j16, j17, false);
        boolean z16 = this.f299125a.f299129a;
    }

    public final void d(int i16, long j16, long j17, boolean z16) {
        if (i16 >= 0 && i16 < 100 && !z16) {
            m mVar = n.f299127f;
            if (mVar != null) {
                mVar.a(i16, j16, j17, z16);
                return;
            }
            return;
        }
        m mVar2 = n.f299127f;
        if (mVar2 != null) {
            mVar2.a(i16, j16, j17, z16);
            n.f299127f = null;
        }
        this.f299125a.f299129a = false;
    }
}
