package j01;

import java.util.List;
import tw4.g4;
import tw4.o4;

/* loaded from: classes9.dex */
public final class e implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f275268d;

    public e(List list) {
        this.f275268d = list;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        if (g4Var.size() == 0) {
            for (i iVar : this.f275268d) {
                g4Var.a(iVar.f275277d, iVar.f275278e);
            }
        }
    }
}
