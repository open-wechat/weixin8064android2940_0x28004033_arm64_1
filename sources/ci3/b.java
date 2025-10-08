package ci3;

import android.content.Context;
import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes3.dex */
public class b implements o4 {

    /* renamed from: d */
    public final /* synthetic */ Context f23903d;

    public b(g gVar, Context context) {
        this.f23903d = context;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        Context context = this.f23903d;
        g4Var.f(0, context.getResources().getString(R.string.i29));
        g4Var.f(1, context.getResources().getString(R.string.hjg));
        g4Var.f(2, context.getResources().getString(R.string.i89));
    }
}
