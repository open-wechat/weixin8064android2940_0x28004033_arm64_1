package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.el0;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONException;
import wq4.f14;
import wq4.gu2;
import wq4.l51;
import wq4.ls5;
import wq4.xe5;
import wq4.yw3;
import wq4.zy6;

/* loaded from: classes3.dex */
public final class f3 {

    /* renamed from: a, reason: collision with root package name */
    public final ViewGroup f111754a;

    /* renamed from: b, reason: collision with root package name */
    public final el0 f111755b;

    /* renamed from: c, reason: collision with root package name */
    public final ViewGroup f111756c;

    /* renamed from: d, reason: collision with root package name */
    public final ViewGroup f111757d;

    /* renamed from: e, reason: collision with root package name */
    public final ViewGroup f111758e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f111759f;

    /* renamed from: g, reason: collision with root package name */
    public final ViewGroup f111760g;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f111761h;

    /* renamed from: i, reason: collision with root package name */
    public final TextView f111762i;

    /* renamed from: j, reason: collision with root package name */
    public final TextView f111763j;

    /* renamed from: k, reason: collision with root package name */
    public final TextView f111764k;

    /* renamed from: l, reason: collision with root package name */
    public final View f111765l;

    /* renamed from: m, reason: collision with root package name */
    public final ImageView f111766m;

    /* renamed from: n, reason: collision with root package name */
    public final ViewGroup f111767n;

    /* renamed from: o, reason: collision with root package name */
    public final ViewGroup f111768o;

    /* renamed from: p, reason: collision with root package name */
    public final View f111769p;

    public f3(ViewGroup root, el0 plugin) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(plugin, "plugin");
        this.f111754a = root;
        this.f111755b = plugin;
        this.f111756c = (ViewGroup) root.findViewById(R.id.f40266bb4);
        this.f111757d = (ViewGroup) root.findViewById(R.id.bcl);
        this.f111758e = (ViewGroup) root.findViewById(R.id.bca);
        this.f111759f = (TextView) root.findViewById(R.id.muk);
        this.f111760g = (ViewGroup) root.findViewById(R.id.lzh);
        this.f111761h = (TextView) root.findViewById(R.id.lzk);
        this.f111762i = (TextView) root.findViewById(R.id.lzj);
        this.f111763j = (TextView) root.findViewById(R.id.kcm);
        this.f111764k = (TextView) root.findViewById(R.id.ohq);
        this.f111765l = root.findViewById(R.id.lzi);
        this.f111766m = (ImageView) root.findViewById(R.id.awq);
        this.f111767n = (ViewGroup) root.findViewById(R.id.muj);
        this.f111768o = (ViewGroup) root.findViewById(R.id.mwz);
        this.f111769p = root.findViewById(R.id.hpg);
    }

    public static final void a(f3 f3Var, ls5 ls5Var) {
        String string;
        String string2;
        String string3;
        f3Var.getClass();
        int integer = ls5Var.getInteger(6);
        el0 el0Var = f3Var.f111755b;
        ViewGroup viewGroup = f3Var.f111754a;
        if (integer == 0) {
            yw3 yw3Var = (yw3) ls5Var.getCustom(2);
            StringBuilder sb6 = new StringBuilder("jump liteapp, appId = ");
            sb6.append(yw3Var != null ? yw3Var.getString(0) : null);
            sb6.append(", path = ");
            sb6.append(yw3Var != null ? yw3Var.getString(1) : null);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAfterRecommendProductWidget", sb6.toString(), null);
            bv4.m mVarC = bv4.n0.c(dz0.pa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            dz0.pa paVar = (dz0.pa) mVarC;
            Context context = viewGroup.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            f14 f14Var = new f14();
            FinderJumpInfo finderJumpInfo = new FinderJumpInfo();
            finderJumpInfo.setLite_app_info(yw3Var);
            finderJumpInfo.setJumpinfo_type(6);
            Context context2 = viewGroup.getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context2 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ((com.tencent.mm.plugin.finder.live.viewmodel.q9) ((pp2.s8) zVar.a((AppCompatActivity) context2).c(pp2.s8.class))).G3(el0Var.X().f355588m.getLong(0), finderJumpInfo);
            f14Var.set(1, finderJumpInfo);
            dz0.pa.Mf(paVar, context, f14Var, null, null, 8, null);
        } else {
            gu2 gu2Var = (gu2) ls5Var.getCustom(7);
            StringBuilder sb7 = new StringBuilder("jump weApp, appId = ");
            sb7.append(gu2Var != null ? gu2Var.getString(0) : null);
            sb7.append(", path = ");
            sb7.append(gu2Var != null ? gu2Var.getString(1) : null);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAfterRecommendProductWidget", sb7.toString(), null);
            j11.w0 w0Var = new j11.w0();
            String str = "";
            if (gu2Var == null || (string = gu2Var.getString(0)) == null) {
                string = "";
            }
            w0Var.f275952b = string;
            if (gu2Var == null || (string2 = gu2Var.getString(1)) == null) {
                string2 = "";
            }
            w0Var.f275960f = string2;
            if (gu2Var != null && (string3 = gu2Var.getString(2)) != null) {
                str = string3;
            }
            w0Var.f275950a = str;
            h21.e3 e3Var = h21.e3.POPUP;
            w0Var.R = e3Var;
            w0Var.S = e3Var;
            w0Var.f275967k = 1205;
            Context context3 = viewGroup.getContext();
            kotlin.jvm.internal.o.f(context3, "getContext(...)");
            d05.z zVar2 = d05.z.f207384a;
            if (!(context3 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ((com.tencent.mm.plugin.finder.live.viewmodel.q9) ((pp2.s8) zVar2.a((AppCompatActivity) context3).c(pp2.s8.class))).I3(el0Var.X().f355588m.getLong(0), w0Var);
            ((com.tencent.mm.plugin.appbrand.launching.oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ia(viewGroup.getContext(), w0Var);
        }
        bv4.m mVarC2 = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC2;
        yc2.q3 q3Var = yc2.q3.f434379s;
        lf0.g gVar = new lf0.g();
        gVar.o("commerceAction", 1026);
        yc2.p0.Pa(p0Var, q3Var, gVar.toString(), 0L, null, null, null, null, null, 252, null);
    }

    public final void b(l51 l51Var) throws JSONException {
        String str;
        String string;
        ViewGroup viewGroup = this.f111754a;
        if (viewGroup.isShown()) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderLiveAfterRecommendProductWidget", "has init once", null);
            return;
        }
        LinkedList list = l51Var != null ? l51Var.getList(2) : null;
        int i16 = 1;
        if (list == null || list.isEmpty()) {
            return;
        }
        viewGroup.setVisibility(0);
        LinkedList list2 = l51Var.getList(2);
        kotlin.jvm.internal.o.f(list2, "getProducts(...)");
        Context context = viewGroup.getContext();
        Iterator it = list2.iterator();
        int i17 = 0;
        while (true) {
            boolean zHasNext = it.hasNext();
            d05.u uVar = d05.u.f207372a;
            str = "";
            if (!zHasNext) {
                x52.c2 c2Var = x52.c2.f420104a;
                int iIntValue = ((Number) ((o32.g) ((oh5.n) x52.c2.S).getValue()).p()).intValue();
                ViewGroup viewGroup2 = this.f111767n;
                ViewGroup viewGroup3 = this.f111768o;
                if (iIntValue == 0) {
                    ls5 ls5Var = (ls5) l51Var.getCustom(1);
                    if (ls5Var != null) {
                        viewGroup3.setVisibility(0);
                        viewGroup2.setVisibility(8);
                        this.f111769p.setOnClickListener(new e3(this, ls5Var));
                        viewGroup.setOnClickListener(null);
                    }
                } else {
                    ls5 ls5Var2 = (ls5) l51Var.getCustom(1);
                    if (ls5Var2 != null) {
                        viewGroup3.setVisibility(8);
                        viewGroup2.setVisibility(0);
                        String string2 = ls5Var2.getString(0);
                        if (string2 == null) {
                            string2 = "";
                        }
                        this.f111759f.setText(string2);
                        xe5 xe5Var = (xe5) ls5Var2.getCustom(4);
                        boolean z16 = xe5Var != null && xe5Var.getInteger(0) == 1;
                        ViewGroup viewGroup4 = this.f111760g;
                        TextView textView = this.f111763j;
                        if (z16) {
                            if (textView != null) {
                                textView.setVisibility(8);
                            }
                            if (viewGroup4 != null) {
                                viewGroup4.setVisibility(0);
                            }
                            xe5 xe5Var2 = (xe5) ls5Var2.getCustom(4);
                            TextView textView2 = this.f111761h;
                            if (xe5Var2 != null) {
                                String str2 = new DecimalFormat("0.##").format(xe5Var2.getInteger(1) / 100.0d);
                                if (textView2 != null) {
                                    textView2.setText(str2);
                                }
                            }
                            TextView textView3 = this.f111762i;
                            if (textView3 != null) {
                                xe5 xe5Var3 = (xe5) ls5Var2.getCustom(4);
                                textView3.setText(xe5Var3 != null ? xe5Var3.getString(5) : null);
                            }
                            xe5 xe5Var4 = (xe5) ls5Var2.getCustom(4);
                            int color = Color.parseColor(xe5Var4 != null ? xe5Var4.getString(4) : null);
                            if (textView2 != null) {
                                textView2.setTextColor(color);
                            }
                            if (textView3 != null) {
                                textView3.setTextColor(color);
                            }
                            if (textView2 != null) {
                                com.tencent.mm.ui.sj.a(textView2);
                            }
                            if (textView3 != null) {
                                com.tencent.mm.ui.sj.a(textView3);
                            }
                        } else {
                            if (textView != null) {
                                textView.setVisibility(0);
                            }
                            if (viewGroup4 != null) {
                                viewGroup4.setVisibility(8);
                            }
                        }
                        String string3 = ls5Var2.getString(5);
                        if (string3 == null || string3.length() == 0) {
                            xe5 xe5Var5 = (xe5) ls5Var2.getCustom(4);
                            String string4 = xe5Var5 != null ? xe5Var5.getString(2) : null;
                            if (string4 == null || string4.length() == 0) {
                                if (textView != null) {
                                    textView.setVisibility(8);
                                }
                                if (viewGroup4 != null) {
                                    viewGroup4.setVisibility(8);
                                }
                            } else {
                                if (textView != null) {
                                    xe5 xe5Var6 = (xe5) ls5Var2.getCustom(4);
                                    if (xe5Var6 != null && (string = xe5Var6.getString(2)) != null) {
                                        str = string;
                                    }
                                    textView.setText(str);
                                }
                                if (textView != null) {
                                    textView.setVisibility(0);
                                }
                                if (viewGroup4 != null) {
                                    viewGroup4.setVisibility(8);
                                }
                            }
                        } else {
                            TextView textView4 = this.f111764k;
                            if (textView4 != null) {
                                textView4.setVisibility(0);
                            }
                            if (textView4 != null) {
                                textView4.setText(ls5Var2.getString(5));
                            }
                            View view = this.f111765l;
                            if (view != null) {
                                ArrayList arrayList = new ArrayList();
                                ThreadLocal threadLocal = je0.c.f279565a;
                                arrayList.add(0);
                                Collections.reverse(arrayList);
                                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveAfterRecommendProductWidget", "showDetailInfo", "(Lcom/tencent/mm/protocal/protobuf/ShopWindowCardProfileInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                                ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAfterRecommendProductWidget", "showDetailInfo", "(Lcom/tencent/mm/protocal/protobuf/ShopWindowCardProfileInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            }
                        }
                        String string5 = ls5Var2.getString(3);
                        if (string5 != null) {
                            gj0.c cVarA = new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) uVar.e(pp2.f5.class).c(oe2.r4.class))).H).getValue()).a(((dz0.p7) ((v52.d5) bv4.n0.c(v52.d5.class))).aa(string5, com.tencent.mm.plugin.finder.storage.f40.f119622f));
                            ImageView brandIcon = this.f111766m;
                            kotlin.jvm.internal.o.f(brandIcon, "brandIcon");
                            ((gj0.b) cVarA).c(brandIcon);
                        }
                        viewGroup.setOnClickListener(new d3(this, ls5Var2));
                    }
                }
                bv4.m mVarC = bv4.n0.c(yc2.p0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                yc2.p0 p0Var = (yc2.p0) mVarC;
                yc2.q3 q3Var = yc2.q3.f434379s;
                lf0.g gVar = new lf0.g();
                gVar.o("commerceAction", 1025);
                yc2.p0.Pa(p0Var, q3Var, gVar.toString(), 0L, null, null, null, null, null, 252, null);
                return;
            }
            Object next = it.next();
            int i18 = i17 + 1;
            if (i17 < 0) {
                ph5.c0.p();
                throw null;
            }
            zy6 zy6Var = (zy6) next;
            ViewGroup viewGroup5 = i17 != 0 ? i17 != i16 ? this.f111758e : this.f111757d : this.f111756c;
            kotlin.jvm.internal.o.d(context);
            MMRoundCornerImageView mMRoundCornerImageView = new MMRoundCornerImageView(context);
            Iterator it5 = it;
            mMRoundCornerImageView.setRadius((int) context.getResources().getDimension(R.dimen.f36462bl));
            mMRoundCornerImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            int iA = com.tencent.mm.ui.lk.a(context, 104);
            mMRoundCornerImageView.setLayoutParams(new ViewGroup.LayoutParams(iA, iA));
            viewGroup5.removeAllViews();
            viewGroup5.addView(mMRoundCornerImageView);
            viewGroup5.setVisibility(0);
            String string6 = zy6Var.getString(1);
            str = string6 != null ? string6 : "";
            gj0.c cVarA2 = new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) uVar.e(pp2.f5.class).c(oe2.r4.class))).H).getValue()).a(new oe2.z3(str, com.tencent.mm.plugin.finder.storage.f40.f119622f));
            cVarA2.f247285d = new c3(mMRoundCornerImageView, str);
            cVarA2.f();
            x52.c2 c2Var2 = x52.c2.f420104a;
            if (((Number) ((o32.g) ((oh5.n) x52.c2.S).getValue()).p()).intValue() == 0 || ((Number) ((o32.g) ((oh5.n) x52.c2.T).getValue()).p()).intValue() == 0) {
                viewGroup5.setOnClickListener(new a3(zy6Var, this, context));
            }
            long j16 = zy6Var.getLong(0);
            bv4.m mVarC2 = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            yc2.p0 p0Var2 = (yc2.p0) mVarC2;
            yc2.q3 q3Var2 = yc2.q3.f434379s;
            lf0.g gVar2 = new lf0.g();
            gVar2.o("commerceAction", 1027);
            gVar2.p("productid", j16);
            yc2.p0.Pa(p0Var2, q3Var2, gVar2.toString(), 0L, null, null, null, null, null, 252, null);
            i17 = i18;
            it = it5;
            i16 = 1;
        }
    }
}
