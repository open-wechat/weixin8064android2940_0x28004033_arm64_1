package com.tencent.mm.plugin.finder.live.widget;

import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.fl0;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.aj1;

/* loaded from: classes3.dex */
public final class vd {

    /* renamed from: a */
    public final View f113412a;

    /* renamed from: b */
    public final String f113413b;

    /* renamed from: c */
    public final String f113414c;

    /* renamed from: d */
    public final fl0 f113415d;

    /* renamed from: e */
    public di5.l f113416e;

    /* renamed from: f */
    public di5.l f113417f;

    /* renamed from: g */
    public final WeImageView f113418g;

    /* renamed from: h */
    public final Button f113419h;

    /* renamed from: i */
    public final Button f113420i;

    /* renamed from: j */
    public final WeImageView f113421j;

    /* renamed from: k */
    public final TextView f113422k;

    /* renamed from: l */
    public final TextView f113423l;

    /* renamed from: m */
    public final View f113424m;

    /* renamed from: n */
    public final ImageView f113425n;

    /* renamed from: o */
    public final TextView f113426o;

    /* renamed from: p */
    public final View f113427p;

    /* renamed from: q */
    public final ImageView f113428q;

    /* renamed from: r */
    public final TextView f113429r;

    /* renamed from: s */
    public int f113430s;

    /* renamed from: t */
    public aj1 f113431t;

    /* renamed from: u */
    public int f113432u;

    /* renamed from: v */
    public long f113433v;

    public vd(View root, String anchorUsername, String liveCoverUrl, fl0 fl0Var) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(anchorUsername, "anchorUsername");
        kotlin.jvm.internal.o.g(liveCoverUrl, "liveCoverUrl");
        this.f113412a = root;
        this.f113413b = anchorUsername;
        this.f113414c = liveCoverUrl;
        this.f113415d = fl0Var;
        View viewFindViewById = root.findViewById(R.id.did);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f113418g = (WeImageView) viewFindViewById;
        View viewFindViewById2 = root.findViewById(R.id.dif);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        Button button = (Button) viewFindViewById2;
        this.f113419h = button;
        View viewFindViewById3 = root.findViewById(R.id.die);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f113420i = (Button) viewFindViewById3;
        View viewFindViewById4 = root.findViewById(R.id.dii);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        WeImageView weImageView = (WeImageView) viewFindViewById4;
        this.f113421j = weImageView;
        View viewFindViewById5 = root.findViewById(R.id.dig);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f113422k = (TextView) viewFindViewById5;
        View viewFindViewById6 = root.findViewById(R.id.dih);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById6;
        this.f113423l = textView;
        View viewFindViewById7 = root.findViewById(R.id.fd0);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f113424m = viewFindViewById7;
        View viewFindViewById8 = root.findViewById(R.id.tm);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f113425n = (ImageView) viewFindViewById8;
        View viewFindViewById9 = root.findViewById(R.id.fd4);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        this.f113426o = (TextView) viewFindViewById9;
        View viewFindViewById10 = root.findViewById(R.id.qrf);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        this.f113427p = viewFindViewById10;
        View viewFindViewById11 = root.findViewById(R.id.qrd);
        kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
        this.f113428q = (ImageView) viewFindViewById11;
        View viewFindViewById12 = root.findViewById(R.id.qrg);
        kotlin.jvm.internal.o.f(viewFindViewById12, "findViewById(...)");
        this.f113429r = (TextView) viewFindViewById12;
        this.f113430s = 1;
        button.setOnClickListener(new jd(this));
        ViewGroup.LayoutParams layoutParams = weImageView.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin += com.tencent.mm.ui.nk.h(root.getContext());
        weImageView.setOnClickListener(new kd(this));
        weImageView.post(new ld(weImageView));
        com.tencent.mm.ui.oj.o0(textView.getPaint(), 0.8f);
        com.tencent.mm.ui.oj.o0(button.getPaint(), 0.8f);
    }

    public static /* synthetic */ void d(vd vdVar, int i16, aj1 aj1Var, int i17, di5.l lVar, int i18, Object obj) {
        if ((i18 & 2) != 0) {
            aj1Var = null;
        }
        if ((i18 & 4) != 0) {
            i17 = 0;
        }
        vdVar.c(i16, aj1Var, i17, lVar);
    }

    public static final void f(int i16) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa.L6((pp2.qa) mVarC, yc2.i4.G1, jSONObject.toString(), null, 4, null);
    }

    public final SpannableString a(aj1 aj1Var, int i16) {
        String string;
        if (aj1Var != null) {
            String string2 = aj1Var.getString(1);
            if (!(string2 == null || string2.length() == 0)) {
                SpannableString spannableStringNa = ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Na(this.f113412a.getContext(), aj1Var.getString(1), i16, 1, null);
                kotlin.jvm.internal.o.f(spannableStringNa, "spanForSmileyAndLinkWithExtra(...)");
                return spannableStringNa;
            }
        }
        StringBuilder sb6 = new StringBuilder("getLicenseText: error page is null, wording = ");
        sb6.append(aj1Var != null ? aj1Var.getString(1) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveExceptionWidget", sb6.toString(), null);
        if (aj1Var == null || (string = aj1Var.getString(1)) == null) {
            string = "";
        }
        return new SpannableString(string);
    }

    public final SpannableString b(String str, String str2) {
        int I = wk5.n0.I(str, str2, 0, false, 6, null);
        int length = str2.length() + I;
        SpannableString spannableString = new SpannableString(str);
        if (I <= 0 || length > str.length()) {
            length = str.length();
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderLiveExceptionWidget", "license text err,all string:" + str + ",license:" + str2, null);
            I = 0;
        }
        spannableString.setSpan(new md(this), I, length, 33);
        return spannableString;
    }

    public final void c(int i16, aj1 aj1Var, int i17, di5.l lVar) {
        ah0.v.V(new od(this, i16, aj1Var, i17, lVar));
    }

    public final void e() {
        ld2.f.f297606a.b(this.f113413b, this.f113414c, this.f113412a, null);
    }

    public final void g() {
        View view = this.f113412a;
        view.setBackgroundColor(view.getContext().getResources().getColor(R.color.c));
    }

    public /* synthetic */ vd(View view, String str, String str2, fl0 fl0Var, int i16, kotlin.jvm.internal.i iVar) {
        this(view, (i16 & 2) != 0 ? "" : str, (i16 & 4) != 0 ? "" : str2, (i16 & 8) != 0 ? null : fl0Var);
    }
}
