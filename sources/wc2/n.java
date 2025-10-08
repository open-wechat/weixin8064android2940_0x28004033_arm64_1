package wc2;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import md2.s4;
import qb2.nc;
import zd2.k5;
import zd2.m5;
import zd2.q5;

/* loaded from: classes.dex */
public final class n extends com.tencent.mm.plugin.finder.live.widget.f {

    /* renamed from: h, reason: collision with root package name */
    public final vc2.a f390495h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f390496i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f390497m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f390498n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f390499o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f390500p;

    /* renamed from: q, reason: collision with root package name */
    public long f390501q;

    /* renamed from: r, reason: collision with root package name */
    public s4 f390502r;

    /* renamed from: s, reason: collision with root package name */
    public final int f390503s;

    /* renamed from: t, reason: collision with root package name */
    public k5 f390504t;

    /* renamed from: u, reason: collision with root package name */
    public long f390505u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(Context context, vc2.a service) {
        super(context, false, null, false, 12, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(service, "service");
        this.f390495h = service;
        this.f390502r = s4.f304190d;
        this.f111735g.c(null);
        nc ncVar = nc.f334681a;
        int i16 = nc.L;
        this.f390503s = i16 <= 0 ? 1000 : i16;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.ayi;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int i() {
        return 8;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        View viewFindViewById = rootView.findViewById(R.id.odb);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f390496i = (TextView) viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R.id.chx);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f390497m = (TextView) viewFindViewById2;
        View viewFindViewById3 = rootView.findViewById(R.id.m1m);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f390498n = (TextView) viewFindViewById3;
        View viewFindViewById4 = rootView.findViewById(R.id.f41954i05);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f390499o = (TextView) viewFindViewById4;
        View viewFindViewById5 = rootView.findViewById(R.id.m3m);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f390500p = (TextView) viewFindViewById5;
        TextView textView = this.f390496i;
        if (textView == null) {
            kotlin.jvm.internal.o.o("titleText");
            throw null;
        }
        oj.p0(textView.getPaint());
        TextView textView2 = this.f390499o;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("leftBtn");
            throw null;
        }
        textView2.setOnClickListener(new h(this));
        TextView textView3 = this.f390500p;
        if (textView3 != null) {
            textView3.setOnClickListener(new i(this));
        } else {
            kotlin.jvm.internal.o.o("rightBtn");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void q() {
        uc2.r rVar = (uc2.r) this.f390495h;
        rVar.getClass();
        ((q5) rVar.P0(q5.class)).f444026n.postValue(m5.f443943a);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void u() {
        super.u();
        this.f390505u = System.currentTimeMillis() + 100;
        m2.j("RestrictConsumeDialogWidget", "openPanel curTime: " + this.f390505u, null);
    }
}
