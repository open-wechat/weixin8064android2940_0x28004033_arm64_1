package m83;

import java.util.HashSet;
import tw4.g4;
import tw4.o4;

/* loaded from: classes3.dex */
public final class j0 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0 f303445d;

    public j0(l0 l0Var) {
        this.f303445d = l0Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        HashSet<j> hashSet;
        k kVar = this.f303445d.f303473c;
        if (kVar == null || (hashSet = kVar.f303457b) == null) {
            return;
        }
        for (j jVar : hashSet) {
            g4Var.d(jVar.f303444b, -1, jVar.f303443a);
        }
    }
}
