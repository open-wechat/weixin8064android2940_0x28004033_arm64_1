package ul4;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import org.chromium.net.NetError;

/* loaded from: classes13.dex */
public class p implements d4 {

    /* renamed from: d */
    public final /* synthetic */ u f374098d;

    public p(u uVar) {
        this.f374098d = uVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        c cVar;
        u uVar = this.f374098d;
        RecyclerView recyclerViewI = uVar.i();
        c cVar2 = uVar.f374127x;
        boolean z16 = cVar2 != null && cVar2.f374066c < ((float) uVar.k(recyclerViewI));
        c cVar3 = uVar.f374127x;
        boolean z17 = cVar3 != null && cVar3.f374066c > ((float) uVar.j());
        if (!u.M || recyclerViewI == null || (cVar = uVar.f374127x) == null || cVar.a() != 1 || (!z16 && !z17)) {
            e4 e4Var = uVar.f374128y;
            if (e4Var != null) {
                e4Var.d();
            }
        } else if (z16 && recyclerViewI.canScrollVertically(-1)) {
            if (uVar.f374127x.f374064a == 3) {
                uVar.b();
            }
            uVar.K(false);
            uVar.n();
            uVar.p();
            recyclerViewI.smoothScrollBy(0, NetError.ERR_INVALID_URL);
        } else if (z17 && recyclerViewI.canScrollVertically(1)) {
            uVar.K(false);
            uVar.n();
            uVar.p();
            recyclerViewI.smoothScrollBy(0, 300);
        }
        return true;
    }
}
