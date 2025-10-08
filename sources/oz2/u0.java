package oz2;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.SnsAvatarImageView;

/* loaded from: classes7.dex */
public final class u0 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d */
    public final Context f323444d;

    /* renamed from: e */
    public final f40.c f323445e;

    /* renamed from: f */
    public final oh5.g f323446f;

    /* renamed from: g */
    public final oh5.g f323447g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(View itemView, Context uiContext, f40.c cVar) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(uiContext, "uiContext");
        this.f323444d = uiContext;
        this.f323445e = cVar;
        this.f323446f = oh5.h.a(new q0(itemView));
        this.f323447g = oh5.h.a(new t0(itemView));
    }

    public final void h(com.tencent.mm.storage.d3 d3Var) {
        if (d3Var == null) {
            return;
        }
        p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
        String strH1 = d3Var.h1();
        ((o53.a) u0Var).getClass();
        String strA = nt0.x1.a(d3Var, strH1);
        Object value = ((oh5.n) this.f323447g).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((TextView) value).setText(com.tencent.mm.smiley.w1.ga().sa(strA, true));
        rt.z zVar = (rt.z) bv4.n0.c(rt.z.class);
        Object value2 = ((oh5.n) this.f323446f).getValue();
        kotlin.jvm.internal.o.f(value2, "getValue(...)");
        ((com.tencent.mm.feature.avatar.w) zVar).aa((SnsAvatarImageView) value2, d3Var.h1());
        View itemView = this.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        SnsMethodCalculate.markStartTimeMs("setThrottleOnClickListener", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        itemView.setOnClickListener(new s0(itemView, 1000L, this, d3Var));
        SnsMethodCalculate.markEndTimeMs("setThrottleOnClickListener", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
    }
}
