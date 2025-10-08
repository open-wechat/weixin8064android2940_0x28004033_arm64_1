package k32;

import android.content.Context;
import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes.dex */
public final class a0 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f285981d;

    public a0(Context context) {
        this.f285981d = context;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        if (g4Var.z()) {
            Context context = this.f285981d;
            g4Var.d(1, context.getResources().getColor(R.color.f36314a31), context.getString(R.string.a_6));
        }
    }
}
