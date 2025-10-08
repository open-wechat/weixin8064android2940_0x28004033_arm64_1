package fk2;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes2.dex */
public final class u extends UIComponent {

    /* renamed from: d */
    public long f230651d;

    /* renamed from: e */
    public final String f230652e;

    /* renamed from: f */
    public String f230653f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f230652e = "promotion_comment";
        this.f230653f = "";
    }

    public final void B3(View view, String feedid, String reportBuffer, c75.s0 holder) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(feedid, "feedid");
        kotlin.jvm.internal.o.g(reportBuffer, "reportBuffer");
        kotlin.jvm.internal.o.g(holder, "holder");
        this.f230653f = reportBuffer;
        kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar.pe(view, this.f230652e);
        aVar.ae(view, 160, 25496);
        aVar.Cd(view, 32, new s(holder, this, aVar, feedid));
        aVar.Cd(view, 128, new t(holder, aVar, this, feedid));
    }

    public final void C3(String feedid, int i16) {
        kotlin.jvm.internal.o.g(feedid, "feedid");
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        ((kq1.a) vVar).gc(this.f230652e, "view_clk", ph5.c1.j(new oh5.l("feed_id", feedid), new oh5.l("promotion_comment_click_zone", Integer.valueOf(i16)), new oh5.l("promotion_buffer", this.f230653f)), 1, false);
    }
}
