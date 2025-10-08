package we2;

import android.content.Context;
import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes2.dex */
public final class x implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f391448d;

    public x(Context context) {
        this.f391448d = context;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        g4Var.o(1, this.f391448d.getResources().getString(R.string.lsy), "");
    }
}
