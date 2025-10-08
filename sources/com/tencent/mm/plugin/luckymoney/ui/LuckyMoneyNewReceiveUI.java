package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.autogen.mmdata.rpt.RedEnvSendWithEmoticonClickStruct;
import com.tencent.mm.chatting.component.ListScrollPAGView;
import com.tencent.mm.emoji.view.BaseEmojiView;
import com.tencent.mm.repairer.config.global.RepairerConfigRfxPaySwitch;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewReceiveUI;", "Lcom/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBaseUI;", "<init>", "()V", "com/tencent/mm/plugin/luckymoney/ui/hd", "plugin-wxpay_release"}, k = 1, mv = {1, 9, 0})
@rg0.a2
@tw4.a(7)
@p55.d(0)
/* loaded from: classes10.dex */
public final class LuckyMoneyNewReceiveUI extends LuckyMoneyBaseUI {
    public static final hd F1 = new hd(null);
    public ImageView A;
    public long A1;
    public View B;
    public View C;
    public MMPAGView D;
    public int D1;
    public View E;
    public MMPAGView F;
    public s65.v1 G;
    public kotlinx.coroutines.x0 H;
    public float I;

    /* renamed from: J, reason: collision with root package name */
    public float f137609J;
    public View K;
    public ListScrollPAGView L;
    public s65.v1 M;
    public ViewGroup N;
    public RelativeLayout P;
    public BaseEmojiView Q;
    public TextView R;
    public LinearLayout S;
    public String T;
    public String U;
    public String V;
    public rf4.k1 W;
    public long X;
    public IEmojiInfo Y;
    public String Z;

    /* renamed from: h, reason: collision with root package name */
    public LinearLayout f137610h;

    /* renamed from: i, reason: collision with root package name */
    public ImageView f137611i;

    /* renamed from: l1, reason: collision with root package name */
    public int f137612l1;

    /* renamed from: m, reason: collision with root package name */
    public TextView f137613m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f137614n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f137615o;

    /* renamed from: p, reason: collision with root package name */
    public Button f137616p;

    /* renamed from: p0, reason: collision with root package name */
    public int f137617p0;

    /* renamed from: p1, reason: collision with root package name */
    public int f137618p1;

    /* renamed from: q, reason: collision with root package name */
    public ImageView f137619q;

    /* renamed from: q1, reason: collision with root package name */
    public String f137620q1;

    /* renamed from: r, reason: collision with root package name */
    public View f137621r;

    /* renamed from: r1, reason: collision with root package name */
    public String f137622r1;

    /* renamed from: s, reason: collision with root package name */
    public ImageView f137623s;

    /* renamed from: s1, reason: collision with root package name */
    public ResultReceiver f137624s1;

    /* renamed from: t, reason: collision with root package name */
    public TextView f137625t;

    /* renamed from: t1, reason: collision with root package name */
    public int f137626t1;

    /* renamed from: u, reason: collision with root package name */
    public TextView f137627u;

    /* renamed from: u1, reason: collision with root package name */
    public int f137628u1;

    /* renamed from: v, reason: collision with root package name */
    public WeImageView f137629v;

    /* renamed from: v1, reason: collision with root package name */
    public long f137630v1;

    /* renamed from: w, reason: collision with root package name */
    public View f137631w;

    /* renamed from: w1, reason: collision with root package name */
    public int f137632w1;

    /* renamed from: x, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f137633x;

    /* renamed from: x0, reason: collision with root package name */
    public int f137634x0;

    /* renamed from: x1, reason: collision with root package name */
    public com.tencent.mm.plugin.luckymoney.model.y5 f137635x1;

    /* renamed from: y, reason: collision with root package name */
    public ImageView f137636y;

    /* renamed from: y0, reason: collision with root package name */
    public String f137637y0;

    /* renamed from: y1, reason: collision with root package name */
    public boolean f137638y1;

    /* renamed from: z, reason: collision with root package name */
    public ImageView f137639z;

    /* renamed from: z1, reason: collision with root package name */
    public final Set f137640z1 = new HashSet();
    public final com.tencent.mm.feature.emoji.api.q5 B1 = new nd(this);
    public int C1 = 3;
    public final com.tencent.mm.modelbase.u0 E1 = new id(this);

    static {
        new HashMap();
    }

    public final void M6(String str) {
        com.tencent.mm.plugin.luckymoney.model.s5 s5Var;
        String str2 = str == null || str.length() == 0 ? "" : str;
        String stringExtra = getIntent().getStringExtra("key_username");
        if (stringExtra == null) {
            stringExtra = "";
        }
        if (com.tencent.mm.plugin.luckymoney.model.z4.t(this.f137612l1)) {
            com.tencent.mm.plugin.luckymoney.model.y5 y5Var = this.f137635x1;
            int i16 = y5Var != null ? y5Var.f137004h : 0;
            int i17 = y5Var != null ? y5Var.f137005i : 0;
            String str3 = y5Var != null ? y5Var.f137006m : null;
            String str4 = y5Var != null ? y5Var.f137007n : null;
            String strL = com.tencent.mm.plugin.luckymoney.model.z4.l();
            String strM = nt0.w1.m();
            com.tencent.mm.plugin.luckymoney.model.y5 y5Var2 = this.f137635x1;
            s5Var = new com.tencent.mm.plugin.luckymoney.model.t5(i16, i17, str3, str4, strL, strM, stringExtra, "v1.0", y5Var2 != null ? y5Var2.P : null);
        } else if (this.f137618p1 == 3) {
            String stringExtra2 = getIntent().getStringExtra("key_live_id");
            String str5 = stringExtra2 == null ? "" : stringExtra2;
            String stringExtra3 = getIntent().getStringExtra("key_live_attach");
            String str6 = stringExtra3 == null ? "" : stringExtra3;
            com.tencent.mm.plugin.luckymoney.model.y5 y5Var3 = this.f137635x1;
            int i18 = y5Var3 != null ? y5Var3.f137004h : 0;
            int i19 = y5Var3 != null ? y5Var3.f137005i : 0;
            String str7 = y5Var3 != null ? y5Var3.f137006m : null;
            String str8 = y5Var3 != null ? y5Var3.f137007n : null;
            String strL2 = com.tencent.mm.plugin.luckymoney.model.z4.l();
            String strM2 = nt0.w1.m();
            com.tencent.mm.plugin.luckymoney.model.y5 y5Var4 = this.f137635x1;
            s5Var = new a23.b(i18, i19, str7, str8, strL2, strM2, stringExtra, "v1.0", y5Var4 != null ? y5Var4.P : null, str2, str5, str6, this.f137626t1);
        } else {
            com.tencent.mm.plugin.luckymoney.model.y5 y5Var5 = this.f137635x1;
            int i26 = y5Var5 != null ? y5Var5.f137004h : 0;
            int i27 = y5Var5 != null ? y5Var5.f137005i : 0;
            String str9 = y5Var5 != null ? y5Var5.f137006m : null;
            String str10 = y5Var5 != null ? y5Var5.f137007n : null;
            String strL3 = com.tencent.mm.plugin.luckymoney.model.z4.l();
            String strM3 = nt0.w1.m();
            com.tencent.mm.plugin.luckymoney.model.y5 y5Var6 = this.f137635x1;
            s5Var = new com.tencent.mm.plugin.luckymoney.model.s5(i26, i27, str9, str10, strL3, strM3, stringExtra, "v1.0", y5Var6 != null ? y5Var6.P : null, str2);
        }
        if (nt0.b2.J(stringExtra)) {
            String stringExtra4 = getIntent().getStringExtra("key_emoji_md5");
            String str11 = stringExtra4 != null ? stringExtra4 : "";
            s5Var.f136536g = new com.tencent.mm.plugin.luckymoney.model.o3(true ^ com.tencent.mm.sdk.platformtools.x8.K0(str11), str11);
            i13.i.a(2);
        }
        doSceneProgress(s5Var, false);
        Button button = this.f137616p;
        if (button != null) {
            button.setVisibility(8);
        }
        ImageView imageView = this.f137619q;
        com.tencent.mm.plugin.luckymoney.model.y5 y5Var7 = this.f137635x1;
        com.tencent.mm.plugin.luckymoney.model.z4.G(imageView, y5Var7 != null ? y5Var7.f137018y : 0);
    }

    public final void N6(View view, String str) {
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(view, str);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(view, 8, 25561);
    }

    public final int O6() {
        return kotlin.jvm.internal.o.b(nt0.w1.s(), this.V) ? 1 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:265:0x03c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void P6(java.lang.String r26) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1292
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewReceiveUI.P6(java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0283  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Q6(com.tencent.mm.plugin.luckymoney.model.s5 r22) {
        /*
            Method dump skipped, instructions count: 762
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewReceiveUI.Q6(com.tencent.mm.plugin.luckymoney.model.s5):void");
    }

    public final void R6(Intent intent) {
        intent.putExtra("key_detail_envelope_url", getIntent().getStringExtra("key_detail_envelope_url"));
        intent.putExtra("key_detail_envelope_md5", getIntent().getStringExtra("key_detail_envelope_md5"));
        intent.putExtra("key_detail_envelope_dynamic_url", getIntent().getStringExtra("key_detail_envelope_dynamic_url"));
        intent.putExtra("key_detail_envelope_dynamic_md5", getIntent().getStringExtra("key_detail_envelope_dynamic_md5"));
        intent.putExtra("key_detail_envelope_atmosphere_dynamic_url", getIntent().getStringExtra("key_detail_envelope_atmosphere_dynamic_url"));
        intent.putExtra("key_detail_envelope_atmosphere_dynamic_y", this.I);
        intent.putExtra("key_detail_envelope_atmosphere_dynamic_width", this.f137609J);
        intent.putExtra("key_about_url", getIntent().getStringExtra("key_about_url"));
        intent.putExtra("key_store_action_type", getIntent().getStringExtra("key_store_action_type"));
        intent.putExtra("key_story_url", getIntent().getStringExtra("key_story_url"));
        intent.putExtra("key_cropname", getIntent().getStringExtra("key_cropname"));
        intent.putExtra("key_packet_id", getIntent().getStringExtra("key_packet_id"));
        intent.putExtra("key_receive_envelope_widget_status_flag", getIntent().getIntExtra("key_receive_envelope_widget_status_flag", 0));
        intent.putExtra("key_receive_envelope_fission_info", getIntent().getStringExtra("key_receive_envelope_fission_info"));
        intent.putExtra("key_packet_create_time", getIntent().getIntExtra("key_packet_create_time", 0));
        intent.putExtra("key_packet_source", getIntent().getIntExtra("key_packet_source", 0));
        intent.putExtra("key_has_story", getIntent().getBooleanExtra("key_has_story", false));
        intent.putExtra("key_material_flag", this.f137634x0);
        intent.putExtra("key_from", getIntent().getIntExtra("key_from", 0));
        intent.putExtra("key_live_id", getIntent().getStringExtra("key_live_id"));
        intent.putExtra("key_live_attach", getIntent().getStringExtra("key_live_attach"));
        intent.putExtra("key_live_anchor_type", getIntent().getIntExtra("key_live_anchor_type", 0));
    }

    public final void S6() {
        oh5.f0 f0Var;
        Button button = this.f137616p;
        if (button != null) {
            xc3.r.INSTANCE.yb(button.getId());
            String strN = com.tencent.mm.sdk.platformtools.k2.n(com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 0), com.tencent.mm.sdk.platformtools.a3.f181960a);
            if (strN != null && strN.length() > 0 && (kotlin.jvm.internal.o.b(strN, "zh_CN") || kotlin.jvm.internal.o.b(strN, "zh_TW") || kotlin.jvm.internal.o.b(strN, "zh_HK"))) {
                return;
            }
            button.setBackgroundResource(R.drawable.amv);
            button.setText(R.string.gmm);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNewReceiveUI", "[renderOpenBtn] is null", null);
        }
    }

    public final void T6(yc2.l4 l4Var, boolean z16) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f137620q1) || bv4.n0.c(y00.w0.class) == null) {
            return;
        }
        ((yc2.p0) ((y00.w0) bv4.n0.c(y00.w0.class))).Te(l4Var, yc2.k4.f434067e, z16, 0);
    }

    public final void U6() {
        com.tencent.mm.plugin.luckymoney.model.y5 y5Var = this.f137635x1;
        if (y5Var == null) {
            return;
        }
        int i16 = 0;
        if (y5Var != null && y5Var.f137012s == 5) {
            T6(yc2.l4.f434091n, true);
            yc2.j4[] j4VarArr = yc2.j4.f434053d;
            i16 = 2;
        } else {
            if (y5Var != null && y5Var.f137013t == 1) {
                T6(yc2.l4.f434090m, true);
                yc2.j4[] j4VarArr2 = yc2.j4.f434053d;
                i16 = 1;
            } else {
                if (y5Var != null && y5Var.f137012s == 4) {
                    T6(yc2.l4.f434089i, true);
                    yc2.j4[] j4VarArr3 = yc2.j4.f434053d;
                } else {
                    i16 = -1;
                }
            }
        }
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("red_packet_err_type", Integer.valueOf(i16));
        if (i16 != -1) {
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("finder_live_red_packet_hold_up", this.B, arrayMap, 25561);
        }
    }

    public final void V6() {
        if (this.f137618p1 == 3) {
            ViewGroup viewGroup = this.N;
            if (viewGroup != null) {
                viewGroup.setBackgroundResource(R.drawable.amc);
            }
            com.tencent.mm.ui.oj.m0(this, getResources().getColor(R.color.UN_BW_0_Alpha_0_3));
            View viewFindViewById = findViewById(R.id.j5q);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewReceiveUI", "setActivityBg", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewReceiveUI", "setActivityBg", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else if (com.tencent.mm.ui.oj.C()) {
            ViewGroup viewGroup2 = this.N;
            if (viewGroup2 != null) {
                viewGroup2.setBackgroundResource(R.color.BW_0_Alpha_0_8);
            }
            com.tencent.mm.ui.oj.m0(this, getResources().getColor(R.color.BW_0_Alpha_0_8));
        } else {
            ViewGroup viewGroup3 = this.N;
            if (viewGroup3 != null) {
                viewGroup3.setBackgroundResource(R.color.f36183x8);
            }
            com.tencent.mm.ui.oj.m0(this, getResources().getColor(R.color.f36183x8));
        }
        View contentView = getContentView();
        if (contentView == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(contentView, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewReceiveUI", "setActivityBg", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        contentView.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(contentView, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewReceiveUI", "setActivityBg", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0084, code lost:
    
        if ((r2 != null && r2.N1()) != false) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void W6(boolean r9) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewReceiveUI.W6(boolean):void");
    }

    public final void X6(MMActivity mMActivity, String str) {
        if (TextUtils.isEmpty(str)) {
            str = mMActivity.getString(R.string.l0g);
        }
        tw4.e1.F(mMActivity, str, null, false, new ie(this));
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    public boolean enableActivityAnimation() {
        return false;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, R.anim.b_);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bv6;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws Resources.NotFoundException {
        View viewFindViewById = findViewById(R.id.j69);
        if (!(viewFindViewById instanceof View)) {
            viewFindViewById = null;
        }
        this.f137631w = viewFindViewById;
        this.N = (ViewGroup) findViewById(R.id.j66);
        this.f137610h = (LinearLayout) findViewById(R.id.j6u);
        View viewFindViewById2 = findViewById(R.id.j67);
        this.f137611i = viewFindViewById2 instanceof ImageView ? (ImageView) viewFindViewById2 : null;
        View viewFindViewById3 = findViewById(R.id.j68);
        this.f137613m = viewFindViewById3 instanceof TextView ? (TextView) viewFindViewById3 : null;
        this.f137614n = (TextView) findViewById(R.id.j6_);
        this.f137615o = (TextView) findViewById(R.id.j6c);
        this.P = (RelativeLayout) findViewById(R.id.j0r);
        View viewFindViewById4 = findViewById(R.id.j0n);
        this.Q = viewFindViewById4 instanceof BaseEmojiView ? (BaseEmojiView) viewFindViewById4 : null;
        this.R = (TextView) findViewById(R.id.j6t);
        this.S = (LinearLayout) findViewById(R.id.j2g);
        View viewFindViewById5 = findViewById(R.id.j6g);
        this.f137616p = viewFindViewById5 instanceof Button ? (Button) viewFindViewById5 : null;
        this.f137619q = (ImageView) findViewById(R.id.j6h);
        View viewFindViewById6 = findViewById(R.id.j6d);
        this.f137625t = viewFindViewById6 instanceof TextView ? (TextView) viewFindViewById6 : null;
        this.f137621r = findViewById(R.id.j6e);
        View viewFindViewById7 = findViewById(R.id.iy6);
        this.f137623s = viewFindViewById7 instanceof ImageView ? (ImageView) viewFindViewById7 : null;
        this.f137636y = (ImageView) findViewById(R.id.j5v);
        this.f137639z = (ImageView) findViewById(R.id.j5w);
        this.A = (ImageView) findViewById(R.id.j5z);
        this.B = findViewById(R.id.f42195j60);
        this.C = findViewById(R.id.j5y);
        MMPAGView mMPAGView = (MMPAGView) findViewById(R.id.j5x);
        this.D = mMPAGView;
        if (mMPAGView != null) {
            mMPAGView.o(qy1.d.g().c(new RepairerConfigRfxPaySwitch()) == 1);
        }
        this.E = findViewById(R.id.f42197j62);
        MMPAGView mMPAGView2 = (MMPAGView) findViewById(R.id.f42196j61);
        this.F = mMPAGView2;
        if (mMPAGView2 != null) {
            mMPAGView2.o(qy1.d.g().c(new RepairerConfigRfxPaySwitch()) == 1);
        }
        this.K = findViewById(R.id.quu);
        this.L = (ListScrollPAGView) findViewById(R.id.qut);
        this.f137627u = (TextView) findViewById(R.id.j6i);
        WeImageView weImageView = (WeImageView) findViewById(R.id.j6f);
        this.f137629v = weImageView;
        if (weImageView != null) {
            weImageView.setOnClickListener(new jd(this));
        }
        if (this.f137618p1 == 3) {
            WeImageView weImageView2 = this.f137629v;
            if (weImageView2 != null) {
                weImageView2.setEnableColorFilter(true);
            }
            WeImageView weImageView3 = this.f137629v;
            if (weImageView3 != null) {
                weImageView3.setImageResource(R.raw.icons_outlined_close2);
            }
            WeImageView weImageView4 = this.f137629v;
            if (weImageView4 != null) {
                weImageView4.setIconColor(getResources().getColor(R.color.f35393an));
            }
        } else {
            WeImageView weImageView5 = this.f137629v;
            if (weImageView5 != null) {
                weImageView5.setEnableColorFilter(false);
            }
            WeImageView weImageView6 = this.f137629v;
            if (weImageView6 != null) {
                weImageView6.setImageResource(R.drawable.alt);
            }
        }
        TextView textView = this.R;
        if (textView != null) {
            textView.setOnClickListener(new kd(this));
        }
        TextView textView2 = this.f137614n;
        if (textView2 != null) {
            textView2.setLines(2);
        }
        TextView textView3 = this.f137614n;
        if (textView3 != null) {
            androidx.core.widget.a0.c(textView3, 1);
        }
        is4.a.f(getContext(), R.dimen.a4t);
        is4.a.h(getContext(), R.dimen.a4t);
        View contentView = getContentView();
        if (contentView != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(contentView, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewReceiveUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            contentView.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(contentView, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewReceiveUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        showLoading();
        S6();
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        String queryParameter;
        boolean z16;
        boolean z17;
        com.tencent.mm.plugin.luckymoney.model.b5 y5Var;
        long j16;
        long j17;
        fixStatusbar(true);
        super.onCreate(bundle);
        Window window = getWindow();
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(getResources().getColor(R.color.a9e));
        this.f137630v1 = SystemClock.elapsedRealtime();
        String stringExtra = getIntent().getStringExtra("key_native_url");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.U = stringExtra;
        getIntent().getStringExtra("key_cropname");
        this.X = getIntent().getLongExtra("key_msgid", 0L);
        this.f137634x0 = getIntent().getIntExtra("key_material_flag", 0);
        this.f137612l1 = getIntent().getIntExtra("scene_id", 1002);
        String stringExtra2 = getIntent().getStringExtra("key_username");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.f137637y0 = stringExtra2;
        this.f137618p1 = getIntent().getIntExtra("key_from", 0);
        String stringExtra3 = getIntent().getStringExtra("key_live_id");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        this.f137620q1 = stringExtra3;
        String stringExtra4 = getIntent().getStringExtra("key_live_attach");
        if (stringExtra4 == null) {
            stringExtra4 = "";
        }
        this.f137622r1 = stringExtra4;
        this.f137624s1 = (ResultReceiver) getIntent().getParcelableExtra("key_open_result_receiver");
        this.f137626t1 = getIntent().getIntExtra("key_live_anchor_type", 0);
        this.f137628u1 = getIntent().getIntExtra("key_swipe", 0);
        initView();
        String str = this.U;
        if (str == null) {
            str = "";
        }
        Uri uri = Uri.parse(str);
        if (uri != null) {
            try {
                queryParameter = uri.getQueryParameter("sendid");
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNewReceiveUI", "[onCreate] parse uri fail:  " + com.tencent.mm.sdk.platformtools.c4.c(e16), null);
            }
        } else {
            queryParameter = null;
        }
        this.T = queryParameter;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewReceiveUI", "[onCreate] mSendId :" + this.T, null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewReceiveUI", "[onCreate] nativeUrl\uff1a " + this.U, null);
        rf4.k1 k1VarG0 = ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ba().G0(this.U);
        this.W = k1VarG0;
        if (k1VarG0 != null) {
            if (k1VarG0 != null) {
                j17 = k1VarG0.field_receiveAmount;
                j16 = 0;
            } else {
                j16 = 0;
                j17 = 0;
            }
            if (j17 > j16) {
                if (System.currentTimeMillis() - (k1VarG0 != null ? k1VarG0.field_receiveTime : 0L) < 86400000) {
                    StringBuilder sb6 = new StringBuilder("[onCreate] use cache to detail\uff0creceiveTime: ");
                    rf4.k1 k1Var = this.W;
                    sb6.append(k1Var != null ? Long.valueOf(k1Var.field_receiveTime) : null);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewReceiveUI", sb6.toString(), null);
                    Intent intent = new Intent();
                    intent.setClass(getContext(), LuckyMoneyBeforeDetailUI.class);
                    intent.putExtra("key_swipe", this.f137628u1);
                    rf4.k1 k1Var2 = this.W;
                    intent.putExtra("key_native_url", k1Var2 != null ? k1Var2.field_mNativeUrl : null);
                    intent.putExtra("key_sendid", this.T);
                    intent.putExtra("key_anim_slide", true);
                    intent.putExtra("key_lucky_money_can_received", true);
                    intent.putExtra("key_username", getIntent().getStringExtra("key_username"));
                    intent.putExtra("key_from_username", getIntent().getStringExtra("key_from_username"));
                    intent.putExtra("scene_id", this.f137612l1);
                    intent.putExtra("key_msgid", this.X);
                    R6(intent);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intent);
                    Collections.reverse(arrayList);
                    ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewReceiveUI", "onCreate", "(Landroid/os/Bundle;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    startActivity((Intent) arrayList.get(0));
                    ie0.a.f(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewReceiveUI", "onCreate", "(Landroid/os/Bundle;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    finish();
                    return;
                }
            }
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.T)) {
            z16 = false;
            z17 = true;
            finish();
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyNewReceiveUI", "[onCreate] sendid null & finish", null);
        } else {
            int iO = com.tencent.mm.sdk.platformtools.x8.O(uri != null ? uri.getQueryParameter("channelid") : null, 1);
            this.V = uri != null ? uri.getQueryParameter("sendusername") : null;
            String stringExtra5 = getIntent().getStringExtra("key_username");
            if (stringExtra5 == null) {
                stringExtra5 = "";
            }
            if (com.tencent.mm.plugin.luckymoney.model.z4.t(this.f137612l1)) {
                y5Var = new com.tencent.mm.plugin.luckymoney.model.z5(1, iO, this.T, this.U, getIntent().getIntExtra("key_way", 0), "v1.0");
            } else if (this.f137618p1 == 3) {
                String stringExtra6 = getIntent().getStringExtra("key_live_id");
                String str2 = stringExtra6 == null ? "" : stringExtra6;
                String stringExtra7 = getIntent().getStringExtra("key_live_attach");
                y5Var = new a23.e(1, iO, this.T, this.U, getIntent().getIntExtra("key_way", 0), "v1.0", stringExtra5, str2, stringExtra7 == null ? "" : stringExtra7, this.f137626t1);
            } else {
                y5Var = new com.tencent.mm.plugin.luckymoney.model.y5(1, iO, this.T, this.U, getIntent().getIntExtra("key_way", 0), "v1.0", stringExtra5);
            }
            if (nt0.b2.J(stringExtra5)) {
                String stringExtra8 = getIntent().getStringExtra("key_emoji_md5");
                z17 = true;
                y5Var.f136536g = new com.tencent.mm.plugin.luckymoney.model.n3(!com.tencent.mm.sdk.platformtools.x8.K0(r3), stringExtra8 != null ? stringExtra8 : "");
            } else {
                z17 = true;
            }
            z16 = false;
            doSceneProgress(y5Var, false);
            com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f137633x;
            if (r3Var != null) {
                r3Var.show();
            }
        }
        setBackBtn(new od(this));
        ((kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.LuckyMoneyNotHookReceiveUI)).sd(this, qq1.a.FinderLive);
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.T)) {
            return;
        }
        yc2.l4 l4Var = yc2.l4.f434087g;
        if (this.f137618p1 == 3) {
            z16 = z17;
        }
        T6(l4Var, z16);
        if (this.f137618p1 == 3) {
            HashMap map = new HashMap();
            ((mz.m) ((nz.q) bv4.n0.c(nz.q.class))).getClass();
            map.put("comment_scene", ex1.a.f224471n);
            map.put("finder_username", this.f137637y0);
            map.put("live_id", this.f137620q1);
            map.put("feed_id", getIntent().getStringExtra("key_live_feed_id"));
            map.put("session_buffer", getIntent().getStringExtra("key_live_session_buff"));
            map.put("live_start_time", Long.valueOf(getIntent().getLongExtra("key_live_start_time", 0L)));
            map.put("live_time", Long.valueOf(getIntent().getLongExtra("key_live_now_live_time", 0L)));
            map.put("enter_session_id", Long.valueOf(getIntent().getLongExtra("key_live_enter_session_id", 0L)));
            map.put("behaviour_session_id", ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya());
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            map.put("finder_context_id", fx1.b.c());
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            map.put("finder_tab_context_id", fx1.b.d());
            map.put("cur_red_packet_source", Integer.valueOf(this.f137626t1));
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Xd(this, map);
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(this, 4, 25561);
        }
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        com.tencent.mm.ui.widget.dialog.r3 r3Var;
        super.onDestroy();
        int i16 = this.D1;
        if (i16 == 1 || i16 == 2) {
            RedEnvSendWithEmoticonClickStruct redEnvSendWithEmoticonClickStruct = new RedEnvSendWithEmoticonClickStruct();
            redEnvSendWithEmoticonClickStruct.f57017d = 9L;
            redEnvSendWithEmoticonClickStruct.k();
        }
        com.tencent.mm.ui.widget.dialog.r3 r3Var2 = this.f137633x;
        if (r3Var2 != null) {
            if ((r3Var2 != null && r3Var2.isShowing()) && (r3Var = this.f137633x) != null) {
                r3Var.dismiss();
            }
        }
        ((com.tencent.mm.feature.emoji.b0) ((com.tencent.mm.feature.emoji.api.s5) bv4.n0.c(com.tencent.mm.feature.emoji.api.s5.class))).Ia(null);
        rg0.j1.n().f345592b.s(697, this.E1);
        Set set = this.f137640z1;
        Iterator it = ((HashSet) set).iterator();
        while (it.hasNext()) {
            ((nt0.w6) nt0.x7.a()).e((String) it.next());
        }
        ((HashSet) set).clear();
        MMPAGView mMPAGView = this.D;
        if (mMPAGView != null && mMPAGView.getVisibility() == 0) {
            MMPAGView mMPAGView2 = this.D;
            if (mMPAGView2 != null) {
                mMPAGView2.n();
            }
            MMPAGView mMPAGView3 = this.D;
            if (mMPAGView3 != null) {
                mMPAGView3.i(this.G);
            }
        }
        MMPAGView mMPAGView4 = this.F;
        if (mMPAGView4 != null && mMPAGView4.getVisibility() == 0) {
            MMPAGView mMPAGView5 = this.F;
            if (mMPAGView5 != null) {
                mMPAGView5.n();
            }
            MMPAGView mMPAGView6 = this.F;
            if (mMPAGView6 != null) {
                mMPAGView6.i(this.G);
            }
        }
        this.G = null;
        ListScrollPAGView listScrollPAGView = this.L;
        if (listScrollPAGView != null && listScrollPAGView.getVisibility() == 0) {
            ListScrollPAGView listScrollPAGView2 = this.L;
            if (listScrollPAGView2 != null) {
                listScrollPAGView2.n();
            }
            ListScrollPAGView listScrollPAGView3 = this.L;
            if (listScrollPAGView3 != null) {
                listScrollPAGView3.i(this.M);
            }
        }
        this.M = null;
        com.tencent.mm.wallet_core.model.z1.f200684a.a(this.H);
        this.H = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x04fc  */
    /* JADX WARN: Removed duplicated region for block: B:445:0x05d1  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x05e9  */
    /* JADX WARN: Removed duplicated region for block: B:470:0x05ff  */
    /* JADX WARN: Removed duplicated region for block: B:488:0x0620  */
    /* JADX WARN: Removed duplicated region for block: B:514:0x06a6  */
    /* JADX WARN: Removed duplicated region for block: B:518:0x06ee  */
    /* JADX WARN: Removed duplicated region for block: B:522:0x0721  */
    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onSceneEnd(int r25, int r26, java.lang.String r27, com.tencent.mm.modelbase.n1 r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2665
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewReceiveUI.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):boolean");
    }

    public final void showLoading() {
        this.f137633x = tw4.e1.N(getContext(), null, 3, R.style.f49779i6, getString(R.string.ggc), true, true, new je(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(ke.class);
    }
}
