package kb2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import g4.n0;
import g4.o1;
import g4.v2;

/* loaded from: classes3.dex */
public final class b implements n0 {

    /* renamed from: a */
    public final /* synthetic */ s f288097a;

    /* renamed from: b */
    public final /* synthetic */ ViewGroup f288098b;

    /* renamed from: c */
    public final /* synthetic */ int f288099c;

    public b(s sVar, ViewGroup viewGroup, int i16) {
        this.f288097a = sVar;
        this.f288098b = viewGroup;
        this.f288099c = i16;
    }

    @Override // g4.n0
    public final v2 a(View v16, v2 insets) {
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(insets, "insets");
        if (!this.f288097a.v0()) {
            ViewGroup viewGroup = this.f288098b;
            int iC = nk.c(viewGroup.getContext());
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = this.f288099c + iC;
            m2.j("FinderLiveMicIntercomBo", "onApplyWindowInsets navigationHeight: " + iC, null);
        }
        return o1.i(v16, insets);
    }
}
