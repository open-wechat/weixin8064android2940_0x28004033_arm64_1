package wp1;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import org.chromium.net.NetError;

/* loaded from: classes13.dex */
public class n implements d4 {

    /* renamed from: d */
    public final /* synthetic */ s f394192d;

    public n(s sVar) {
        this.f394192d = sVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        c cVar;
        s sVar = this.f394192d;
        RecyclerView recyclerViewI = sVar.i();
        c cVar2 = sVar.f394221x;
        boolean z16 = cVar2 != null && cVar2.f394166c < ((float) sVar.k(recyclerViewI));
        c cVar3 = sVar.f394221x;
        boolean z17 = cVar3 != null && cVar3.f394166c > ((float) sVar.j());
        if (!s.K || recyclerViewI == null || (cVar = sVar.f394221x) == null || cVar.a() != 1 || (!z16 && !z17)) {
            e4 e4Var = sVar.f394222y;
            if (e4Var != null) {
                e4Var.d();
            }
        } else if (z16 && recyclerViewI.canScrollVertically(-1)) {
            if (sVar.f394221x.f394164a == 3) {
                sVar.b();
            }
            sVar.G(false);
            sVar.n();
            sVar.p();
            recyclerViewI.smoothScrollBy(0, NetError.ERR_INVALID_URL);
        } else if (z17 && recyclerViewI.canScrollVertically(1)) {
            sVar.G(false);
            sVar.n();
            sVar.p();
            recyclerViewI.smoothScrollBy(0, 300);
        }
        return true;
    }
}
