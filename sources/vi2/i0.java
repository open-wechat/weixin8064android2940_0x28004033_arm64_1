package vi2;

import android.content.res.Resources;
import android.widget.TextView;
import sf2.p6;

/* loaded from: classes2.dex */
public final class i0 implements r55.p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u0 f382273a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r55.t f382274b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TextView f382275c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f382276d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p6 f382277e;

    public i0(u0 u0Var, r55.t tVar, TextView textView, int i16, p6 p6Var) {
        this.f382273a = u0Var;
        this.f382274b = tVar;
        this.f382275c = textView;
        this.f382276d = i16;
        this.f382277e = p6Var;
    }

    @Override // r55.p
    public final void a(CharSequence charSequence) throws Resources.NotFoundException {
        String string = charSequence.toString();
        u0 u0Var = this.f382273a;
        u0Var.D = string;
        r55.t tVar = this.f382274b;
        Object first = tVar.c().first;
        kotlin.jvm.internal.o.f(first, "first");
        u0Var.E = ((Number) first).intValue();
        Object second = tVar.c().second;
        kotlin.jvm.internal.o.f(second, "second");
        u0Var.F = ((Number) second).intValue();
        com.tencent.mm.plugin.finder.assist.n0 n0VarF3 = u0Var.F3(u0Var.E, u0Var.F);
        if (n0VarF3 != null) {
            int i16 = u0Var.E;
            int i17 = n0VarF3.f96927b;
            int i18 = n0VarF3.f96926a;
            if (i18 != i16 || i17 != u0Var.F) {
                tVar.i(i18, i17);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.PostEditUIC", "[onTextSelected] select at", null);
                return;
            }
        }
        int[] iArr = new int[2];
        TextView textView = this.f382275c;
        textView.getLocationInWindow(iArr);
        u0Var.I = r55.u.c(textView, r55.u.d(textView, u0Var.E)) + iArr[1] + this.f382276d;
        u0Var.E3(this.f382277e == p6.f355523e ? u0Var.K : u0Var.f382394J);
        charSequence.toString();
        int i19 = u0Var.E;
        int i26 = u0Var.F;
        int i27 = u0Var.I;
    }
}
