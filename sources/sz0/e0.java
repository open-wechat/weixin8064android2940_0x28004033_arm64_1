package sz0;

import java.util.HashMap;
import java.util.Iterator;
import tw4.g4;
import tw4.o4;

/* loaded from: classes6.dex */
public class e0 implements o4 {

    /* renamed from: d */
    public final /* synthetic */ HashMap f359724d;

    public e0(i0 i0Var, HashMap map) {
        this.f359724d = map;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        Iterator it = this.f359724d.keySet().iterator();
        while (it.hasNext()) {
            g4Var.add((String) it.next());
        }
    }
}
