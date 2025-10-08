package sb2;

import android.view.ViewGroup;
import android.view.ViewParent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderLiveFoldTextView;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes3.dex */
public final class h {
    public h(kotlin.jvm.internal.i iVar) {
    }

    public final void a(CharSequence content, FinderLiveFoldTextView contentTv, int i16, int i17, boolean z16, od2.b2 holder) {
        kotlin.jvm.internal.o.g(content, "content");
        kotlin.jvm.internal.o.g(contentTv, "contentTv");
        kotlin.jvm.internal.o.g(holder, "holder");
        h hVar = k.f354506i;
        di5.s sVar = i16 > 0 ? e.f354466d : g.f354488d;
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        ViewParent parent = contentTv.getParent();
        kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        h0Var.f292782d = (ViewGroup) parent;
        contentTv.setTextSize(i17);
        contentTv.setVisibility(0);
        sVar.v(contentTv, content, 1, Integer.valueOf(i16), Boolean.valueOf(z16));
        kotlinx.coroutines.x0 x0Var = holder.f20430d;
        if (x0Var != null) {
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.l.d(x0Var, kotlinx.coroutines.internal.b0.f293133a, null, new c(contentTv, content, h0Var, sVar, i16, z16, null), 2, null);
        }
    }

    public final String b() {
        String string = a3.f181960a.getResources().getString(R.string.d4h);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }
}
