package com.tencent.mm.plugin.topstory.ui.video.fs;

import aa4.k;
import aa4.q;
import android.app.ProgressDialog;
import android.content.Intent;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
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
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.plugin.topstory.ui.widget.TopStoryCommentFloatDialog;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import e81.j;
import eo.h;
import h94.b0;
import h94.v;
import h94.w;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import je0.c;
import k94.f;
import mh4.l2;
import o94.u;
import oy1.e;
import rg0.j1;
import s94.a;
import t0.o;
import tw4.e1;
import wq4.gt5;
import wq4.ja6;
import wq4.ma6;
import x94.a1;
import x94.b;
import x94.b1;
import x94.d;
import x94.g;
import x94.k0;
import x94.l1;
import x94.m;
import x94.r0;
import x94.z0;
import y94.c0;
import y94.c1;
import y94.f0;
import y94.g0;
import y94.i0;
import y94.j0;
import y94.l0;
import y94.m0;
import y94.o0;
import y94.p0;
import y94.q0;
import y94.s0;
import y94.t0;
import y94.v0;
import y94.x0;

/* loaded from: classes14.dex */
public class TopStoryFSVideoUI extends MMSecDataActivity implements b, w {
    public static long T;
    public static final /* synthetic */ int U = 0;
    public a A;
    public boolean B;
    public k0 G;
    public a1 H;
    public r0 I;

    /* renamed from: J, reason: collision with root package name */
    public l1 f165165J;
    public z0 K;
    public Point L;
    public int M;
    public t1 N;
    public boolean P;
    public q Q;
    public boolean R;

    /* renamed from: e, reason: collision with root package name */
    public View f165166e;

    /* renamed from: f, reason: collision with root package name */
    public View f165167f;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f165168g;

    /* renamed from: h, reason: collision with root package name */
    public View f165169h;

    /* renamed from: i, reason: collision with root package name */
    public ImageButton f165170i;

    /* renamed from: m, reason: collision with root package name */
    public ja6 f165171m;

    /* renamed from: n, reason: collision with root package name */
    public RecyclerView f165172n;

    /* renamed from: o, reason: collision with root package name */
    public LinearLayoutManager f165173o;

    /* renamed from: p, reason: collision with root package name */
    public c1 f165174p;

    /* renamed from: q, reason: collision with root package name */
    public x0 f165175q;

    /* renamed from: r, reason: collision with root package name */
    public ProgressDialog f165176r;

    /* renamed from: s, reason: collision with root package name */
    public View f165177s;

    /* renamed from: t, reason: collision with root package name */
    public View f165178t;

    /* renamed from: u, reason: collision with root package name */
    public View f165179u;

    /* renamed from: v, reason: collision with root package name */
    public View f165180v;

    /* renamed from: w, reason: collision with root package name */
    public k f165181w;

    /* renamed from: x, reason: collision with root package name */
    public View f165182x;

    /* renamed from: y, reason: collision with root package name */
    public TopStoryCommentFloatDialog f165183y;

    /* renamed from: z, reason: collision with root package name */
    public p94.a f165184z;
    public final t2 C = new f0(this);
    public int D = 0;
    public long E = -1;
    public final long F = -1;
    public final u0 S = new l0(this);

    @Override // x94.b
    public void A3(String str) {
        this.f165171m.f402237y = str;
    }

    @Override // x94.b
    public Point A4() {
        if (this.L == null) {
            this.L = oj.h(this);
        }
        return this.L;
    }

    @Override // x94.b
    public MMActivity B() {
        return this;
    }

    @Override // x94.b
    public l1 B2() {
        return this.f165165J;
    }

    @Override // x94.b
    public String B4() {
        return b0.j(this.f165171m.f402230r);
    }

    @Override // x94.b
    public void C4(int i16, String str) {
        x3.h(new j0(this, str));
    }

    @Override // x94.b
    public void C5(ma6 ma6Var, g gVar, int i16, int i17) {
    }

    @Override // h94.w
    public void G(int i16, int i17) {
        if ((i17 == 2 || i17 == 1) && this.B) {
            L6();
        }
        this.f165165J.e(i16, i17);
    }

    @Override // x94.b
    public boolean G4() {
        return this.f165171m.f402224i != 326;
    }

    @Override // x94.b
    public void L1(List list, boolean z16) {
        this.f165174p.v(list, z16);
        x3.i(new i0(this), 50L);
    }

    public final void L6() {
        View view = this.f165178t;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoUI", "fetchFirstPageData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoUI", "fetchFirstPageData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f165177s;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoUI", "fetchFirstPageData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoUI", "fetchFirstPageData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.K.p(0);
    }

    @Override // x94.b
    public void M2() {
        runOnUiThread(new m0(this));
    }

    public final int M6() {
        return ((AudioManager) getContext().getSystemService("audio")).getStreamVolume(3);
    }

    public final void N6() {
        getWindow().setFlags(201327616, 201327616);
        View decorView = getWindow().getDecorView();
        if (h.a(19)) {
            decorView.setSystemUiVisibility(2);
        } else {
            decorView.setSystemUiVisibility(4102);
        }
        getWindow().addFlags(128);
    }

    @Override // x94.b
    public void O0(ma6 ma6Var, g gVar, int i16, int i17) {
    }

    public void O6(ma6 ma6Var, View view, boolean z16) {
        k kVar;
        String str;
        m2.j("MicroMsg.TopStory.TopStoryFSVideoUI", "onLikeSceneEnd vid:%s, thumb:%s", ma6Var.f404806h, Boolean.valueOf(z16));
        if (!z16) {
            if (this.f165180v.getVisibility() != 0 || (kVar = this.f165181w) == null || (str = kVar.f2104f) == null || !str.equals(ma6Var.f404806h)) {
                return;
            }
            View view2 = this.f165180v;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoUI", "onLikeSceneEnd", "(Lcom/tencent/mm/protocal/protobuf/TopStoryVideoInfo;Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoUI", "onLikeSceneEnd", "(Lcom/tencent/mm/protocal/protobuf/TopStoryVideoInfo;Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        String str2 = "" + System.currentTimeMillis();
        String str3 = ma6Var.G;
        String str4 = ma6Var.f404802d;
        ja6 ja6Var = this.f165171m;
        f fVar = new f(str2, str3, "", "", "", "", str4, ja6Var.f402225m, ja6Var.f402224i, j6() ? e81.f.CTRL_INDEX : j.CTRL_INDEX, ma6Var.f404806h, ma6Var.S, 1);
        View view3 = this.f165180v;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoUI", "onLikeSceneEnd", "(Lcom/tencent/mm/protocal/protobuf/TopStoryVideoInfo;Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoUI", "onLikeSceneEnd", "(Lcom/tencent/mm/protocal/protobuf/TopStoryVideoInfo;Landroid/view/View;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f165181w = new k(this, this.f165182x, new o0(this, ma6Var), fVar, ma6Var.f404806h);
        this.f165180v.postDelayed(new p0(this), 2000L);
        this.f165181w.a(view, true, 0, 0);
    }

    public final void P6() {
        if (this.f165171m.f402236x) {
            this.f165168g.setBackgroundResource(R.raw.top_story_volume_off);
        } else {
            this.f165168g.setBackgroundResource(R.raw.top_story_volume_on);
        }
        l1 l1Var = this.f165165J;
        if (l1Var.f421715e) {
            l1Var.l(this.f165171m.f402236x);
        }
    }

    @Override // x94.b
    public r0 Q4() {
        return this.I;
    }

    @Override // x94.b
    public int S2() {
        return this.f165171m.f402234v;
    }

    @Override // x94.b
    public void T1(int i16) {
        this.f165171m.f402234v = i16;
    }

    @Override // x94.b
    public t1 Y1() {
        return this.N;
    }

    @Override // x94.b
    public void c6(ma6 ma6Var, View view) {
        if (ma6Var != null) {
            if (!w4.s(this)) {
                co.a.makeText(getContext(), getString(R.string.k0_), 0).show();
                return;
            }
            String str = ma6Var.G;
            int i16 = ma6Var.R ? 5 : 4;
            String str2 = "" + System.currentTimeMillis();
            ja6 ja6Var = this.f165171m;
            j1.d().g(new k94.j(ma6Var, str, i16, str2, ja6Var.f402224i, ja6Var.f402225m, j6() ? e81.f.CTRL_INDEX : j.CTRL_INDEX, ma6Var.f404806h, ma6Var.S, 1));
            boolean z16 = !ma6Var.R;
            ma6Var.R = z16;
            if (z16) {
                ma6Var.X++;
            } else {
                ma6Var.X--;
            }
            ((TextView) view.findViewById(R.id.poh)).setText(u.p(ma6Var.X));
            m2.j("MicroMsg.TopStory.TopStoryFSVideoUI", "onWowBtnClick thumb:" + ma6Var.R, null);
        }
    }

    @Override // x94.b
    public int d3() {
        return this.f165171m.f402238z;
    }

    @Override // x94.b
    public int e1() {
        return ((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_topstory_v_video_play, 0);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return j6() ? 1 : 0;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d1r;
    }

    @Override // x94.b
    public RecyclerView getRecyclerView() {
        return this.f165172n;
    }

    @Override // x94.b
    public int getVideoHeight() {
        if (this.M == 0) {
            if (j6()) {
                this.M = 1280;
                int i16 = (A4().y * 3) / 5;
                if (this.M > i16) {
                    this.M = i16;
                }
                m2.j("MicroMsg.TopStory.TopStoryFSVideoUI", "getVideoHeight %d maxVideoHeight %d", Integer.valueOf(this.M), Integer.valueOf(i16));
            } else {
                this.M = (getVideoWidth() * CdnLogic.kAppTypeNewLife) / com.tencent.mm.plugin.appbrand.jsapi.storage.e0.CTRL_INDEX;
            }
        }
        return this.M;
    }

    @Override // x94.b
    public int getVideoWidth() {
        return Math.min(A4().x, A4().y);
    }

    @Override // x94.b
    public boolean isMute() {
        return this.f165171m.f402236x;
    }

    @Override // x94.b
    public boolean j6() {
        return this.f165171m.f402223h == 100203;
    }

    @Override // x94.b
    public void l5(int i16, gt5 gt5Var) {
    }

    @Override // x94.b
    public RecyclerView.LayoutManager l6() {
        return this.f165173o;
    }

    @Override // x94.b
    public void m() {
        this.f165166e.animate().alpha(0.0f).setDuration(200L).setStartDelay(1800L);
        View view = this.f165180v;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoUI", "onEnterImmersionModel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoUI", "onEnterImmersionModel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // x94.b
    public boolean m1() {
        return false;
    }

    @Override // x94.b
    public void m4(int i16) {
        this.f165171m.f402238z = i16;
    }

    @Override // x94.b
    public int n4() {
        return 0;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        m mVarA;
        b1.f421620b.b(this, i16, i17, intent);
        if (i16 == 10001) {
            if (((this.G.f421708c == 1) || l2.k()) && (mVarA = d.a(this)) != null) {
                mVarA.r(false);
            }
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 28) {
            customfixStatusbar(true);
        }
        super.onCreate(bundle);
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("key_context");
        ja6 ja6Var = new ja6();
        this.f165171m = ja6Var;
        try {
            ja6Var.parseFrom(byteArrayExtra);
        } catch (Exception unused) {
            finish();
        }
        z0 z0Var = new z0();
        this.K = z0Var;
        z0Var.f421770a = this;
        r0 r0Var = new r0();
        this.I = r0Var;
        r0Var.c(this);
        a1 a1Var = new a1();
        this.H = a1Var;
        a1Var.f421615c++;
        a1Var.f421614b = this;
        l1 l1Var = new l1();
        this.f165165J = l1Var;
        l1Var.f421711a++;
        l1Var.f421720j = this;
        this.G = new k0();
        this.f165175q = new x0();
        ma6 ma6Var = this.f165171m.f402227o;
        if (ma6Var != null) {
            z0 z0Var2 = this.K;
            synchronized (z0Var2) {
                ((LinkedList) z0Var2.b()).add(ma6Var);
            }
        }
        p94.a aVar = new p94.a(new p94.b(this));
        this.f165184z = aVar;
        aVar.x(8, this.f165171m.f402230r);
        this.f165184z.b2(getResources().getString(R.string.k07));
        a aVar2 = new a(new s94.b(this));
        this.A = aVar2;
        aVar2.y(8, this.f165171m.f402230r);
        this.A.L(getResources().getString(R.string.k07));
        if (getSupportActionBar() != null) {
            getSupportActionBar().w(new ColorDrawable(0));
            getSupportActionBar().o();
        }
        if (this.f165171m.f402232t) {
            this.G.f421706a = true;
        }
        N6();
        this.f165166e = findViewById(R.id.f43515oc0);
        this.f165167f = findViewById(R.id.k0z);
        this.f165169h = findViewById(R.id.jqy);
        this.f165168g = (ImageView) findViewById(R.id.f42418k11);
        ImageButton imageButton = (ImageButton) findViewById(R.id.aa8);
        this.f165170i = imageButton;
        imageButton.getDrawable().setColorFilter(getResources().getColor(R.color.f35393an), PorterDuff.Mode.SRC_ATOP);
        this.f165170i.setOnClickListener(new q0(this));
        this.f165167f.setOnClickListener(new y94.r0(this));
        View view = this.f165167f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoUI", "initContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoUI", "initContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f165179u = findViewById(R.id.gfi);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.f43701p03);
        this.f165172n = recyclerView;
        recyclerView.f(this.C);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        this.f165173o = linearLayoutManager;
        this.f165172n.setLayoutManager(linearLayoutManager);
        this.N = new s1(this.f165173o);
        c1 c1Var = new c1(this);
        this.f165174p = c1Var;
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.f45571d24, (ViewGroup) null);
        viewInflate.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        this.f165178t = viewInflate.findViewById(R.id.gbx);
        this.f165177s = viewInflate.findViewById(R.id.f41536gc1);
        o oVar = c1Var.f421629e;
        oVar.g(oVar.h() + 200000, viewInflate);
        this.f165172n.setAdapter(this.f165174p);
        new y94.c().b(this.f165172n);
        ja6 ja6Var2 = this.f165171m;
        if (!((ja6Var2.f402224i == 36 || ja6Var2.A) ? false : true)) {
            View view2 = this.f165178t;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(4);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoUI", "initContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoUI", "initContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view3 = this.f165177s;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(4);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoUI", "initContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoUI", "initContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else if (this.G.b()) {
            L6();
            this.B = false;
            ja6 ja6Var3 = this.f165171m;
            if (ja6Var3.f402224i != 21 && ja6Var3.f402228p == null) {
                this.f165176r = e1.P(this, "", getString(R.string.ggc), true, true, new s0(this));
            }
        } else {
            co.a.makeText(this, R.string.hsk, 1).show();
            this.B = true;
        }
        this.f165174p.f433277i = true;
        View view4 = this.f165179u;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(8);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoUI", "initContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoUI", "initContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if ((this.G.f421708c == 2) && l2.k() && System.currentTimeMillis() - T > 86400000) {
            co.a.makeText(this, R.string.k0d, 0).show();
            T = System.currentTimeMillis();
        }
        this.f165180v = findViewById(R.id.czk);
        this.f165182x = findViewById(R.id.czl);
        View view5 = this.f165180v;
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(8);
        Collections.reverse(arrayList5);
        ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoUI", "initContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(view5, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoUI", "initContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f165180v.setOnTouchListener(new t0(this));
        TopStoryCommentFloatDialog topStoryCommentFloatDialog = (TopStoryCommentFloatDialog) findViewById(R.id.f40485c72);
        this.f165183y = topStoryCommentFloatDialog;
        topStoryCommentFloatDialog.setVisibility(8);
        this.f165183y.d(this);
        getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new y94.u0(this));
        if (j6()) {
            this.f165170i.setImageResource(R.raw.top_story_close_icon);
            if (oj.u(this, false)) {
                int iP = oj.p(this);
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f165166e.getLayoutParams();
                layoutParams.topMargin = iP + is4.a.b(this, 12);
                this.f165166e.setLayoutParams(layoutParams);
            }
        }
        this.f165169h.setOnClickListener(new v0(this));
        j1.d().a(2802, this.S);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        h94.d0.g(this.f165171m, getActivityBrowseTimeMs(), this.K.d(this.f165171m.f402234v));
        j1.d().s(2802, this.S);
        this.K.i();
        ((g94.m) ((v) n0.c(v.class))).da().getClass();
        this.f165165J.f();
        k0 k0Var = this.G;
        k0Var.getClass();
        j1.n().d(k0Var.f421709d);
        k0Var.f421707b = null;
        k0Var.f421708c = 0;
        k0Var.f421706a = false;
        this.H.b();
        this.I.d();
        this.f165183y.f165284h.d();
        oh4.a.a(16);
        p94.a aVar = this.f165184z;
        if (aVar != null) {
            aVar.r2();
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 == 4 && this.f165183y.getVisibility() == 0) {
            this.f165183y.b();
            return true;
        }
        if (i16 == 25 && keyEvent.getAction() == 0) {
            m2.j("MicroMsg.TopStory.TopStoryFSVideoUI", "onKeyDown KEYCODE_VOLUME_DOWN %d", Integer.valueOf(M6()));
            this.f165171m.f402236x = M6() <= 1;
            P6();
        } else if (i16 == 24 && keyEvent.getAction() == 0) {
            m2.j("MicroMsg.TopStory.TopStoryFSVideoUI", "onKeyDown KEYCODE_VOLUME_UP %d", Integer.valueOf(M6()));
            this.f165171m.f402236x = false;
            P6();
        }
        return super.onKeyDown(i16, keyEvent);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        x94.c1 c1Var = this.f165165J.f421712b;
        if (c1Var != null) {
            c1Var.e();
        }
        ((v) n0.c(v.class)).getClass();
        TopStoryCommentFloatDialog topStoryCommentFloatDialog = this.f165183y;
        topStoryCommentFloatDialog.f165284h.f197543b = null;
        j1.d().s(2906, topStoryCommentFloatDialog);
        oh4.a.a(15);
        a aVar = this.A;
        if (aVar != null) {
            aVar.A();
        }
        p94.a aVar2 = this.f165184z;
        if (aVar2 != null) {
            aVar2.F1();
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        N6();
        P6();
        ((v) n0.c(v.class)).getClass();
        l1 l1Var = this.f165165J;
        x94.c1 c1Var = l1Var.f421712b;
        if (c1Var != null) {
            c1Var.g();
            g gVar = l1Var.f421713c;
            if (gVar != null) {
                gVar.c();
            }
        }
        k0 k0Var = this.G;
        k0Var.f421708c = k0Var.a();
        TopStoryCommentFloatDialog topStoryCommentFloatDialog = this.f165183y;
        topStoryCommentFloatDialog.f165284h.f197543b = topStoryCommentFloatDialog;
        j1.d().a(2906, topStoryCommentFloatDialog);
        oh4.a.a(14);
        a aVar = this.A;
        if (aVar != null) {
            aVar.z();
        }
        p94.a aVar2 = this.f165184z;
        if (aVar2 != null) {
            aVar2.E1();
        }
    }

    @Override // x94.b
    public String p3() {
        String str = this.f165171m.f402237y;
        return str == null ? "" : str;
    }

    @Override // x94.b
    public a1 q4() {
        return this.H;
    }

    @Override // x94.b
    public void r2() {
        N6();
    }

    @Override // x94.b
    public z0 s4() {
        return this.K;
    }

    @Override // x94.b
    public void t() {
        this.f165166e.animate().cancel();
        View view = this.f165166e;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoUI", "onExitImmersionModel", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoUI", "onExitImmersionModel", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }

    @Override // x94.b
    public k0 u1() {
        return this.G;
    }

    @Override // x94.b
    public void u4(ma6 ma6Var) {
        a aVar = this.A;
        if (aVar != null) {
            aVar.c0(this.f165171m, ma6Var);
        }
        p94.a aVar2 = this.f165184z;
        if (aVar2 != null) {
            aVar2.x2(this.f165171m, ma6Var);
        }
    }

    @Override // x94.b
    public ja6 v0() {
        return this.f165171m;
    }

    @Override // x94.b
    public boolean v1(int i16) {
        View view = this.f165180v;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoUI", "tryToPlayPositionVideo", "(I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoUI", "tryToPlayPositionVideo", "(I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        m2.j("MicroMsg.TopStory.TopStoryFSVideoUI", "tryToPlayPositionVideo %d", Integer.valueOf(i16));
        try {
            if (i16 >= (this.f165174p.getItemCount() - this.f165174p.w()) - this.f165174p.x()) {
                return false;
            }
            RecyclerView recyclerView = this.f165172n;
            int iX = i16 + this.f165174p.x();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(iX));
            Collections.reverse(arrayList2);
            ie0.a.d(recyclerView, arrayList2.toArray(), "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoUI", "tryToPlayPositionVideo", "(I)Z", "Undefined", "smoothScrollToPosition", "(I)V");
            recyclerView.b1(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(recyclerView, "com/tencent/mm/plugin/topstory/ui/video/fs/TopStoryFSVideoUI", "tryToPlayPositionVideo", "(I)Z", "Undefined", "smoothScrollToPosition", "(I)V");
            return true;
        } catch (Exception e16) {
            m2.s("MicroMsg.TopStory.TopStoryFSVideoUI", "tryToPlayPositionVideo Exception:%s", e16.getMessage());
            return false;
        }
    }

    @Override // x94.b
    public boolean w6() {
        return this.f165171m.f402224i != 36;
    }

    @Override // x94.b
    public void x2(View view, int i16) {
        if (this.f165165J.d()) {
            this.f165165J.h();
            this.P = true;
        }
        q qVar = new q(getContext(), this.K.d(i16), new g0(this, view, i16));
        this.Q = qVar;
        qVar.d(view, true, 0, 0);
        try {
            ((c0) this.f165165J.f421713c.getControlBar()).C();
        } catch (Exception unused) {
        }
    }

    @Override // x94.b
    public x94.e y0() {
        return this.f165174p;
    }
}
