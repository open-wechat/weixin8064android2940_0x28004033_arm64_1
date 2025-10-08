package qc2;

import com.tencent.mm.R;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.LiveBottomSheetPanel;

/* loaded from: classes.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ f0 f335442d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(f0 f0Var) {
        super(0);
        this.f335442d = f0Var;
    }

    @Override // di5.a
    public Object invoke() {
        f0 f0Var = this.f335442d;
        LiveBottomSheetPanel liveBottomSheetPanel = (LiveBottomSheetPanel) f0Var.f335454a.findViewById(R.id.fjz);
        liveBottomSheetPanel.setOnVisibilityListener(new z(f0Var));
        liveBottomSheetPanel.setTranslationY(nk.b(f0Var.f335454a.getContext()).y);
        return liveBottomSheetPanel;
    }
}
