package com.tencent.mm.plugin.topstory.ui.video;

import aa4.h;
import aa4.q;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.s1;
import androidx.recyclerview.widget.t1;
import androidx.recyclerview.widget.t2;
import bv4.n0;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.appbrand.jsapi.storage.e0;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import e81.f;
import g94.m;
import h94.d0;
import h94.v;
import h94.w;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import je0.c;
import k94.j;
import o94.u;
import rg0.j1;
import s94.a;
import wq4.ja6;
import wq4.ma6;
import x94.a0;
import x94.a1;
import x94.b;
import x94.b0;
import x94.c0;
import x94.c1;
import x94.d;
import x94.e;
import x94.g;
import x94.k0;
import x94.l1;
import x94.n;
import x94.p;
import x94.r;
import x94.r0;
import x94.s;
import x94.t;
import x94.x;
import x94.y;
import x94.z0;

/* loaded from: classes14.dex */
public abstract class TopStoryBaseVideoUI extends MMSecDataActivity implements b, w {
    public static final /* synthetic */ int Y = 0;
    public k0 H;
    public a1 I;

    /* renamed from: J */
    public r0 f165145J;
    public l1 K;
    public z0 L;
    public boolean M;
    public q N;
    public boolean P;
    public h Q;
    public Point R;
    public int S;
    public t1 T;
    public t1 U;
    public boolean V;
    public j W;

    /* renamed from: e */
    public View f165146e;

    /* renamed from: f */
    public TextView f165147f;

    /* renamed from: g */
    public View f165148g;

    /* renamed from: h */
    public ImageView f165149h;

    /* renamed from: i */
    public View f165150i;

    /* renamed from: m */
    public ImageView f165151m;

    /* renamed from: n */
    public ImageButton f165152n;

    /* renamed from: o */
    public c0 f165153o;

    /* renamed from: p */
    public ja6 f165154p;

    /* renamed from: q */
    public RecyclerView f165155q;

    /* renamed from: r */
    public LinearLayoutManager f165156r;

    /* renamed from: s */
    public e f165157s;

    /* renamed from: t */
    public d f165158t;

    /* renamed from: u */
    public RecyclerView f165159u;

    /* renamed from: v */
    public LinearLayoutManager f165160v;

    /* renamed from: w */
    public e f165161w;

    /* renamed from: x */
    public d f165162x;

    /* renamed from: y */
    public a f165163y;

    /* renamed from: z */
    public p94.a f165164z;
    public final t2 A = new x94.w(this);
    public boolean B = true;
    public int C = 0;
    public long D = -1;
    public long E = -1;
    public boolean F = false;
    public final b0 G = new x(this);
    public final u0 X = new p(this);

    @Override // x94.b
    public void A3(String str) {
        this.f165154p.f402237y = str;
    }

    @Override // x94.b
    public Point A4() {
        if (this.R == null) {
            this.R = oj.h(this);
        }
        m2.j("MicroMsg.TopStory.TopStoryBaseVideoUI", "lxl screenSize:%s, %s", Integer.valueOf(this.R.x), Integer.valueOf(this.R.y));
        return this.R;
    }

    @Override // x94.b
    public MMActivity B() {
        return this;
    }

    @Override // x94.b
    public l1 B2() {
        return this.K;
    }

    @Override // x94.b
    public String B4() {
        return h94.b0.j(this.f165154p.f402230r);
    }

    @Override // x94.b
    public void C4(int i16, String str) {
    }

    @Override // h94.w
    public void G(int i16, int i17) {
        this.K.e(i16, i17);
    }

    @Override // x94.b
    public boolean G4() {
        return this.f165154p.f402224i != 326;
    }

    @Override // x94.b
    public void L1(List list, boolean z16) {
        x3.h(new n(this, list, z16));
    }

    public abstract e L6();

    @Override // x94.b
    public void M2() {
        runOnUiThread(new x94.q(this));
    }

    public abstract e M6();

    public abstract d N6();

    public abstract d O6();

    public void P6() {
        boolean z16 = x8.f182599a;
        this.E = SystemClock.elapsedRealtime();
    }

    @Override // x94.b
    public r0 Q4() {
        return this.f165145J;
    }

    public final int Q6() {
        return ((AudioManager) getApplicationContext().getSystemService("audio")).getStreamVolume(3);
    }

    public final void R6() {
        getWindow().setFlags(201327616, 201327616);
        View decorView = getWindow().getDecorView();
        if (eo.h.a(19)) {
            decorView.setSystemUiVisibility(2);
        } else {
            decorView.setSystemUiVisibility(4098);
        }
        getWindow().addFlags(128);
    }

    @Override // x94.b
    public int S2() {
        return this.f165154p.f402234v;
    }

    public void S6() {
        if (getSupportActionBar() != null) {
            getSupportActionBar().w(new ColorDrawable(0));
            getSupportActionBar().o();
        }
        R6();
        this.f165146e = findViewById(R.id.oc0);
        this.f165147f = (TextView) findViewById(R.id.odf);
        this.f165151m = (ImageView) findViewById(R.id.ne8);
        this.f165148g = findViewById(R.id.k0z);
        this.f165149h = (ImageView) findViewById(R.id.k11);
        this.f165150i = findViewById(R.id.jqy);
        ImageButton imageButton = (ImageButton) findViewById(R.id.aa8);
        this.f165152n = imageButton;
        imageButton.getDrawable().setColorFilter(getResources().getColor(R.color.an), PorterDuff.Mode.SRC_ATOP);
        this.f165152n.setOnClickListener(new r(this));
        this.f165148g.setOnClickListener(new s(this));
        View view = this.f165148g;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/video/TopStoryBaseVideoUI", "initContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/topstory/ui/video/TopStoryBaseVideoUI", "initContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.p03);
        this.f165155q = recyclerView;
        t2 t2Var = this.A;
        recyclerView.f(t2Var);
        this.f165155q.setItemAnimator(new a0(this, null));
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        this.f165156r = linearLayoutManager;
        this.f165155q.setLayoutManager(linearLayoutManager);
        this.T = new s1(this.f165156r);
        e eVarL6 = L6();
        this.f165157s = eVarL6;
        this.f165155q.setAdapter(eVarL6);
        RecyclerView recyclerView2 = (RecyclerView) findViewById(R.id.gfj);
        this.f165159u = recyclerView2;
        recyclerView2.f(t2Var);
        this.f165159u.setItemAnimator(new a0(this, null));
        LinearLayoutManager linearLayoutManager2 = new LinearLayoutManager(this);
        this.f165160v = linearLayoutManager2;
        this.f165159u.setLayoutManager(linearLayoutManager2);
        this.U = new s1(this.f165160v);
        e eVarM6 = M6();
        this.f165161w = eVarM6;
        this.f165159u.setAdapter(eVarM6);
        this.f165159u.setVisibility(8);
        if (!this.F && !j6()) {
            c0 c0Var = new c0(getApplicationContext());
            this.f165153o = c0Var;
            c0Var.enable();
            this.f165153o.f421626e = this.G;
            this.F = true;
        }
        boolean z16 = this.f165154p.f402236x;
        if (z16) {
            a7(z16);
        }
        this.H.f421707b = this;
        this.f165150i.setOnClickListener(new t(this));
    }

    @Override // x94.b
    public void T1(int i16) {
        this.f165154p.f402234v = i16;
    }

    public void T6() {
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("key_context");
        ja6 ja6Var = new ja6();
        this.f165154p = ja6Var;
        try {
            ja6Var.parseFrom(byteArrayExtra);
        } catch (Exception unused) {
            finish();
        }
        z0 z0Var = new z0();
        this.L = z0Var;
        z0Var.f421770a = this;
        r0 r0Var = new r0();
        this.f165145J = r0Var;
        r0Var.c(this);
        a1 a1Var = new a1();
        this.I = a1Var;
        a1Var.f421615c++;
        a1Var.f421614b = this;
        l1 l1Var = new l1();
        this.K = l1Var;
        l1Var.f421711a++;
        l1Var.f421720j = this;
        this.H = new k0();
        this.f165158t = O6();
        this.f165162x = N6();
        p94.a aVar = new p94.a(new p94.b(this));
        this.f165164z = aVar;
        aVar.x(8, this.f165154p.f402230r);
        this.f165164z.b2(getResources().getString(R.string.k07));
        a aVar2 = new a(new s94.b(this));
        this.f165163y = aVar2;
        aVar2.y(8, this.f165154p.f402230r);
        this.f165163y.L(getResources().getString(R.string.k07));
    }

    public void U6() {
    }

    public void V6(int i16) {
    }

    public abstract void W6(ma6 ma6Var, View view, boolean z16);

    /* JADX WARN: Removed duplicated region for block: B:65:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void X6() {
        /*
            r9 = this;
            boolean r0 = r9.V
            if (r0 == 0) goto La
            x94.d r0 = r9.f165162x
            r0.b(r9)
            goto Lf
        La:
            x94.d r0 = r9.f165158t
            r0.b(r9)
        Lf:
            androidx.recyclerview.widget.RecyclerView$LayoutManager r0 = r9.l6()
            androidx.recyclerview.widget.LinearLayoutManager r0 = (androidx.recyclerview.widget.LinearLayoutManager) r0
            int r0 = r0.y()
            r9.C = r0
            androidx.recyclerview.widget.RecyclerView$LayoutManager r0 = r9.l6()
            int r0 = r0.getItemCount()
            long r1 = r9.D
            r3 = 0
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r4 = 50
            if (r3 <= 0) goto L38
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.f182599a
            long r6 = android.os.SystemClock.elapsedRealtime()
            long r6 = r6 - r1
            int r1 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r1 < 0) goto L8b
        L38:
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.f182599a
            long r1 = android.os.SystemClock.elapsedRealtime()
            r9.D = r1
            x94.z0 r1 = r9.L
            int r2 = r1.f421772c
            r3 = 1
            r6 = 0
            if (r2 == r3) goto L5d
            int r2 = r9.C
            int r0 = r0 - r3
            if (r2 < r0) goto L74
            boolean r0 = r1.f421771b
            if (r0 != 0) goto L74
            long r0 = r9.E
            long r7 = android.os.SystemClock.elapsedRealtime()
            long r7 = r7 - r0
            int r0 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r0 < 0) goto L74
            goto L72
        L5d:
            int r2 = r9.C
            int r0 = r0 - r2
            r2 = 3
            if (r0 > r2) goto L74
            boolean r0 = r1.f421771b
            if (r0 != 0) goto L74
            long r0 = r9.E
            long r7 = android.os.SystemClock.elapsedRealtime()
            long r7 = r7 - r0
            int r0 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r0 < 0) goto L74
        L72:
            r0 = r3
            goto L75
        L74:
            r0 = r6
        L75:
            wq4.ja6 r1 = r9.f165154p
            int r2 = r1.f402224i
            r4 = 36
            if (r2 == r4) goto L81
            boolean r1 = r1.A
            if (r1 == 0) goto L82
        L81:
            r3 = r6
        L82:
            if (r3 != 0) goto L85
            goto L86
        L85:
            r6 = r0
        L86:
            if (r6 == 0) goto L8b
            r9.P6()
        L8b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.topstory.ui.video.TopStoryBaseVideoUI.X6():void");
    }

    @Override // x94.b
    public t1 Y1() {
        return this.V ? this.U : this.T;
    }

    public void Y6(boolean z16) {
        m2.j("MicroMsg.TopStory.TopStoryBaseVideoUI", "setNeedScrollEvent %b", Boolean.valueOf(z16));
        this.B = z16;
    }

    public final void Z6() {
        if (this.f165154p.f402236x) {
            this.f165149h.setBackgroundResource(R.raw.top_story_volume_off);
        } else {
            this.f165149h.setBackgroundResource(R.raw.top_story_volume_on);
        }
        l1 l1Var = this.K;
        if (l1Var.f421715e) {
            l1Var.l(this.f165154p.f402236x);
        }
    }

    public void a7(boolean z16) {
        if (z16) {
            this.f165154p.f402236x = true;
        } else {
            this.f165154p.f402236x = false;
            if (Q6() == 0) {
                sn.a.c((AudioManager) getContext().getSystemService("audio"), 3, 1, 0);
            }
        }
        Z6();
    }

    @Override // x94.b
    public void c6(ma6 ma6Var, View view) {
        if (ma6Var != null) {
            if (!w4.s(this)) {
                co.a.makeText(getContext(), getString(R.string.k0_), 0).show();
                return;
            }
            if (this.W != null) {
                j1.d().d(this.W);
            }
            String str = ma6Var.G;
            int i16 = ma6Var.R ? 5 : 4;
            String str2 = "" + System.currentTimeMillis();
            ja6 ja6Var = this.f165154p;
            this.W = new j(ma6Var, str, i16, str2, ja6Var.f402224i, ja6Var.f402225m, j6() ? f.CTRL_INDEX : e81.j.CTRL_INDEX, ma6Var.f404806h, ma6Var.S, 1);
            j1.d().g(this.W);
            boolean z16 = !ma6Var.R;
            ma6Var.R = z16;
            if (z16) {
                ma6Var.X++;
            } else {
                ma6Var.X--;
            }
            ((TextView) view.findViewById(R.id.poh)).setText(u.p(ma6Var.X));
            m2.j("MicroMsg.TopStory.TopStoryBaseVideoUI", "onWowBtnClick thumb:" + ma6Var.R, null);
        }
    }

    @Override // x94.b
    public int d3() {
        return this.f165154p.f402238z;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        p94.a aVar = this.f165164z;
        if (aVar != null) {
            aVar.w1();
        }
        super.finish();
    }

    @Override // x94.b
    public RecyclerView getRecyclerView() {
        return this.V ? this.f165159u : this.f165155q;
    }

    @Override // x94.b
    public int getVideoHeight() {
        if (this.S == 0) {
            if (j6()) {
                this.S = 1280;
                int i16 = (A4().y * 3) / 5;
                if (this.S > i16) {
                    this.S = i16;
                }
                m2.j("MicroMsg.TopStory.TopStoryBaseVideoUI", "getVideoHeight %d maxVideoHeight %d", Integer.valueOf(this.S), Integer.valueOf(i16));
            } else {
                this.S = (getVideoWidth() * CdnLogic.kAppTypeNewLife) / e0.CTRL_INDEX;
            }
        }
        return this.S;
    }

    @Override // x94.b
    public int getVideoWidth() {
        return Math.min(A4().x, A4().y);
    }

    @Override // x94.b
    public boolean isMute() {
        return this.f165154p.f402236x;
    }

    @Override // x94.b
    public boolean j6() {
        return this.f165154p.f402223h == 100203;
    }

    @Override // x94.b
    public RecyclerView.LayoutManager l6() {
        return this.V ? this.f165160v : this.f165156r;
    }

    @Override // x94.b
    public void m() {
    }

    @Override // x94.b
    public boolean m1() {
        return this.V;
    }

    @Override // x94.b
    public void m4(int i16) {
        this.f165154p.f402238z = i16;
    }

    @Override // x94.b
    public int n4() {
        return o94.a.f317426a;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        U6();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        T6();
        S6();
        j1.d().a(2802, this.X);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        d0.g(this.f165154p, getActivityBrowseTimeMs(), this.L.d(this.f165154p.f402234v));
        if (this.F) {
            this.f165153o.disable();
            this.f165153o.f421626e = null;
            this.f165153o = null;
        }
        if (this.W != null) {
            j1.d().d(this.W);
        }
        j1.d().s(2802, this.X);
        this.L.i();
        ((m) ((v) n0.c(v.class))).da().getClass();
        this.K.f();
        k0 k0Var = this.H;
        k0Var.getClass();
        j1.n().d(k0Var.f421709d);
        k0Var.f421707b = null;
        k0Var.f421708c = 0;
        k0Var.f421706a = false;
        this.I.b();
        this.f165145J.d();
        oh4.a.a(16);
        p94.a aVar = this.f165164z;
        if (aVar != null) {
            aVar.r2();
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 == 25 && keyEvent.getAction() == 0) {
            m2.j("MicroMsg.TopStory.TopStoryBaseVideoUI", "onKeyDown KEYCODE_VOLUME_DOWN %d", Integer.valueOf(Q6()));
            this.f165154p.f402236x = Q6() <= 1;
            Z6();
        } else if (i16 == 24 && keyEvent.getAction() == 0) {
            m2.j("MicroMsg.TopStory.TopStoryBaseVideoUI", "onKeyDown KEYCODE_VOLUME_UP %d", Integer.valueOf(Q6()));
            this.f165154p.f402236x = false;
            Z6();
        }
        return super.onKeyDown(i16, keyEvent);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        try {
            c1 c1Var = this.K.f421712b;
            if (c1Var != null) {
                c1Var.e();
            }
            ((v) n0.c(v.class)).getClass();
        } catch (Exception unused) {
        }
        oh4.a.a(15);
        a aVar = this.f165163y;
        if (aVar != null) {
            aVar.A();
        }
        p94.a aVar2 = this.f165164z;
        if (aVar2 != null) {
            aVar2.F1();
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        R6();
        Z6();
        ((v) n0.c(v.class)).getClass();
        l1 l1Var = this.K;
        c1 c1Var = l1Var.f421712b;
        if (c1Var != null) {
            c1Var.g();
            g gVar = l1Var.f421713c;
            if (gVar != null) {
                gVar.c();
            }
        }
        k0 k0Var = this.H;
        k0Var.f421708c = k0Var.a();
        oh4.a.a(14);
        a aVar = this.f165163y;
        if (aVar != null) {
            aVar.z();
        }
        p94.a aVar2 = this.f165164z;
        if (aVar2 != null) {
            aVar2.E1();
        }
    }

    @Override // x94.b
    public String p3() {
        String str = this.f165154p.f402237y;
        return str == null ? "" : str;
    }

    @Override // x94.b
    public a1 q4() {
        return this.I;
    }

    @Override // x94.b
    public void r2() {
        R6();
    }

    @Override // x94.b
    public z0 s4() {
        return this.L;
    }

    @Override // x94.b
    public void t() {
    }

    @Override // x94.b
    public k0 u1() {
        return this.H;
    }

    @Override // x94.b
    public void u4(ma6 ma6Var) {
        if (!this.V) {
            this.f165147f.setText(R.string.hsn);
            this.f165151m.setVisibility(8);
        }
        a aVar = this.f165163y;
        if (aVar != null) {
            aVar.c0(this.f165154p, ma6Var);
        }
        p94.a aVar2 = this.f165164z;
        if (aVar2 != null) {
            aVar2.x2(this.f165154p, ma6Var);
        }
    }

    @Override // x94.b
    public ja6 v0() {
        return this.f165154p;
    }

    @Override // x94.b
    public boolean w6() {
        return this.f165154p.f402224i != 36;
    }

    @Override // x94.b
    public void x2(View view, int i16) {
        if (this.K.d()) {
            this.K.h();
            this.M = true;
        }
        q qVar = new q(getContext(), this.L.d(i16), new y(this, view, i16));
        this.N = qVar;
        if (this.V) {
            qVar.d(view, true, 0 - is4.a.b(getContext(), 40), is4.a.b(getContext(), 16));
            try {
                ((y94.c0) this.K.f421713c.getControlBar()).C();
            } catch (Exception unused) {
            }
        } else {
            qVar.d(view, false, 0, 0);
        }
        ql3.f.INSTANCE.c(17080, 65, 1);
    }

    @Override // x94.b
    public e y0() {
        return this.V ? this.f165161w : this.f165157s;
    }
}
