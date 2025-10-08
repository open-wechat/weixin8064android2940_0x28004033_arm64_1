package ef4;

import android.content.Context;
import android.text.SpannableString;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.ui.oj;
import wq4.gy6;

/* loaded from: classes9.dex */
public final class h4 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f220987a;

    /* renamed from: b, reason: collision with root package name */
    public final i4 f220988b;

    /* renamed from: c, reason: collision with root package name */
    public final com.tencent.mm.ui.widget.dialog.v1 f220989c;

    /* renamed from: d, reason: collision with root package name */
    public LinearLayout f220990d;

    /* renamed from: e, reason: collision with root package name */
    public CdnImageView f220991e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f220992f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f220993g;

    /* renamed from: h, reason: collision with root package name */
    public View f220994h;

    /* renamed from: i, reason: collision with root package name */
    public CheckBox f220995i;

    /* renamed from: j, reason: collision with root package name */
    public TextView f220996j;

    /* renamed from: k, reason: collision with root package name */
    public Button f220997k;

    /* renamed from: l, reason: collision with root package name */
    public Button f220998l;

    public h4(Context context, i4 parameter) throws NoSuchMethodException, SecurityException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(parameter, "parameter");
        this.f220987a = context;
        this.f220988b = parameter;
        com.tencent.mm.ui.widget.dialog.v1 v1Var = new com.tencent.mm.ui.widget.dialog.v1(context);
        this.f220989c = v1Var;
        View viewInflate = View.inflate(context, R.layout.f45599d64, null);
        View viewFindViewById = viewInflate.findViewById(R.id.cgr);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f220990d = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.h5n);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f220991e = (CdnImageView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.obc);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById3;
        this.f220992f = textView;
        oj.p0(textView.getPaint());
        View viewFindViewById4 = viewInflate.findViewById(R.id.cgi);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById4;
        this.f220993g = textView2;
        oj.p0(textView2.getPaint());
        View viewFindViewById5 = viewInflate.findViewById(R.id.f39530o2);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f220994h = viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(R.id.btf);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f220995i = (CheckBox) viewFindViewById6;
        View viewFindViewById7 = viewInflate.findViewById(R.id.lci);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f220996j = (TextView) viewFindViewById7;
        View viewFindViewById8 = viewInflate.findViewById(R.id.b5j);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f220997k = (Button) viewFindViewById8;
        View viewFindViewById9 = viewInflate.findViewById(R.id.c_3);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        this.f220998l = (Button) viewFindViewById9;
        v1Var.k(viewInflate);
        v1Var.f198629t = new d4(this);
        CdnImageView cdnImageView = this.f220991e;
        if (cdnImageView == null) {
            kotlin.jvm.internal.o.o("icon");
            throw null;
        }
        cdnImageView.setImageDrawable(context.getDrawable(R.raw.webeans));
        String str = parameter.f221007a.f400398d;
        boolean z16 = str == null || str.length() == 0;
        gy6 gy6Var = parameter.f221007a;
        if (!z16) {
            CdnImageView cdnImageView2 = this.f220991e;
            if (cdnImageView2 == null) {
                kotlin.jvm.internal.o.o("icon");
                throw null;
            }
            cdnImageView2.setUrl(gy6Var.f400398d);
        }
        TextView textView3 = this.f220992f;
        if (textView3 == null) {
            kotlin.jvm.internal.o.o(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            throw null;
        }
        textView3.setText(gy6Var.f400399e);
        TextView textView4 = this.f220993g;
        if (textView4 == null) {
            kotlin.jvm.internal.o.o("content");
            throw null;
        }
        textView4.setText(gy6Var.f400400f);
        TextView textView5 = this.f220996j;
        if (textView5 == null) {
            kotlin.jvm.internal.o.o("protocol");
            throw null;
        }
        textView5.setText(gy6Var.f400401g);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        TextView textView6 = this.f220996j;
        if (textView6 == null) {
            kotlin.jvm.internal.o.o("protocol");
            throw null;
        }
        ((w90.e) xVar).getClass();
        SpannableString spannableStringP = com.tencent.mm.pluginsdk.ui.span.a0.p(textView6, 1, false, null);
        TextView textView7 = this.f220996j;
        if (textView7 == null) {
            kotlin.jvm.internal.o.o("protocol");
            throw null;
        }
        textView7.setText(spannableStringP);
        TextView textView8 = this.f220996j;
        if (textView8 == null) {
            kotlin.jvm.internal.o.o("protocol");
            throw null;
        }
        textView8.setClickable(true);
        TextView textView9 = this.f220996j;
        if (textView9 == null) {
            kotlin.jvm.internal.o.o("protocol");
            throw null;
        }
        textView9.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
        TextView textView10 = this.f220996j;
        if (textView10 == null) {
            kotlin.jvm.internal.o.o("protocol");
            throw null;
        }
        textView10.setOnClickListener(new e4(this));
        Button button = this.f220997k;
        if (button == null) {
            kotlin.jvm.internal.o.o("cancel_button");
            throw null;
        }
        button.setOnClickListener(new f4(this));
        Button button2 = this.f220998l;
        if (button2 == null) {
            kotlin.jvm.internal.o.o("confirm_button");
            throw null;
        }
        button2.setOnClickListener(new g4(this));
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        LinearLayout linearLayout = this.f220990d;
        if (linearLayout == null) {
            kotlin.jvm.internal.o.o("contentView");
            throw null;
        }
        kq1.a aVar = (kq1.a) vVar;
        aVar.pe(linearLayout, "tyt_vip_pay_renewal_panel");
        LinearLayout linearLayout2 = this.f220990d;
        if (linearLayout2 == null) {
            kotlin.jvm.internal.o.o("contentView");
            throw null;
        }
        aVar.lb(linearLayout2);
        LinearLayout linearLayout3 = this.f220990d;
        if (linearLayout3 == null) {
            kotlin.jvm.internal.o.o("contentView");
            throw null;
        }
        aVar.Xd(linearLayout3, ph5.b1.d(new oh5.l("buy_vip_session", af4.r.f2939b)));
        LinearLayout linearLayout4 = this.f220990d;
        if (linearLayout4 == null) {
            kotlin.jvm.internal.o.o("contentView");
            throw null;
        }
        aVar.ae(linearLayout4, 32, 25955);
        lq1.v vVar2 = (lq1.v) bv4.n0.c(lq1.v.class);
        Button button3 = this.f220998l;
        if (button3 == null) {
            kotlin.jvm.internal.o.o("confirm_button");
            throw null;
        }
        kq1.a aVar2 = (kq1.a) vVar2;
        aVar2.pe(button3, "tyt_vip_renewal_panel_agree");
        LinearLayout linearLayout5 = this.f220990d;
        if (linearLayout5 == null) {
            kotlin.jvm.internal.o.o("contentView");
            throw null;
        }
        aVar2.Xd(linearLayout5, ph5.b1.d(new oh5.l("buy_vip_session", af4.r.f2939b)));
        Button button4 = this.f220998l;
        if (button4 == null) {
            kotlin.jvm.internal.o.o("confirm_button");
            throw null;
        }
        aVar2.ae(button4, 8, 25955);
        lq1.v vVar3 = (lq1.v) bv4.n0.c(lq1.v.class);
        Button button5 = this.f220997k;
        if (button5 == null) {
            kotlin.jvm.internal.o.o("cancel_button");
            throw null;
        }
        kq1.a aVar3 = (kq1.a) vVar3;
        aVar3.pe(button5, "tyt_vip_renewal_panel_disagree");
        LinearLayout linearLayout6 = this.f220990d;
        if (linearLayout6 == null) {
            kotlin.jvm.internal.o.o("contentView");
            throw null;
        }
        aVar3.Xd(linearLayout6, ph5.b1.d(new oh5.l("buy_vip_session", af4.r.f2939b)));
        Button button6 = this.f220997k;
        if (button6 != null) {
            aVar3.ae(button6, 8, 25955);
        } else {
            kotlin.jvm.internal.o.o("cancel_button");
            throw null;
        }
    }
}
