package com.tencent.mm.plugin.aa.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Looper;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.xa;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes7.dex */
public class LaunchAAByPersonAmountSelectUI extends BaseAAPresenterActivity {
    public static final /* synthetic */ int D = 0;
    public String A;
    public int B;

    /* renamed from: i, reason: collision with root package name */
    public ListView f68301i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f68302m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f68303n;

    /* renamed from: o, reason: collision with root package name */
    public View f68304o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f68305p;

    /* renamed from: s, reason: collision with root package name */
    public HashMap f68308s;

    /* renamed from: u, reason: collision with root package name */
    public double f68310u;

    /* renamed from: x, reason: collision with root package name */
    public boolean f68313x;

    /* renamed from: z, reason: collision with root package name */
    public int f68315z;

    /* renamed from: h, reason: collision with root package name */
    public final lz0.g f68300h = (lz0.g) this.f68293f.b(this, lz0.g.class);

    /* renamed from: q, reason: collision with root package name */
    public boolean f68306q = false;

    /* renamed from: r, reason: collision with root package name */
    public final Map f68307r = new HashMap();

    /* renamed from: t, reason: collision with root package name */
    public v2 f68309t = null;

    /* renamed from: v, reason: collision with root package name */
    public long f68311v = -1;

    /* renamed from: w, reason: collision with root package name */
    public int f68312w = -1;

    /* renamed from: y, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f68314y = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
    public final Runnable C = new f2(this);

    public static boolean W6(LaunchAAByPersonAmountSelectUI launchAAByPersonAmountSelectUI, w2 w2Var) {
        launchAAByPersonAmountSelectUI.getClass();
        if (com.tencent.mm.storage.d3.d4(w2Var.f68646a)) {
            return true;
        }
        if (launchAAByPersonAmountSelectUI.Z6() && nt0.w1.s().equals(w2Var.f68646a)) {
            return true;
        }
        return launchAAByPersonAmountSelectUI.Z6() && !iz0.o.o(launchAAByPersonAmountSelectUI.A, w2Var.f68646a);
    }

    public static void X6(LaunchAAByPersonAmountSelectUI launchAAByPersonAmountSelectUI) throws Resources.NotFoundException {
        launchAAByPersonAmountSelectUI.d7();
        launchAAByPersonAmountSelectUI.c7();
        ArrayList<String> arrayList = new ArrayList<>();
        HashMap map = (HashMap) launchAAByPersonAmountSelectUI.f68307r;
        for (String str : map.keySet()) {
            if (com.tencent.mm.wallet_core.ui.r1.j0((String) map.get(str), "100", 2, RoundingMode.HALF_UP).doubleValue() <= launchAAByPersonAmountSelectUI.f68311v) {
                arrayList.add(str + "," + ((String) map.get(str)));
            }
        }
        Intent intent = new Intent();
        intent.putStringArrayListExtra("selectUI", arrayList);
        launchAAByPersonAmountSelectUI.setResult(-1, intent);
        launchAAByPersonAmountSelectUI.finish();
    }

    public void Y6() throws Resources.NotFoundException {
        if (this.f68305p.isShown()) {
            this.f68305p.setText("");
            this.f68305p.startAnimation(AnimationUtils.loadAnimation(this, R.anim.f34681cs));
            this.f68305p.setVisibility(8);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f68301i.getLayoutParams();
            layoutParams.topMargin = is4.a.b(getContext(), 0);
            this.f68301i.setLayoutParams(layoutParams);
        }
    }

    public final boolean Z6() {
        return this.B == 1;
    }

    public final void a7() {
        if (oj.C()) {
            this.f68302m.setTextColor(Color.parseColor("#4c7D90A9"));
        } else {
            this.f68302m.setTextColor(Color.parseColor("#4c576B95"));
        }
    }

    public void b7(String str) throws Resources.NotFoundException {
        if (x8.K0(str)) {
            return;
        }
        this.f68305p.setText(str);
        if (this.f68305p.isShown()) {
            return;
        }
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this, R.anim.f34661c8);
        animationLoadAnimation.setAnimationListener(new q2(this));
        this.f68305p.startAnimation(animationLoadAnimation);
        this.f68305p.setVisibility(0);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f68301i.getLayoutParams();
        layoutParams.topMargin = is4.a.b(getContext(), 55);
        this.f68301i.setLayoutParams(layoutParams);
    }

    public final void c7() throws Resources.NotFoundException {
        if (this.f68310u > 0.0d) {
            this.f68306q = true;
            this.f68302m.setTextColor(getResources().getColor(R.color.f36137vo));
        } else {
            this.f68306q = false;
            a7();
        }
    }

    public final void d7() {
        try {
            this.f68310u = 0.0d;
            this.f68313x = false;
            Map map = this.f68307r;
            if (map != null) {
                Iterator it = ((HashMap) map).values().iterator();
                while (it.hasNext()) {
                    double dF = x8.F((String) it.next(), 0.0d);
                    this.f68310u += dF;
                    long j16 = this.f68311v;
                    if (j16 > 0 && dF * 100.0d > j16) {
                        this.f68313x = true;
                    }
                }
                v2 v2Var = this.f68309t;
                if (v2Var != null) {
                    v2Var.a(map);
                }
            }
            this.f68303n.setText(getString(R.string.g_k, Double.valueOf(this.f68310u)));
            if (map == null || ((HashMap) map).size() <= 0) {
                updateOptionMenuText(233, getString(R.string.f46478x1));
            } else {
                updateOptionMenuText(233, getString(R.string.f45699z, Integer.valueOf(((HashMap) map).size())));
            }
            if (this.f68313x) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13722, 7);
                enableOptionMenu(233, false);
                b7(getString(R.string.gae, Float.valueOf(this.f68311v / 100.0f)));
            } else {
                if (map == null || ((HashMap) map).size() <= 0) {
                    enableOptionMenu(233, false);
                } else {
                    enableOptionMenu(233, true);
                }
                Y6();
            }
            if (this.f68302m.getRight() > this.f68303n.getLeft()) {
                TextView textView = this.f68303n;
                textView.setMaxEms(textView.length() / 2);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LaunchAAByPersonAmountSelectUI", "updateTotalAmount error: %s", e16.getMessage());
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bni;
    }

    @Override // com.tencent.mm.plugin.aa.ui.BaseAAPresenterActivity, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.g_l);
        setBackBtn(new i2(this));
        addTextOptionMenu(233, getString(R.string.f46478x1), new j2(this), null, xa.GREEN);
        this.f68301i = (ListView) findViewById(R.id.f39701sy);
        this.f68302m = (TextView) findViewById(R.id.bxl);
        TextView textView = (TextView) findViewById(R.id.f39702sz);
        this.f68303n = textView;
        textView.setText(getString(R.string.g_k, Float.valueOf(0.0f)));
        this.f68304o = findViewById(R.id.nse);
        this.f68305p = (TextView) findViewById(R.id.f39673s6);
        this.f68292e = this.f68301i;
        View view = this.f68304o;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/aa/ui/LaunchAAByPersonAmountSelectUI", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/aa/ui/LaunchAAByPersonAmountSelectUI", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        oj.o0(this.f68302m.getPaint(), 0.8f);
        this.f68302m.setOnTouchListener(new l2(this));
        this.f68302m.setOnClickListener(new o2(this));
        this.f68306q = true;
        this.f68301i.setOnScrollListener(new p2(this));
        this.f68315z = getIntent().getIntExtra("enter_scene", 1);
        this.A = getIntent().getStringExtra("chatroom");
        this.f68311v = getIntent().getLongExtra("maxPerAmount", -1L);
        this.f68312w = getIntent().getIntExtra("maxUserNumber", -1);
        this.B = getIntent().getIntExtra("group_solitatire_flag", 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LaunchAAByPersonAmountSelectUI", "onCreate, chatroom: %s, maxPerAmount: %s, ", this.A, Long.valueOf(this.f68311v));
        lz0.g gVar = this.f68300h;
        gVar.f(lz0.f.class);
        gVar.a(lz0.f.class, new k2(this));
    }

    @Override // com.tencent.mm.plugin.aa.ui.BaseAAPresenterActivity, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Map map = this.f68307r;
        if (map != null) {
            ((HashMap) map).clear();
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(iz0.b.class);
    }
}
