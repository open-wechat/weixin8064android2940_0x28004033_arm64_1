package va2;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.LayerDrawable;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;

/* loaded from: classes14.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ f0 f380564d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(f0 f0Var) {
        super(1);
        this.f380564d = f0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        LayerDrawable layerDrawable = new LayerDrawable(new ColorDrawable[]{new ColorDrawable(((Number) obj).intValue()), new ColorDrawable(Color.parseColor("#80000000"))});
        f0 f0Var = this.f380564d;
        f0Var.f380570x = layerDrawable;
        RoundCornerRelativeLayout roundCornerRelativeLayout = f0Var.f380568v;
        if (roundCornerRelativeLayout != null) {
            roundCornerRelativeLayout.setBackgroundDrawable(f0Var.getTagLayoutBackgroundDrawable());
        }
        return oh5.f0.f319900a;
    }
}
