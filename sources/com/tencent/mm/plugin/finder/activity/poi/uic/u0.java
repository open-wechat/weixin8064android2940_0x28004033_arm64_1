package com.tencent.mm.plugin.finder.activity.poi.uic;

import android.app.Activity;
import android.graphics.Rect;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.appbar.AppBarLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.z9;
import com.tencent.mm.plugin.finder.storage.c40;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import fk2.f3;
import java.text.DecimalFormat;
import java.util.List;
import nt0.w1;
import org.json.JSONException;
import org.json.JSONObject;
import vz1.b4;
import wq4.fx4;
import wq4.hx4;
import wq4.kw5;
import wq4.yw4;
import wq4.zg2;
import wq4.zw5;

/* loaded from: classes2.dex */
public final class u0 extends b22.q {
    public di5.a A;
    public di5.p B;
    public AppBarLayout C;
    public View D;
    public View E;
    public c40 F;
    public ViewGroup G;
    public ViewGroup H;
    public ViewGroup I;

    /* renamed from: J */
    public TextView f96281J;
    public ViewGroup K;
    public final DecimalFormat L;
    public int M;
    public boolean N;
    public int P;
    public m22.a Q;
    public int R;
    public q22.a S;
    public p22.c T;
    public p22.m U;
    public final Rect V;
    public final Rect W;

    /* renamed from: g */
    public final String f96282g;

    /* renamed from: h */
    public View f96283h;

    /* renamed from: i */
    public int f96284i;

    /* renamed from: m */
    public long f96285m;

    /* renamed from: n */
    public String f96286n;

    /* renamed from: o */
    public float f96287o;

    /* renamed from: p */
    public float f96288p;

    /* renamed from: q */
    public String f96289q;

    /* renamed from: r */
    public String f96290r;

    /* renamed from: s */
    public int f96291s;

    /* renamed from: t */
    public kw5 f96292t;

    /* renamed from: u */
    public boolean f96293u;

    /* renamed from: v */
    public float f96294v;

    /* renamed from: w */
    public di5.l f96295w;

    /* renamed from: x */
    public di5.a f96296x;

    /* renamed from: y */
    public Boolean f96297y;

    /* renamed from: z */
    public di5.a f96298z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f96282g = "FinderPoiHeaderUIC";
        this.f96286n = "";
        this.f96289q = "";
        this.f96290r = "";
        this.L = new DecimalFormat("0.##");
        this.R = 2;
        this.S = q22.a.f332538d;
        this.V = new Rect();
        this.W = new Rect();
    }

    public static /* synthetic */ void L3(u0 u0Var, TextView textView, String str, Integer num, di5.a aVar, int i16, Object obj) {
        if ((i16 & 4) != 0) {
            num = null;
        }
        if ((i16 & 8) != 0) {
            aVar = null;
        }
        u0Var.K3(textView, str, num, aVar);
    }

    @Override // b22.q
    public void D3() {
        super.D3();
        kw5 kw5Var = new kw5();
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("key_location");
        if (byteArrayExtra == null) {
            kw5Var = null;
        } else {
            try {
                kw5Var.parseFrom(byteArrayExtra);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        this.f96292t = kw5Var;
        this.f96293u = getIntent().getBooleanExtra("key_drawer_mode", false);
        int iAa = ((z9) ((b4) bv4.n0.c(b4.class))).aa(N3());
        if (iAa != -1) {
            this.P = iAa;
            this.N = true;
        }
        m2.j(this.f96282g, "initData favId=" + this.P + ", favorited=" + this.N + ", sourceId=" + N3(), null);
    }

    @Override // b22.q
    public void E3() {
        super.E3();
        this.f96283h = this.f11290e;
        this.C = (AppBarLayout) findViewById(R.id.a24);
    }

    @Override // b22.q
    public void F3(com.tencent.mm.protobuf.f fVar) {
        zw5 zw5Var;
        fx4 fx4Var;
        yw4 yw4Var;
        hx4 hx4Var;
        oh5.f0 f0Var;
        zg2 zg2Var = (zg2) fVar;
        super.F3(zg2Var);
        if (zg2Var != null && (zw5Var = (zw5) zg2Var.getCustom(4)) != null && (fx4Var = zw5Var.f416444d) != null && (yw4Var = fx4Var.f399475d) != null && (hx4Var = yw4Var.f415577f) != null) {
            di5.a aVar = this.A;
            if (aVar != null) {
                aVar.invoke();
            }
            if (kotlin.jvm.internal.o.b(this.f96297y, Boolean.TRUE)) {
                ViewGroup viewGroup = this.I;
                if (viewGroup != null) {
                    viewGroup.setVisibility(0);
                }
                TextView textView = this.f96281J;
                if (textView != null) {
                    textView.setVisibility(0);
                }
            }
            ViewGroup viewGroup2 = this.K;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(0);
            }
            di5.p pVar = this.B;
            if (pVar != null) {
                pVar.invoke(Float.valueOf(hx4Var.f401130e), Float.valueOf(hx4Var.f401129d));
                f0Var = oh5.f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var != null) {
                return;
            }
        }
        di5.a aVar2 = this.A;
        if (aVar2 != null) {
            aVar2.invoke();
        }
    }

    @Override // b22.q
    public void G3(com.tencent.mm.protobuf.f fVar) {
        zg2 zg2Var = (zg2) fVar;
        super.G3(zg2Var);
        this.f96285m = (zg2Var != null ? zg2Var.getInteger(8) : 0) > 0 ? 1L : 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:552:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:557:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:591:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:594:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:595:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:597:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:600:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:601:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:603:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:609:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:612:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:613:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:616:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:617:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:620:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:623:0x0402  */
    @Override // b22.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void I3() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1475
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.activity.poi.uic.u0.I3():void");
    }

    public final void J3(TextView textView, LinearLayout linearLayout, String str, Integer num) {
        boolean z16 = true;
        List<String> listA0 = str != null ? wk5.n0.a0(str, new char[]{';'}, false, 0, 6, null) : null;
        m mVar = new m(this);
        if (num != null && textView != null) {
            textView.setTextColor(num.intValue());
        }
        if ((listA0 != null ? listA0.size() : 0) <= 1) {
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            if (textView != null) {
                if (str != null && str.length() != 0) {
                    z16 = false;
                }
                if (!z16) {
                    O3(textView, "poi_phone");
                }
            }
            K3(textView, str, Integer.valueOf(R.string.eud), new l(mVar, str));
            return;
        }
        if (textView != null) {
            textView.setText(getContext().getString(R.string.eud, ""));
        }
        if (textView != null) {
            textView.setVisibility(0);
        }
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        if (linearLayout != null) {
            linearLayout.removeAllViews();
        }
        if (listA0 != null) {
            for (String str2 : listA0) {
                TextView textView2 = new TextView(getContext());
                textView2.setText(str2);
                if (textView != null) {
                    textView2.setLayoutParams(textView.getLayoutParams());
                }
                if (num != null) {
                    textView2.setTextColor(num.intValue());
                }
                if (linearLayout != null) {
                    linearLayout.addView(textView2);
                }
                Q3(textView2, str2, str2, new k(mVar, str2));
            }
        }
        if (linearLayout != null) {
            O3(linearLayout, "poi_phone");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void K3(android.widget.TextView r3, java.lang.String r4, java.lang.Integer r5, di5.a r6) {
        /*
            r2 = this;
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r4)
            if (r0 == 0) goto Lf
            if (r3 != 0) goto L9
            goto Le
        L9:
            r4 = 8
            r3.setVisibility(r4)
        Le:
            return
        Lf:
            if (r3 != 0) goto L12
            goto L16
        L12:
            r0 = 0
            r3.setVisibility(r0)
        L16:
            if (r3 != 0) goto L19
            goto L32
        L19:
            if (r5 == 0) goto L2e
            int r5 = r5.intValue()
            android.app.Activity r0 = r2.getContext()
            java.lang.Object[] r1 = new java.lang.Object[]{r4}
            java.lang.String r5 = r0.getString(r5, r1)
            if (r5 == 0) goto L2e
            goto L2f
        L2e:
            r5 = r4
        L2f:
            r3.setText(r5)
        L32:
            if (r6 == 0) goto L43
            if (r3 == 0) goto L43
            if (r4 == 0) goto L43
            java.lang.CharSequence r5 = r3.getText()
            java.lang.String r5 = r5.toString()
            r2.Q3(r3, r5, r4, r6)
        L43:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.activity.poi.uic.u0.K3(android.widget.TextView, java.lang.String, java.lang.Integer, di5.a):void");
    }

    public final String M3() {
        String stringExtra = getActivity().getIntent().getStringExtra("key_sns_feed_id");
        return stringExtra == null ? w1.s() : stringExtra;
    }

    public final String N3() {
        StringBuilder sb6 = new StringBuilder("favpoi_");
        kw5 kw5Var = this.f96292t;
        String string = null;
        sb6.append(kw5Var != null ? kw5Var.getString(5) : null);
        String string2 = sb6.toString();
        kw5 kw5Var2 = this.f96292t;
        String string3 = kw5Var2 != null ? kw5Var2.getString(5) : null;
        if (!(string3 == null || string3.length() == 0)) {
            return string2;
        }
        StringBuilder sb7 = new StringBuilder();
        sb7.append(string2);
        String str = this.f96290r;
        if (str == null || str.length() == 0) {
            kw5 kw5Var3 = this.f96292t;
            if (kw5Var3 != null) {
                string = kw5Var3.getString(3);
            }
        } else {
            string = this.f96290r;
        }
        sb7.append(string);
        String string4 = sb7.toString();
        String stringExtra = getIntent().getStringExtra("kRemark");
        if (stringExtra == null) {
            return string4;
        }
        return string4 + stringExtra;
    }

    public final void O3(View view, String str) {
        kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar.pe(view, str);
        aVar.xd(view, 2, 4, false);
        aVar.da(view, new f0(this));
    }

    public final void P3(int i16, String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("poi_name", str);
        jSONObject.put("finderusername", str2);
        bv4.m mVarC = bv4.n0.c(f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        f3 f3Var = (f3) mVarC;
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        String strR = wk5.i0.r(string, ",", ";", false);
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        f3.Ma(f3Var, i16, "poi_channelaccount", strR, jzVar != null ? jzVar.J3() : null, null, 16, null);
    }

    public final void Q3(TextView textView, String str, String str2, di5.a aVar) {
        int I = wk5.n0.I(str, str2, 0, false, 6, null);
        int length = str2.length() + I;
        if (I <= 0 || length > str.length()) {
            length = str.length();
            I = 0;
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new i0(aVar, textView), I, length, 33);
        textView.setHighlightColor(textView.getContext().getResources().getColor(android.R.color.transparent));
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setText(spannableString);
    }

    public final void R3() {
        ViewGroup viewGroup = this.G;
        int i16 = R.raw.finder_poi_fav_star;
        if (viewGroup != null) {
            WeImageView weImageView = (WeImageView) viewGroup.findViewById(R.id.q9t);
            if (weImageView != null) {
                weImageView.setImageResource(this.N ? R.raw.finder_poi_fav_filled_star : R.raw.finder_poi_fav_star);
                weImageView.setIconColor(this.N ? getActivity().getResources().getColor(R.color.Yellow_100) : getActivity().getResources().getColor(R.color.aby));
            }
            TextView textView = (TextView) viewGroup.findViewById(R.id.q9v);
            if (textView != null) {
                h12.f.f257991a.k(textView, 14.0f, false);
                textView.setText(this.N ? R.string.li4 : R.string.lk3);
                textView.setTextColor(this.N ? getActivity().getResources().getColor(R.color.FG_0) : getActivity().getResources().getColor(R.color.aby));
                sj.a(textView);
            }
            viewGroup.setBackgroundResource(this.N ? R.drawable.cm0 : R.drawable.cm1);
            kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
            aVar.pe(viewGroup, "fav_button_in_page_in_poi_page");
            aVar.xd(this, 2, 4, false);
            aVar.da(viewGroup, new j0(this));
        }
        if (this.S == q22.a.f332538d) {
            return;
        }
        LinearLayout linearLayout = (LinearLayout) getActivity().findViewById(R.id.qno);
        if (linearLayout != null) {
            if (this.S == q22.a.f332539e) {
                linearLayout.setVisibility(8);
            } else {
                linearLayout.setVisibility(0);
                linearLayout.setOnClickListener(new s0(this));
            }
            kq1.a aVar2 = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
            aVar2.pe(linearLayout, "poi_halfscreen_forward_button");
            aVar2.xd(this, 2, 4, false);
            aVar2.da(linearLayout, new t0(this));
        }
        ViewGroup viewGroup2 = this.G;
        if (viewGroup2 != null) {
            WeImageView weImageView2 = (WeImageView) viewGroup2.findViewById(R.id.q9t);
            if (weImageView2 != null) {
                if (this.N) {
                    i16 = R.raw.icons_filled_check_mark;
                }
                weImageView2.setImageResource(i16);
                weImageView2.setIconColor(this.N ? getActivity().getResources().getColor(R.color.FG_2) : getActivity().getResources().getColor(R.color.aby));
            }
            ViewGroup.LayoutParams layoutParams = viewGroup2.getLayoutParams();
            if (layoutParams == null) {
                return;
            }
            layoutParams.width = is4.a.a(getActivity(), 70.0f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:466:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:795:0x0707  */
    /* JADX WARN: Removed duplicated region for block: B:798:0x070e  */
    /* JADX WARN: Removed duplicated region for block: B:801:0x071a  */
    /* JADX WARN: Removed duplicated region for block: B:806:0x073b  */
    /* JADX WARN: Removed duplicated region for block: B:809:0x0759  */
    /* JADX WARN: Removed duplicated region for block: B:810:0x075f  */
    /* JADX WARN: Removed duplicated region for block: B:812:0x0763  */
    /* JADX WARN: Removed duplicated region for block: B:823:0x077d  */
    /* JADX WARN: Removed duplicated region for block: B:827:0x0790  */
    /* JADX WARN: Removed duplicated region for block: B:828:0x0792  */
    @Override // b22.q, com.tencent.mm.ui.component.UIComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r35) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2073
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.activity.poi.uic.u0.onCreate(android.os.Bundle):void");
    }
}
