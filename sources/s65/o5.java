package s65;

import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class o5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ q5 f352577d;

    /* renamed from: e */
    public final /* synthetic */ int f352578e;

    public o5(q5 q5Var, int i16) {
        this.f352577d = q5Var;
        this.f352578e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q5 q5Var = this.f352577d;
        View viewFindViewById = q5Var.findViewById(R.id.auj);
        int i16 = this.f352578e;
        viewFindViewById.setPadding(0, 0, 0, i16);
        nt0.o2 o2Var = q5Var.G;
        int i17 = o2Var != null ? 0 + o2Var.f314362d : 0;
        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        layoutParams2.bottomMargin = i17;
        viewFindViewById.setLayoutParams(layoutParams2);
        com.tencent.mm.sdk.platformtools.m2.j(q5Var.f352602x, "onKeyBoardChanged: keyboard height=" + i16 + ", extraMarginBottom=" + i17, null);
    }
}
