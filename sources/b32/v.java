package b32;

import android.content.Context;
import android.text.SpannableString;
import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes2.dex */
public final class v implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f11658d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f11659e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f11660f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f11661g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f11662h;

    public v(Context context, com.tencent.mm.ui.widget.dialog.i1 i1Var, int i16, kotlin.jvm.internal.h0 h0Var, kotlin.jvm.internal.h0 h0Var2) {
        this.f11658d = context;
        this.f11659e = i1Var;
        this.f11660f = i16;
        this.f11661g = h0Var;
        this.f11662h = h0Var2;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        g4Var.clear();
        int i16 = this.f11660f;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        CharSequence charSequence = (CharSequence) this.f11661g.f292782d;
        ((w90.e) xVar).getClass();
        Context context = this.f11658d;
        SpannableString spannableStringI = com.tencent.mm.pluginsdk.ui.span.a0.i(context, charSequence);
        String str = (String) this.f11662h.f292782d;
        g4Var.q(i16, spannableStringI, context.getResources().getString(R.string.f47224ne3), 0, 0);
        s sVar = new s(context, str);
        com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f11659e;
        i1Var.D = sVar;
        i1Var.E = new t(spannableStringI, context);
    }
}
