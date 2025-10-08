package tb4;

import android.os.Bundle;

/* loaded from: classes13.dex */
public final class z0 implements xb4.e {

    /* renamed from: a */
    public final /* synthetic */ c1 f363373a;

    public z0(c1 c1Var) {
        this.f363373a = c1Var;
    }

    @Override // xb4.e
    public void a(long j16, long j17, boolean z16) {
        long j18;
        jb4.b bVar;
        ra5.y yVar;
        jb4.b bVar2;
        c1 c1Var = this.f363373a;
        if (c1Var.f363054q != j16) {
            c1Var.f363054q = j16;
            c1Var.f363055r = j17;
            j18 = j16;
        } else {
            c1Var.f363054q = j16;
            c1Var.f363055r = j17;
            j18 = j17;
        }
        ui3.y yVar2 = ui3.y.f373210d2;
        Bundle bundle = new Bundle();
        bundle.putLong("EDIT_CROP_VLOG_LENGTH_START_TIME_LONG", c1Var.f363054q);
        bundle.putLong("EDIT_CROP_VLOG_LENGTH_END_TIME_LONG", c1Var.f363055r);
        c1Var.f363045e.l(yVar2, bundle);
        if (!z16) {
            r0 r0Var = c1Var.f363056s;
            if (r0Var != null && (bVar = ((i1) r0Var).f363133a.f363228s) != null && (yVar = bVar.f279041c) != null) {
                yVar.b(0L, 0L);
            }
            c0 c0Var = c1Var.f363046f;
            if (c0Var != null) {
                c0Var.pause();
            }
            c0 c0Var2 = c1Var.f363046f;
            if (c0Var2 != null) {
                c0.b(c0Var2, j18, null, 2, null);
                return;
            }
            return;
        }
        r0 r0Var2 = c1Var.f363056s;
        if (r0Var2 != null && (bVar2 = ((i1) r0Var2).f363133a.f363228s) != null) {
            bVar2.f279042d = j16;
            bVar2.f279043e = j17;
            ra5.y yVar3 = bVar2.f279041c;
            if (yVar3 != null) {
                yVar3.b(j16, j17);
            }
        }
        c0 c0Var3 = c1Var.f363046f;
        if (c0Var3 != null) {
            c0.b(c0Var3, c1Var.f363054q, null, 2, null);
        }
        c0 c0Var4 = c1Var.f363046f;
        if (c0Var4 != null) {
            c0Var4.resume();
        }
    }
}
