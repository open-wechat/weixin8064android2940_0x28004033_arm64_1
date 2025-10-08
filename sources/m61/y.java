package m61;

import java.util.ArrayList;
import tw4.g4;
import tw4.o4;

/* loaded from: classes6.dex */
public final class y implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f302846d;

    public y(ArrayList arrayList) {
        this.f302846d = arrayList;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        ArrayList arrayList = this.f302846d;
        int size = arrayList.size();
        for (int i16 = 0; i16 < size; i16++) {
            g4Var.getItem(i16).setTitle((CharSequence) arrayList.get(i16));
        }
    }
}
