package i52;

import android.content.Context;
import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes.dex */
public final class f implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f267062d;

    public f(Context context) {
        this.f267062d = context;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        g4Var.clear();
        Context context = this.f267062d;
        g4Var.j(20011, context.getResources().getString(R.string.i89), R.raw.icons_outlined_download, context.getResources().getColor(R.color.FG_0, null), false);
    }
}
