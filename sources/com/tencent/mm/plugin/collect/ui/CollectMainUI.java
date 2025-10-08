package com.tencent.mm.plugin.collect.ui;

import a15.c0;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import bp1.f;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import com.tencent.mm.autogen.events.WalletGetBulletinEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.wallet_core.ui.d7;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.pluginsdk.ui.span.w0;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.sdk.platformtools.i7;
import com.tencent.mm.sdk.platformtools.j;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.h0;
import com.tencent.mm.ui.base.preference.r;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.tools.z3;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.mm.ui.widget.dialog.o3;
import com.tencent.mm.ui.widget.dialog.r1;
import com.tencent.mm.ui.widget.dialog.v1;
import com.tencent.mm.ui.widget.edittext.PasterEditText;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.wallet_core.ui.WalletPreferenceUI;
import com.tencent.mm.wallet_core.ui.WalletTextView;
import dl.jx;
import ep1.h;
import ep1.m;
import ep1.s1;
import ep1.u;
import ep1.v0;
import ep1.y;
import hp1.a1;
import hp1.b1;
import hp1.b2;
import hp1.c1;
import hp1.c2;
import hp1.d1;
import hp1.d2;
import hp1.e1;
import hp1.e2;
import hp1.f2;
import hp1.g1;
import hp1.h1;
import hp1.i2;
import hp1.k1;
import hp1.k2;
import hp1.l1;
import hp1.m1;
import hp1.o1;
import hp1.p1;
import hp1.q1;
import hp1.t1;
import hp1.u1;
import hp1.x1;
import hp1.y0;
import hp1.y1;
import hp1.z0;
import hp1.z1;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import je0.c;
import n70.b0;
import nt0.w1;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import pb0.a3;
import rg0.a2;
import rg0.j1;
import s20.e;
import tw4.a;
import wq4.ba4;
import wq4.c60;
import wq4.pl3;
import wq4.ul;
import wq4.v35;
import wq4.w35;
import wq4.wb4;
import wq4.ws;
import x90.x;

@a2
@a(0)
/* loaded from: classes10.dex */
public class CollectMainUI extends WalletPreferenceUI implements u, i7, u0, TextWatcher {
    public static int Y1 = 0;
    public static int Z1 = -1;

    /* renamed from: a2 */
    public static int f90968a2 = -1;
    public v35 A1;
    public v35 B1;
    public LinearLayout C1;
    public TextView D1;
    public ImageView E;
    public TextView E1;
    public TextView F;
    public TextView F1;
    public TextView G;
    public g G1;
    public TextView H;
    public r1 H1;
    public LinearLayout I;
    public i1 I1;

    /* renamed from: J */
    public TextView f90969J;
    public o3 J1;
    public RelativeLayout K;
    public View K1;
    public y L1;
    public ws M1;
    public boolean N1;
    public String O1;
    public pl3 P1;
    public v1 Q1;
    public int R;
    public z3 R1;
    public int S1;
    public double T;
    public int T1;
    public boolean U1;
    public boolean V1;
    public boolean W1;
    public long X;
    public View Y;

    /* renamed from: h */
    public int f90970h;

    /* renamed from: i */
    public int f90971i;

    /* renamed from: l1 */
    public long f90972l1;

    /* renamed from: m */
    public o3 f90973m;

    /* renamed from: n */
    public i1 f90974n;

    /* renamed from: o */
    public Vibrator f90975o;

    /* renamed from: p0 */
    public SpannableStringBuilder f90977p0;

    /* renamed from: p1 */
    public v0 f90978p1;

    /* renamed from: r1 */
    public String f90982r1;

    /* renamed from: s1 */
    public String f90984s1;

    /* renamed from: t1 */
    public String f90986t1;

    /* renamed from: u1 */
    public CdnImageView f90988u1;

    /* renamed from: v1 */
    public TextView f90990v1;

    /* renamed from: w1 */
    public TextView f90992w1;

    /* renamed from: x0 */
    public SpannableStringBuilder f90994x0;

    /* renamed from: x1 */
    public ImageView f90995x1;

    /* renamed from: y0 */
    public int f90997y0;

    /* renamed from: y1 */
    public ViewGroup f90998y1;

    /* renamed from: z1 */
    public View f91000z1;

    /* renamed from: p */
    public ImageView f90976p = null;

    /* renamed from: q */
    public TextView f90979q = null;

    /* renamed from: r */
    public WalletTextView f90981r = null;

    /* renamed from: s */
    public TextView f90983s = null;

    /* renamed from: t */
    public TextView f90985t = null;

    /* renamed from: u */
    public TextView f90987u = null;

    /* renamed from: v */
    public RelativeLayout f90989v = null;

    /* renamed from: w */
    public View f90991w = null;

    /* renamed from: x */
    public TextView f90993x = null;

    /* renamed from: y */
    public r f90996y = null;

    /* renamed from: z */
    public View f90999z = null;
    public View A = null;
    public ScrollView B = null;
    public boolean C = false;
    public View D = null;
    public Bitmap L = null;
    public String M = null;
    public String N = null;
    public String P = null;
    public String Q = null;
    public final List S = new LinkedList();
    public String U = null;
    public String V = null;
    public boolean W = false;
    public final i2 Z = new i2(this, null);

    /* renamed from: q1 */
    public int f90980q1 = 0;
    public final e X1 = new y1(this);

    public static void O6(CollectMainUI collectMainUI, w35 w35Var) {
        collectMainUI.getClass();
        if (w35Var == null) {
            m2.j("MicroMsg.CollectMainUI", " buttonInfo == null", null);
            return;
        }
        m2.j("MicroMsg.CollectMainUI", " ClickButtonAction\uff1a%s", Integer.valueOf(w35Var.f413132e));
        switch (w35Var.f413132e) {
            case 1:
                if (collectMainUI.C1.isShown()) {
                    collectMainUI.C1.setVisibility(8);
                }
                o3 o3Var = collectMainUI.f90973m;
                if (o3Var != null) {
                    o3Var.z();
                    break;
                }
                break;
            case 2:
                collectMainUI.T6(null, null);
                collectMainUI.V6(collectMainUI.f90970h);
                break;
            case 3:
                com.tencent.mm.wallet_core.ui.r1.Y(collectMainUI.getContext(), w35Var.f413133f, true);
                break;
            case 4:
                wb4 wb4Var = w35Var.f413134g;
                String str = wb4Var.f413272d;
                String str2 = wb4Var.f413273e;
                if (!x8.K0(str)) {
                    StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
                    jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
                    jxVar.f213336a = str;
                    if (str2 == null) {
                        str2 = "";
                    }
                    jxVar.f213337b = str2;
                    jxVar.f213339d = 1072;
                    jxVar.f213338c = 0;
                    startAppBrandUIFromOuterEvent.e();
                    break;
                }
                break;
            case 5:
                collectMainUI.j7(w35Var.f413135h);
                break;
            case 6:
                collectMainUI.T6(null, w35Var.f413135h);
                collectMainUI.V6(collectMainUI.f90970h);
                break;
            case 7:
                if (!collectMainUI.N1) {
                    collectMainUI.U6();
                    break;
                } else {
                    new h(collectMainUI.G1).j().s(new hp1.v1(collectMainUI));
                    break;
                }
            case 8:
                collectMainUI.U6();
                break;
            case 9:
                collectMainUI.finish();
                break;
            default:
                m2.j("MicroMsg.CollectMainUI", "unknow buttonInfo.type", null);
                break;
        }
        int i16 = collectMainUI.f90971i;
        if (i16 == 1 || i16 == 2) {
            g0.INSTANCE.c(20032, "wxface2face", "ClickHalfDialogButton", "", "", "", "", 4, 0, Integer.valueOf(w35Var.f413132e), collectMainUI.X6(), Integer.valueOf(collectMainUI.Z6()), collectMainUI.Y6());
        } else if (i16 != 3) {
            m2.j("MicroMsg.CollectMainUI", "unknow clickButtonSource", null);
        } else {
            g0.INSTANCE.c(20032, "wxface2face", "ClickCoverPageButton", "", "", "", "", 5, 0, Integer.valueOf(w35Var.f413132e), collectMainUI.X6(), Integer.valueOf(collectMainUI.Z6()), collectMainUI.Y6());
        }
    }

    public static void P6(CollectMainUI collectMainUI, pl3 pl3Var) {
        collectMainUI.getClass();
        v1 v1Var = new v1(collectMainUI);
        collectMainUI.Q1 = v1Var;
        v1Var.f198618f.setFocusable(false);
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(collectMainUI).inflate(R.layout.zg, (ViewGroup) null);
        collectMainUI.Q1.k(linearLayout);
        Button button = (Button) linearLayout.findViewById(R.id.b1e);
        Button button2 = (Button) linearLayout.findViewById(R.id.b0e);
        Button button3 = (Button) linearLayout.findViewById(R.id.b0f);
        w35 w35Var = pl3Var.f407441f;
        if (w35Var != null) {
            button2.setText(w35Var.f413131d);
            button3.setText(pl3Var.f407442g.f413131d);
            button2.setOnClickListener(new a1(collectMainUI, pl3Var));
            button3.setOnClickListener(new b1(collectMainUI, pl3Var));
        } else {
            button2.setVisibility(8);
            button3.setVisibility(8);
            button.setText(pl3Var.f407442g.f413131d);
            button.setVisibility(0);
            button.setOnClickListener(new d1(collectMainUI, pl3Var));
        }
        ((TextView) linearLayout.findViewById(R.id.nrq)).setText(pl3Var.f407439d.f402189e);
        if (pl3Var.f407443h == 0) {
            TextView textView = (TextView) linearLayout.findViewById(R.id.nrp);
            textView.setVisibility(0);
            textView.setText(pl3Var.f407440e);
        } else {
            LinearLayout linearLayout2 = (LinearLayout) linearLayout.findViewById(R.id.nrr);
            linearLayout2.setGravity(3);
            Iterator it = pl3Var.f407444i.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                LinearLayout linearLayout3 = (LinearLayout) LayoutInflater.from(collectMainUI).inflate(R.layout.zf, (ViewGroup) null);
                ((TextView) linearLayout3.findViewById(R.id.c3g)).setText(str);
                linearLayout2.addView(linearLayout3);
            }
        }
        collectMainUI.Q1.q();
    }

    public static void Q6(CollectMainUI collectMainUI, Context context, String str, int i16, v35 v35Var, c60 c60Var) {
        collectMainUI.getClass();
        Toast toastMakeText = co.a.makeText(context, "", 0);
        View viewInflate = View.inflate(context, R.layout.rq, null);
        ((WeImageView) viewInflate.findViewById(R.id.oe2)).setImageResource(i16);
        ((TextView) viewInflate.findViewById(R.id.oe3)).setText(str);
        toastMakeText.setGravity(17, 0, 0);
        toastMakeText.setView(viewInflate);
        toastMakeText.show();
        new q3().postDelayed(new u1(collectMainUI, toastMakeText, v35Var, c60Var), 750L);
    }

    public static void R6(CollectMainUI collectMainUI, ba4 ba4Var) {
        collectMainUI.getClass();
        if (ba4Var == null || x8.K0(ba4Var.f395390e)) {
            m2.j("MicroMsg.CollectMainUI", "empty item return", null);
            return;
        }
        j1.i();
        String str = (String) j1.u().d().m(y2.USERINFO_WALLET_F2F_COLLECT_BOTTOM_LEFT_ICON_URL_STRING_SYNC, "");
        if (x8.K0(str)) {
            collectMainUI.f90988u1.setVisibility(8);
        } else {
            collectMainUI.f90988u1.setUrl(str);
            collectMainUI.f90988u1.setVisibility(0);
        }
        collectMainUI.f90990v1.setText(ba4Var.f395390e);
        if (x8.K0(ba4Var.f395394i)) {
            collectMainUI.f90992w1.setVisibility(4);
        } else {
            collectMainUI.f90992w1.setText(ba4Var.f395394i);
            collectMainUI.f90992w1.setVisibility(0);
        }
        if (ba4Var.f395395m == 1) {
            collectMainUI.f90995x1.setVisibility(0);
        } else {
            collectMainUI.f90995x1.setVisibility(8);
        }
        int i16 = ba4Var.f395389d;
        if (i16 == 1) {
            g0 g0Var = g0.INSTANCE;
            g0Var.c(14526, 1, 1, ba4Var.f395390e, "", "", "", 1);
            if (ba4Var.f395395m == 1) {
                g0Var.c(14526, 3, 1, ba4Var.f395390e, "", "", "", 1);
            }
        } else if (i16 == 2) {
            g0 g0Var2 = g0.INSTANCE;
            g0Var2.c(14526, 1, 2, ba4Var.f395390e, "", "", ba4Var.f395391f, 1);
            if (ba4Var.f395395m == 1) {
                g0Var2.c(14526, 3, 2, ba4Var.f395390e, "", "", ba4Var.f395391f, 1);
            }
        } else if (i16 == 3) {
            g0 g0Var3 = g0.INSTANCE;
            g0Var3.c(14526, 1, 3, ba4Var.f395390e, ba4Var.f395392g, ba4Var.f395393h, "", 1);
            if (ba4Var.f395395m == 1) {
                g0Var3.c(14526, 3, 3, ba4Var.f395390e, ba4Var.f395392g, ba4Var.f395393h, "", 1);
            }
        }
        collectMainUI.f90998y1.setOnClickListener(new h1(collectMainUI, ba4Var));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletPreferenceUI
    public boolean N6(int i16, int i17, String str, n1 n1Var) {
        return false;
    }

    public void S6() {
        if (v0.f222870e == null) {
            v0.f222870e = new v0();
        }
        v0 v0Var = v0.f222870e;
        this.f90978p1 = v0Var;
        v0Var.getClass();
        j1.i();
        j1.n().f345592b.a(5174, v0Var);
        v0 v0Var2 = this.f90978p1;
        g1 g1Var = new g1(this);
        v0Var2.getClass();
        j1.i();
        String str = (String) j1.u().d().m(y2.USERINFO_WALLET_F2F_COLLECT_PAY_URL_STRING_SYNC, "");
        j1.i();
        String str2 = (String) j1.u().d().m(y2.USERINFO_WALLET_F2F_COLLECT_TRUE_NAME_STRING_SYNC, "");
        j1.i();
        int iIntValue = ((Integer) j1.u().d().m(y2.USERINFO_WALLET_F2F_COLLECT_PAY_URL_ERROR_LEVEL_INT_SYNC, -1)).intValue();
        ba4 ba4VarC7 = null;
        if (x8.K0(str)) {
            m2.j("MicroMsg.F2fGetPayUrlManager", "use old payurl", null);
            rf4.v1 v1Var = ((a3) n0.c(a3.class)).Ma().f345168f;
            str = v1Var != null ? v1Var.field_ftf_pay_url : null;
        }
        m2.j("MicroMsg.CollectMainUI", "get cache: %s, %s, %s", str, str2, Integer.valueOf(iIntValue));
        this.f90989v.setVisibility(0);
        this.M = str;
        this.R = iIntValue;
        this.N = str2;
        try {
            j1.i();
            ba4VarC7 = c7(new JSONObject((String) j1.u().d().m(y2.USERINFO_WALLET_F2F_COLLECT_BOTTOM_MENU_STRING_SYNC, "")));
        } catch (JSONException e16) {
            m2.n("MicroMsg.CollectMainUI", e16, "", new Object[0]);
        }
        ArrayList arrayList = new ArrayList();
        try {
            j1.i();
            String str3 = (String) j1.u().d().m(y2.USERINFO_WALLET_F2F_COLLECT_UPRIGHT_MENU_STRING_SYNC, "");
            if (!x8.K0(str3)) {
                JSONArray jSONArray = new JSONArray(str3);
                for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                    arrayList.add(c7(jSONArray.getJSONObject(i16)));
                }
            }
        } catch (JSONException e17) {
            m2.n("MicroMsg.CollectMainUI", e17, "", new Object[0]);
        }
        R6(this, ba4VarC7);
        d7(arrayList);
        if (this.f90997y0 == 1) {
            j1.i();
            this.f90980q1 = ((Integer) j1.u().d().m(y2.USERINFO_WALLET_COLLECT_BUSITYPE_INT_SYNC, -1)).intValue();
            j1.i();
            this.f90982r1 = (String) j1.u().d().m(y2.USERINFO_WALLET_COLLECT_BUSIURL_STRING_SYNC, "");
        }
        ep1.r1 r1Var = new ep1.r1();
        ((HashMap) v0Var2.f222871d).put(r1Var, g1Var);
        j1.i();
        j1.n().f345592b.g(r1Var);
    }

    public final void T6(v35 v35Var, c60 c60Var) {
        int i16;
        int i17;
        m2.j("MicroMsg.CollectMainUI", "doSaveQrCode", null);
        Bitmap bitmap = this.L;
        if (bitmap == null || bitmap.isRecycled()) {
            m2.s("MicroMsg.CollectMainUI", "save ftf pay qrcode failed: bmp null", null);
            co.a.makeText(getContext(), getString(R.string.b_v), 1).show();
        } else {
            Bitmap bitmapA = ep1.r.a(this, this.M, w1.s(), this.f90980q1, this.f90982r1, true, j.d(this, 197.0f), this.X1, false, this.R, 0.0f, true);
            int i18 = 0;
            if (bitmapA == null || bitmapA.isRecycled()) {
                i16 = 1;
            } else {
                if (this.W) {
                    g0.INSTANCE.c(11343, 1, Integer.valueOf((int) Math.round(this.T * 100.0d)));
                } else {
                    g0.INSTANCE.c(11343, 0);
                }
                if (this.C) {
                    i16 = 1;
                    i17 = 0;
                } else {
                    this.B = (ScrollView) ((ViewStub) findViewById(R.id.c44)).inflate();
                    b7();
                    i16 = 1;
                    this.C = true;
                    i17 = 250;
                }
                this.B.setVisibility(4);
                ((ImageView) this.B.findViewById(R.id.c3y)).setImageBitmap(this.L);
                TextView textView = (TextView) this.B.findViewById(R.id.c40);
                TextView textView2 = (TextView) this.B.findViewById(R.id.c41);
                LinearLayout linearLayout = (LinearLayout) this.B.findViewById(R.id.c5j);
                LinearLayout linearLayout2 = (LinearLayout) this.B.findViewById(R.id.c3x);
                TextView textView3 = (TextView) this.B.findViewById(R.id.c3u);
                TextView textView4 = (TextView) this.B.findViewById(R.id.c3v);
                TextView textView5 = (TextView) this.B.findViewById(R.id.c3w);
                String strK = com.tencent.mm.wallet_core.ui.r1.K(com.tencent.mm.wallet_core.ui.r1.z(w1.s()), 10);
                String strA7 = a7();
                if (!x8.K0(strA7)) {
                    strK = strK + getString(R.string.b_m, strA7);
                }
                if (this.f90980q1 != i16) {
                    x xVar = (x) n0.c(x.class);
                    float textSize = textView.getTextSize();
                    ((w90.e) xVar).getClass();
                    textView.setText(a0.j(this, strK, textSize));
                } else if (x8.K0(null)) {
                    x xVar2 = (x) n0.c(x.class);
                    float textSize2 = textView.getTextSize();
                    ((w90.e) xVar2).getClass();
                    textView.setText(a0.j(this, strK, textSize2));
                } else {
                    textView.setText((CharSequence) null);
                    x xVar3 = (x) n0.c(x.class);
                    float textSize3 = textView2.getTextSize();
                    ((w90.e) xVar3).getClass();
                    textView2.setText(a0.j(this, strK, textSize3));
                    textView2.setVisibility(0);
                }
                if (this.W) {
                    if (x8.K0(this.V)) {
                        textView4.setVisibility(8);
                    } else {
                        textView4.setText(this.V);
                        textView4.setVisibility(0);
                    }
                    textView3.setText(W6());
                    textView5.setText(com.tencent.mm.wallet_core.ui.r1.o(this.T));
                    linearLayout2.setVisibility(0);
                } else {
                    linearLayout2.setVisibility(8);
                }
                ((m70.g) ((b0) n0.c(b0.class))).ma(this, new y0(this, linearLayout, true, v35Var, c60Var, i17), new z0(this));
                i18 = i16;
            }
            if (i18 == 0) {
                m2.s("MicroMsg.CollectMainUI", "save ftf pay qrcode fail", null);
                co.a.makeText(getContext(), getString(R.string.b_v), i16).show();
            }
        }
        ((h0) getPreferenceScreen()).notifyDataSetChanged();
    }

    public final void U6() {
        wq4.r1 r1VarB = rf4.g0.b();
        if (r1VarB == null) {
            r1VarB = new wq4.r1();
        }
        new m(this.T, this.U, this.O1, r1VarB.f408632i, r1VarB.f408633m, String.valueOf(r1VarB.f408631h), this.G1, Y6(), false, "").j().s(new x1(this));
    }

    public final void V6(int i16) {
        int iZ6 = Z6();
        String strY6 = Y6();
        String strX6 = X6();
        m2.j("MicroMsg.CollectMainUI", "doSceneSaveQrcodeNotify notifyType:%s\uff0camount: %s,memo: %s,url: %s,mSaveNotifyInfo:%s", Integer.valueOf(i16), Integer.valueOf(iZ6), strY6, strX6, this.G1);
        j1.d().g(new s1(i16, iZ6, strY6, strX6, this.G1));
    }

    public String W6() {
        return com.tencent.mm.wallet_core.ui.r1.y(this.U);
    }

    public final String X6() {
        if (this.W) {
            if (!x8.K0(this.Q)) {
                return this.Q;
            }
            m2.s("MicroMsg.CollectMainUI", "func[refreshQRCodeArea] : mFixedPayUrl null", null);
            return "";
        }
        if (!x8.K0(this.M)) {
            return this.M;
        }
        m2.s("MicroMsg.CollectMainUI", "func[refreshQRCodeArea] : mPayUrl null", null);
        return "";
    }

    public final String Y6() {
        return (!this.f90979q.isShown() || x8.J0(this.f90979q.getText())) ? "" : this.f90979q.getText().toString();
    }

    public final int Z6() {
        if (!this.f90981r.isShown() || x8.J0(this.f90981r.getText())) {
            return 0;
        }
        return Integer.parseInt(com.tencent.mm.wallet_core.ui.r1.j0("" + ((Object) this.f90981r.getText()), "100", 0, RoundingMode.HALF_UP).toString());
    }

    public String a7() {
        if (x8.K0(this.N)) {
            String strQ = ((a3) n0.c(a3.class)).Ma().q();
            this.N = strQ;
            this.N = com.tencent.mm.wallet_core.ui.r1.A(strQ);
        }
        return this.N;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable == null || editable.toString().equals("")) {
            this.J1.b(false);
            return;
        }
        this.J1.b(true);
        if (editable.length() <= 16) {
            this.O1 = editable.toString();
            return;
        }
        PasterEditText pasterEditText = (PasterEditText) this.K1.findViewById(R.id.c3k);
        pasterEditText.setText(editable.toString().substring(0, 16));
        String strSubstring = editable.toString().substring(0, 16);
        this.O1 = strSubstring;
        pasterEditText.setSelection(strSubstring.length());
    }

    public void b7() {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    public final ba4 c7(JSONObject jSONObject) {
        ba4 ba4Var = new ba4();
        ba4Var.f395389d = jSONObject.optInt("type", -1);
        ba4Var.f395391f = jSONObject.optString("url", "");
        ba4Var.f395390e = jSONObject.optString("wording", "");
        ba4Var.f395392g = jSONObject.optString("waapp_username", "");
        ba4Var.f395393h = jSONObject.optString("waapp_path", "");
        return ba4Var;
    }

    public void d7(List list) {
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ba4 ba4Var = (ba4) it.next();
                int i16 = ba4Var.f395389d;
                if (i16 == 1) {
                    g0.INSTANCE.c(14526, 2, 1, ba4Var.f395390e, "", "", "", 1);
                } else if (i16 == 2) {
                    g0.INSTANCE.c(14526, 2, 2, ba4Var.f395390e, "", "", ba4Var.f395391f, 1);
                } else if (i16 == 3) {
                    g0.INSTANCE.c(14526, 2, 3, ba4Var.f395390e, ba4Var.f395392g, ba4Var.f395393h, "", 1);
                }
            }
        }
        this.K.setOnClickListener(new k1(this, list));
    }

    public final void e7() {
        double d16;
        List list = this.S;
        if (list == null || ((LinkedList) list).size() <= 0) {
            d16 = 0.0d;
        } else {
            this.f90999z.setBackgroundResource(R.drawable.pm);
            ((h0) this.f90996y).t();
            int i16 = 0;
            d16 = 0.0d;
            while (i16 < ((LinkedList) list).size()) {
                f2 f2Var = (f2) ((LinkedList) list).get(i16);
                String str = "" + i16;
                k2 k2Var = i16 == ((LinkedList) list).size() - 1 ? new k2(this, R.layout.zh) : new k2(this);
                k2Var.J(str);
                String strZ = f2Var.f222760n;
                if (x8.K0(strZ) && !x8.K0(f2Var.f222753d)) {
                    strZ = com.tencent.mm.wallet_core.ui.r1.z(f2Var.f222753d);
                }
                k2Var.P = strZ;
                k2Var.N = f2Var.f222753d;
                int i17 = f2Var.f222759m;
                if (i17 == 0) {
                    k2Var.O(R.string.b_i);
                    ((h0) this.f90996y).d(k2Var, -1);
                } else if (i17 == 1) {
                    if (f2Var.f263920s) {
                        double d17 = f2Var.f222755f;
                        d16 += d17;
                        k2Var.P(com.tencent.mm.wallet_core.ui.r1.n(d17, f2Var.f222756g));
                    } else {
                        k2Var.O(R.string.b_g);
                    }
                    ((h0) this.f90996y).d(k2Var, -1);
                } else if (i17 == 2) {
                    k2Var.O(R.string.b_f);
                    ((h0) this.f90996y).d(k2Var, -1);
                } else {
                    ((h0) this.f90996y).d(k2Var, -1);
                }
                i16++;
            }
            ((h0) this.f90996y).notifyDataSetChanged();
            this.f90985t.setText(com.tencent.mm.wallet_core.ui.r1.n(d16, ((f2) ((LinkedList) list).get(0)).f222756g));
            this.f90985t.setVisibility(0);
        }
        if (list == null || ((LinkedList) list).size() <= 0) {
            this.f90985t.setVisibility(8);
            View view = this.f90991w;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/collect/ui/CollectMainUI", "refreshPayerInfoArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/collect/ui/CollectMainUI", "refreshPayerInfoArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = this.A;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/collect/ui/CollectMainUI", "refreshPayerInfoArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/collect/ui/CollectMainUI", "refreshPayerInfoArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        this.f90998y1.setBackgroundResource(R.drawable.pn);
        View view3 = this.f90991w;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal2 = c.f279565a;
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/collect/ui/CollectMainUI", "refreshPayerInfoArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/collect/ui/CollectMainUI", "refreshPayerInfoArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (d16 <= 0.0d || ((LinkedList) list).size() < 1) {
            return;
        }
        View view4 = this.f91000z1;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/collect/ui/CollectMainUI", "refreshPayerInfoArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/collect/ui/CollectMainUI", "refreshPayerInfoArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view5 = this.A;
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(0);
        Collections.reverse(arrayList5);
        ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/collect/ui/CollectMainUI", "refreshPayerInfoArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(view5, "com/tencent/mm/plugin/collect/ui/CollectMainUI", "refreshPayerInfoArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public void f7() {
        this.f90976p.setImageBitmap(null);
        boolean z16 = this.W;
        e eVar = this.X1;
        if (z16) {
            if (x8.K0(this.Q)) {
                m2.s("MicroMsg.CollectMainUI", "func[refreshQRCodeArea] : mFixedPayUrl null", null);
                return;
            } else {
                this.L = ep1.r.a(this, this.Q, w1.s(), this.f90980q1, this.f90982r1, true, j.d(this, 197.0f), eVar, false, this.R, 0.0f, true);
            }
        } else if (x8.K0(this.M)) {
            m2.s("MicroMsg.CollectMainUI", "func[refreshQRCodeArea] : mPayUrl null", null);
            return;
        } else {
            this.L = ep1.r.a(this, this.M, w1.s(), this.f90980q1, this.f90982r1, true, j.d(this, 197.0f), eVar, false, this.R, 0.0f, true);
        }
        Bitmap bitmap = this.L;
        if (bitmap == null || bitmap.isRecycled()) {
            String str = this.Q;
            if (str == null) {
                str = "";
            }
            m2.s("MicroMsg.CollectMainUI", "func[refreshQRCodeArea] : bmp null ,mFixedPayUrl=".concat(str), null);
        } else {
            this.f90976p.setImageBitmap(this.L);
        }
        if (!this.W) {
            this.f90983s.setVisibility(8);
            this.f90981r.setVisibility(8);
            this.f90979q.setVisibility(8);
            View viewFindViewById = findViewById(R.id.c39);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/collect/ui/CollectMainUI", "refreshQRCodeArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/collect/ui/CollectMainUI", "refreshQRCodeArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        this.f90981r.setPrefix(W6());
        this.f90981r.setText(com.tencent.mm.wallet_core.ui.r1.o(this.T));
        this.f90981r.setVisibility(0);
        if (x8.K0(this.V)) {
            this.f90979q.setVisibility(8);
        } else {
            TextView textView = this.f90979q;
            x xVar = (x) n0.c(x.class);
            AppCompatActivity context = getContext();
            String str2 = this.V;
            float textSize = this.f90979q.getTextSize();
            ((w90.e) xVar).getClass();
            textView.setText(a0.j(context, str2, textSize));
            this.f90979q.setVisibility(0);
        }
        View viewFindViewById2 = findViewById(R.id.c39);
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/collect/ui/CollectMainUI", "refreshQRCodeArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/collect/ui/CollectMainUI", "refreshQRCodeArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.e4, R.anim.ed);
    }

    public void g7() {
        if (x8.K0(this.M)) {
            m2.s("MicroMsg.CollectMainUI", "func[refreshView], mPayUrl null.", null);
            return;
        }
        if (this.f90980q1 == 1) {
            if (!x8.K0(null)) {
                this.f90993x.setText((CharSequence) null);
            }
            if (!x8.K0(null)) {
                TextView textView = (TextView) findViewById(R.id.c3d);
                textView.setText((CharSequence) null);
                textView.setVisibility(0);
            }
        }
        f7();
        e7();
        wq4.r1 r1VarB = rf4.g0.b();
        int i16 = this.W ? 33 : 32;
        if (r1VarB != null) {
            g0.INSTANCE.c(13447, Integer.valueOf(i16), r1VarB.f408632i, r1VarB.f408633m, this.M, Double.valueOf(this.T), Long.valueOf(x8.i1()), Long.valueOf(r1VarB.f408631h), r1VarB.f408634n, r1VarB.f408635o);
        }
        if (x8.K0(this.f90984s1)) {
            this.I.setVisibility(8);
            return;
        }
        this.f90969J.setText(this.f90984s1);
        this.f90969J.setOnClickListener(new e1(this));
        this.I.setVisibility(0);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getHeaderResourceId() {
        return R.layout.zc;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.za;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.l;
    }

    public final void h7() {
        getWindow().getDecorView().post(new hp1.v0(this));
    }

    public final void i7(v35 v35Var) {
        o3 o3Var;
        if (v35Var == null) {
            m2.j("MicroMsg.CollectMainUI", "actionInfo is null", null);
            return;
        }
        m2.j("MicroMsg.CollectMainUI", "actionInfo.action_type\uff1a%s", Integer.valueOf(v35Var.f412213d));
        int i16 = v35Var.f412213d;
        if (i16 != 0) {
            if (i16 != 1) {
                if (i16 == 2) {
                    j7(v35Var.f412215f);
                    return;
                }
                if (i16 != 3) {
                    m2.j("MicroMsg.CollectMainUI", "unknow actionInfo.action_type", null);
                    return;
                }
                ul ulVar = v35Var.f412216g;
                if (ulVar == null) {
                    m2.j("MicroMsg.CollectMainUI", " bottomCell == null", null);
                    return;
                }
                this.f90970h = 3;
                this.f90974n = new i1((Context) getContext(), 1, true);
                TextView textView = new TextView(getContext());
                textView.setGravity(17);
                textView.setHeight(is4.a.b(getContext(), 56));
                textView.setTextSize(12.0f);
                textView.setTextColor(getResources().getColor(R.color.FG_1));
                textView.setText(ulVar.f411709d);
                this.f90974n.r(textView, false);
                i1 i1Var = this.f90974n;
                i1Var.Q1 = true;
                i1Var.f198461i = new hp1.s1(this, ulVar);
                i1Var.f198469q = new t1(this, ulVar);
                i1Var.u();
                return;
            }
            pl3 pl3Var = v35Var.f412214e;
            if (pl3Var == null || ((o3Var = this.f90973m) != null && o3Var.h())) {
                m2.j("MicroMsg.CollectMainUI", "mHalfBottomDialog != null || mHalfBottomDialog.isShowing() || halfPage == null ", null);
                return;
            }
            i1 i1Var2 = this.f90974n;
            if (i1Var2 != null && i1Var2.i()) {
                m2.j("MicroMsg.CollectMainUI", "mBottomSheet != null && mBottomSheet.isShowing()", null);
                return;
            }
            m2.j("MicroMsg.CollectMainUI", "showHalfDialog", null);
            w35 w35Var = pl3Var.f407441f;
            w35 w35Var2 = pl3Var.f407442g;
            this.f90970h = 4;
            o3 o3Var2 = new o3(getContext(), 1, 3);
            this.f90973m = o3Var2;
            o3Var2.m(w35Var.f413131d, w35Var2.f413131d);
            o3 o3Var3 = this.f90973m;
            l1 l1Var = new l1(this, w35Var);
            m1 m1Var = new m1(this, w35Var2);
            o3Var3.D = l1Var;
            o3Var3.E = m1Var;
            if (pl3Var.f407439d.f402188d == 2) {
                View viewInflate = View.inflate(getContext(), R.layout.z_, null);
                ((ImageView) viewInflate.findViewById(R.id.aa_)).setOnClickListener(new hp1.n1(this));
                TextView textView2 = (TextView) viewInflate.findViewById(R.id.c2l);
                textView2.setText(pl3Var.f407439d.f402189e);
                oj.o0(textView2.getPaint(), 0.8f);
                this.f90973m.r(viewInflate);
            } else {
                View viewInflate2 = View.inflate(getContext(), R.layout.z9, null);
                TextView textView3 = (TextView) viewInflate2.findViewById(R.id.gwd);
                textView3.setText(pl3Var.f407439d.f402189e);
                oj.o0(textView3.getPaint(), 0.8f);
                this.f90973m.r(viewInflate2);
            }
            View viewInflate3 = View.inflate(getContext(), R.layout.z8, null);
            ((TextView) viewInflate3.findViewById(R.id.gw8)).setText(pl3Var.f407440e);
            this.f90973m.j(viewInflate3);
            this.f90973m.A();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.hdw);
        setBackBtn(new z1(this));
        this.f90996y = getPreferenceScreen();
        this.f90989v = (RelativeLayout) findViewById(R.id.m7g);
        ((ViewGroup) findViewById(R.id.c59)).setBackgroundColor(getResources().getColor(R.color.am));
        this.f90991w = findViewById(R.id.c3p);
        this.f91000z1 = findViewById(R.id.c3q);
        this.f90981r = (WalletTextView) findViewById(R.id.c36);
        this.f90979q = (TextView) findViewById(R.id.c35);
        this.f90983s = (TextView) findViewById(R.id.c37);
        this.f90985t = (TextView) findViewById(R.id.c3o);
        this.I = (LinearLayout) findViewById(R.id.kfo);
        this.f90969J = (TextView) findViewById(R.id.af7);
        this.f90999z = (RelativeLayout) findViewById(R.id.c3e);
        this.A = findViewById(R.id.c3b);
        this.Y = LayoutInflater.from(this).inflate(R.layout.zb, (ViewGroup) null, false);
        this.f90987u = (TextView) findViewById(R.id.c3z);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(getString(R.string.b_n));
        spannableStringBuilder.setSpan(new d7(6, new hp1.a2(this), true), 0, spannableStringBuilder.length(), 18);
        this.f90987u.setText(spannableStringBuilder);
        this.f90987u.setClickable(true);
        this.f90987u.setOnTouchListener(new w0(this));
        getListView().addFooterView(this.Y, null, false);
        getListView().setFooterDividersEnabled(false);
        this.f90976p = (ImageView) findViewById(R.id.c3a);
        this.f90993x = (TextView) findViewById(R.id.c46);
        TextView textView = (TextView) findViewById(R.id.c5o);
        this.H = textView;
        textView.setClickable(true);
        this.H.setOnTouchListener(new w0(this));
        this.f90977p0 = new SpannableStringBuilder(getString(R.string.b_7));
        this.f90994x0 = new SpannableStringBuilder(getString(R.string.b_8));
        d7 d7Var = new d7(6, new b2(this), true);
        d7 d7Var2 = new d7(6, new c2(this), true);
        SpannableStringBuilder spannableStringBuilder2 = this.f90977p0;
        spannableStringBuilder2.setSpan(d7Var, 0, spannableStringBuilder2.length(), 18);
        SpannableStringBuilder spannableStringBuilder3 = this.f90994x0;
        spannableStringBuilder3.setSpan(d7Var2, 0, spannableStringBuilder3.length(), 18);
        this.H.setText(this.f90977p0);
        this.K = (RelativeLayout) findViewById(R.id.c4j);
        this.f90976p.setOnLongClickListener(new d2(this));
        this.D = findViewById(R.id.c3s);
        this.E = (ImageView) findViewById(R.id.c4v);
        this.F = (TextView) findViewById(R.id.c52);
        this.G = (TextView) findViewById(R.id.c50);
        this.f90988u1 = (CdnImageView) findViewById(R.id.c1d);
        this.f90990v1 = (TextView) findViewById(R.id.c1g);
        this.f90992w1 = (TextView) findViewById(R.id.c1h);
        this.f90995x1 = (ImageView) findViewById(R.id.c1f);
        this.f90998y1 = (ViewGroup) findViewById(R.id.c1e);
        this.f90999z.postDelayed(new e2(this), 300L);
        WalletGetBulletinEvent walletGetBulletinEvent = new WalletGetBulletinEvent();
        walletGetBulletinEvent.f52296g.f212979a = "8";
        walletGetBulletinEvent.f181874d = new hp1.n0(this, walletGetBulletinEvent);
        walletGetBulletinEvent.e();
        this.C1 = (LinearLayout) findViewById(R.id.c49);
        this.D1 = (TextView) findViewById(R.id.c4c);
        this.E1 = (Button) findViewById(R.id.c4_);
        this.F1 = (Button) findViewById(R.id.c4b);
    }

    public final void j7(c60 c60Var) {
        if (c60Var == null) {
            m2.j("MicroMsg.CollectMainUI", " coverInfo == null", null);
            return;
        }
        m2.j("MicroMsg.CollectMainUI", "showCoverUI", null);
        this.C1.setVisibility(0);
        this.C1.setOnClickListener(new o1(this));
        ViewGroup.LayoutParams layoutParams = this.C1.getLayoutParams();
        layoutParams.height = this.f90999z.getHeight();
        this.C1.setLayoutParams(layoutParams);
        this.D1.setText(c60Var.f396186d);
        this.E1.setText(c60Var.f396187e.f413131d);
        this.E1.setOnClickListener(new p1(this, c60Var));
        this.F1.setText(c60Var.f396188f.f413131d);
        this.F1.setOnClickListener(new hp1.r1(this, c60Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x006c  */
    @Override // ep1.u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void k5(ep1.g2 r8) {
        /*
            Method dump skipped, instructions count: 241
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.collect.ui.CollectMainUI.k5(ep1.g2):void");
    }

    public void k7() {
        j1.i();
        if (((String) j1.u().d().l(327731, "0")).equals("0")) {
            r1 r1Var = new r1(getContext());
            this.H1 = r1Var;
            r1Var.t(getResources().getString(R.string.b_6));
            r1 r1Var2 = this.H1;
            r1Var2.g(com.tencent.mm.wallet_core.model.c2.a());
            r1Var2.a(true);
            r1Var2.m(R.string.ke7);
            r1Var2.l(new q1(this));
            r1Var2.o();
            j1.i();
            j1.u().d().w(327731, "1");
            j1.i();
            j1.u().d().i(true);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 != 4096) {
            if (i16 != 4097) {
                return;
            }
            this.f90972l1 = w1.k();
            return;
        }
        if (i17 != -1 || intent == null) {
            this.W = false;
        } else {
            this.Q = intent.getStringExtra("ftf_pay_url");
            this.R = intent.getIntExtra("key_error_level", -1);
            this.T = intent.getDoubleExtra("ftf_fixed_fee", 0.0d);
            this.U = intent.getStringExtra("ftf_fixed_fee_type");
            this.V = intent.getStringExtra("ftf_fixed_desc");
            this.P = intent.getStringExtra("key_currency_unit");
            this.H.setText(this.f90994x0);
            this.W = true;
        }
        g7();
        h7();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletPreferenceUI, com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        fixStatusbar(true);
        super.onCreate(bundle);
        this.W1 = false;
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        if (attributes.screenBrightness < 0.85f) {
            attributes.screenBrightness = 0.85f;
            getWindow().setAttributes(attributes);
        }
        setIsDarkActionbarBg(true);
        setNavigationbarColor(getResources().getColor(R.color.am));
        setActionbarElementColor(getResources().getColor(R.color.an));
        hideActionbarLine();
        getContentView().setBackgroundColor(getResources().getColor(R.color.am));
        j1.i();
        this.f90997y0 = ((Integer) j1.u().d().m(y2.USERINFO_WALLET_REGION_TYPE_INT_SYNC, 0)).intValue();
        this.f90972l1 = w1.k();
        g0.INSTANCE.c(14021, 2, Integer.valueOf(getIntent().getIntExtra("key_from_scene", 1)));
        overridePendingTransition(R.anim.ea, R.anim.e6);
        LinkedList linkedList = (LinkedList) f.ga().ma().f222869d;
        if (!linkedList.contains(this)) {
            linkedList.add(this);
        }
        initView();
        S6();
        g7();
        this.f90975o = (Vibrator) getSystemService("vibrator");
        this.X = x8.i1();
        if (Z1 < 0) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            Z1 = (displayMetrics.widthPixels / 2) - j.d(getContext(), 20.0f);
            f90968a2 = j.d(getContext(), 60.0f);
            j.d(getContext(), 40.0f);
            j.d(getContext(), 70.0f);
        }
        h7();
        com.tencent.mm.wallet_core.model.n1.d(16, 0);
        j1.d().a(3781, this);
        z3 z3Var = new z3(this);
        this.R1 = z3Var;
        z3Var.f197543b = new c1(this);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletPreferenceUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        ImageView imageView = this.f90976p;
        if (imageView != null) {
            imageView.setImageBitmap(null);
        }
        Bitmap bitmap = this.L;
        if (bitmap != null && !bitmap.isRecycled()) {
            m2.j("MicroMsg.CollectMainUI", "bitmap recycle %s", bitmap);
            bitmap.recycle();
        }
        ((LinkedList) f.ga().ma().f222869d).remove(this);
        this.f90975o.cancel();
        v0 v0Var = this.f90978p1;
        if (v0Var != null) {
            HashMap map = (HashMap) v0Var.f222871d;
            for (Map.Entry entry : map.entrySet()) {
                m2.j("MicroMsg.F2fGetPayUrlManager", "uninit, do cancel netscene", null);
                j1.i();
                j1.n().f345592b.d((n1) entry.getKey());
            }
            map.clear();
            j1.i();
            j1.n().f345592b.s(5174, v0Var);
        }
        s20.f fVar = (s20.f) n0.c(s20.f.class);
        e eVar = this.X1;
        ((r20.e) fVar).getClass();
        yy0.w0.e(eVar);
        j1.d().s(3781, this);
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        ((c0) ((vr.b2) n0.c(vr.b2.class))).fa(this, this);
        z3 z3Var = this.R1;
        if (z3Var != null) {
            z3Var.d();
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(r rVar, Preference preference) {
        return false;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ((c0) ((vr.b2) n0.c(vr.b2.class))).aa(this, this);
        this.R1.e();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.CollectMainUI", "errType: %d,errCode: %d,errMsg: %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (n1Var instanceof s1) {
            m2.j("MicroMsg.CollectMainUI", "scene is NetSceneF2fQrcodeSaveNotify", null);
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        super.onWindowFocusChanged(z16);
        if (z16) {
            this.R1.e();
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletPreferenceUI
    public void setStatusColor() {
        setActionbarColor(getResources().getColor(R.color.am));
        setActionbarElementColor(getResources().getColor(R.color.an));
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(ap1.c.class);
    }

    @Override // com.tencent.mm.sdk.platformtools.i7
    public void t0(String str, long j16, boolean z16) {
        r1 r1Var;
        o3 o3Var;
        v1 v1Var;
        com.tencent.mm.ui.widget.dialog.g0 g0Var;
        m2.j("MicroMsg.CollectMainUI", "do screen shot", null);
        g0 g0Var2 = g0.INSTANCE;
        g0Var2.c(13944, 9);
        if (this.A1 != null) {
            g0Var2.c(20032, "wxface2face", "ScreenShot", "", "", "", "", 1, Integer.valueOf(this.A1.f412213d), 0, X6(), Integer.valueOf(Z6()), Y6());
        }
        i1 i1Var = this.I1;
        if ((i1Var != null && i1Var.i()) || (((r1Var = this.H1) != null && (g0Var = r1Var.f198589c) != null && g0Var.isShowing()) || (((o3Var = this.J1) != null && o3Var.h()) || ((v1Var = this.Q1) != null && v1Var.f())))) {
            m2.j("MicroMsg.CollectMainUI", "helper.isShowing() || isShowTips, do not showScreen Action", null);
        } else {
            i7(this.A1);
            V6(1);
        }
    }
}
