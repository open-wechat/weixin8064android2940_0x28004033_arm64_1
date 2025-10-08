package sm1;

import java.util.List;
import tw4.g4;
import tw4.o4;
import wq4.fr;

/* loaded from: classes4.dex */
public final class d0 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f357335d;

    public d0(List list) {
        this.f357335d = list;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        int i16 = 0;
        for (Object obj : this.f357335d) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            g4Var.add(0, i16, 1, ((fr) obj).f399314d);
            i16 = i17;
        }
    }
}
