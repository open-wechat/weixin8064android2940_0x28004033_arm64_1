package b32;

import android.content.Context;
import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes.dex */
public final class n implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f11584d;

    public n(int i16, Context context) {
        this.f11584d = context;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        if (g4Var.z()) {
            Context context = this.f11584d;
            g4Var.d(1, context.getColor(R.color.Red_100), context.getResources().getString(R.string.mag));
        }
    }
}
