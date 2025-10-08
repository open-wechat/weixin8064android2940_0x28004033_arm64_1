package hr0;

import android.view.View;
import android.widget.RadioGroup;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.sidebar.SideBarItemView;
import js0.m7;
import js0.y6;

/* loaded from: classes6.dex */
public final class y0 implements RadioGroup.OnCheckedChangeListener {

    /* renamed from: a */
    public final /* synthetic */ z0 f264527a;

    public y0(z0 z0Var) {
        this.f264527a = z0Var;
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public final void onCheckedChanged(RadioGroup radioGroup, int i16) {
        int i17;
        String str;
        kotlin.jvm.internal.o.g(radioGroup, "radioGroup");
        radioGroup.performHapticFeedback(6);
        x0 x0Var = i16 == R.id.rpa ? x0.f264522d : i16 == R.id.s46 ? x0.f264523e : i16 == R.id.s8e ? x0.f264524f : x0.f264522d;
        z0 z0Var = this.f264527a;
        z0Var.getClass();
        z0Var.f264531g = x0Var;
        int iOrdinal = x0Var.ordinal();
        if (iOrdinal == 0) {
            i17 = R.drawable.boj;
        } else if (iOrdinal == 1) {
            i17 = R.drawable.bol;
        } else {
            if (iOrdinal != 2) {
                throw new oh5.j();
            }
            i17 = R.drawable.bok;
        }
        View view = z0Var.f426200d;
        kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type com.tencent.mm.mj_publisher.finder.shoot_composing.sidebar.SideBarItemView");
        ((SideBarItemView) view).setImageResource(i17);
        int iOrdinal2 = x0Var.ordinal();
        if (iOrdinal2 == 0) {
            str = "15s";
        } else if (iOrdinal2 == 1) {
            str = "60s";
        } else {
            if (iOrdinal2 != 2) {
                throw new oh5.j();
            }
            str = "180s";
        }
        m7 m7Var = (m7) ((zj0.l0) bv4.n0.c(zj0.l0.class));
        m7Var.getClass();
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new y6(m7Var, str, null), 3, null);
    }
}
