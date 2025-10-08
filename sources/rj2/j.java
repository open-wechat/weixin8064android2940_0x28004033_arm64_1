package rj2;

import android.content.Context;
import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes.dex */
public final class j implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f346580d;

    public j(Context context) {
        this.f346580d = context;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        if (g4Var.z()) {
            g4Var.f(1, is4.a.r(this.f346580d, R.string.f46378u4));
            g4Var.a(2, R.string.f46386uc);
        }
    }
}
