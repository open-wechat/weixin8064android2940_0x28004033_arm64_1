package p62;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class db implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gb f324702d;

    public db(gb gbVar) {
        this.f324702d = gbVar;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        if (g4Var.z()) {
            gb gbVar = this.f324702d;
            g4Var.d(4, gbVar.getActivity().getResources().getColor(R.color.f35373ac), gbVar.getActivity().getResources().getString(R.string.f47617e22));
        }
    }
}
