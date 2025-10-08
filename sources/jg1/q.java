package jg1;

import ah0.v;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.roambackup.q0;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import jh1.f0;
import jh1.i0;
import jh1.j0;

/* loaded from: classes7.dex */
public final class q extends yp4.b implements bh1.c {

    /* renamed from: m */
    public final String f279815m;

    /* renamed from: n */
    public TextView f279816n;

    /* renamed from: o */
    public WeImageView f279817o;

    /* renamed from: p */
    public long f279818p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f279815m = "MM.Roam.RoamLiteBanner";
        this.f279818p = -1L;
        q0.f87256a.b(this);
    }

    @Override // bh1.c
    public void E2(f0 task, float f16) {
        kotlin.jvm.internal.o.g(task, "task");
        v.V(new o(this, task));
    }

    @Override // yp4.b
    public void a() {
        q0.f87256a.p(this);
    }

    @Override // bh1.c
    public void a2(j0 task, com.tencent.wechat.aff.affroam.q0 state, i0 error) {
        kotlin.jvm.internal.o.g(task, "task");
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(error, "error");
        v.V(new p(this, task, state, error));
    }

    @Override // yp4.b
    public int c() {
        return R.layout.jk;
    }

    @Override // yp4.b
    public int d() {
        return 3;
    }

    @Override // yp4.b
    public void i(View innerBannerView) {
        kotlin.jvm.internal.o.g(innerBannerView, "innerBannerView");
        View viewFindViewById = innerBannerView.findViewById(R.id.ac6);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f279817o = (WeImageView) viewFindViewById;
        View viewFindViewById2 = innerBannerView.findViewById(R.id.ac7);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f279816n = (TextView) viewFindViewById2;
        innerBannerView.setOnClickListener(new n(this));
    }
}
