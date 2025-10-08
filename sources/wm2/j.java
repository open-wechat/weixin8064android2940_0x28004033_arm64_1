package wm2;

import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes2.dex */
public final class j implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f393606d;

    public j(n nVar) {
        this.f393606d = nVar;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        if (g4Var.z()) {
            n nVar = this.f393606d;
            g4Var.d(4, nVar.f393626d.getResources().getColor(R.color.f35552f5), nVar.f393626d.getResources().getString(R.string.cjn));
            String strE = np2.c.e(nVar.f393626d);
            im2.m mVar = im2.m.f271005a;
            String string = mVar.c(strE) ? mVar.b(strE) ? nVar.f393626d.getResources().getString(R.string.ewe) : mVar.a(strE) ? nVar.f393626d.getResources().getString(R.string.ewd) : nVar.f393626d.getResources().getString(R.string.f47277li0) : (mVar.b(strE) && mVar.a(strE)) ? nVar.f393626d.getResources().getString(R.string.ert) : mVar.b(strE) ? nVar.f393626d.getResources().getString(R.string.ew8) : mVar.a(strE) ? nVar.f393626d.getResources().getString(R.string.e1r) : nVar.f393626d.getResources().getString(R.string.f47279li2);
            kotlin.jvm.internal.o.d(string);
            g4Var.d(5, nVar.f393626d.getResources().getColor(R.color.f35552f5), string);
        }
    }
}
