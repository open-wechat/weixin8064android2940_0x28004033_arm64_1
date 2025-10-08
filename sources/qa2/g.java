package qa2;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.i1;
import kotlin.jvm.internal.h0;
import tw4.g4;
import tw4.o4;

/* loaded from: classes.dex */
public final class g implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f334064d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f334065e;

    public g(h0 h0Var, int i16, Context context) {
        this.f334064d = h0Var;
        this.f334065e = context;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        i1 i1Var = (i1) this.f334064d.f292782d;
        if (i1Var != null) {
            i1Var.o(null);
        }
        g4Var.clear();
        Context context = this.f334065e;
        g4Var.d(0, context.getResources().getColor(R.color.f36152wd), context.getResources().getString(R.string.d6u));
    }
}
