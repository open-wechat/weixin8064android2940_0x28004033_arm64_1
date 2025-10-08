package com.tencent.mm.plugin.luckymoney.f2f.ui;

import android.animation.ValueAnimator;
import android.content.Intent;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.modelavatar.q0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.luckymoney.model.z0;
import com.tencent.mm.plugin.luckymoney.model.z4;
import com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI;
import com.tencent.mm.plugin.wallet_core.id_verify.util.RealnameGuideHelper;
import com.tencent.mm.plugin.wallet_core.utils.k0;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.sdk.platformtools.j;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import nt0.b2;
import rf4.g0;
import tw4.a;
import tw4.e1;
import w13.a0;
import w13.b0;
import w13.c0;
import w13.d0;
import w13.u;
import w13.v;
import w13.w;
import w13.x;
import w13.y;
import w13.z;
import wq4.k75;

@a(3)
/* loaded from: classes10.dex */
public class LuckyMoneyF2FReceiveUI extends LuckyMoneyBaseUI {

    /* renamed from: h, reason: collision with root package name */
    public View f136433h;

    /* renamed from: i, reason: collision with root package name */
    public CdnImageView f136434i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f136435m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f136436n;

    /* renamed from: o, reason: collision with root package name */
    public String f136437o;

    /* renamed from: p, reason: collision with root package name */
    public String f136438p;

    /* renamed from: q, reason: collision with root package name */
    public String f136439q;

    /* renamed from: r, reason: collision with root package name */
    public String f136440r;

    /* renamed from: s, reason: collision with root package name */
    public String f136441s;

    /* renamed from: t, reason: collision with root package name */
    public String f136442t;

    /* renamed from: u, reason: collision with root package name */
    public int f136443u;

    /* renamed from: v, reason: collision with root package name */
    public DisplayMetrics f136444v;

    /* renamed from: w, reason: collision with root package name */
    public ValueAnimator f136445w;

    /* renamed from: x, reason: collision with root package name */
    public ValueAnimator f136446x;

    /* renamed from: y, reason: collision with root package name */
    public Intent f136447y;

    /* renamed from: z, reason: collision with root package name */
    public long f136448z = 0;
    public boolean A = false;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bug;
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f136433h = findViewById(R.id.f42198j63);
        this.f136434i = (CdnImageView) findViewById(R.id.j67);
        this.f136435m = (TextView) findViewById(R.id.j68);
        this.f136436n = (TextView) findViewById(R.id.j6_);
        ((ImageView) findViewById(R.id.j6f)).setOnClickListener(new v(this));
        View contentView = getContentView();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(contentView, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/f2f/ui/LuckyMoneyF2FReceiveUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        contentView.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(contentView, "com/tencent/mm/plugin/luckymoney/f2f/ui/LuckyMoneyF2FReceiveUI", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f136437o = getIntent().getStringExtra("key_share_url");
        g0.d(6);
        doSceneProgress(new v13.c(this.f136437o, null), true);
        this.f136444v = getResources().getDisplayMetrics();
        this.f136445w = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(300L);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
        this.f136446x = duration;
        duration.setStartDelay(1000L);
        this.f136445w.addUpdateListener(new w(this));
        this.f136445w.addListener(new x(this));
        this.f136446x.addListener(new y(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        addSceneEndListener(1997);
        if (this.A) {
            finish();
        }
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) throws Throwable {
        m2.j("LuckyMoneyF2FReceiveUI", "errType: %d,errCode: %d,errMsg: %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (!(n1Var instanceof v13.c)) {
            return true;
        }
        v13.c cVar = (v13.c) n1Var;
        int i18 = cVar.f377816h;
        int i19 = cVar.f377818m;
        this.f136443u = cVar.f377820o;
        int i26 = cVar.f377822q;
        String str2 = cVar.f377823r;
        String str3 = cVar.f377824s;
        m2.j("LuckyMoneyF2FReceiveUI", "hbStatus: %d, recvStatus:%d, errorType:%d", Integer.valueOf(i18), Integer.valueOf(cVar.f377818m), Integer.valueOf(cVar.f377817i));
        if (k0.e(cVar.f377814f.f413488w)) {
            new k0(this).c(cVar.f377814f.f413488w, new z(this, cVar));
            return true;
        }
        g gVar = cVar.f377814f.f413490y;
        if (gVar != null && gVar.f181696a.length > 0) {
            String strI = gVar.i();
            if (this.f136448z != 0) {
                m2.e("LuckyMoneyF2FReceiveUI", "last compliance usecase wast not stopped as expected!", null);
            }
            Long lA = com.tencent.mm.plugin.wallet_core.utils.z.f170971a.a(strI, new a0(this, cVar.f377829x));
            this.f136448z = lA != null ? lA.longValue() : 0L;
            return true;
        }
        m2.s("HABBYGE-MALI", "recvStatus=%s, hbStatus=%s", Integer.valueOf(i19), Integer.valueOf(i18));
        if (i19 != 2) {
            if (cVar.f377821p != null) {
                m2.j("LuckyMoneyF2FReceiveUI", "need real name verify", null);
                k75 k75Var = cVar.f377821p;
                RealnameGuideHelper realnameGuideHelper = new RealnameGuideHelper();
                realnameGuideHelper.d(String.valueOf(k75Var.f402954d), k75Var.f402955e, k75Var.f402956f, k75Var.f402957g, k75Var.f402958h, n1Var.getType());
                Bundle bundle = new Bundle();
                bundle.putString("realname_verify_process_jump_activity", ".f2f.ui.LuckyMoneyF2FReceiveUI");
                bundle.putString("realname_verify_process_jump_plugin", "luckymoney");
                if (realnameGuideHelper.b(this, bundle, new c0(this, cVar), new d0(this), false)) {
                    this.A = true;
                    return true;
                }
            }
            e1.s(this, x8.K0(str) ? getString(R.string.gkz) : str, "", new u(this));
            return true;
        }
        if (i18 == 5) {
            e1.s(this, getString(R.string.gku), "", new b0(this));
        } else {
            this.f136438p = cVar.f377815g;
            this.f136439q = cVar.f377819n;
            this.f136440r = cVar.f377827v;
            this.f136441s = cVar.f377828w;
            this.f136442t = cVar.f377825t;
            this.f136447y = new Intent();
            if (x8.K0(this.f136440r)) {
                if (!x8.K0(this.f136439q) && !b2.H(this.f136439q)) {
                    q0 q0Var = new q0();
                    q0Var.f66410a = this.f136439q;
                    ((com.tencent.mm.feature.avatar.w) ((rt.a0) n0.c(rt.a0.class))).getClass();
                    b1.ma().x0(q0Var);
                }
                z4.b(this.f136434i, null, this.f136439q);
            } else {
                int iD = j.d(this, 48.0f);
                this.f136434i.setRoundCorner(true);
                this.f136434i.b(this.f136440r, iD, iD, R.drawable.bhn);
            }
            z0 z0Var = new z0();
            z0Var.f137031q = this.f136443u;
            z0Var.f137028n = this.f136438p;
            z0Var.f137022e = i18;
            z0Var.A = i19;
            z0Var.E = str3;
            z0Var.D = i26;
            z0Var.Q = this.f136439q;
            z0Var.N = str2;
            if (x8.K0(this.f136441s)) {
                z0Var.f137026i = z4.m(this.f136439q);
            } else {
                z0Var.f137026i = this.f136441s;
            }
            z0Var.L = this.f136442t;
            z0Var.f137021d = 2;
            m2.j("LuckyMoneyF2FReceiveUI", "is most lucky %d", Integer.valueOf(cVar.f377826u));
            if (cVar.f377826u > 0) {
                z0Var.f137024g = getString(R.string.gln);
            }
            if (x8.K0(this.f136440r)) {
                z0Var.f137027m = z4.j(this.f136439q);
            } else {
                z0Var.f137027m = this.f136440r;
            }
            try {
                this.f136447y.putExtra("key_detail_info", z0Var.toByteArray());
                k75 k75Var2 = cVar.f377821p;
                if (k75Var2 != null) {
                    RealnameGuideHelper realnameGuideHelper2 = new RealnameGuideHelper();
                    realnameGuideHelper2.d(String.valueOf(k75Var2.f402954d), k75Var2.f402955e, k75Var2.f402956f, k75Var2.f402957g, k75Var2.f402958h, n1Var.getType());
                    this.f136447y.putExtra("key_realname_guide_helper", realnameGuideHelper2);
                }
            } catch (IOException e16) {
                m2.e("LuckyMoneyF2FReceiveUI", "lucky detail toBytes error: " + e16.getMessage(), null);
            }
            if (!x8.K0(this.f136441s)) {
                z4.E(this, this.f136435m, this.f136441s);
            } else if (!x8.N0(this.f136438p, this.f136439q)) {
                z4.E(this, this.f136435m, z4.m(this.f136439q));
            }
            z4.E(this, this.f136436n, this.f136442t);
            this.f136445w.start();
            View contentView = getContentView();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(contentView, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/f2f/ui/LuckyMoneyF2FReceiveUI", "showRedPacket", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            contentView.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(contentView, "com/tencent/mm/plugin/luckymoney/f2f/ui/LuckyMoneyF2FReceiveUI", "showRedPacket", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        removeSceneEndListener(1997);
    }
}
