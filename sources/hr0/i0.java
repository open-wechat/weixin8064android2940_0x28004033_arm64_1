package hr0;

import android.view.View;
import android.widget.RadioGroup;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.sidebar.SideBarItemView;
import js0.m7;
import js0.t6;

/* loaded from: classes6.dex */
public final class i0 implements RadioGroup.OnCheckedChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k0 f264455a;

    public i0(k0 k0Var) {
        this.f264455a = k0Var;
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public final void onCheckedChanged(RadioGroup radioGroup, int i16) {
        int i17;
        String str;
        kotlin.jvm.internal.o.g(radioGroup, "radioGroup");
        radioGroup.performHapticFeedback(6);
        h0 h0Var = i16 == R.id.rpa ? h0.f264450d : i16 == R.id.s46 ? h0.f264451e : i16 == R.id.s8e ? h0.f264452f : h0.f264450d;
        k0 k0Var = this.f264455a;
        k0Var.f264459g = h0Var;
        int iOrdinal = h0Var.ordinal();
        if (iOrdinal == 0) {
            i17 = R.drawable.cwt;
        } else if (iOrdinal == 1) {
            i17 = R.drawable.cwv;
        } else {
            if (iOrdinal != 2) {
                throw new oh5.j();
            }
            i17 = R.drawable.cwu;
        }
        View view = k0Var.f426200d;
        kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type com.tencent.mm.mj_publisher.finder.shoot_composing.sidebar.SideBarItemView");
        ((SideBarItemView) view).setImageResource(i17);
        int iOrdinal2 = h0Var.ordinal();
        if (iOrdinal2 == 0) {
            str = "Off";
        } else if (iOrdinal2 == 1) {
            str = "3s";
        } else {
            if (iOrdinal2 != 2) {
                throw new oh5.j();
            }
            str = "10s";
        }
        m7 m7Var = (m7) ((zj0.l0) bv4.n0.c(zj0.l0.class));
        m7Var.getClass();
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new t6(m7Var, str, null), 3, null);
    }
}
