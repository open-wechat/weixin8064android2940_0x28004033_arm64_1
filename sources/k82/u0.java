package k82;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class u0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f287243d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(e1 e1Var) {
        super(0);
        this.f287243d = e1Var;
    }

    @Override // di5.a
    public Object invoke() {
        e1 e1Var = this.f287243d;
        TextView textView = (TextView) e1Var.f287138e.findViewById(R.id.f40563ch3);
        kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar.pe(textView, "live_gift_color_button");
        ((kq1.a) aVar.ae(textView, 40, 25652)).Xd(textView, ph5.c1.j(new oh5.l("gift_id", e1Var.f287141h.field_rewardProductId), new oh5.l("thing_index", e1.b(e1Var))));
        textView.setOnClickListener(new t0(e1Var));
        return textView;
    }
}
