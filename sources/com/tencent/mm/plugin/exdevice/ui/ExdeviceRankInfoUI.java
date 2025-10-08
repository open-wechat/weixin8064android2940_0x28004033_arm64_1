package com.tencent.mm.plugin.exdevice.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SendMsgEvent;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.MMPullDownView;
import dl.mt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import wq4.o47;
import wq4.q65;
import wq4.uy6;

/* loaded from: classes7.dex */
public class ExdeviceRankInfoUI extends MMSecDataActivity implements uv1.e, b7, uv1.f, tv1.k {
    public static int W = 128;
    public String A;
    public int B;
    public List C;
    public ArrayList D;
    public ArrayList E;
    public boolean F;
    public boolean G;
    public String H;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f93788J;
    public String K;
    public String L;
    public String M;
    public boolean N;
    public boolean P;
    public boolean Q;
    public o47 R;
    public q65 S;
    public tv1.l T;
    public int V;

    /* renamed from: e, reason: collision with root package name */
    public ListView f93789e;

    /* renamed from: f, reason: collision with root package name */
    public i5 f93790f;

    /* renamed from: g, reason: collision with root package name */
    public View f93791g;

    /* renamed from: h, reason: collision with root package name */
    public ExdeviceRankListHeaderView f93792h;

    /* renamed from: i, reason: collision with root package name */
    public ExdeviceRankChampionInfoView f93793i;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f93794m;

    /* renamed from: n, reason: collision with root package name */
    public ImageView f93795n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f93796o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f93797p;

    /* renamed from: q, reason: collision with root package name */
    public ViewGroup f93798q;

    /* renamed from: r, reason: collision with root package name */
    public View f93799r;

    /* renamed from: u, reason: collision with root package name */
    public View f93802u;

    /* renamed from: v, reason: collision with root package name */
    public String f93803v;

    /* renamed from: w, reason: collision with root package name */
    public String f93804w;

    /* renamed from: x, reason: collision with root package name */
    public String f93805x;

    /* renamed from: y, reason: collision with root package name */
    public String f93806y;

    /* renamed from: z, reason: collision with root package name */
    public vv1.a f93807z;

    /* renamed from: s, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f93800s = null;

    /* renamed from: t, reason: collision with root package name */
    public final Map f93801t = new HashMap();
    public final lv1.b U = new m6(this);

    public static void L6(ExdeviceRankInfoUI exdeviceRankInfoUI, q65 q65Var) {
        uy6 uy6Var;
        exdeviceRankInfoUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sport.ExdeviceRankInfoUI", "updateRankExtInfoView() called with: rankExtInfo = [" + q65Var + "]", null);
        exdeviceRankInfoUI.f93798q.setVisibility(8);
        kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar.pe(exdeviceRankInfoUI.f93798q, "wesport_rank_header_jumper");
        aVar.ae(exdeviceRankInfoUI.f93798q, 32, 32337);
        ViewGroup viewGroup = exdeviceRankInfoUI.f93798q;
        ew1.g gVar = ew1.g.f224358a;
        q65 q65Var2 = exdeviceRankInfoUI.S;
        String str = (q65Var2 == null || (uy6Var = q65Var2.f408068d) == null) ? null : uy6Var.f412106m;
        if (str == null) {
            str = "";
        }
        aVar.Wd(viewGroup, "wesport_task_jumper_txt", gVar.a(str));
        if (q65Var == null) {
            exdeviceRankInfoUI.f93798q.setVisibility(8);
            return;
        }
        uy6 uy6Var2 = q65Var.f408068d;
        if (uy6Var2 != null) {
            exdeviceRankInfoUI.f93798q.setVisibility(0);
            exdeviceRankInfoUI.f93796o.setText(uy6Var2.f412105i);
            gVar.c(exdeviceRankInfoUI.f93796o, 14.0f);
            exdeviceRankInfoUI.f93797p.setText(uy6Var2.f412106m);
            gVar.c(exdeviceRankInfoUI.f93797p, 14.0f);
            ImageView imageView = exdeviceRankInfoUI.f93795n;
            if (imageView != null) {
                imageView.setOutlineProvider(new ew1.e(0.5f));
            }
            if (imageView != null) {
                imageView.setClipToOutline(true);
            }
            vu0.a aVarB = vu0.a.b();
            String str2 = uy6Var2.f412104h;
            ImageView imageView2 = exdeviceRankInfoUI.f93795n;
            wu0.f fVar = new wu0.f();
            fVar.f417280a = true;
            fVar.f417281b = true;
            fVar.f417299t = true;
            aVarB.h(str2, imageView2, fVar.a());
            exdeviceRankInfoUI.f93798q.setOnClickListener(new n6(exdeviceRankInfoUI, uy6Var2));
            kq1.a aVar2 = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
            aVar2.pe(exdeviceRankInfoUI.f93798q, "wesport_rank_header_jumper");
            aVar2.ae(exdeviceRankInfoUI.f93798q, 8, 32337);
            ViewGroup viewGroup2 = exdeviceRankInfoUI.f93798q;
            uy6 uy6Var3 = q65Var.f408068d;
            String str3 = uy6Var3 != null ? uy6Var3.f412106m : null;
            aVar2.Wd(viewGroup2, "wesport_task_jumper_txt", gVar.a(str3 != null ? str3 : ""));
        }
    }

    public static void M6(ExdeviceRankInfoUI exdeviceRankInfoUI) {
        View view = exdeviceRankInfoUI.f93802u;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/exdevice/ui/ExdeviceRankInfoUI", "updateFooterView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/exdevice/ui/ExdeviceRankInfoUI", "updateFooterView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final String N6() {
        List list = this.C;
        if (list == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            vv1.d dVar = ((e7) it.next()).f93902a;
            if (dVar != null && dVar.field_ranknum == 1) {
                return dVar.field_username;
            }
        }
        return null;
    }

    public void O6(String str) {
        m14.g.a(6);
        Intent intent = new Intent(this, (Class<?>) ExdeviceProfileUI.class);
        intent.putExtra(gl.d4.COL_USERNAME, str);
        intent.putExtra("usernickname", (String) ((HashMap) this.f93801t).get(str));
        intent.putExtra("app_username", this.f93805x);
        intent.putExtra("rank_id", this.f93806y);
        startActivityForResult(intent, 4);
    }

    public final void P6() {
        vv1.a aVar = this.f93807z;
        if (aVar == null) {
            this.f93794m.setImageResource(R.color.f35698jc);
            this.M = null;
            return;
        }
        String str = this.M;
        String str2 = aVar.field_championUrl;
        if (str != str2) {
            if (str == null || !str.equals(str2)) {
                ImageView imageView = this.f93794m;
                String str3 = this.f93807z.field_championUrl;
                nh5.a.g(null, imageView != null);
                if (com.tencent.mm.sdk.platformtools.x3.e()) {
                    tv1.g.b(this, imageView, str3, R.color.f35698jc);
                } else {
                    com.tencent.mm.sdk.platformtools.x3.h(new tv1.d(this, imageView, str3, R.color.f35698jc));
                }
                this.M = this.f93807z.field_championUrl;
            }
        }
    }

    public final void Q6(boolean z16) {
        if (z16) {
            String strN6 = N6();
            if (!x8.K0(strN6)) {
                this.A = strN6;
            }
        }
        if (x8.K0(this.f93805x)) {
            this.f93793i.setVisibility(8);
        } else {
            this.f93793i.a(this.A);
            this.f93793i.setVisibility(0);
        }
    }

    public final void R6() {
        String strValueOf;
        String strValueOf2;
        o47 o47Var;
        vv1.a aVarX0;
        if (x8.K0(this.K) && (aVarX0 = com.tencent.mm.plugin.exdevice.model.l3.aa().x0(this.f93803v)) != null) {
            this.K = aVarX0.field_championUrl;
        }
        vv1.d dVarC = this.f93790f.c(this.f93803v, this.E);
        if (dVarC != null) {
            strValueOf = String.valueOf(dVarC.field_ranknum);
            strValueOf2 = String.valueOf(dVarC.field_score);
        } else {
            strValueOf = "--";
            strValueOf2 = (dVarC != null || (o47Var = this.R) == null) ? "0" : String.valueOf(o47Var.f406296e);
        }
        new com.tencent.mm.plugin.exdevice.model.f3().b(this, strValueOf, strValueOf2, this.K, new g6(this));
    }

    public final void S6() {
        List list;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sport.ExdeviceRankInfoUI", "try2LocateToUser, locate2User(%s), username(%s).", this.L, this.f93803v);
        if (x8.K0(this.L)) {
            return;
        }
        String str = this.L;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sport.ExdeviceRankInfoUI", "locateToUser, locate2User(%s), username(%s).", str, this.f93803v);
        if (x8.K0(str) || (list = this.C) == null || ((ArrayList) list).size() == 0) {
            return;
        }
        for (int i16 = 0; i16 < ((ArrayList) this.C).size(); i16++) {
            vv1.d dVar = ((e7) ((ArrayList) this.C).get(i16)).f93902a;
            int i17 = ((e7) ((ArrayList) this.C).get(i16)).f93904c;
            if (dVar != null && str.equalsIgnoreCase(dVar.field_username) && !str.equalsIgnoreCase(this.f93803v) && (i17 & 2) != 2) {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
                int i18 = displayMetrics.heightPixels;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sport.ExdeviceRankInfoUI", "locateToUser pos(%d).(h : %d)", Integer.valueOf(i16), Integer.valueOf(i18));
                this.f93789e.setSelectionFromTop(i16, i18 / 4);
                i5 i5Var = this.f93790f;
                i5Var.f93963h = str;
                i5Var.g(this.R);
                this.f93790f.notifyDataSetInvalidated();
                V6();
                return;
            }
        }
        this.f93790f.f93963h = null;
    }

    public final void T6() {
        String str;
        vv1.a aVar = this.f93807z;
        if (aVar != null && (str = this.f93803v) != null && str.equals(aVar.field_username) && x8.K0(this.f93807z.field_championUrl)) {
            View view = this.f93799r;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/exdevice/ui/ExdeviceRankInfoUI", "updateChangeCoverViewStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/exdevice/ui/ExdeviceRankInfoUI", "updateChangeCoverViewStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            ExdeviceRankListHeaderView exdeviceRankListHeaderView = this.f93792h;
            if (exdeviceRankListHeaderView != null) {
                exdeviceRankListHeaderView.setOnViewClickListener(new r6(this));
                return;
            }
            return;
        }
        View view2 = this.f93799r;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/exdevice/ui/ExdeviceRankInfoUI", "updateChangeCoverViewStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/exdevice/ui/ExdeviceRankInfoUI", "updateChangeCoverViewStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        vv1.a aVar2 = this.f93807z;
        if (aVar2 != null) {
            String str2 = aVar2.field_username;
            boolean z16 = x8.f182599a;
            if (str2 == null) {
                str2 = "";
            }
            if (str2.equals(this.f93803v) || x8.K0(this.f93807z.field_championUrl)) {
                return;
            }
            this.f93792h.setOnViewClickListener(new s6(this));
        }
    }

    public final void U6(boolean z16) {
        if (!this.G || z16) {
            this.E = com.tencent.mm.plugin.exdevice.model.l3.Ka().a(this.f93806y);
            ArrayList arrayListR0 = com.tencent.mm.plugin.exdevice.model.l3.sa().R0();
            this.D = arrayListR0;
            this.C = this.f93790f.a(arrayListR0, this.E, this.f93788J);
            runOnUiThread(new b6(this));
        }
    }

    public final void V6() {
        View childAt = this.f93789e.getChildAt(0);
        int[] iArr = new int[2];
        if (childAt != null) {
            if (this.f93789e.getFirstVisiblePosition() == 0) {
                childAt.getLocationOnScreen(iArr);
                if (x8.K0(this.L) && W == 128) {
                    W = iArr[1];
                }
                int i16 = iArr[1];
                if (i16 > 0) {
                    int i17 = W;
                    float f16 = i16 >= i17 ? 1.0f : i16 / i17;
                    this.f93793i.setAlpha(f16);
                    this.f93793i.setVisibility(0);
                    View view = this.f93799r;
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Float.valueOf(f16));
                    Collections.reverse(arrayList);
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/exdevice/ui/ExdeviceRankInfoUI", "updateHeaderEffect", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    view.setAlpha(((Float) arrayList.get(0)).floatValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/exdevice/ui/ExdeviceRankInfoUI", "updateHeaderEffect", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    return;
                }
            }
            this.f93793i.setAlpha(0.0f);
            View view2 = this.f93799r;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/exdevice/ui/ExdeviceRankInfoUI", "updateHeaderEffect", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/exdevice/ui/ExdeviceRankInfoUI", "updateHeaderEffect", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            this.f93793i.setVisibility(8);
        }
    }

    public final void W6() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sport.ExdeviceRankInfoUI", "updateRankInfoUIFromServer", null);
        tv1.l lVar = new tv1.l(this.f93806y, this.f93805x, this.A, this.F, this.U);
        this.T = lVar;
        lVar.f367197z = this;
        rg0.j1.n().f345592b.g(this.T);
    }

    @Override // uv1.e
    public void a1(String str, uv1.d dVar) {
        nh5.a.g(null, (dVar == null || x8.K0(str)) ? false : true);
        if (!"HardDeviceRankInfo".equals(str)) {
            if ("HardDeviceChampionInfo".equals(str) && !x8.K0(this.A) && this.A.equals(dVar.f376237b)) {
                this.f93807z = com.tencent.mm.plugin.exdevice.model.l3.aa().x0(this.A);
                runOnUiThread(new a6(this));
                return;
            }
            return;
        }
        String str2 = this.f93806y;
        if (str2 == null || !str2.equals(dVar.f376236a)) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sport.ExdeviceRankInfoUI", "onRankChange, rankId(%s).", this.f93806y);
        U6(true);
        if (x8.K0(this.A) || !this.A.equals(N6())) {
            String strN6 = N6();
            if (!x8.K0(strN6)) {
                this.A = strN6;
            }
            this.f93807z = com.tencent.mm.plugin.exdevice.model.l3.aa().x0(this.A);
            runOnUiThread(new y5(this));
        }
        runOnUiThread(new z5(this));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a_f;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws Resources.NotFoundException {
        this.f93791g = findViewById(R.id.f42508ke5);
        ExdeviceRankListHeaderView exdeviceRankListHeaderView = new ExdeviceRankListHeaderView(this);
        Rect rect = new Rect();
        getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        int iD = rect.top;
        if (iD == 0) {
            iD = ew1.i.d(this, getResources().getDimensionPixelSize(R.dimen.f36557e2));
        }
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int dimensionPixelSize = displayMetrics.widthPixels > displayMetrics.heightPixels ? getResources().getDimensionPixelSize(R.dimen.f36437ax) : getResources().getDimensionPixelSize(R.dimen.f36438ay);
        Display defaultDisplay = getWindowManager().getDefaultDisplay();
        int height = ((defaultDisplay.getHeight() / 2) - iD) - dimensionPixelSize;
        if (defaultDisplay.getHeight() <= 0 || height <= 0) {
            height = getResources().getDimensionPixelSize(R.dimen.f36551dw);
        }
        exdeviceRankListHeaderView.setMinimumHeight(height);
        exdeviceRankListHeaderView.setMinimumWidth(defaultDisplay.getWidth());
        exdeviceRankListHeaderView.setTag(Integer.valueOf(height));
        this.f93792h = exdeviceRankListHeaderView;
        this.f93798q = (ViewGroup) exdeviceRankListHeaderView.findViewById(R.id.f40858rk4);
        this.f93796o = (TextView) this.f93792h.findViewById(R.id.okx);
        this.f93797p = (TextView) this.f93792h.findViewById(R.id.s9f);
        this.f93795n = (ImageView) this.f93792h.findViewById(R.id.hlr);
        this.f93798q.setVisibility(8);
        MMPullDownView mMPullDownView = (MMPullDownView) findViewById(R.id.lcx);
        this.f93789e = (ListView) findViewById(R.id.dja);
        this.f93793i = (ExdeviceRankChampionInfoView) findViewById(R.id.beg);
        View viewFindViewById = findViewById(R.id.mn7);
        this.f93799r = viewFindViewById;
        viewFindViewById.setOnClickListener(new t6(this));
        this.f93792h.setIsShowTip(false);
        T6();
        mMPullDownView.setIsBottomShowAll(false);
        mMPullDownView.setTopViewVisible(false);
        mMPullDownView.setBottomViewVisible(false);
        mMPullDownView.setIsBottomShowAll(false);
        mMPullDownView.setIsTopShowAll(false);
        boolean z16 = true;
        mMPullDownView.setCanOverScrool(true);
        mMPullDownView.setOnInterceptTouchEventListener(new r5(this));
        mMPullDownView.setAtBottomCallBack(new s5(this));
        mMPullDownView.setOnScrollChangedListener(new t5(this));
        mMPullDownView.setAtTopCallBack(new u5(this));
        this.f93789e.setOnScrollListener(new v5(this));
        this.f93789e.addHeaderView(this.f93792h, null, false);
        View viewInflate = getLayoutInflater().inflate(R.layout.a_d, (ViewGroup) null);
        this.f93802u = viewInflate.findViewById(R.id.hes);
        viewInflate.findViewById(R.id.her).setOnClickListener(new w5(this));
        View view = this.f93802u;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/exdevice/ui/ExdeviceRankInfoUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/exdevice/ui/ExdeviceRankInfoUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f93789e.addFooterView(viewInflate);
        ArrayList arrayList2 = this.D;
        int size = arrayList2 != null ? arrayList2.size() : 0;
        ArrayList arrayList3 = this.E;
        if (size + (arrayList3 != null ? arrayList3.size() : 0) == 0) {
            ArrayList arrayList4 = new ArrayList();
            this.C = arrayList4;
            this.f93790f.f93960e = arrayList4;
        }
        this.f93800s = tw4.e1.P(this, getString(R.string.f46545yv), getString(R.string.ggc), true, true, new x5(this));
        this.f93789e.setAdapter((ListAdapter) this.f93790f);
        this.f93790f.f93964i = this;
        if (this.B == 1) {
            this.f93789e.setVisibility(0);
            View view2 = this.f93791g;
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(view2, arrayList5.toArray(), "com/tencent/mm/plugin/exdevice/ui/ExdeviceRankInfoUI", "handleHardwareType", "(I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/exdevice/ui/ExdeviceRankInfoUI", "handleHardwareType", "(I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            this.f93789e.setVisibility(8);
            View view3 = this.f93791g;
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(0);
            Collections.reverse(arrayList6);
            ie0.a.d(view3, arrayList6.toArray(), "com/tencent/mm/plugin/exdevice/ui/ExdeviceRankInfoUI", "handleHardwareType", "(I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/exdevice/ui/ExdeviceRankInfoUI", "handleHardwareType", "(I)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            z16 = false;
        }
        if (!z16) {
            finish();
            return;
        }
        this.f93794m = (ImageView) findViewById(R.id.diw);
        mMPullDownView.setCanOverScrool(false);
        int iB = is4.a.B(this);
        int iIntValue = ((Integer) this.f93792h.getTag()).intValue();
        if (this.f93788J) {
            iIntValue += (getResources().getDimensionPixelSize(R.dimen.f36565ea) / 2) + getResources().getDimensionPixelSize(R.dimen.e_);
        }
        this.f93794m.setLayoutParams(new FrameLayout.LayoutParams(iB, iIntValue));
        P6();
        Q6(false);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) throws IOException {
        super.onActivityResult(i16, i17, intent);
        if (!tv1.g.a(this, i16, i17, intent, this.f93805x) && i17 == -1) {
            if (i16 == 1) {
                if (intent == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sport.ExdeviceRankInfoUI", "onActivityResult, data is null.(reqestCode : %d)", Integer.valueOf(i16));
                    return;
                }
                String stringExtra = intent.getStringExtra("Select_Conv_User");
                if (stringExtra == null || stringExtra.length() == 0) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sport.ExdeviceRankInfoUI", "select conversation failed, toUser is null.", null);
                    return;
                }
                com.tencent.mm.plugin.exdevice.model.f3.c(this, stringExtra, new com.tencent.mm.vfs.r6(getCacheDir(), "sport_share_bitmap.jpg").o(), intent.getStringExtra("custom_send_text"), this.I);
                tw4.e1.S(getContext(), getResources().getString(R.string.f46532yi));
                return;
            }
            if (i16 == 2) {
                tw4.e1.S(getContext(), getResources().getString(R.string.f46532yi));
                return;
            }
            if (i16 != 3) {
                if (i16 == 4 && intent != null && intent.getBooleanExtra("KeyNeedUpdateRank", false)) {
                    W6();
                    return;
                }
                return;
            }
            if (intent != null) {
                ArrayList arrayListP1 = x8.P1(intent.getStringExtra("received_card_name").split(","));
                String stringExtra2 = intent.getStringExtra("custom_send_text");
                Iterator it = arrayListP1.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    ((b45.u5) p53.s1.a()).ga("gh_43f2581f6fd6", str, com.tencent.mm.storage.d3.E4(str), null);
                    if (!x8.K0(stringExtra2)) {
                        SendMsgEvent sendMsgEvent = new SendMsgEvent();
                        mt mtVar = sendMsgEvent.f52094g;
                        mtVar.f213611a = str;
                        mtVar.f213612b = stringExtra2;
                        mtVar.f213613c = nt0.b2.A(str);
                        mtVar.f213614d = 0;
                        sendMsgEvent.e();
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x03d2  */
    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r25) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1346
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.exdevice.ui.ExdeviceRankInfoUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        this.P = true;
        if (this.f93790f != null) {
            ((l14.w) ((m14.e) bv4.n0.c(m14.e.class))).getClass();
            tw4.d5 d5Var = com.tencent.mm.plugin.sport.model.c0.f161885a;
            if (d5Var != null) {
                d5Var.dismiss();
                com.tencent.mm.plugin.sport.model.c0.f161885a = null;
            }
        }
        super.onDestroy();
        tv1.l lVar = this.T;
        if (lVar != null) {
            lVar.f367197z = null;
        }
        uv1.a aVarNa = com.tencent.mm.plugin.exdevice.model.l3.Na();
        aVarNa.getClass();
        SparseArray sparseArray = aVarNa.f376231a;
        if (sparseArray != null) {
            sparseArray.remove(hashCode());
        }
        com.tencent.mm.plugin.exdevice.model.l3.Ka().f376235d = null;
        com.tencent.mm.plugin.exdevice.model.l3.Ka().getClass();
        int i16 = this.V;
        if (i16 > 0) {
            ql3.f.INSTANCE.c(13168, 0, Integer.valueOf(i16), 0, 0);
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // android.app.Activity
    public void onRestart() {
        super.onRestart();
        U6(true);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(dw1.a0.class);
        hashSet.add(cw1.c.class);
    }
}
