package vm;

import android.view.View;
import com.tencent.mm.ui.widget.dialog.i1;
import tw4.g4;
import tw4.o4;

/* loaded from: classes7.dex */
public class d implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f384575d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f384576e;

    public d(i1 i1Var, View view) {
        this.f384575d = i1Var;
        this.f384576e = view;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        g4Var.clear();
        i1 i1Var = this.f384575d;
        i1Var.o(null);
        i1Var.o(this.f384576e);
    }
}
