package r54;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes3.dex */
public final class q0 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f342580d;

    public q0(Context context) {
        this.f342580d = context;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        Resources resources;
        Context context = this.f342580d;
        g4Var.f(R.id.jgi, (context == null || (resources = context.getResources()) == null) ? null : resources.getString(R.string.f49109jv2));
    }
}
