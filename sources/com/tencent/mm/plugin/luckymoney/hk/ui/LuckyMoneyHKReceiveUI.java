package com.tencent.mm.plugin.luckymoney.hk.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.widget.a0;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.luckymoney.model.LuckyMoneyEmojiSwitch;
import com.tencent.mm.plugin.luckymoney.model.b6;
import com.tencent.mm.plugin.luckymoney.model.t4;
import com.tencent.mm.plugin.luckymoney.model.u4;
import com.tencent.mm.plugin.luckymoney.model.z0;
import com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.j;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.r3;
import eo4.e;
import i13.g;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import nt0.w1;
import nt0.x1;
import p53.u0;
import rf4.k1;
import rg0.j1;
import tw4.a;
import tw4.e1;
import wq4.lv2;
import wq4.pv2;
import wq4.qv2;
import xc3.r;
import y13.c;
import z13.i;
import z13.m;

@a(7)
/* loaded from: classes10.dex */
public class LuckyMoneyHKReceiveUI extends LuckyMoneyBaseUI {
    public static final String C = a3.f181960a.getResources().getString(R.string.l0g);
    public long A;
    public c B;

    /* renamed from: h */
    public LinearLayout f136473h;

    /* renamed from: i */
    public ImageView f136474i;

    /* renamed from: m */
    public TextView f136475m;

    /* renamed from: n */
    public TextView f136476n;

    /* renamed from: o */
    public TextView f136477o;

    /* renamed from: p */
    public Button f136478p;

    /* renamed from: q */
    public ImageView f136479q;

    /* renamed from: r */
    public View f136480r;

    /* renamed from: s */
    public ImageView f136481s;

    /* renamed from: t */
    public TextView f136482t;

    /* renamed from: u */
    public View f136483u;

    /* renamed from: v */
    public r3 f136484v = null;

    /* renamed from: w */
    public ViewGroup f136485w;

    /* renamed from: x */
    public String f136486x;

    /* renamed from: y */
    public String f136487y;

    /* renamed from: z */
    public int f136488z;

    public static void M6(LuckyMoneyHKReceiveUI luckyMoneyHKReceiveUI, pv2 pv2Var) {
        z0 z0Var;
        luckyMoneyHKReceiveUI.getClass();
        if (pv2Var == null) {
            z0Var = null;
        } else {
            z0 z0Var2 = new z0();
            z0Var2.f137021d = pv2Var.f407676o;
            z0Var2.f137022e = pv2Var.f407680s;
            z0Var2.f137023f = pv2Var.f407681t;
            z0Var2.f137025h = pv2Var.f407682u;
            z0Var2.f137028n = pv2Var.f407670f;
            z0Var2.f137031q = pv2Var.f407671g;
            z0Var2.U = pv2Var.M;
            z0Var2.f137032r = pv2Var.f407672h;
            z0Var2.f137033s = pv2Var.f407673i;
            z0Var2.f137034t = pv2Var.f407674m;
            z0Var2.f137035u = pv2Var.f407675n;
            z0Var2.f137036v = pv2Var.f407683v;
            z0Var2.f137038x = pv2Var.f407677p;
            z0Var2.f137039y = pv2Var.f407678q;
            z0Var2.f137040z = pv2Var.f407684w;
            z0Var2.A = pv2Var.f407679r;
            z0Var2.D = pv2Var.f407687z;
            z0Var2.E = pv2Var.A;
            z0Var2.N = pv2Var.C;
            String str = pv2Var.B;
            z0Var2.Q = str;
            if (!x8.K0(str)) {
                u0 u0Var = (u0) n0.c(u0.class);
                String str2 = z0Var2.Q;
                ((o53.a) u0Var).getClass();
                z0Var2.f137026i = x1.c(str2);
            }
            z0Var2.R = pv2Var.G;
            z0Var2.S = pv2Var.H;
            z0Var2.F = new LinkedList();
            LinkedList linkedList = pv2Var.f407685x;
            if (!linkedList.isEmpty()) {
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    qv2 qv2Var = (qv2) it.next();
                    b6 b6Var = new b6();
                    b6Var.f136540g = qv2Var.f408521f;
                    b6Var.f136543m = qv2Var.f408525m;
                    b6Var.f136537d = qv2Var.f408522g;
                    b6Var.f136542i = qv2Var.f408523h;
                    b6Var.f136538e = qv2Var.f408519d;
                    b6Var.f136541h = qv2Var.f408524i;
                    int i16 = qv2Var.f408520e;
                    if (i16 == 1) {
                        b6Var.f136539f = "Appid";
                    } else if (i16 == 2) {
                        b6Var.f136539f = "Text";
                    } else if (i16 == 3) {
                        b6Var.f136539f = "Pic";
                    } else if (i16 == 4) {
                        b6Var.f136539f = "Native";
                    }
                    z0Var2.F.add(b6Var);
                }
            }
            if (pv2Var.Q != null) {
                b6 b6Var2 = new b6();
                z0Var2.G = b6Var2;
                qv2 qv2Var2 = pv2Var.Q;
                b6Var2.f136540g = qv2Var2.f408521f;
                b6Var2.f136543m = qv2Var2.f408525m;
                b6Var2.f136537d = qv2Var2.f408522g;
                b6Var2.f136542i = qv2Var2.f408523h;
                b6Var2.f136538e = qv2Var2.f408519d;
                b6Var2.f136541h = qv2Var2.f408524i;
                int i17 = qv2Var2.f408520e;
                if (i17 == 1) {
                    b6Var2.f136539f = "Appid";
                } else if (i17 == 2) {
                    b6Var2.f136539f = "Text";
                } else if (i17 == 3) {
                    b6Var2.f136539f = "Pic";
                } else if (i17 == 4) {
                    b6Var2.f136539f = "Native";
                }
            }
            z0Var2.W = t4.a(pv2Var.P);
            z0Var2.M = new LinkedList();
            LinkedList linkedList2 = pv2Var.f407686y;
            if (!linkedList2.isEmpty()) {
                Iterator it5 = linkedList2.iterator();
                while (it5.hasNext()) {
                    lv2 lv2Var = (lv2) it5.next();
                    u4 u4Var = new u4();
                    u4Var.f136931m = lv2Var.f404426h;
                    u4Var.f136930i = lv2Var.f404424f;
                    u4Var.f136927f = lv2Var.f404422d;
                    u4Var.f136928g = lv2Var.f404423e;
                    u4Var.f136932n = lv2Var.f404427i;
                    u4Var.f136933o = lv2Var.f404428m;
                    if (x8.K0(u4Var.f136925d) && !x8.K0(u4Var.f136932n)) {
                        u0 u0Var2 = (u0) n0.c(u0.class);
                        String str3 = u4Var.f136932n;
                        ((o53.a) u0Var2).getClass();
                        u4Var.f136925d = x1.c(str3);
                    }
                    z0Var2.M.add(u4Var);
                }
            }
            z0Var = z0Var2;
        }
        if (z0Var.A != 2) {
            luckyMoneyHKReceiveUI.f136478p.setBackgroundResource(R.drawable.caz);
            luckyMoneyHKReceiveUI.f136478p.setText(R.string.gmj);
            luckyMoneyHKReceiveUI.f136478p.setOnClickListener(null);
            luckyMoneyHKReceiveUI.f136478p.setVisibility(8);
            luckyMoneyHKReceiveUI.f136479q.setVisibility(8);
            if (x8.K0(z0Var.L)) {
                luckyMoneyHKReceiveUI.f136476n.setVisibility(8);
            } else {
                luckyMoneyHKReceiveUI.f136476n.setText(z0Var.L);
                luckyMoneyHKReceiveUI.f136476n.setVisibility(0);
            }
            luckyMoneyHKReceiveUI.f136477o.setText(z0Var.f137023f);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) luckyMoneyHKReceiveUI.f136480r.getLayoutParams();
            layoutParams.bottomMargin = j.d(luckyMoneyHKReceiveUI.getContext(), 30.0f);
            luckyMoneyHKReceiveUI.f136480r.setLayoutParams(layoutParams);
            if (!w1.s().equals(null) && z0Var.f137021d != 1) {
                View view = luckyMoneyHKReceiveUI.f136480r;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/hk/ui/LuckyMoneyHKReceiveUI", "openLuckyDetail", "(Lcom/tencent/mm/protocal/protobuf/ForeignHbOpenResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/hk/ui/LuckyMoneyHKReceiveUI", "openLuckyDetail", "(Lcom/tencent/mm/protocal/protobuf/ForeignHbOpenResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                luckyMoneyHKReceiveUI.f136481s.setVisibility(0);
                return;
            }
            View view2 = luckyMoneyHKReceiveUI.f136480r;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/hk/ui/LuckyMoneyHKReceiveUI", "openLuckyDetail", "(Lcom/tencent/mm/protocal/protobuf/ForeignHbOpenResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/hk/ui/LuckyMoneyHKReceiveUI", "openLuckyDetail", "(Lcom/tencent/mm/protocal/protobuf/ForeignHbOpenResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            luckyMoneyHKReceiveUI.f136480r.setOnClickListener(new i(luckyMoneyHKReceiveUI, pv2Var));
            luckyMoneyHKReceiveUI.f136481s.setVisibility(8);
            return;
        }
        Intent intent = new Intent();
        intent.setClass(luckyMoneyHKReceiveUI.getContext(), LuckyMoneyHKBeforeDetailUI.class);
        intent.putExtra("key_lucky_money_can_received", true);
        try {
            g.b(luckyMoneyHKReceiveUI.f136486x, z0Var);
            intent.putExtra("key_jump_from", 2);
        } catch (Exception e16) {
            m2.s("MicroMsg.LuckyMoneyHKReceiveUI", "luckyMoneyDetail.toByteArray() fail! " + e16.getLocalizedMessage(), null);
        }
        intent.putExtra("key_native_url", luckyMoneyHKReceiveUI.f136487y);
        intent.putExtra("key_sendid", luckyMoneyHKReceiveUI.f136486x);
        if (((com.tencent.mm.plugin.zero.a) ((e) j1.s(e.class))).b().b("PlayCoinSound", 0) > 0) {
            intent.putExtra("play_sound", true);
        }
        LuckyMoneyEmojiSwitch luckyMoneyEmojiSwitch = new LuckyMoneyEmojiSwitch();
        luckyMoneyEmojiSwitch.f136491f = pv2Var.f407667J;
        luckyMoneyEmojiSwitch.f136492g = pv2Var.K;
        intent.putExtra("key_emoji_switch", luckyMoneyEmojiSwitch);
        intent.putExtra("key_username", luckyMoneyHKReceiveUI.getIntent().getStringExtra("key_username"));
        intent.putExtra("key_msgid", luckyMoneyHKReceiveUI.A);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(intent);
        Collections.reverse(arrayList3);
        ie0.a.d(luckyMoneyHKReceiveUI, arrayList3.toArray(), "com/tencent/mm/plugin/luckymoney/hk/ui/LuckyMoneyHKReceiveUI", "openLuckyDetail", "(Lcom/tencent/mm/protocal/protobuf/ForeignHbOpenResp;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        luckyMoneyHKReceiveUI.startActivity((Intent) arrayList3.get(0));
        ie0.a.f(luckyMoneyHKReceiveUI, "com/tencent/mm/plugin/luckymoney/hk/ui/LuckyMoneyHKReceiveUI", "openLuckyDetail", "(Lcom/tencent/mm/protocal/protobuf/ForeignHbOpenResp;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        luckyMoneyHKReceiveUI.finish();
        k1 k1Var = new k1();
        k1Var.field_mNativeUrl = luckyMoneyHKReceiveUI.f136487y;
        k1Var.field_hbType = z0Var.f137021d;
        k1Var.field_receiveAmount = z0Var.f137031q;
        k1Var.field_receiveTime = System.currentTimeMillis();
        k1Var.field_hbStatus = z0Var.f137022e;
        k1Var.field_receiveStatus = z0Var.A;
        if (k1Var.field_receiveAmount > 0) {
            ((pb0.a3) n0.c(pb0.a3.class)).Ba().replace(k1Var);
        }
    }

    public final void N6() {
        Button button = this.f136478p;
        if (button == null) {
            return;
        }
        r.INSTANCE.yb(button.getId());
        String strN = k2.n(a3.f181960a.getSharedPreferences(a3.e(), 0), a3.f181960a);
        if (strN == null || strN.length() <= 0 || !(strN.equals("zh_CN") || strN.equals("zh_TW") || strN.equals("zh_HK"))) {
            this.f136478p.setBackgroundResource(R.drawable.amv);
            this.f136478p.setText(R.string.gmm);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bv6;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws Resources.NotFoundException {
        this.f136483u = findViewById(R.id.j69);
        this.f136485w = (ViewGroup) findViewById(R.id.j66);
        this.f136473h = (LinearLayout) findViewById(R.id.j6u);
        this.f136474i = (ImageView) findViewById(R.id.j67);
        this.f136475m = (TextView) findViewById(R.id.j68);
        this.f136476n = (TextView) findViewById(R.id.j6_);
        this.f136477o = (TextView) findViewById(R.id.j6c);
        this.f136478p = (Button) findViewById(R.id.j6g);
        this.f136479q = (ImageView) findViewById(R.id.j6h);
        this.f136482t = (TextView) findViewById(R.id.j6d);
        this.f136480r = findViewById(R.id.j6e);
        this.f136481s = (ImageView) findViewById(R.id.iy6);
        ((ImageView) findViewById(R.id.j6f)).setOnClickListener(new z13.e(this));
        this.f136476n.setLines(2);
        a0.c(this.f136476n, 1);
        is4.a.f(getContext(), R.dimen.a4t);
        is4.a.h(getContext(), R.dimen.a4t);
        View contentView = getContentView();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(contentView, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/hk/ui/LuckyMoneyHKReceiveUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        contentView.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(contentView, "com/tencent/mm/plugin/luckymoney/hk/ui/LuckyMoneyHKReceiveUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        N6();
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        fixStatusbar(true);
        this.f137285f = false;
        super.onCreate(bundle);
        Window window = getWindow();
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(getResources().getColor(R.color.a9e));
        this.f136487y = getIntent().getStringExtra("key_native_url");
        this.A = getIntent().getLongExtra("key_msgid", 0L);
        this.f136488z = getIntent().getIntExtra("key_way", 0);
        String str = this.f136487y;
        if (str == null) {
            str = "";
        }
        try {
            this.f136486x = Uri.parse(str).getQueryParameter("sendid");
        } catch (Exception unused) {
            finish();
        }
        initView();
        m2.j("MicroMsg.LuckyMoneyHKReceiveUI", "do receive hb: %s, %s", this.f136487y, this.f136486x);
        c cVar = this.B;
        if (cVar != null) {
            cVar.e();
        }
        r3 r3Var = this.f136484v;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        this.f136484v = e1.N(getContext(), null, 3, R.style.i6, getString(R.string.ggc), true, true, new z13.j(this));
        c cVar2 = new c(this.f136487y, this.f136486x, 1, this.f136488z);
        this.B = cVar2;
        cVar2.j().s(new m(this)).m(this);
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        return false;
    }
}
