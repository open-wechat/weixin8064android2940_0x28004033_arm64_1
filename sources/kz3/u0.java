package kz3;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.i2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.rw;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes4.dex */
public class u0 extends n0 {

    /* renamed from: g */
    public final oh5.g f294759g;

    /* renamed from: h */
    public String f294760h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f294759g = oh5.h.a(new s0(this));
        this.f294760h = "";
    }

    @Override // kz3.g
    public void a(View view) {
        SnsMethodCalculate.markStartTimeMs("click", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveMusicClick");
        super.a(view);
        nz3.p pVarC = c();
        this.f294760h = pVarC != null ? pVarC.f1() : "";
        if (view != null) {
            view.setTag(n());
        }
        o(view);
        ((gr1.f) ((lq1.x) bv4.n0.c(lq1.x.class))).ga(12076, "ClickMusicFeedCount", this.f294760h);
        SnsMethodCalculate.markEndTimeMs("click", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveMusicClick");
        gr1.e.f255482a.e(12076, "ClickImageFeedCount", this.f294760h);
    }

    @Override // kz3.g
    public View.OnCreateContextMenuListener d() {
        SnsMethodCalculate.markStartTimeMs("getMenuListener", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveMusicClick");
        SnsMethodCalculate.markStartTimeMs("getLinkMenuListener", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveMusicClick");
        com.tencent.mm.plugin.sns.ui.listener.h1 h1Var = (com.tencent.mm.plugin.sns.ui.listener.h1) ((oh5.n) this.f294759g).getValue();
        SnsMethodCalculate.markEndTimeMs("getLinkMenuListener", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveMusicClick");
        SnsMethodCalculate.markEndTimeMs("getMenuListener", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveMusicClick");
        return h1Var;
    }

    @Override // kz3.g
    public void k(View view, boolean z16, boolean z17, boolean z18) {
        WeImageView weImageView;
        SnsMethodCalculate.markStartTimeMs("register", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveMusicClick");
        super.k(view, z16, z17, z18);
        if (view != null && (weImageView = (WeImageView) view.findViewById(R.id.bpo)) != null) {
            weImageView.setOnClickListener(new t0(this));
        }
        SnsMethodCalculate.markEndTimeMs("register", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveMusicClick");
    }

    public i2 n() {
        SnsMethodCalculate.markStartTimeMs("buildTag", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveMusicClick");
        nz3.p pVarC = c();
        TimeLineObject timeLineObjectM1 = pVarC != null ? pVarC.m1() : null;
        nz3.p pVarC2 = c();
        i2 i2Var = new i2(timeLineObjectM1, pVarC2 != null ? pVarC2.c1() : "");
        SnsMethodCalculate.markEndTimeMs("buildTag", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveMusicClick");
        return i2Var;
    }

    public void o(View view) {
        SnsMethodCalculate.markStartTimeMs("onMusicItemClick", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveMusicClick");
        rw.h(view);
        SnsMethodCalculate.markEndTimeMs("onMusicItemClick", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveMusicClick");
    }
}
