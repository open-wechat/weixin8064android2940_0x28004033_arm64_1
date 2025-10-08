package k82;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class r0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f287233d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(e1 e1Var) {
        super(0);
        this.f287233d = e1Var;
    }

    @Override // di5.a
    public Object invoke() {
        e1 e1Var = this.f287233d;
        View viewFindViewById = e1Var.f287138e.findViewById(R.id.cgi);
        kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar.pe(viewFindViewById, "live_gift_color_select");
        ((kq1.a) aVar.ae(viewFindViewById, 32, 25652)).Xd(viewFindViewById, ph5.c1.j(new oh5.l("gift_id", e1Var.f287141h.field_rewardProductId), new oh5.l("thing_index", e1.b(e1Var))));
        return viewFindViewById;
    }
}
