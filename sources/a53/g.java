package a53;

import android.content.res.Resources;
import tw4.g4;
import tw4.o4;

/* loaded from: classes3.dex */
public final class g implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f1235d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l43.k f1236e;

    public g(k kVar, l43.k kVar2) {
        this.f1235d = kVar;
        this.f1236e = kVar2;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) throws Resources.NotFoundException {
        g4Var.clear();
        l43.k kVar = this.f1236e;
        k kVar2 = this.f1235d;
        k.K3(kVar2, g4Var, kVar2.N3(kVar));
    }
}
