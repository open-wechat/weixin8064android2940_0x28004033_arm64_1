package dz0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.GregorianCalendar;
import java.util.LinkedList;
import java.util.List;
import wq4.hh0;
import wq4.kr2;
import wq4.ms0;
import wq4.nd2;
import wq4.nk2;
import wq4.q04;
import wq4.s26;

@cv4.b
/* loaded from: classes4.dex */
public final class l8 extends bv4.w implements y00.q0, b32.o1 {

    /* renamed from: d */
    public final oh5.g f217264d = oh5.h.a(new g8(this));

    public final void Ba(View view, StringBuilder sb6) {
        sb6.append("#(\u515c\u5e95 logo+\u53bb\u770b+\u670b\u53cb+\u2764\ufe0f \u5934\u50cf)");
        TextView textView = (TextView) view.findViewById(R.id.oc3);
        WeImageView weImageView = (WeImageView) view.findViewById(R.id.ocb);
        TextView textView2 = (TextView) view.findViewById(R.id.a8o);
        ImageView imageView = (ImageView) view.findViewById(R.id.a9p);
        ImageView imageView2 = (ImageView) view.findViewById(R.id.a9r);
        ImageView imageView3 = (ImageView) view.findViewById(R.id.a9t);
        TextView textView3 = (TextView) view.findViewById(R.id.gss);
        textView3.setVisibility(0);
        ViewGroup.LayoutParams layoutParams = textView3.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams).rightMargin = 0;
        imageView.setVisibility(0);
        imageView2.setVisibility(8);
        imageView3.setVisibility(8);
        textView2.setVisibility(0);
        ViewGroup.LayoutParams layoutParams2 = textView2.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams2).rightMargin = 0;
        textView2.setMaxWidth(Integer.MAX_VALUE);
        textView2.setText(textView2.getContext().getResources().getString(R.string.ct9));
        textView.setVisibility(8);
        weImageView.setVisibility(0);
        ViewGroup.LayoutParams layoutParams3 = weImageView.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams3).rightMargin = (int) weImageView.getContext().getResources().getDimension(R.dimen.cn);
    }

    public final void Ca(View view, StringBuilder sb6) {
        sb6.append("#(\u515c\u5e95 logo+\u53bb\u770b\u670b\u53cb\u53d1\u8868 \u5934\u50cf>)");
        TextView textView = (TextView) view.findViewById(R.id.oc3);
        WeImageView weImageView = (WeImageView) view.findViewById(R.id.ocb);
        TextView textView2 = (TextView) view.findViewById(R.id.a8o);
        ImageView imageView = (ImageView) view.findViewById(R.id.a9p);
        ImageView imageView2 = (ImageView) view.findViewById(R.id.a9r);
        ImageView imageView3 = (ImageView) view.findViewById(R.id.a9t);
        TextView textView3 = (TextView) view.findViewById(R.id.gss);
        textView3.setVisibility(0);
        ViewGroup.LayoutParams layoutParams = textView3.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams).rightMargin = 0;
        imageView.setVisibility(0);
        imageView2.setVisibility(8);
        imageView3.setVisibility(8);
        textView2.setVisibility(0);
        textView2.setMaxWidth(Integer.MAX_VALUE);
        textView2.setText(textView2.getContext().getResources().getString(R.string.ct8));
        ViewGroup.LayoutParams layoutParams2 = textView2.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams2).rightMargin = (int) textView2.getContext().getResources().getDimension(R.dimen.cn);
        textView.setVisibility(8);
        weImageView.setVisibility(8);
    }

    public final hh0 Fa() {
        return (hh0) ((oh5.n) this.f217264d).getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:261:0x01a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public lf0.g Ia(y00.p0 r19) {
        /*
            Method dump skipped, instructions count: 670
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dz0.l8.Ia(y00.p0):lf0.g");
    }

    public com.tencent.mm.plugin.finder.extension.reddot.ra Ka() {
        com.tencent.mm.plugin.finder.extension.reddot.ra raVarI0 = ((w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke().I0("FinderSnsDeliveryEntrance");
        if (!ma() || raVarI0 == null) {
            return raVarI0;
        }
        cl2.k kVar = cl2.k.f24702a;
        nk2 nk2Var = raVarI0.N;
        if (kVar.h(nk2Var.getLong(3)) != null) {
            return raVarI0;
        }
        com.tencent.mm.sdk.platformtools.m2.s("Finder.SnsDeliveryBubbleService", ah0.v.t(nk2Var.getLong(3)).concat("has not cache."), null);
        return null;
    }

    public int Ma() {
        if (((Number) a20.f118939a.r0().p()).intValue() > 0) {
            return 1;
        }
        return Fa().getInteger(5);
    }

    public final hh0 Na(hh0 hh0Var) {
        String strV = rg0.j1.u().d().v(com.tencent.mm.storage.y2.USERINFO_FINDER_SYNC_RED_DOT_SNS_DELIVERY_STRING, "");
        if (!(strV == null || strV.length() == 0)) {
            hh0Var.parseFrom(com.tencent.mm.sdk.platformtools.x8.h(strV));
        }
        kotlin.jvm.internal.o.g(hh0Var, "<this>");
        com.tencent.mm.sdk.platformtools.m2.j("EntranceReportConfig", "report_switch=" + hh0Var.getInteger(0) + ", report_ts_interval=" + hh0Var.getInteger(1) + " sns_delivery_update_n_feed=" + hh0Var.getInteger(4) + ", sns_delivery_before_m_feed=" + hh0Var.getInteger(5) + ", sns_delivery_disable_cache=" + hh0Var.getBoolean(6) + ", sns_delivery_disable_preload=" + hh0Var.getBoolean(7) + ", sns_delivery_back_page=" + hh0Var.getInteger(8), null);
        return hh0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22, types: [android.widget.ImageView] */
    /* JADX WARN: Type inference failed for: r1v38, types: [fj0.d] */
    /* JADX WARN: Type inference failed for: r1v39, types: [fj0.d] */
    /* JADX WARN: Type inference failed for: r1v40, types: [fj0.d] */
    /* JADX WARN: Type inference failed for: r1v71 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14, types: [android.widget.TextView] */
    /* JADX WARN: Type inference failed for: r3v61 */
    /* JADX WARN: Type inference failed for: r4v10, types: [android.view.View, android.widget.ImageView] */
    /* JADX WARN: Type inference failed for: r4v74 */
    /* JADX WARN: Type inference failed for: r4v9 */
    public final View aa(ViewGroup viewGroup, com.tencent.mm.plugin.finder.extension.reddot.ra raVar, kr2 kr2Var) throws Resources.NotFoundException {
        String string;
        String string2;
        SpannableString descriptionSpan;
        Context context;
        String quantityString;
        int i16;
        int iC;
        int iC2;
        int iC3;
        oh5.f0 f0Var;
        ImageView imageView;
        FinderItem finderItemH = cl2.k.f24702a.h(raVar.N.getLong(3));
        if (finderItemH == null) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.SnsDeliveryBubbleService", "feed is null.", null);
            viewGroup.setVisibility(8);
            return viewGroup;
        }
        Context context2 = viewGroup.getContext();
        TextView textView = (TextView) viewGroup.findViewById(R.id.oc3);
        WeImageView weImageView = (WeImageView) viewGroup.findViewById(R.id.ocb);
        TextView textView2 = (TextView) viewGroup.findViewById(R.id.a8o);
        ImageView imageView2 = (ImageView) viewGroup.findViewById(R.id.a9p);
        ImageView imageView3 = (ImageView) viewGroup.findViewById(R.id.a9r);
        ImageView imageView4 = (ImageView) viewGroup.findViewById(R.id.a9t);
        TextView textView3 = (TextView) viewGroup.findViewById(R.id.gss);
        LinkedList list = raVar.c1().getList(4);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SnsDeliveryBubbleService", "usernames=" + list, null);
        int integer = raVar.c1().getInteger(10);
        boolean z16 = integer > 3;
        int i17 = raVar.field_ctrInfo.f404145r;
        boolean z17 = i17 == 13;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SnsDeliveryBubbleService", "[bindFeedCardView] subtype=" + i17 + " isPostType=" + z17 + " friendLikeCount=" + integer, null);
        imageView2.setVisibility(8);
        imageView3.setVisibility(8);
        imageView4.setVisibility(8);
        textView3.setVisibility(8);
        textView2.setVisibility(8);
        weImageView.setVisibility(8);
        viewGroup.setId(R.id.ebu);
        String str = "";
        oe2.p1 p1Var = oe2.p1.f319052a;
        if (i17 == 4 || i17 == 6 || i17 == 2005) {
            string = null;
            textView.setMaxLines(2);
            if (kotlin.jvm.internal.o.b(kr2Var.C, com.tencent.mm.sdk.platformtools.k2.d())) {
                textView.setText(new SpannableString(kr2Var.f403374f));
            } else {
                if (i17 == 4) {
                    string2 = context2.getResources().getString(R.string.ct4);
                } else if (i17 == 6) {
                    Resources resources = context2.getResources();
                    Object[] objArr = new Object[1];
                    String nickName = finderItemH.getNickName();
                    if (nickName == null) {
                        nickName = "";
                    }
                    objArr[0] = nickName;
                    string2 = resources.getString(R.string.ct5, objArr);
                } else if (i17 != 2005) {
                    string2 = "";
                } else {
                    Resources resources2 = context2.getResources();
                    Object[] objArr2 = new Object[1];
                    String nickName2 = finderItemH.getNickName();
                    if (nickName2 == null) {
                        nickName2 = "";
                    }
                    objArr2[0] = nickName2;
                    string2 = resources2.getString(R.string.ct_, objArr2);
                }
                textView.setText(string2);
            }
        } else {
            textView.setMaxLines(1);
            textView2.setVisibility(0);
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            Context context3 = textView2.getContext();
            k12.b bVar = k12.b.f285577e;
            kotlin.jvm.internal.o.d(list);
            String strN0 = k12.a.N0(bVar, (String) ph5.n0.X(list), "", false, 4, null);
            ((w90.e) xVar).getClass();
            SpannableString spannableStringI = com.tencent.mm.pluginsdk.ui.span.a0.i(context3, strN0);
            if (z16) {
                textView2.setText(textView2.getContext().getResources().getString(R.string.ct7, Integer.valueOf(integer)));
                ViewGroup.LayoutParams layoutParams = textView2.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                ((LinearLayout.LayoutParams) layoutParams).rightMargin = 0;
            } else {
                ViewGroup.LayoutParams layoutParams2 = textView2.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                ((LinearLayout.LayoutParams) layoutParams2).rightMargin = (int) textView2.getContext().getResources().getDimension(R.dimen.bl);
                textView2.setText(spannableStringI);
            }
            LinkedList linkedList = kr2Var.f403381p;
            int size = list.size();
            if (3 <= size) {
                size = 3;
            }
            List listSubList = linkedList.subList(0, size);
            kotlin.jvm.internal.o.f(listSubList, "subList(...)");
            int i18 = 0;
            for (Object obj : ph5.n0.v0(listSubList)) {
                int i19 = i18 + 1;
                if (i18 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                String str2 = (String) obj;
                if (i18 == 0) {
                    imageView2.setVisibility(0);
                    imageView = imageView2;
                } else if (i18 == 1) {
                    imageView3.setVisibility(0);
                    imageView = imageView3;
                } else if (i18 != 2) {
                    imageView = null;
                } else {
                    imageView4.setVisibility(0);
                    imageView = imageView4;
                }
                if (imageView != null) {
                    p1Var.l().c(new oe2.w(str2, f40.W), imageView, p1Var.h(oe2.o1.f319033o));
                }
                i18 = i19;
            }
            string = null;
            if (raVar.c1().getInteger(9) == 1) {
                nd2 nd2VarB = dl2.c0.f214813a.b(1);
                if (nd2VarB != null) {
                    ue.z zVar = ue.y.f372556b;
                    gj0.c cVarB = p1Var.e().b(new oe2.z3(zVar != null ? zVar.isDarkMode() : false ? nd2VarB.getString(2) : nd2VarB.getString(1), f40.f119621e), p1Var.h(oe2.o1.f319025d));
                    d8 d8Var = new d8(weImageView);
                    cVarB.getClass();
                    cVarB.f247285d = d8Var;
                    cVarB.f();
                    f0Var = oh5.f0.f319900a;
                } else {
                    f0Var = null;
                }
                if (f0Var == null) {
                    weImageView.s(R.raw.finder_medium_fire, R.color.a0c);
                }
            } else {
                weImageView.s(R.raw.icons_filled_channels_like_bold2, R.color.a0c);
            }
            weImageView.setContentDescription(weImageView.getContext().getResources().getString(R.string.cvs));
            if (z17) {
                weImageView.setVisibility(8);
                textView.setText(textView.getContext().getResources().getString(R.string.cta));
                i16 = 0;
            } else {
                i16 = 0;
                weImageView.setVisibility(0);
                textView.setText(textView.getContext().getResources().getString(R.string.ctb));
            }
            viewGroup.measure(i16, i16);
            int i26 = viewGroup.getContext().getResources().getDisplayMetrics().widthPixels;
            int paddingEnd = viewGroup.getPaddingEnd() + viewGroup.getPaddingStart();
            ViewGroup.LayoutParams layoutParams3 = viewGroup.getLayoutParams();
            int iC4 = paddingEnd + (layoutParams3 instanceof ViewGroup.MarginLayoutParams ? g4.y.c((ViewGroup.MarginLayoutParams) layoutParams3) : 0);
            ViewGroup.LayoutParams layoutParams4 = viewGroup.getLayoutParams();
            int iB = i26 - (iC4 + (layoutParams4 instanceof ViewGroup.MarginLayoutParams ? g4.y.b((ViewGroup.MarginLayoutParams) layoutParams4) : 0));
            ViewParent parent = textView.getParent();
            kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            g4.w1 w1Var = new g4.w1((ViewGroup) parent);
            int i27 = 0;
            while (w1Var.hasNext()) {
                View view = (View) w1Var.next();
                if (view.getVisibility() == 0) {
                    int measuredWidth = view.getMeasuredWidth();
                    ViewGroup.LayoutParams layoutParams5 = view.getLayoutParams();
                    int iB2 = measuredWidth + (layoutParams5 instanceof ViewGroup.MarginLayoutParams ? g4.y.b((ViewGroup.MarginLayoutParams) layoutParams5) : 0);
                    ViewGroup.LayoutParams layoutParams6 = view.getLayoutParams();
                    iC3 = (layoutParams6 instanceof ViewGroup.MarginLayoutParams ? g4.y.c((ViewGroup.MarginLayoutParams) layoutParams6) : 0) + iB2;
                } else {
                    iC3 = 0;
                }
                i27 += iC3;
            }
            StringBuilder sb6 = new StringBuilder();
            if (i27 > iB) {
                if (z17) {
                    textView.setText(textView.getContext().getResources().getString(R.string.ctb));
                    viewGroup.measure(0, 0);
                    ViewParent parent2 = textView.getParent();
                    kotlin.jvm.internal.o.e(parent2, "null cannot be cast to non-null type android.view.ViewGroup");
                    g4.w1 w1Var2 = new g4.w1((ViewGroup) parent2);
                    int i28 = 0;
                    while (w1Var2.hasNext()) {
                        View view2 = (View) w1Var2.next();
                        if (view2.getVisibility() == 0) {
                            int measuredWidth2 = view2.getMeasuredWidth();
                            ViewGroup.LayoutParams layoutParams7 = view2.getLayoutParams();
                            int iB3 = measuredWidth2 + (layoutParams7 instanceof ViewGroup.MarginLayoutParams ? g4.y.b((ViewGroup.MarginLayoutParams) layoutParams7) : 0);
                            ViewGroup.LayoutParams layoutParams8 = view2.getLayoutParams();
                            iC2 = (layoutParams8 instanceof ViewGroup.MarginLayoutParams ? g4.y.c((ViewGroup.MarginLayoutParams) layoutParams8) : 0) + iB3;
                        } else {
                            iC2 = 0;
                        }
                        i28 += iC2;
                    }
                    if (i28 > iB) {
                        ViewParent parent3 = textView.getParent();
                        kotlin.jvm.internal.o.e(parent3, "null cannot be cast to non-null type android.view.ViewGroup");
                        ga((ViewGroup) parent3, iB, true, null, sb6);
                    }
                } else {
                    textView.setVisibility(8);
                    viewGroup.measure(0, 0);
                    ViewParent parent4 = textView.getParent();
                    kotlin.jvm.internal.o.e(parent4, "null cannot be cast to non-null type android.view.ViewGroup");
                    g4.w1 w1Var3 = new g4.w1((ViewGroup) parent4);
                    int i29 = 0;
                    while (w1Var3.hasNext()) {
                        View view3 = (View) w1Var3.next();
                        if (view3.getVisibility() == 0) {
                            int measuredWidth3 = view3.getMeasuredWidth();
                            ViewGroup.LayoutParams layoutParams9 = view3.getLayoutParams();
                            int iB4 = measuredWidth3 + (layoutParams9 instanceof ViewGroup.MarginLayoutParams ? g4.y.b((ViewGroup.MarginLayoutParams) layoutParams9) : 0);
                            ViewGroup.LayoutParams layoutParams10 = view3.getLayoutParams();
                            iC = (layoutParams10 instanceof ViewGroup.MarginLayoutParams ? g4.y.c((ViewGroup.MarginLayoutParams) layoutParams10) : 0) + iB4;
                        } else {
                            iC = 0;
                        }
                        i29 += iC;
                    }
                    if (i29 > iB) {
                        ViewParent parent5 = textView.getParent();
                        kotlin.jvm.internal.o.e(parent5, "null cannot be cast to non-null type android.view.ViewGroup");
                        ga((ViewGroup) parent5, iB, true, null, sb6);
                    }
                }
            }
        }
        View viewFindViewById = viewGroup.findViewById(R.id.dz7);
        ?? r36 = viewFindViewById != null ? (TextView) viewFindViewById.findViewById(R.id.dzh) : string;
        ?? r46 = viewFindViewById != null ? (ImageView) viewFindViewById.findViewById(R.id.dzd) : string;
        ?? r16 = viewFindViewById != null ? (ImageView) viewFindViewById.findViewById(R.id.e01) : string;
        int integer2 = raVar.N.getInteger(9);
        if (r16 != 0) {
            r16.setVisibility(0);
        }
        int iB5 = integer2 == 6 ? 25 : j42.y.b(integer2);
        SpannableString flowCardDescSpan = finderItemH.getFlowCardDescSpan();
        if (!(!(flowCardDescSpan == null || flowCardDescSpan.length() == 0) && a20.f118939a.s1(iB5)) ? (descriptionSpan = finderItemH.getDescriptionSpan()) != null : (descriptionSpan = finderItemH.getFlowCardDescSpan()) != null) {
            string = descriptionSpan.toString();
        }
        if (string == null || string.length() == 0) {
            Resources resources3 = context2.getResources();
            Object[] objArr3 = new Object[1];
            long jM130getCreateTime = finderItemH.m130getCreateTime() * 1000;
            GregorianCalendar gregorianCalendar = new GregorianCalendar();
            if (jM130getCreateTime < 3600000) {
                context = context2;
                objArr3[0] = str;
                string = resources3.getString(R.string.ct6, objArr3);
            } else {
                long timeInMillis = gregorianCalendar.getTimeInMillis() - jM130getCreateTime;
                long j16 = timeInMillis / 3600000;
                if (j16 == 0) {
                    int i36 = (int) (timeInMillis / 60000);
                    if (i36 < 1) {
                        i36 = 1;
                    }
                    String quantityString2 = context2.getResources().getQuantityString(R.plurals.k, i36, Integer.valueOf(i36));
                    kotlin.jvm.internal.o.f(quantityString2, "getQuantityString(...)");
                    str = quantityString2;
                } else {
                    GregorianCalendar gregorianCalendar2 = new GregorianCalendar(gregorianCalendar.get(1), gregorianCalendar.get(2), gregorianCalendar.get(5));
                    long timeInMillis2 = jM130getCreateTime - gregorianCalendar2.getTimeInMillis();
                    if (timeInMillis2 < 0 || timeInMillis2 >= 86400000) {
                        long timeInMillis3 = (jM130getCreateTime - gregorianCalendar2.getTimeInMillis()) + 86400000;
                        if (timeInMillis3 <= 0 || timeInMillis3 > 86400000) {
                            context = context2;
                            int timeInMillis4 = (int) (((gregorianCalendar2.getTimeInMillis() + 86400000) - jM130getCreateTime) / 86400000);
                            if (timeInMillis4 < 1) {
                                timeInMillis4 = 1;
                            }
                            quantityString = context.getResources().getQuantityString(R.plurals.l, timeInMillis4, Integer.valueOf(timeInMillis4));
                            kotlin.jvm.internal.o.f(quantityString, "getQuantityString(...)");
                        } else {
                            context = context2;
                            quantityString = context.getString(R.string.fdi);
                            kotlin.jvm.internal.o.f(quantityString, "getString(...)");
                        }
                        str = quantityString;
                        objArr3[0] = str;
                        string = resources3.getString(R.string.ct6, objArr3);
                    } else {
                        int i37 = (int) j16;
                        if (i37 < 1) {
                            i37 = 1;
                        }
                        String quantityString3 = context2.getResources().getQuantityString(R.plurals.j, i37, Integer.valueOf(i37));
                        kotlin.jvm.internal.o.f(quantityString3, "getQuantityString(...)");
                        str = quantityString3;
                    }
                }
                context = context2;
                objArr3[0] = str;
                string = resources3.getString(R.string.ct6, objArr3);
            }
        } else {
            context = context2;
        }
        String strT = wk5.i0.t(string, "\n", " ", false, 4, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("  ");
        int color = context.getResources().getColor(R.color.a7);
        int dimension = (int) context.getResources().getDimension(R.dimen.cq);
        Drawable drawableE = gk.e(context, R.raw.icons_filled_finder_icon, color);
        drawableE.setBounds(0, 0, dimension, dimension);
        spannableStringBuilder.setSpan(new y45.n(drawableE, 1), 0, 1, 17);
        ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
        spannableStringBuilder.append((CharSequence) com.tencent.mm.pluginsdk.ui.span.a0.i(context, strT));
        if (r36 != 0) {
            r36.setText(spannableStringBuilder);
        }
        q04 q04Var = (q04) ph5.n0.V(finderItemH.getMediaList());
        if (r46 != 0) {
            float dimension2 = r46.getContext().getResources().getDimension(R.dimen.yc);
            if (q04Var.getFloat(5) > q04Var.getFloat(4)) {
                r46.getLayoutParams().height = (int) dimension2;
                r46.getLayoutParams().width = (int) ((dimension2 / 4) * 3);
            } else {
                r46.getLayoutParams().width = (int) dimension2;
                r46.getLayoutParams().height = (int) ((dimension2 / 4) * 3);
            }
            if (!com.tencent.mm.sdk.platformtools.x8.K0(q04Var.getString(41))) {
                p1Var.e().c(new oe2.o4(q04Var, f40.f119621e, null, 4, null), r46, p1Var.h(oe2.o1.C));
            } else if (com.tencent.mm.sdk.platformtools.x8.K0(q04Var.getString(16))) {
                p1Var.e().c(new oe2.l1(q04Var, f40.f119622f, null, null, 12, null), r46, p1Var.h(oe2.o1.C));
            } else {
                p1Var.e().c(new oe2.a4(q04Var, f40.f119621e, null, 4, null), r46, p1Var.h(oe2.o1.C));
            }
        }
        return viewGroup;
    }

    public final s26 da(com.tencent.mm.plugin.finder.extension.reddot.ra raVar) {
        s26 s26Var = new s26();
        s26Var.set(0, Long.valueOf(raVar.N.getLong(3)));
        s26Var.set(1, raVar.N.getByteString(7));
        return s26Var;
    }

    @Override // b32.o1
    public void e1(ms0 cmdItem, int i16, int i17) {
        kotlin.jvm.internal.o.g(cmdItem, "cmdItem");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SnsDeliveryBubbleService", "[triggerFetchSnsDeliveryBubbleSync] doSyncEnd", null);
        Na(Fa());
    }

    public final boolean fa(ViewGroup viewGroup, int i16, StringBuilder sb6) {
        int iC;
        int iC2;
        int iC3;
        ImageView imageView = (ImageView) viewGroup.findViewById(R.id.a9r);
        ImageView imageView2 = (ImageView) viewGroup.findViewById(R.id.a9p);
        viewGroup.measure(0, 0);
        g4.w1 w1Var = new g4.w1(viewGroup);
        int i17 = 0;
        while (w1Var.hasNext()) {
            View view = (View) w1Var.next();
            if (view.getVisibility() == 0) {
                int measuredWidth = view.getMeasuredWidth();
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                int iB = measuredWidth + (layoutParams instanceof ViewGroup.MarginLayoutParams ? g4.y.b((ViewGroup.MarginLayoutParams) layoutParams) : 0);
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                iC3 = iB + (layoutParams2 instanceof ViewGroup.MarginLayoutParams ? g4.y.c((ViewGroup.MarginLayoutParams) layoutParams2) : 0);
            } else {
                iC3 = 0;
            }
            i17 += iC3;
        }
        if (i17 <= i16) {
            return false;
        }
        if (imageView2.getVisibility() == 0) {
            imageView2.setVisibility(8);
            sb6.append("#(gone avatar3)");
        }
        viewGroup.measure(0, 0);
        g4.w1 w1Var2 = new g4.w1(viewGroup);
        int i18 = 0;
        while (w1Var2.hasNext()) {
            View view2 = (View) w1Var2.next();
            if (view2.getVisibility() == 0) {
                int measuredWidth2 = view2.getMeasuredWidth();
                ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
                int iB2 = measuredWidth2 + (layoutParams3 instanceof ViewGroup.MarginLayoutParams ? g4.y.b((ViewGroup.MarginLayoutParams) layoutParams3) : 0);
                ViewGroup.LayoutParams layoutParams4 = view2.getLayoutParams();
                iC2 = iB2 + (layoutParams4 instanceof ViewGroup.MarginLayoutParams ? g4.y.c((ViewGroup.MarginLayoutParams) layoutParams4) : 0);
            } else {
                iC2 = 0;
            }
            i18 += iC2;
        }
        if (i18 <= i16) {
            return false;
        }
        if (imageView.getVisibility() == 0) {
            imageView.setVisibility(8);
            sb6.append("#(gone avatar2)");
        }
        viewGroup.measure(0, 0);
        g4.w1 w1Var3 = new g4.w1(viewGroup);
        int i19 = 0;
        while (w1Var3.hasNext()) {
            View view3 = (View) w1Var3.next();
            if (view3.getVisibility() == 0) {
                int measuredWidth3 = view3.getMeasuredWidth();
                ViewGroup.LayoutParams layoutParams5 = view3.getLayoutParams();
                int iB3 = measuredWidth3 + (layoutParams5 instanceof ViewGroup.MarginLayoutParams ? g4.y.b((ViewGroup.MarginLayoutParams) layoutParams5) : 0);
                ViewGroup.LayoutParams layoutParams6 = view3.getLayoutParams();
                iC = iB3 + (layoutParams6 instanceof ViewGroup.MarginLayoutParams ? g4.y.c((ViewGroup.MarginLayoutParams) layoutParams6) : 0);
            } else {
                iC = 0;
            }
            i19 += iC;
        }
        return i19 > i16;
    }

    public final boolean ga(ViewGroup viewGroup, int i16, boolean z16, CharSequence charSequence, StringBuilder sb6) {
        int iC;
        int iC2;
        TextView textView = (TextView) viewGroup.findViewById(R.id.gss);
        TextView textView2 = (TextView) viewGroup.findViewById(R.id.a8o);
        g4.w1 w1Var = new g4.w1(viewGroup);
        int i17 = 0;
        while (true) {
            if (!w1Var.hasNext()) {
                break;
            }
            View view = (View) w1Var.next();
            if ((view.getId() != R.id.a8o) && view.getVisibility() == 0) {
                int measuredWidth = view.getMeasuredWidth();
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                int iB = measuredWidth + (layoutParams instanceof ViewGroup.MarginLayoutParams ? g4.y.b((ViewGroup.MarginLayoutParams) layoutParams) : 0);
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                iC2 = iB + (layoutParams2 instanceof ViewGroup.MarginLayoutParams ? g4.y.c((ViewGroup.MarginLayoutParams) layoutParams2) : 0);
            } else {
                iC2 = 0;
            }
            i17 += iC2;
        }
        int i18 = i16 - i17;
        kotlin.jvm.internal.o.d(textView2);
        ViewGroup.LayoutParams layoutParams3 = textView2.getLayoutParams();
        int iC3 = i18 - (layoutParams3 instanceof ViewGroup.MarginLayoutParams ? g4.y.c((ViewGroup.MarginLayoutParams) layoutParams3) : 0);
        ViewGroup.LayoutParams layoutParams4 = textView2.getLayoutParams();
        int iB2 = iC3 - (layoutParams4 instanceof ViewGroup.MarginLayoutParams ? g4.y.b((ViewGroup.MarginLayoutParams) layoutParams4) : 0);
        if (iB2 > 0) {
            textView2.setMaxWidth(iB2);
            viewGroup.measure(0, 0);
            int ellipsisCount = textView2.getLayout().getEllipsisCount(0);
            int ellipsisStart = textView2.getLayout().getEllipsisStart(0);
            sb6.append("#(\u7701\u7565\u5230\u3010XX\u00b7\u00b7\u00b7\u3011)");
            if (ellipsisCount > 0) {
                int dimension = (int) textView2.getContext().getResources().getDimension(R.dimen.bn);
                ViewGroup.LayoutParams layoutParams5 = textView2.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams5, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                ((LinearLayout.LayoutParams) layoutParams5).rightMargin = -dimension;
            }
            if (ellipsisCount > 0 && ellipsisStart < 2) {
                if (z16) {
                    sb6.append("#(\u53bb\u6389\u6635\u79f0)");
                    textView2.setVisibility(8);
                } else {
                    if (!(charSequence == null || charSequence.length() == 0)) {
                        sb6.append("#(\u53bb\u6389\u6635\u79f0\u6362\u6210" + ((Object) charSequence) + ')');
                        ViewGroup.LayoutParams layoutParams6 = textView.getLayoutParams();
                        kotlin.jvm.internal.o.e(layoutParams6, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                        ((LinearLayout.LayoutParams) layoutParams6).rightMargin = 0;
                        textView2.setMaxWidth(iB2);
                        textView2.setText(charSequence);
                        ViewGroup.LayoutParams layoutParams7 = textView2.getLayoutParams();
                        kotlin.jvm.internal.o.e(layoutParams7, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                        ((LinearLayout.LayoutParams) layoutParams7).rightMargin = 0;
                        viewGroup.measure(0, 0);
                        if (textView2.getLayout().getEllipsisCount(0) > 0) {
                            return true;
                        }
                    }
                }
            }
        } else if (z16) {
            sb6.append("#(\u53bb\u6389\u6635\u79f0)");
            textView2.setVisibility(8);
        }
        viewGroup.measure(0, 0);
        g4.w1 w1Var2 = new g4.w1(viewGroup);
        int i19 = 0;
        while (w1Var2.hasNext()) {
            View view2 = (View) w1Var2.next();
            if (view2.getVisibility() == 0) {
                int measuredWidth2 = view2.getMeasuredWidth();
                ViewGroup.LayoutParams layoutParams8 = view2.getLayoutParams();
                int iB3 = measuredWidth2 + (layoutParams8 instanceof ViewGroup.MarginLayoutParams ? g4.y.b((ViewGroup.MarginLayoutParams) layoutParams8) : 0);
                ViewGroup.LayoutParams layoutParams9 = view2.getLayoutParams();
                iC = iB3 + (layoutParams9 instanceof ViewGroup.MarginLayoutParams ? g4.y.c((ViewGroup.MarginLayoutParams) layoutParams9) : 0);
            } else {
                iC = 0;
            }
            i19 += iC;
        }
        return i19 > i16;
    }

    public final boolean ma() {
        if (!Fa().getBoolean(7)) {
            return true;
        }
        a20 a20Var = a20.f118939a;
        return ((Number) ((o32.g) ((oh5.n) a20.f119184q5).getValue()).p()).intValue() == 1;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountInitialized(context);
        ((w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).N.getClass();
        k42.i0.f286198q.add(this);
        ah0.v.V(new k8(this));
    }

    public final void sa(View view, StringBuilder sb6) {
        sb6.append("#(\u515c\u5e95 \u53bb\u770b+\u5934\u50cf+\u2764\ufe0f logo)");
        TextView textView = (TextView) view.findViewById(R.id.oc3);
        WeImageView weImageView = (WeImageView) view.findViewById(R.id.ocb);
        TextView textView2 = (TextView) view.findViewById(R.id.a8o);
        ImageView imageView = (ImageView) view.findViewById(R.id.a9p);
        ImageView imageView2 = (ImageView) view.findViewById(R.id.a9r);
        ImageView imageView3 = (ImageView) view.findViewById(R.id.a9t);
        ((TextView) view.findViewById(R.id.gss)).setVisibility(0);
        imageView.setVisibility(0);
        imageView2.setVisibility(8);
        imageView3.setVisibility(8);
        textView2.setVisibility(8);
        textView.setVisibility(8);
        weImageView.setVisibility(0);
        ViewGroup.LayoutParams layoutParams = weImageView.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams).rightMargin = 0;
    }

    public final void ya(View view, StringBuilder sb6) {
        sb6.append("#(\u515c\u5e95 \u53bb\u770b+\u5934\u50cf+\u7684\u89c6\u9891\ufe0f logo)");
        TextView textView = (TextView) view.findViewById(R.id.oc3);
        WeImageView weImageView = (WeImageView) view.findViewById(R.id.ocb);
        TextView textView2 = (TextView) view.findViewById(R.id.a8o);
        ImageView imageView = (ImageView) view.findViewById(R.id.a9p);
        ImageView imageView2 = (ImageView) view.findViewById(R.id.a9r);
        ImageView imageView3 = (ImageView) view.findViewById(R.id.a9t);
        ((TextView) view.findViewById(R.id.gss)).setVisibility(0);
        imageView.setVisibility(0);
        imageView2.setVisibility(8);
        imageView3.setVisibility(8);
        textView2.setVisibility(8);
        textView.setVisibility(0);
        textView.setText(textView2.getContext().getResources().getString(R.string.ctb));
        weImageView.setVisibility(0);
    }
}
