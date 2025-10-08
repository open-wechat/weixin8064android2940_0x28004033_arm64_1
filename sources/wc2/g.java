package wc2;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.sj;
import md2.t4;
import org.json.JSONException;
import wk5.n0;

/* loaded from: classes.dex */
public final class g extends com.tencent.mm.plugin.finder.live.widget.f {

    /* renamed from: h, reason: collision with root package name */
    public final vc2.b f390474h;

    /* renamed from: i, reason: collision with root package name */
    public final di5.l f390475i;

    /* renamed from: m, reason: collision with root package name */
    public final di5.a f390476m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f390477n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f390478o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f390479p;

    /* renamed from: q, reason: collision with root package name */
    public CheckBox f390480q;

    /* renamed from: r, reason: collision with root package name */
    public TextView f390481r;

    /* renamed from: s, reason: collision with root package name */
    public View f390482s;

    /* renamed from: t, reason: collision with root package name */
    public String f390483t;

    /* renamed from: u, reason: collision with root package name */
    public String f390484u;

    /* renamed from: v, reason: collision with root package name */
    public long f390485v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Context context, vc2.b service, di5.l verifyCallback, di5.a aVar) {
        super(context, false, null, false, 12, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(service, "service");
        kotlin.jvm.internal.o.g(verifyCallback, "verifyCallback");
        this.f390474h = service;
        this.f390475i = verifyCallback;
        this.f390476m = aVar;
        this.f390483t = "";
        this.f390484u = "";
        this.f111735g.c(null);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.f44963dr1;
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
        this.f390477n = (TextView) viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R.id.f41954i05);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f390478o = (TextView) viewFindViewById2;
        View viewFindViewById3 = rootView.findViewById(R.id.m3m);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f390479p = (TextView) viewFindViewById3;
        View viewFindViewById4 = rootView.findViewById(R.id.enc);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f390480q = (CheckBox) viewFindViewById4;
        View viewFindViewById5 = rootView.findViewById(R.id.enf);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f390481r = (TextView) viewFindViewById5;
        View viewFindViewById6 = rootView.findViewById(R.id.ene);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f390482s = viewFindViewById6;
        viewFindViewById6.setOnClickListener(new a(this));
        CheckBox checkBox = this.f390480q;
        if (checkBox == null) {
            kotlin.jvm.internal.o.o("lisenceCheck");
            throw null;
        }
        checkBox.setOnCheckedChangeListener(new b(this));
        TextView textView = this.f390477n;
        if (textView == null) {
            kotlin.jvm.internal.o.o("titleText");
            throw null;
        }
        sj.a(textView);
        TextView textView2 = this.f390478o;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("leftBtn");
            throw null;
        }
        sj.a(textView2);
        TextView textView3 = this.f390479p;
        if (textView3 == null) {
            kotlin.jvm.internal.o.o("rightBtn");
            throw null;
        }
        sj.a(textView3);
        TextView textView4 = this.f390478o;
        if (textView4 == null) {
            kotlin.jvm.internal.o.o("leftBtn");
            throw null;
        }
        textView4.setOnClickListener(new c(this));
        TextView textView5 = this.f390479p;
        if (textView5 != null) {
            textView5.setOnClickListener(new d(this));
        } else {
            kotlin.jvm.internal.o.o("rightBtn");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void r() {
        super.r();
        di5.a aVar = this.f390476m;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    public final void w(String id6, String url, long j16) throws JSONException, Resources.NotFoundException {
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(url, "url");
        this.f390483t = id6;
        this.f390484u = url;
        this.f390485v = j16;
        u();
        TextView textView = this.f390481r;
        if (textView == null) {
            kotlin.jvm.internal.o.o("lisenceTv");
            throw null;
        }
        String string = textView.getContext().getResources().getString(R.string.mqi);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        String string2 = textView.getContext().getResources().getString(R.string.dab, string);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        int I = n0.I(string2, string, 0, false, 6, null);
        int length = string.length() + I;
        SpannableString spannableString = new SpannableString(string2);
        spannableString.setSpan(new f(this), I, length, 33);
        textView.setHighlightColor(textView.getContext().getResources().getColor(android.R.color.transparent));
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setText(spannableString);
        CheckBox checkBox = this.f390480q;
        if (checkBox == null) {
            kotlin.jvm.internal.o.o("lisenceCheck");
            throw null;
        }
        checkBox.setChecked(false);
        TextView textView2 = this.f390479p;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("rightBtn");
            throw null;
        }
        CheckBox checkBox2 = this.f390480q;
        if (checkBox2 == null) {
            kotlin.jvm.internal.o.o("lisenceCheck");
            throw null;
        }
        textView2.setEnabled(checkBox2.isChecked());
        uc2.s.f372115a.a(t4.f304209m, j16);
    }
}
