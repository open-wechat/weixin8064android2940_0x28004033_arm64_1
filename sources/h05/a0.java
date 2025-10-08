package h05;

import androidx.lifecycle.k0;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.ui.contact.address.MvvmAddressUIFragment;
import java.util.regex.Pattern;

/* loaded from: classes7.dex */
public final class a0 implements k0 {

    /* renamed from: d */
    public final /* synthetic */ MvvmAddressUIFragment f257274d;

    public a0(MvvmAddressUIFragment mvvmAddressUIFragment) {
        this.f257274d = mvvmAddressUIFragment;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        qb3.o oVar = (qb3.o) obj;
        if ((oVar != null ? oVar.f335231a : null) == qb3.p.f335235f) {
            int i16 = MvvmAddressUIFragment.S;
            MvvmAddressUIFragment mvvmAddressUIFragment = this.f257274d;
            ((d0) ((oh5.n) mvvmAddressUIFragment.f193666o).getValue()).a();
            z zVar = new z(mvvmAddressUIFragment);
            Pattern pattern = ah0.v.f3296a;
            x3.i(zVar, 100L);
            mvvmAddressUIFragment.e0().f143245u.removeObserver(this);
        }
    }
}
