package c75;

import android.view.View;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.sdk.platformtools.m2;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.r3;

/* loaded from: classes2.dex */
public abstract class r0 extends h3 {

    /* renamed from: d */
    public kotlinx.coroutines.x0 f20430d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(View view) {
        super(view);
        kotlin.jvm.internal.o.g(view, "view");
    }

    public void h() {
        kotlinx.coroutines.x0 x0Var = this.f20430d;
        if (x0Var != null) {
            kotlinx.coroutines.y0.c(x0Var, null);
        }
        Object objA = r3.a(null, 1, null);
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        this.f20430d = kotlinx.coroutines.y0.a(((b3) objA).plus(kotlinx.coroutines.internal.b0.f293133a).plus(new kotlinx.coroutines.w0("ScopeViewHolder")));
    }

    public final View i(int i16) {
        View viewFindViewById = this.itemView.findViewById(i16);
        if (!(viewFindViewById instanceof View)) {
            viewFindViewById = null;
        }
        if (viewFindViewById == null) {
            m2.s("SimpleViewHolder", "getViewOrNull: " + i16 + " is null", null);
        }
        return viewFindViewById;
    }
}
