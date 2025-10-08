package r22;

import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes2.dex */
public final class i implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f341527d;

    public i(t tVar) {
        this.f341527d = tVar;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        if (g4Var.z()) {
            t tVar = this.f341527d;
            g4Var.d(10001, tVar.getResources().getColor(R.color.f35373ac), tVar.getResources().getString(R.string.f47219cn4));
        }
    }
}
