package dy2;

import com.tencent.mm.plugin.wallet_core.utils.y1;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import tw4.g4;
import tw4.o4;
import wq4.da4;

/* loaded from: classes4.dex */
public class e implements o4 {

    /* renamed from: d */
    public final /* synthetic */ g f217011d;

    public e(g gVar) {
        this.f217011d = gVar;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        Iterator it = this.f217011d.f217014e.f410744d.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            da4 da4Var = (da4) it.next();
            if (!x8.K0(da4Var.f397248d)) {
                if (x8.K0(da4Var.f397249e)) {
                    g4Var.f(i16, da4Var.f397248d);
                } else {
                    g4Var.d(i16, y1.b(da4Var.f397249e, true), da4Var.f397248d);
                }
                i16++;
            }
        }
    }
}
