package t42;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class e implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f360861d;

    public e(Context context) {
        this.f360861d = context;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        if (g4Var.z()) {
            Context context = this.f360861d;
            g4Var.d(2000, context.getResources().getColor(R.color.f35373ac), context.getResources().getString(R.string.cji));
        }
    }
}
