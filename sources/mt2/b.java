package mt2;

import di5.q;
import ft2.l1;
import java.util.LinkedList;
import oh5.f0;

/* loaded from: classes10.dex */
public final class b implements l1 {

    /* renamed from: d, reason: collision with root package name */
    public long f306557d = System.currentTimeMillis();

    /* renamed from: e, reason: collision with root package name */
    public q f306558e;

    @Override // ft2.l1
    public void p5(LinkedList linkedList, long j16, boolean z16) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j17 = this.f306557d;
        long j18 = jCurrentTimeMillis - j17;
        f0 f0Var = null;
        if (!(j17 == j16)) {
            linkedList = null;
        }
        if (linkedList != null) {
            q qVar = this.f306558e;
            if (qVar != null) {
                qVar.invoke(Boolean.TRUE, linkedList, Long.valueOf(j18));
                f0Var = f0.f319900a;
            }
            if (f0Var != null) {
                return;
            }
        }
        q qVar2 = this.f306558e;
        if (qVar2 != null) {
            qVar2.invoke(Boolean.FALSE, new LinkedList(), Long.valueOf(j18));
        }
    }
}
