package b32;

import android.content.Context;
import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes2.dex */
public final class u implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f11649d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f11650e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f11651f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f11652g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f11653h;

    public u(Context context, com.tencent.mm.ui.widget.dialog.i1 i1Var, int i16, String str, kotlin.jvm.internal.h0 h0Var) {
        this.f11649d = context;
        this.f11650e = i1Var;
        this.f11651f = i16;
        this.f11652g = str;
        this.f11653h = h0Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        g4Var.clear();
        int i16 = this.f11651f;
        String str = this.f11652g;
        String str2 = (String) this.f11653h.f292782d;
        Context context = this.f11649d;
        g4Var.q(i16, str, context.getResources().getString(R.string.f47224ne3), 0, 0);
        s sVar = new s(context, str2);
        com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f11650e;
        i1Var.D = sVar;
        i1Var.E = new t(str, context);
    }
}
