package tc1;

import android.view.View;
import android.widget.Button;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class g0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ y0 f363508d;

    /* renamed from: e */
    public final /* synthetic */ k0 f363509e;

    public g0(y0 y0Var, k0 k0Var) {
        this.f363508d = y0Var;
        this.f363509e = k0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y0 y0Var = this.f363508d;
        Button button = ((v0) y0Var).f363572d;
        if (button != null) {
            button.setVisibility(0);
        }
        k0 k0Var = this.f363509e;
        int height = k0Var.f363519d.getWindow().getDecorView().getHeight();
        View itemView = y0Var.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        int i16 = ah0.v.r(itemView)[1];
        int measuredHeight = y0Var.itemView.getMeasuredHeight();
        m2.j("MicroMsg.AppBrandUserInfoRevokePage", "fixManageAreaAtScreenBottom, windowHeight: " + height + ", manageAreaY: " + i16 + ", manageAreaHeight: " + measuredHeight, null);
        int i17 = height - (i16 + measuredHeight);
        if (i17 > 0) {
            y0Var.itemView.setPadding(0, i17, 0, 0);
        }
        k0Var.f363523h = true;
    }
}
