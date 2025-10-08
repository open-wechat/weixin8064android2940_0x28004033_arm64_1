package com.tencent.mm.plugin.fav.ui;

import android.os.Bundle;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMBaseActivity;
import com.tencent.mm.ui.ad;
import java.util.ArrayList;
import java.util.Collections;
import wq4.zk0;

/* loaded from: classes13.dex */
public class FavPostVoiceUI extends MMBaseActivity {
    public static final int[] D = {0, 15, 30, 45, 60, 75, 90, 100};
    public static final int[] E = {R.drawable.bfx, R.drawable.bfy, R.drawable.bfz, R.drawable.f37572bg0, R.drawable.f37573bg1, R.drawable.f37574bg2, R.drawable.f37575bg3};

    /* renamed from: f, reason: collision with root package name */
    public Button f94829f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f94830g;

    /* renamed from: h, reason: collision with root package name */
    public long f94831h;

    /* renamed from: i, reason: collision with root package name */
    public long f94832i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f94833m;

    /* renamed from: o, reason: collision with root package name */
    public Toast f94835o;

    /* renamed from: p, reason: collision with root package name */
    public View f94836p;

    /* renamed from: q, reason: collision with root package name */
    public View f94837q;

    /* renamed from: r, reason: collision with root package name */
    public ImageView f94838r;

    /* renamed from: s, reason: collision with root package name */
    public View f94839s;

    /* renamed from: t, reason: collision with root package name */
    public View f94840t;

    /* renamed from: u, reason: collision with root package name */
    public int f94841u;

    /* renamed from: v, reason: collision with root package name */
    public TextView f94842v;

    /* renamed from: w, reason: collision with root package name */
    public View f94843w;

    /* renamed from: x, reason: collision with root package name */
    public jt.x0 f94844x;

    /* renamed from: y, reason: collision with root package name */
    public String f94845y;

    /* renamed from: n, reason: collision with root package name */
    public long f94834n = -1;

    /* renamed from: z, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.e4 f94846z = new com.tencent.mm.sdk.platformtools.e4(new x3(this), true);
    public final com.tencent.mm.sdk.platformtools.q3 A = new c4(this);
    public final com.tencent.mm.sdk.platformtools.e4 B = new com.tencent.mm.sdk.platformtools.e4(new d4(this), true);
    public boolean C = false;

    public static void F6(FavPostVoiceUI favPostVoiceUI) {
        favPostVoiceUI.f94829f.setKeepScreenOn(false);
        ((wk.y0) favPostVoiceUI.f94844x).b();
        favPostVoiceUI.f94846z.d();
        favPostVoiceUI.B.d();
        com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(favPostVoiceUI.f94845y);
        if (r6Var.m()) {
            r6Var.l();
        }
        favPostVoiceUI.I6();
    }

    public final void G6() {
        if (this.f94830g) {
            this.f94829f.setKeepScreenOn(true);
            this.f94829f.setBackgroundResource(R.drawable.awm);
            this.f94829f.setText(R.string.cby);
            ((wk.y0) this.f94844x).b();
            long j16 = this.f94831h;
            long jElapsedRealtime = 0;
            if (j16 != 0) {
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                jElapsedRealtime = SystemClock.elapsedRealtime() - j16;
            }
            this.f94832i = jElapsedRealtime;
            boolean z17 = jElapsedRealtime < 800;
            this.f94846z.d();
            this.B.d();
            if (z17) {
                com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(this.f94845y);
                if (r6Var.m()) {
                    r6Var.l();
                }
                this.f94829f.setEnabled(false);
                this.f94829f.setBackgroundResource(R.drawable.awl);
                View view = this.f94837q;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/FavPostVoiceUI", "setRcdTooShort", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/fav/ui/FavPostVoiceUI", "setRcdTooShort", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view2 = this.f94836p;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/fav/ui/FavPostVoiceUI", "setRcdTooShort", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/fav/ui/FavPostVoiceUI", "setRcdTooShort", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.A.sendEmptyMessageDelayed(0, 500L);
            } else {
                long j17 = this.f94832i;
                long j18 = j17 / 1000;
                String str = this.f94845y;
                int i16 = (int) j17;
                if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FavPostLogic", "postVoice path null", null);
                } else {
                    vz1.d2 d2Var = new vz1.d2();
                    d2Var.field_type = 3;
                    d2Var.field_sourceType = 6;
                    w3.e(d2Var);
                    zk0 zk0Var = new zk0();
                    zk0Var.V = str;
                    zk0Var.r0(i16);
                    zk0Var.B0(true);
                    zk0Var.k0(d2Var.field_type);
                    zk0Var.l0("amr");
                    d2Var.field_favProto.f410838f.add(zk0Var);
                    a0.a(d2Var);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10648, 1, 0);
                }
                setResult(-1);
                finish();
                overridePendingTransition(0, 0);
            }
            this.f94830g = false;
        }
    }

    public final void H6() {
        if (this.C) {
            return;
        }
        this.C = true;
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, 1.0f);
        translateAnimation.setDuration(300L);
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(300L);
        translateAnimation.setAnimationListener(new f4(this));
        View viewFindViewById = findViewById(R.id.p6l);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/FavPostVoiceUI", "playOutAnim", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/fav/ui/FavPostVoiceUI", "playOutAnim", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById2 = findViewById(R.id.dvh);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/fav/ui/FavPostVoiceUI", "playOutAnim", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/fav/ui/FavPostVoiceUI", "playOutAnim", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view = this.f94843w;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/fav/ui/FavPostVoiceUI", "playOutAnim", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/fav/ui/FavPostVoiceUI", "playOutAnim", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f94843w.startAnimation(alphaAnimation);
        findViewById(R.id.p6l).startAnimation(alphaAnimation);
        findViewById(R.id.dvh).startAnimation(translateAnimation);
    }

    public void I6() {
        View view = this.f94836p;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/FavPostVoiceUI", "resetRcdStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/fav/ui/FavPostVoiceUI", "resetRcdStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f94837q;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/fav/ui/FavPostVoiceUI", "resetRcdStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/fav/ui/FavPostVoiceUI", "resetRcdStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = this.f94840t;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/fav/ui/FavPostVoiceUI", "resetRcdStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/fav/ui/FavPostVoiceUI", "resetRcdStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view4 = this.f94839s;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/fav/ui/FavPostVoiceUI", "resetRcdStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/fav/ui/FavPostVoiceUI", "resetRcdStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f94842v.setText(R.string.c_2);
        this.f94829f.setBackgroundResource(R.drawable.awn);
        this.f94829f.setText(R.string.cby);
        this.f94838r.setVisibility(4);
        this.f94830g = false;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String str;
        com.tencent.mm.vfs.z2 z2VarO;
        super.onCreate(bundle);
        setContentView(ad.b(this).inflate(R.layout.abu, (ViewGroup) null));
        this.f94838r = (ImageView) findViewById(R.id.p6m);
        this.f94839s = findViewById(R.id.p6n);
        this.f94840t = findViewById(R.id.p6p);
        this.f94836p = findViewById(R.id.p6t);
        this.f94837q = findViewById(R.id.p6u);
        this.f94842v = (TextView) findViewById(R.id.p6v);
        this.f94843w = findViewById(R.id.p6o);
        View viewFindViewById = findViewById(R.id.p6l);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/FavPostVoiceUI", "initRcdHint", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/fav/ui/FavPostVoiceUI", "initRcdHint", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view = this.f94843w;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/fav/ui/FavPostVoiceUI", "initRcdHint", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/fav/ui/FavPostVoiceUI", "initRcdHint", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        findViewById(R.id.p6l).setOnTouchListener(new y3(this));
        View viewFindViewById2 = findViewById(R.id.dvh);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/plugin/fav/ui/FavPostVoiceUI", "initRcdBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/fav/ui/FavPostVoiceUI", "initRcdBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ((ht.q0) ((jt.y0) bv4.n0.c(jt.y0.class))).getClass();
        wk.y0 y0Var = new wk.y0();
        y0Var.f392716d = new a4(this);
        this.f94844x = y0Var;
        Button button = (Button) findViewById(R.id.dvg);
        this.f94829f = button;
        button.setOnTouchListener(new b4(this));
        I6();
        com.tencent.mm.sdk.platformtools.r4 r4Var = vz1.o1.f387406a;
        String str2 = rg0.j1.u().e() + "favorite/voice/";
        com.tencent.mm.vfs.z7 z7VarA = com.tencent.mm.vfs.z7.a(str2);
        String str3 = z7VarA.f199965f;
        if (str3 != null) {
            String strK = com.tencent.mm.vfs.e8.k(str3, false, false);
            if (!str3.equals(strK)) {
                z7VarA = new com.tencent.mm.vfs.z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        com.tencent.mm.vfs.b3 b3Var = com.tencent.mm.vfs.a3.f199467a;
        com.tencent.mm.vfs.z2 z2VarO2 = b3Var.o(z7VarA, null);
        if (!(!z2VarO2.a() ? false : z2VarO2.f199952a.B(z2VarO2.f199953b))) {
            com.tencent.mm.vfs.z2 z2VarO3 = b3Var.o(z7VarA, z2VarO2);
            if (z2VarO3.a()) {
                z2VarO3.f199952a.t(z2VarO3.f199953b);
            }
        }
        do {
            str = str2 + "/" + System.currentTimeMillis();
            com.tencent.mm.vfs.z7 z7VarA2 = com.tencent.mm.vfs.z7.a(str);
            String str4 = z7VarA2.f199965f;
            if (str4 != null) {
                String strK2 = com.tencent.mm.vfs.e8.k(str4, false, false);
                if (!str4.equals(strK2)) {
                    z7VarA2 = new com.tencent.mm.vfs.z7(z7VarA2.f199963d, z7VarA2.f199964e, strK2, z7VarA2.f199966g, z7VarA2.f199967h);
                }
            }
            z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA2, null);
        } while (!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b));
        this.f94845y = str;
        this.f94842v.post(new z3(this));
    }

    @Override // com.tencent.mm.ui.MMBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (4 != i16) {
            return super.onKeyDown(i16, keyEvent);
        }
        H6();
        return true;
    }

    @Override // com.tencent.mm.ui.MMBaseActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        G6();
    }

    @Override // com.tencent.mm.ui.MMBaseActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }
}
