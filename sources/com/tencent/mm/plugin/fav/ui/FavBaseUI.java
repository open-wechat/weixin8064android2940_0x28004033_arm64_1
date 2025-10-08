package com.tencent.mm.plugin.fav.ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.ad;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@p55.d(0)
/* loaded from: classes13.dex */
public abstract class FavBaseUI extends MMSecDataActivity implements AdapterView.OnItemClickListener {
    public static final /* synthetic */ int M = 0;
    public q7 B;

    /* renamed from: i */
    public ListView f94732i;

    /* renamed from: m */
    public TextView f94733m;

    /* renamed from: n */
    public View f94734n;

    /* renamed from: p */
    public com.tencent.mm.sdk.platformtools.q3 f94736p;

    /* renamed from: q */
    public View f94737q;

    /* renamed from: r */
    public View f94738r;

    /* renamed from: s */
    public a12.n f94739s;

    /* renamed from: t */
    public View f94740t;

    /* renamed from: u */
    public fa f94741u;

    /* renamed from: v */
    public View f94742v;

    /* renamed from: w */
    public View f94743w;

    /* renamed from: e */
    public boolean f94728e = false;

    /* renamed from: f */
    public boolean f94729f = false;

    /* renamed from: g */
    public boolean f94730g = false;

    /* renamed from: h */
    public long f94731h = 0;

    /* renamed from: o */
    public final com.tencent.mm.sdk.platformtools.q3 f94735o = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());

    /* renamed from: x */
    public boolean f94744x = false;

    /* renamed from: y */
    public a12.m f94745y = null;

    /* renamed from: z */
    public final Object f94746z = new Object();
    public final com.tencent.mm.sdk.platformtools.q3 A = new d0(this, Looper.getMainLooper());
    public final boolean C = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_fav_finder_show_filter, true);
    public final boolean D = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_fav_title_menu_update, true);
    public final boolean E = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_fav_top_filter_open_switch, true);
    public final boolean F = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_fav_sync_fail_retry_open, true);
    public final com.tencent.mm.sdk.platformtools.q3 G = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
    public final Runnable H = new j0(this);
    public final Runnable I = new k0(this);

    /* renamed from: J */
    public final Runnable f94727J = new l0(this);
    public final ht4.o0 K = new c0(this);
    public boolean L = false;

    public static void L6(final FavBaseUI favBaseUI) {
        favBaseUI.getClass();
        StringBuilder sb6 = new StringBuilder("[handleOrderType] hasInitOrderType = ");
        w9 w9Var = w9.f95850a;
        sb6.append(w9Var.b());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteBaseUI", sb6.toString(), null);
        if (w9Var.b()) {
            return;
        }
        di5.l lVar = new di5.l() { // from class: com.tencent.mm.plugin.fav.ui.FavBaseUI$$c
            @Override // di5.l
            public final Object invoke(Object obj) {
                List list = (List) obj;
                int i16 = FavBaseUI.M;
                FavBaseUI favBaseUI2 = this.f94749d;
                if (favBaseUI2.T6().isEmpty()) {
                    favBaseUI2.O6(true);
                } else {
                    favBaseUI2.B.g(list, true);
                    q7 q7Var = favBaseUI2.B;
                    if (!q7Var.f95690q) {
                        q7Var.e();
                    }
                    favBaseUI2.N6(false);
                    favBaseUI2.O6(false);
                    favBaseUI2.f94732i.setVisibility(0);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteBaseUI", "[handleOrderType] order type init finish, strings = " + list, null);
                    favBaseUI2.T6().notifyDataSetChanged();
                }
                return null;
            }
        };
        favBaseUI.V6();
        Set blockSet = favBaseUI.U6();
        kotlin.jvm.internal.o.g(blockSet, "blockSet");
        if (w9.f95853d) {
            ArrayList arrayList = w9.f95852c;
            if (!arrayList.isEmpty()) {
                lVar.invoke(arrayList);
            }
        }
        ((rd5.t0) rd5.t0.f344539d).p(new v9(lVar));
    }

    public abstract boolean M6();

    public void N6(boolean z16) {
        ViewStub viewStub;
        if (!z16) {
            View view = this.f94738r;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/FavBaseUI", "enableEmptyLoadingView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/fav/ui/FavBaseUI", "enableEmptyLoadingView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            return;
        }
        if (this.f94738r == null && (viewStub = (ViewStub) findViewById(R.id.dfm)) != null) {
            this.f94738r = viewStub.inflate();
        }
        View view2 = this.f94738r;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/fav/ui/FavBaseUI", "enableEmptyLoadingView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/fav/ui/FavBaseUI", "enableEmptyLoadingView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public void O6(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteBaseUI", "enableEmptyView enable = " + z16, null);
        if (z16) {
            View view = this.f94734n;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/FavBaseUI", "enableEmptyView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/fav/ui/FavBaseUI", "enableEmptyView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f94733m.setVisibility(0);
            return;
        }
        View view2 = this.f94734n;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/fav/ui/FavBaseUI", "enableEmptyView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/fav/ui/FavBaseUI", "enableEmptyView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f94733m.setVisibility(8);
    }

    public void P6(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteBaseUI", "[enterMoreMode]", null);
        Q6();
        setMMTitle(getResources().getString(R.string.cbj, Integer.valueOf(i16)));
        this.B.h(8);
        this.B.i(8);
        View view = this.f94742v;
        if (view != null && view.getVisibility() == 0) {
            View view2 = this.f94742v;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/FavBaseUI", "enterMoreMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/fav/ui/FavBaseUI", "enterMoreMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        addTextOptionMenu(16, is4.a.r(this, R.string.c9s), new MenuItem.OnMenuItemClickListener() { // from class: com.tencent.mm.plugin.fav.ui.FavBaseUI$$e
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                int i17 = FavBaseUI.M;
                FavBaseUI favBaseUI = this.f94751d;
                favBaseUI.getClass();
                r9 r9Var = (r9) d05.z.f207384a.a(favBaseUI).a(r9.class);
                if (r9Var.f95729t) {
                    r9Var.C3();
                } else {
                    favBaseUI.S6();
                }
                favBaseUI.B.i(0);
                return true;
            }
        });
        this.L = true;
    }

    public abstract void Q6();

    public void R6() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteBaseUI", "[exitMoreMode]", null);
        setMMTitle(X6());
        this.B.h(0);
        this.B.i(0);
        View view = this.f94742v;
        if (view != null && view.getVisibility() == 8) {
            View view2 = this.f94742v;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/FavBaseUI", "exitMoreMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/fav/ui/FavBaseUI", "exitMoreMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        removeOptionMenu(16);
        this.L = false;
    }

    public abstract void S6();

    public abstract com.tencent.mm.plugin.fav.ui.adapter.b T6();

    public abstract Set U6();

    public abstract vz1.p3 V6();

    public abstract View.OnClickListener W6();

    public abstract String X6();

    public void Y6(com.tencent.mm.plugin.fav.ui.adapter.b bVar) {
        if (bVar == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavoriteBaseUI", "handle empty view fail, adapter is null", null);
            return;
        }
        if (!bVar.isEmpty()) {
            N6(false);
            O6(false);
        } else if (M6()) {
            N6(true);
            O6(false);
        } else {
            N6(false);
            O6(true);
            c7();
        }
        boolean zIsEmpty = bVar.isEmpty();
        boolean zL1 = ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ta().l1(bVar.f94908d, bVar.f94909e);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteBaseUI", "[handleDataChanged] isEmpty = " + zIsEmpty + ", hasShowAll = " + zL1, null);
        StringBuilder sb6 = new StringBuilder("footerViewsCount = ");
        sb6.append(this.f94732i.getFooterViewsCount());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteBaseUI", sb6.toString(), null);
        if (zIsEmpty || zL1) {
            this.f94732i.removeFooterView(this.f94737q);
        } else if (this.f94732i.getFooterViewsCount() == 0) {
            this.f94732i.addFooterView(this.f94737q);
        }
    }

    public void Z6() {
        boolean z16 = this.E;
        if (z16) {
            this.B = new q7(this);
            w9 w9Var = w9.f95850a;
            if (w9Var.b()) {
                this.B.g(w9.f95852c, false);
                this.B.e();
            } else {
                List listA = w9Var.a();
                if (((ArrayList) listA).size() > 0) {
                    this.B.g(listA, false);
                    this.B.e();
                }
            }
        }
        a12.n nVar = new a12.n(getContext());
        this.f94739s = nVar;
        nVar.setCleanFavSpace(this.f94745y);
        this.f94739s.a(false);
        View view = this.f94739s.f478e;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/widget/FavHeaderView", "enableFullSizeBar", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/fav/ui/widget/FavHeaderView", "enableFullSizeBar", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f94739s.f479f;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/fav/ui/widget/FavHeaderView", "enableNetwarnBar", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/fav/ui/widget/FavHeaderView", "enableNetwarnBar", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f94739s.getPaddingTop();
        this.f94739s.getPaddingBottom();
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.du9);
        if (z16) {
            frameLayout.setVisibility(0);
            frameLayout.addView(this.f94739s);
        } else {
            this.f94732i.addHeaderView(this.f94739s);
            frameLayout.setVisibility(0);
        }
        AppCompatActivity context = getContext();
        boolean z17 = this.D;
        if (z17) {
            this.f94740t = View.inflate(context, R.layout.ac6, null);
        } else {
            this.f94740t = View.inflate(context, R.layout.ac5, null);
        }
        TextView textView = (TextView) this.f94740t.findViewById(R.id.dwf);
        TextView textView2 = (TextView) this.f94740t.findViewById(R.id.dwd);
        TextView textView3 = (TextView) this.f94740t.findViewById(R.id.dw_);
        TextView textView4 = (TextView) this.f94740t.findViewById(R.id.dwg);
        TextView textView5 = (TextView) this.f94740t.findViewById(R.id.dwb);
        TextView textView6 = (TextView) this.f94740t.findViewById(R.id.dw9);
        TextView textView7 = (TextView) this.f94740t.findViewById(R.id.dw8);
        TextView textView8 = (TextView) this.f94740t.findViewById(R.id.dwe);
        TextView textView9 = (TextView) this.f94740t.findViewById(R.id.dwc);
        View.OnClickListener onClickListenerW6 = W6();
        textView.setOnClickListener(onClickListenerW6);
        textView.setTag(5);
        textView3.setOnClickListener(onClickListenerW6);
        textView3.setTag(21);
        textView4.setOnClickListener(onClickListenerW6);
        textView4.setTag(3);
        textView5.setOnClickListener(onClickListenerW6);
        textView5.setTag(7);
        textView6.setOnClickListener(onClickListenerW6);
        if (z17) {
            TextView textView10 = (TextView) this.f94740t.findViewById(R.id.dwa);
            textView10.setOnClickListener(onClickListenerW6);
            textView10.setTag(6);
            textView6.setTag(20);
        } else if (this.C) {
            textView6.setTag(20);
        } else {
            textView6.setText(getString(R.string.cd_));
            textView6.setTag(6);
        }
        textView7.setOnClickListener(onClickListenerW6);
        textView7.setTag(8);
        textView8.setOnClickListener(onClickListenerW6);
        textView8.setTag(17);
        textView9.setOnClickListener(onClickListenerW6);
        textView9.setTag(18);
        textView2.setOnClickListener(onClickListenerW6);
        textView2.setTag(22);
        this.f94740t.getViewTreeObserver().addOnGlobalLayoutListener(new i0(this, textView3, textView2, textView8));
        if (z16) {
            return;
        }
        this.f94732i.addHeaderView(this.f94740t);
    }

    public void a7(String name) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteBaseUI", "[onListTagItemClick] name = " + name + ", moreMode = " + this.L, null);
        if (this.L) {
            return;
        }
        q7 q7Var = this.B;
        q7Var.getClass();
        kotlin.jvm.internal.o.g(name, "name");
        s65.a1.f(new s6(q7Var, name, 2, true));
    }

    public abstract void b7();

    public abstract void c7();

    public void d7() {
        com.tencent.mm.sdk.platformtools.q3 q3Var = this.f94735o;
        Runnable runnable = this.I;
        q3Var.removeCallbacks(runnable);
        q3Var.post(runnable);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            int rawX = (int) motionEvent.getRawX();
            int rawY = (int) motionEvent.getRawY();
            View view = this.B.f95678e;
            boolean z16 = false;
            if (view != null) {
                int[] iArr = new int[2];
                view.getLocationOnScreen(iArr);
                int i16 = iArr[0];
                int i17 = iArr[1];
                int measuredWidth = view.getMeasuredWidth() + i16;
                int measuredHeight = view.getMeasuredHeight() + i17;
                if (rawY >= i17 && rawY <= measuredHeight && rawX >= i16 && rawX <= measuredWidth) {
                    z16 = true;
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteBaseUI", "x = " + rawX + ", y = " + rawY + ", ait = " + z16, null);
            if (!z16) {
                this.B.c();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ac_;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ListView listView = (ListView) findViewById(R.id.dxw);
        this.f94732i = listView;
        listView.setDrawingCacheEnabled(false);
        setToTop(new f0(this));
        this.f94734n = findViewById(R.id.dg4);
        this.f94733m = (TextView) findViewById(R.id.dfd);
        Z6();
        this.f94737q = ad.b(this).inflate(R.layout.abn, (ViewGroup) null);
        this.f94732i.setOnScrollListener(new g0(this));
        this.f94732i.setOnItemClickListener(this);
        this.f94732i.setOnTouchListener(new h0(this));
        this.f94732i.setAdapter((ListAdapter) T6());
        if (T6() instanceof com.tencent.mm.plugin.fav.ui.adapter.c) {
            ((com.tencent.mm.plugin.fav.ui.adapter.c) T6()).H = new w02.i() { // from class: com.tencent.mm.plugin.fav.ui.FavBaseUI$$d
                @Override // w02.i
                public final void a(String str) {
                    this.f94750a.a7(str);
                }
            };
        }
        Y6(T6());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteBaseUI", "init view use %d ms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        this.f94742v = getSupportActionBar().j().findViewById(R.id.actionbar_up_indicator);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 305 && i17 == -1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteBaseUI", "[onActivityResult] tagList = " + intent.getStringArrayListExtra("key_fav_result_list"), null);
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        System.currentTimeMillis();
        super.onCreate(bundle);
        vz1.w3 w3VarCb = ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).cb();
        if (w3VarCb instanceof h02.e) {
            ((h02.e) w3VarCb).f257225e = this.C;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteBaseUI", "onCreate MMCore.accHasReady[%b]", Boolean.valueOf(rg0.j1.a()));
        vz1.n2 n2Var = vz1.n2.f387400a;
        n2Var.a();
        n2Var.b();
        rg0.j1.d().g(new vz1.l4());
        ((ht4.q0) ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ta()).add(this.K);
        this.f94736p = new com.tencent.mm.sdk.platformtools.q3(getClass().getName() + "_handlerThread_" + System.currentTimeMillis());
        this.f94741u = new fa(getContext(), 64);
        initView();
        setActionbarColor(getContext().getResources().getColor(R.color.a07));
        int iQ1 = com.tencent.mm.sdk.platformtools.x8.q1((Integer) rg0.j1.u().d().l(8217, null));
        com.tencent.mm.sdk.platformtools.q3 q3Var = this.G;
        if (iQ1 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteBaseUI", "do init data for first time", null);
            this.f94730g = true;
            q3Var.post(new Runnable() { // from class: com.tencent.mm.plugin.fav.ui.FavBaseUI$$h
                @Override // java.lang.Runnable
                public final void run() {
                    int i16 = FavBaseUI.M;
                    FavBaseUI favBaseUI = this.f94754d;
                    favBaseUI.getClass();
                    ((zz1.a0) ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).ob()).R3(5, 1, new m0(favBaseUI));
                }
            });
            System.currentTimeMillis();
            if (this.f94730g) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteBaseUI", "show loading dialog", null);
                if (T6() == null || T6().isEmpty()) {
                    N6(true);
                    this.f94732i.setVisibility(8);
                }
                O6(false);
            }
        } else {
            q3Var.post(new Runnable() { // from class: com.tencent.mm.plugin.fav.ui.FavBaseUI$$h
                @Override // java.lang.Runnable
                public final void run() {
                    int i16 = FavBaseUI.M;
                    FavBaseUI favBaseUI = this.f94754d;
                    favBaseUI.getClass();
                    ((zz1.a0) ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).ob()).R3(5, 1, new m0(favBaseUI));
                }
            });
            final boolean zE = vz1.o1.E();
            q3Var.post(new Runnable() { // from class: com.tencent.mm.plugin.fav.ui.FavBaseUI$$a
                @Override // java.lang.Runnable
                public final void run() {
                    int i16 = FavBaseUI.M;
                    final FavBaseUI favBaseUI = this.f94747d;
                    favBaseUI.getClass();
                    vz1.z3 z3VarOb = ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).ob();
                    final boolean z16 = zE;
                    zz1.a0 a0Var = (zz1.a0) z3VarOb;
                    us4.i.d(a0Var.L3(), null, new zz1.l(a0Var, new di5.a() { // from class: com.tencent.mm.plugin.fav.ui.FavBaseUI$$g
                        @Override // di5.a
                        public final Object invoke() {
                            int i17 = FavBaseUI.M;
                            final FavBaseUI favBaseUI2 = favBaseUI;
                            favBaseUI2.getClass();
                            boolean zE2 = vz1.o1.E();
                            boolean z17 = com.tencent.mm.sdk.platformtools.x8.q1((Integer) rg0.j1.u().d().l(352281, null)) == 1;
                            StringBuilder sb6 = new StringBuilder("[doGetAllFavTags] isFinishInitNewTag = ");
                            sb6.append(z17);
                            sb6.append(", lastUseTag = ");
                            boolean z18 = z16;
                            sb6.append(z18);
                            sb6.append(", currentUseTag = ");
                            sb6.append(zE2);
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteBaseUI", sb6.toString(), null);
                            if (zE2 && (!z17 || zE2 != z18)) {
                                favBaseUI2.G.post(new Runnable() { // from class: com.tencent.mm.plugin.fav.ui.FavBaseUI$$i
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        int i18 = FavBaseUI.M;
                                        final FavBaseUI favBaseUI3 = favBaseUI2;
                                        favBaseUI3.getClass();
                                        vz1.z3 z3VarOb2 = ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).ob();
                                        di5.a aVar = new di5.a() { // from class: com.tencent.mm.plugin.fav.ui.FavBaseUI$$j
                                            @Override // di5.a
                                            public final Object invoke() {
                                                p8 p8Var;
                                                q7 q7Var = favBaseUI3.B;
                                                if (q7Var == null || (p8Var = q7Var.f95688o) == null) {
                                                    return null;
                                                }
                                                s65.a1.f(new n8(p8Var));
                                                return null;
                                            }
                                        };
                                        zz1.a0 a0Var2 = (zz1.a0) z3VarOb2;
                                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavSyncService", "[getAllFavTagsWithCallback] start", null);
                                        us4.i.d(a0Var2.L3(), null, new zz1.i(a0Var2, aVar, null), 1, null);
                                    }
                                });
                            }
                            return null;
                        }
                    }, null), 1, null);
                }
            });
            System.currentTimeMillis();
            w9 w9Var = w9.f95850a;
            List listA = w9Var.a();
            StringBuilder sb6 = new StringBuilder("[dealWithLoadingView] hasInitOrderType = ");
            sb6.append(w9Var.b());
            sb6.append(", types.size() = ");
            ArrayList arrayList = (ArrayList) listA;
            sb6.append(arrayList.size());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteBaseUI", sb6.toString(), null);
            if (w9Var.b() || arrayList.size() > 0) {
                N6(false);
                this.f94732i.setVisibility(0);
            } else {
                N6(true);
                this.f94732i.setVisibility(8);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteBaseUI", "[dealWithLoadingView] empty = " + T6().isEmpty() + ", checkLoading = " + M6(), null);
            if (T6() == null) {
                O6(true);
            } else if (T6().isEmpty()) {
                if (M6()) {
                    N6(true);
                    O6(false);
                } else {
                    N6(false);
                    O6(true);
                    c7();
                }
            }
            View view = this.f94737q;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/fav/ui/FavBaseUI", "dealWithLoadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/fav/ui/FavBaseUI", "dealWithLoadingView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.A.sendEmptyMessage(52428);
            if (this.F) {
                q3Var.post(new FavBaseUI$$b());
            }
        }
        ((g02.q) ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ka()).K3();
        ((g02.g0) ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Fa()).I3();
        ((g02.x0) ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Mb()).c();
        ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Jb().c();
        rg0.j1.e().j(new e0(this));
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (vs4.c.a()) {
            Toast.makeText(this, "[DEBUG FAV]new xml serial=" + vz1.n2.f387401b, 0).show();
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteBaseUI", "[onDestroy]", null);
        if (((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ta().Y0() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FavoriteBaseUI", "[onDestroy] return getBaseDB is null", null);
            return;
        }
        q7 q7Var = this.B;
        if (q7Var != null) {
            p8 p8Var = q7Var.f95688o;
            if (p8Var != null) {
                kotlinx.coroutines.y0.e(p8Var.f95655f, null, 1, null);
            }
            kt4.a aVar = q7Var.f95691r;
            if (aVar != null) {
                a02.b bVar = a02.b.f63a;
                gl.m3.f250890q.removeObserver(aVar);
            }
            IListener iListener = q7Var.f95692s;
            if (iListener != null) {
                iListener.dead();
            }
        }
        this.f94741u.f();
        this.f94741u = null;
        ((ht4.q0) ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ta()).remove(this.K);
        com.tencent.mm.sdk.platformtools.q3 q3Var = this.A;
        q3Var.removeMessages(52428);
        q3Var.quit();
        this.G.quit();
        this.f94736p.quit();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        ((com.tencent.mm.plugin.fav.ui.adapter.c) T6()).f94925w = true;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.tencent.mm.plugin.fav.ui.adapter.c cVar = (com.tencent.mm.plugin.fav.ui.adapter.c) T6();
        cVar.f94925w = false;
        if (cVar.f94926x) {
            cVar.notifyDataSetChanged();
        }
        mq4.f0.f306261a = 5;
        q7 q7Var = this.B;
        if (q7Var != null) {
            q7Var.c();
        }
    }

    @Override // com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(r9.class);
        hashSet.add(x02.d.class);
        hashSet.add(x02.r.class);
        hashSet.add(x02.s.class);
        hashSet.add(u.class);
    }
}
