package wc2;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.sj;

/* loaded from: classes.dex */
public final class q extends com.tencent.mm.plugin.finder.live.widget.f {

    /* renamed from: h */
    public final vc2.a f390508h;

    /* renamed from: i */
    public TextView f390509i;

    /* renamed from: m */
    public TextView f390510m;

    /* renamed from: n */
    public long f390511n;

    /* renamed from: o */
    public String f390512o;

    /* renamed from: p */
    public String f390513p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(Context context, vc2.a service) {
        super(context, false, null, false, 12, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(service, "service");
        this.f390508h = service;
        this.f390512o = "";
        this.f390513p = "";
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public View b() {
        return g();
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.dst;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        View viewFindViewById = rootView.findViewById(R.id.odb);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f390509i = (TextView) viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R.id.rtr);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f390510m = (TextView) viewFindViewById2;
        TextView textView = this.f390509i;
        if (textView == null) {
            kotlin.jvm.internal.o.o("titleText");
            throw null;
        }
        sj.a(textView);
        TextView textView2 = this.f390510m;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("btnText");
            throw null;
        }
        sj.a(textView2);
        TextView textView3 = this.f390510m;
        if (textView3 != null) {
            textView3.setOnClickListener(new p(this));
        } else {
            kotlin.jvm.internal.o.o("btnText");
            throw null;
        }
    }
}
