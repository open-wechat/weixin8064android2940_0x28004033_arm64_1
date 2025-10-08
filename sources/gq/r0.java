package gq;

import android.view.View;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.repairer.config.emoji.RepairerConfigPanelViewHasRedDot;

/* loaded from: classes10.dex */
public class r0 extends h3 {

    /* renamed from: d */
    public final j0 f255255d;

    /* renamed from: e */
    public dq.u0 f255256e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(View itemView, j0 j0Var) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f255255d = j0Var;
        itemView.setOnClickListener(new p0(this));
        itemView.setOnLongClickListener(new q0(this));
    }

    public void h(dq.u0 item) {
        kotlin.jvm.internal.o.g(item, "item");
        this.f255256e = item;
        if (v55.c1.f378898a.g(new RepairerConfigPanelViewHasRedDot()) == 1) {
            dq.u0 u0Var = this.f255256e;
            if (u0Var instanceof dq.i0) {
                kotlin.jvm.internal.o.e(u0Var, "null cannot be cast to non-null type com.tencent.mm.emoji.model.panel.GroupTitleItem");
                ((dq.i0) u0Var).f215363d = true;
            }
        }
    }
}
