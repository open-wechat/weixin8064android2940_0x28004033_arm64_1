package ap2;

import android.view.View;
import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes6.dex */
public final class b implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f8490d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f8491e;

    public b(w wVar, View view) {
        this.f8490d = wVar;
        this.f8491e = view;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        w wVar = this.f8490d;
        int i16 = wVar.f8570i;
        View view = this.f8491e;
        g4Var.f(i16, view.getContext().getString(R.string.ejt));
        g4Var.f(wVar.f8571m, view.getContext().getString(R.string.ejr));
    }
}
