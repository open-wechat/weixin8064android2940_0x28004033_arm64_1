package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.AbsListView;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.GetFestivalLuckyMoneyResEvent;
import com.tencent.mm.plugin.wallet_core.id_verify.util.RealnameGuideHelper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

@tw4.a(3)
/* loaded from: classes10.dex */
public class LuckyMoneyBusiDetailUI extends LuckyMoneyBaseUI {
    public static final /* synthetic */ int Q = 0;
    public int C;
    public String D;
    public String E;
    public String F;
    public String G;
    public fo K;

    /* renamed from: h */
    public ListView f137300h;

    /* renamed from: i */
    public ImageView f137301i;

    /* renamed from: m */
    public TextView f137302m;

    /* renamed from: n */
    public TextView f137303n;

    /* renamed from: o */
    public View f137304o;

    /* renamed from: p */
    public TextView f137305p;

    /* renamed from: q */
    public LuckyMoneyWishFooter f137306q;

    /* renamed from: r */
    public View f137307r;

    /* renamed from: s */
    public TextView f137308s;

    /* renamed from: t */
    public ImageView f137309t;

    /* renamed from: u */
    public View f137310u;

    /* renamed from: v */
    public TextView f137311v;

    /* renamed from: w */
    public View f137312w;

    /* renamed from: x */
    public ImageView f137313x;

    /* renamed from: y */
    public View f137314y;

    /* renamed from: z */
    public int f137315z = 0;
    public boolean A = true;
    public boolean B = false;
    public int H = 0;
    public final List I = new LinkedList();

    /* renamed from: J */
    public final Map f137299J = new HashMap();
    public String L = "";
    public boolean M = false;
    public boolean N = false;
    public final AbsListView.OnScrollListener P = new w(this);

    public static void fixBackgroundRepeat(View view) {
        Drawable background;
        if (view == null || (background = view.getBackground()) == null || !(background instanceof BitmapDrawable)) {
            return;
        }
        BitmapDrawable bitmapDrawable = (BitmapDrawable) background;
        bitmapDrawable.mutate();
        bitmapDrawable.setTileModeX(Shader.TileMode.REPEAT);
    }

    public final void M6() {
        LuckyMoneyWishFooter luckyMoneyWishFooter = this.f137306q;
        if (luckyMoneyWishFooter == null || luckyMoneyWishFooter.getVisibility() == 8) {
            return;
        }
        this.f137306q.setVisibility(8);
    }

    public final void N6() {
        this.B = true;
        if (this.f137315z > 0) {
            List list = this.I;
            if (((LinkedList) list).size() > 0) {
                if (((LinkedList) list).get(((LinkedList) list).size() - 1) != null) {
                    doSceneProgress(new com.tencent.mm.plugin.luckymoney.model.i5(this.D, 11, this.f137315z, this.F, com.tencent.mm.sdk.platformtools.x8.U(((com.tencent.mm.plugin.luckymoney.model.u4) ((LinkedList) list).get(((LinkedList) list).size() - 1)).f136928g, 0L), "v1.0", this.L));
                    return;
                }
            }
        }
        this.L = "";
        doSceneProgress(new com.tencent.mm.plugin.luckymoney.model.i5(this.D, 11, this.f137315z, this.F, "v1.0", "", ""));
    }

    public final void O6(com.tencent.mm.plugin.luckymoney.model.z0 z0Var) throws Resources.NotFoundException {
        int i16;
        String string;
        List list;
        tj tjVar;
        View view;
        View view2;
        com.tencent.mm.plugin.luckymoney.model.d0 d0Var;
        if (z0Var == null) {
            return;
        }
        if (com.tencent.mm.plugin.luckymoney.model.z4.v() && (d0Var = z0Var.C) != null && d0Var.f136554d != 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyBusiDetailUI", "is not atomic luckymoney, go to LuckyMoneyDetailUI", null);
            i13.g.b(this.D, z0Var);
            Intent intent = ((pb0.p3) ((qb0.f0) bv4.n0.c(qb0.f0.class))).ma() ? new Intent(getContext(), (Class<?>) LuckyMoneyNewDetailUI.class) : new Intent(getContext(), (Class<?>) LuckyMoneyDetailUI.class);
            intent.putExtras(getIntent());
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiDetailUI", "updateByDetail", "(Lcom/tencent/mm/plugin/luckymoney/model/LuckyMoneyDetail;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiDetailUI", "updateByDetail", "(Lcom/tencent/mm/plugin/luckymoney/model/LuckyMoneyDetail;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            this.N = true;
            finish();
            return;
        }
        getWindow().setStatusBarColor(-1186093);
        this.N = false;
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), R.anim.d1);
        animationLoadAnimation.setDuration(250L);
        getContentView().startAnimation(animationLoadAnimation);
        setContentViewVisibility(0);
        this.A = z0Var.f137039y == 1;
        if (this.f137315z == 0) {
            String str = z0Var.f137036v;
            this.E = str;
            fo foVar = this.K;
            foVar.f138287e = str;
            foVar.f138292m = z0Var.f137020J;
            AppCompatActivity context = getContext();
            if (z0Var.f137020J == 2) {
                this.f137301i.setImageResource(R.drawable.c9b);
                if (z0Var.K != 0) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyBusiDetailUI", "busi logo load from file:" + z0Var.K, null);
                    GetFestivalLuckyMoneyResEvent getFestivalLuckyMoneyResEvent = new GetFestivalLuckyMoneyResEvent();
                    getFestivalLuckyMoneyResEvent.f51741g.getClass();
                    getFestivalLuckyMoneyResEvent.f181874d = new s(this, getFestivalLuckyMoneyResEvent, z0Var);
                    getFestivalLuckyMoneyResEvent.b(Looper.myLooper());
                } else if (!com.tencent.mm.sdk.platformtools.x8.K0(z0Var.f137027m)) {
                    com.tencent.mm.plugin.luckymoney.model.z4.b(this.f137301i, z0Var.f137027m, z0Var.Q);
                }
            } else {
                com.tencent.mm.plugin.luckymoney.model.z4.b(this.f137301i, z0Var.f137027m, z0Var.Q);
            }
            com.tencent.mm.plugin.luckymoney.model.z4.E(context, this.f137302m, z0Var.f137026i);
            com.tencent.mm.plugin.luckymoney.model.z4.E(context, this.f137303n, z0Var.f137025h);
            if (z0Var.A != 2 || this.C == 3) {
                View view3 = this.f137304o;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiDetailUI", "renderHeaderView", "(Lcom/tencent/mm/plugin/luckymoney/model/LuckyMoneyDetail;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiDetailUI", "renderHeaderView", "(Lcom/tencent/mm/plugin/luckymoney/model/LuckyMoneyDetail;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                this.f137305p.setText(com.tencent.mm.wallet_core.ui.r1.o(z0Var.f137031q / 100.0d));
                if (z0Var.f137037w != 1) {
                    this.K.f138288f = true;
                } else {
                    this.K.f138288f = false;
                }
                View view4 = this.f137304o;
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiDetailUI", "renderHeaderView", "(Lcom/tencent/mm/plugin/luckymoney/model/LuckyMoneyDetail;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiDetailUI", "renderHeaderView", "(Lcom/tencent/mm/plugin/luckymoney/model/LuckyMoneyDetail;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (com.tencent.mm.sdk.platformtools.x8.K0(z0Var.E)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyBusiDetailUI", "detail.changeWording is empty", null);
                View view5 = this.f137307r;
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(view5, arrayList4.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiDetailUI", "renderHeaderView", "(Lcom/tencent/mm/plugin/luckymoney/model/LuckyMoneyDetail;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view5.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view5, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiDetailUI", "renderHeaderView", "(Lcom/tencent/mm/plugin/luckymoney/model/LuckyMoneyDetail;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                View view6 = this.f137307r;
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(0);
                Collections.reverse(arrayList5);
                ie0.a.d(view6, arrayList5.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiDetailUI", "renderHeaderView", "(Lcom/tencent/mm/plugin/luckymoney/model/LuckyMoneyDetail;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view6.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(view6, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiDetailUI", "renderHeaderView", "(Lcom/tencent/mm/plugin/luckymoney/model/LuckyMoneyDetail;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.f137308s.setText(z0Var.E);
                if (z0Var.D == 1) {
                    if (TextUtils.isEmpty(z0Var.N) || z0Var.N.startsWith("weixin://wxpay")) {
                        this.f137309t.setVisibility(8);
                    } else {
                        this.f137309t.setVisibility(0);
                    }
                    this.f137308s.setOnClickListener(new t(this, z0Var, context));
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyBusiDetailUI", "detail.jumpChange is false", null);
                    this.f137308s.setTextColor(getResources().getColor(R.color.xm));
                }
            }
            if (com.tencent.mm.sdk.platformtools.x8.K0(z0Var.f137040z)) {
                this.f137311v.setText((CharSequence) null);
            } else {
                this.f137311v.setText(z0Var.f137040z);
            }
            LinkedList linkedList = z0Var.F;
            if (linkedList != null && linkedList.size() > 0) {
                View viewFindViewById = this.f137314y.findViewById(R.id.b2k);
                View viewFindViewById2 = this.f137314y.findViewById(R.id.b2l);
                View viewFindViewById3 = this.f137314y.findViewById(R.id.b2m);
                ViewGroup viewGroup = (ViewGroup) this.f137314y.findViewById(R.id.b2h);
                ViewGroup viewGroup2 = (ViewGroup) this.f137314y.findViewById(R.id.b2i);
                ViewGroup viewGroup3 = (ViewGroup) this.f137314y.findViewById(R.id.b2j);
                View viewFindViewById4 = this.f137314y.findViewById(R.id.b2c);
                View viewFindViewById5 = this.f137314y.findViewById(R.id.b2d);
                tj tjVar2 = new tj();
                tjVar2.f138843a = getResources().getColor(R.color.x2);
                tjVar2.f138845c = true;
                tjVar2.f138847e = z0Var.K;
                tjVar2.f138846d = this.H;
                if (linkedList.size() > 0) {
                    wj.a(this, viewGroup, (com.tencent.mm.plugin.luckymoney.model.b6) linkedList.get(0), tjVar2);
                    ArrayList arrayList6 = new ArrayList();
                    arrayList6.add(0);
                    Collections.reverse(arrayList6);
                    tjVar = tjVar2;
                    view = viewFindViewById3;
                    ie0.a.d(viewFindViewById, arrayList6.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiDetailUI", "renderOperationView", "(Lcom/tencent/mm/plugin/luckymoney/model/LuckyMoneyDetail;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList6.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiDetailUI", "renderOperationView", "(Lcom/tencent/mm/plugin/luckymoney/model/LuckyMoneyDetail;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                } else {
                    tjVar = tjVar2;
                    view = viewFindViewById3;
                }
                if (linkedList.size() > 1) {
                    wj.a(this, viewGroup2, (com.tencent.mm.plugin.luckymoney.model.b6) linkedList.get(1), tjVar);
                    ArrayList arrayList7 = new ArrayList();
                    arrayList7.add(0);
                    Collections.reverse(arrayList7);
                    ie0.a.d(viewFindViewById2, arrayList7.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiDetailUI", "renderOperationView", "(Lcom/tencent/mm/plugin/luckymoney/model/LuckyMoneyDetail;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById2.setVisibility(((Integer) arrayList7.get(0)).intValue());
                    ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiDetailUI", "renderOperationView", "(Lcom/tencent/mm/plugin/luckymoney/model/LuckyMoneyDetail;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                if (linkedList.size() > 2) {
                    wj.a(this, viewGroup3, (com.tencent.mm.plugin.luckymoney.model.b6) linkedList.get(2), tjVar);
                    ArrayList arrayList8 = new ArrayList();
                    arrayList8.add(0);
                    Collections.reverse(arrayList8);
                    ie0.a.d(view, arrayList8.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiDetailUI", "renderOperationView", "(Lcom/tencent/mm/plugin/luckymoney/model/LuckyMoneyDetail;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2 = view;
                    view2.setVisibility(((Integer) arrayList8.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiDetailUI", "renderOperationView", "(Lcom/tencent/mm/plugin/luckymoney/model/LuckyMoneyDetail;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                } else {
                    view2 = view;
                }
                if (viewFindViewById.getVisibility() == 0 && (viewFindViewById2.getVisibility() == 0 || view2.getVisibility() == 0)) {
                    ArrayList arrayList9 = new ArrayList();
                    arrayList9.add(0);
                    Collections.reverse(arrayList9);
                    ie0.a.d(viewFindViewById4, arrayList9.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiDetailUI", "renderOperationView", "(Lcom/tencent/mm/plugin/luckymoney/model/LuckyMoneyDetail;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById4.setVisibility(((Integer) arrayList9.get(0)).intValue());
                    ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiDetailUI", "renderOperationView", "(Lcom/tencent/mm/plugin/luckymoney/model/LuckyMoneyDetail;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                if (viewFindViewById2.getVisibility() == 0 && view2.getVisibility() == 0) {
                    ArrayList arrayList10 = new ArrayList();
                    arrayList10.add(0);
                    Collections.reverse(arrayList10);
                    ie0.a.d(viewFindViewById5, arrayList10.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiDetailUI", "renderOperationView", "(Lcom/tencent/mm/plugin/luckymoney/model/LuckyMoneyDetail;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById5.setVisibility(((Integer) arrayList10.get(0)).intValue());
                    ie0.a.f(viewFindViewById5, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiDetailUI", "renderOperationView", "(Lcom/tencent/mm/plugin/luckymoney/model/LuckyMoneyDetail;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                if (viewFindViewById.getVisibility() == 0 || viewFindViewById2.getVisibility() == 0 || view2.getVisibility() == 0) {
                    this.f137312w.requestLayout();
                    View view7 = this.f137312w;
                    ArrayList arrayList11 = new ArrayList();
                    arrayList11.add(0);
                    Collections.reverse(arrayList11);
                    ie0.a.d(view7, arrayList11.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiDetailUI", "renderOperationView", "(Lcom/tencent/mm/plugin/luckymoney/model/LuckyMoneyDetail;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view7.setVisibility(((Integer) arrayList11.get(0)).intValue());
                    ie0.a.f(view7, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyBusiDetailUI", "renderOperationView", "(Lcom/tencent/mm/plugin/luckymoney/model/LuckyMoneyDetail;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
            ViewGroup viewGroup4 = (ViewGroup) this.f137310u.findViewById(R.id.b2e);
            tj tjVar3 = new tj();
            tjVar3.f138843a = getResources().getColor(R.color.x2);
            tjVar3.f138844b = getResources().getDimensionPixelSize(R.dimen.j9);
            wj.a(this, viewGroup4, z0Var.G, tjVar3);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11701, Integer.valueOf(z0Var.f137020J == 2 ? 13 : 7), 0, 0, 0, 1);
        }
        int i17 = z0Var.f137022e;
        boolean z16 = (i17 == 3 || i17 == 2) && z0Var.f137038x == 1 && !this.A && z0Var.B == 1;
        com.tencent.mm.plugin.luckymoney.model.d0 d0Var2 = z0Var.C;
        boolean z17 = (d0Var2 == null || d0Var2.f136554d != 1 || com.tencent.mm.sdk.platformtools.x8.K0(d0Var2.f136555e)) ? false : true;
        TextView textView = (TextView) this.f137310u.findViewById(R.id.b2r);
        if (z16 || z17) {
            textView.setOnClickListener(new u(this, z0Var));
            if (z17) {
                com.tencent.mm.plugin.luckymoney.model.d0 d0Var3 = z0Var.C;
                this.G = d0Var3.f136555e;
                textView.setText(d0Var3.f136556f);
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11701, Integer.valueOf(z0Var.f137020J == 2 ? 13 : 7), 0, 0, 0, 2);
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        TextView textView2 = (TextView) this.f137310u.findViewById(R.id.b2o);
        int i18 = this.C;
        if (i18 == 1 || i18 == 3 || textView.getVisibility() == 0) {
            textView2.setVisibility(8);
        } else {
            textView2.setOnClickListener(new v(this, z0Var));
            textView2.setVisibility(0);
        }
        if (!this.M) {
            this.f137300h.addFooterView(this.f137310u);
            this.M = true;
        }
        LinkedList linkedList2 = z0Var.M;
        if (linkedList2 != null) {
            int i19 = 0;
            while (true) {
                int size = linkedList2.size();
                list = this.I;
                if (i19 >= size) {
                    break;
                }
                com.tencent.mm.plugin.luckymoney.model.u4 u4Var = (com.tencent.mm.plugin.luckymoney.model.u4) linkedList2.get(i19);
                HashMap map = (HashMap) this.f137299J;
                if (!map.containsKey(u4Var.f136930i)) {
                    ((LinkedList) list).add((com.tencent.mm.plugin.luckymoney.model.u4) linkedList2.get(i19));
                    map.put(u4Var.f136930i, 1);
                }
                i19++;
            }
            this.f137315z += linkedList2.size();
            this.B = false;
            fo foVar2 = this.K;
            if (list == null) {
                foVar2.getClass();
                new LinkedList();
            } else {
                foVar2.f138286d = list;
            }
            foVar2.notifyDataSetChanged();
        }
        String str2 = z0Var.I;
        String str3 = z0Var.P;
        this.f137313x.setImageResource(R.drawable.c9a);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyBusiDetailUI", "renderAdImage: no adImage", null);
            this.f137313x.setVisibility(8);
            i16 = 0;
        } else {
            new DisplayMetrics();
            if (com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDisplayMetrics() != null) {
                ViewGroup.LayoutParams layoutParams = this.f137313x.getLayoutParams();
                layoutParams.height = (int) (((r3.widthPixels - (getResources().getDimensionPixelSize(R.dimen.a4k) * 2)) - (getResources().getDimensionPixelSize(R.dimen.a4j) * 2)) * 0.75f);
                this.f137313x.setLayoutParams(layoutParams);
            }
            i16 = 0;
            com.tencent.mm.plugin.luckymoney.model.z4.u(this.f137313x, str2, str3, false);
            this.f137313x.setVisibility(0);
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[10];
        objArr[i16] = Integer.valueOf(this.H);
        objArr[1] = 1;
        objArr[2] = z0Var.I;
        LinkedList linkedList3 = z0Var.F;
        if (linkedList3 == null || linkedList3.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyUtil", "splitOperationField is empty!", null);
            string = "";
        } else {
            StringBuilder sb6 = new StringBuilder("");
            for (int i26 = i16; i26 < linkedList3.size(); i26++) {
                com.tencent.mm.plugin.luckymoney.model.b6 b6Var = (com.tencent.mm.plugin.luckymoney.model.b6) linkedList3.get(i26);
                if (b6Var != null) {
                    if (i26 != 0) {
                        sb6.append("|");
                    }
                    sb6.append(b6Var.f136539f);
                    sb6.append("|");
                    sb6.append(b6Var.f136538e);
                }
            }
            string = sb6.toString();
        }
        objArr[3] = string;
        objArr[4] = "";
        objArr[5] = "";
        objArr[6] = "";
        objArr[7] = "";
        objArr[8] = z0Var.f137026i;
        objArr[9] = Integer.valueOf(z0Var.K);
        g0Var.c(13051, objArr);
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 4 || this.f137306q.getVisibility() != 0) {
            return super.dispatchKeyEvent(keyEvent);
        }
        this.f137306q.setVisibility(8);
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        if (this.N) {
            super.finish();
            return;
        }
        if (!getIntent().hasExtra("key_realname_guide_helper")) {
            super.finish();
            return;
        }
        RealnameGuideHelper realnameGuideHelper = (RealnameGuideHelper) getIntent().getParcelableExtra("key_realname_guide_helper");
        Bundle bundle = new Bundle();
        bundle.putString("realname_verify_process_jump_plugin", "luckymoney");
        bundle.putString("realname_verify_process_jump_activity", ".ui.LuckyMoneyBusiDetailUI");
        boolean zA = realnameGuideHelper.a(this, bundle, new r(this), null);
        getIntent().removeExtra("key_realname_guide_helper");
        if (zA) {
            return;
        }
        super.finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bu2;
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 == 1 && i17 == -1 && intent != null) {
            String stringExtra = intent.getStringExtra("Select_Conv_User");
            if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
                String str = this.G;
                if (str == null || !str.startsWith("wxpay://c2cbizmessagehandler/hongbao/festivalhongbao")) {
                    doSceneProgress(new com.tencent.mm.plugin.luckymoney.model.a6(stringExtra.replaceAll(",", "|"), this.D, 1, "v1.0"));
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyBusiDetailUI", "Not expected branch since 2015 fesitval", null);
                }
            }
        }
        super.onActivityResult(i16, i17, intent);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x01d5  */
    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r6) {
        /*
            Method dump skipped, instructions count: 558
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBusiDetailUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        LuckyMoneyWishFooter luckyMoneyWishFooter = this.f137306q;
        if (luckyMoneyWishFooter == null || luckyMoneyWishFooter.f138028r == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentFooter", "commentfooter release", null);
        luckyMoneyWishFooter.f138028r.l();
        luckyMoneyWishFooter.f138028r.a();
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) throws Resources.NotFoundException {
        if (n1Var instanceof com.tencent.mm.plugin.luckymoney.model.i5) {
            if (i16 != 0 || i17 != 0) {
                tw4.e1.S(this, str);
                return true;
            }
            com.tencent.mm.plugin.luckymoney.model.i5 i5Var = (com.tencent.mm.plugin.luckymoney.model.i5) n1Var;
            com.tencent.mm.plugin.luckymoney.model.z0 z0Var = i5Var.f136698h;
            this.L = i5Var.f136699i;
            O6(z0Var);
            return true;
        }
        int i18 = 0;
        if (!(n1Var instanceof com.tencent.mm.plugin.luckymoney.model.r5)) {
            if (!(n1Var instanceof com.tencent.mm.plugin.luckymoney.model.a6)) {
                return false;
            }
            if (i16 == 0 && i17 == 0) {
                tw4.e1.S(this, getString(R.string.fw6));
                return true;
            }
            tw4.e1.S(this, str);
            return true;
        }
        if (i16 != 0 || i17 != 0) {
            tw4.e1.S(this, str);
            return true;
        }
        tw4.e1.S(this, getString(R.string.fw6));
        this.K.f138288f = false;
        M6();
        com.tencent.mm.plugin.luckymoney.model.r5 r5Var = (com.tencent.mm.plugin.luckymoney.model.r5) n1Var;
        List list = this.I;
        if (list != null) {
            while (true) {
                if (i18 >= ((LinkedList) list).size()) {
                    break;
                }
                com.tencent.mm.plugin.luckymoney.model.u4 u4Var = (com.tencent.mm.plugin.luckymoney.model.u4) ((LinkedList) list).get(i18);
                if (u4Var.f136930i.equalsIgnoreCase(r5Var.f136858h)) {
                    u4Var.f136929h = r5Var.f136859i;
                    this.K.notifyDataSetChanged();
                    break;
                }
                i18++;
            }
        }
        return true;
    }
}
