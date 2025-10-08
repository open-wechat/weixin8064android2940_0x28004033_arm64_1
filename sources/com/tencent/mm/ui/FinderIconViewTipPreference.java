package com.tencent.mm.ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.extension.reddot.render.RenderView;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.storage.g20;
import com.tencent.mm.plugin.finder.storage.oc0;
import com.tencent.mm.plugin.finder.storage.t80;
import com.tencent.mm.plugin.finder.view.FinderRedDotTextView;
import com.tencent.mm.plugin.newtips.NormalIconNewTipPreference;
import com.tencent.mm.protocal.protobuf.FinderTipsShowEntranceExtInfo;
import com.tencent.mm.ui.mmec.NewCardPackageTipPreference;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import wq4.e96;
import wq4.f96;
import wq4.kr2;
import wq4.l70;
import wq4.lk2;
import wq4.lq2;
import wq4.q10;

/* loaded from: classes9.dex */
public class FinderIconViewTipPreference extends NormalIconNewTipPreference {
    public m00.q0 A2;
    public int B2;
    public boolean C2;
    public int D2;
    public f96 E2;
    public boolean F2;
    public boolean G2;
    public boolean H2;
    public boolean I2;
    public boolean J2;
    public final p42.h K2;
    public kr2 L2;
    public lq2 M2;
    public RelativeLayout N2;
    public WeImageView O2;
    public LinearLayout P2;
    public RelativeLayout Q2;
    public LinearLayout.LayoutParams R2;
    public LinearLayout.LayoutParams S2;
    public LinearLayout.LayoutParams T2;
    public LinearLayout.LayoutParams U2;
    public final Boolean V2;
    public final Float W2;
    public final Float X2;
    public final Boolean Y2;
    public CharSequence Z2;

    /* renamed from: a2 */
    public final String f185098a2;

    /* renamed from: a3 */
    public kr2 f185099a3;

    /* renamed from: b2 */
    public final Context f185100b2;

    /* renamed from: b3 */
    public com.tencent.mm.plugin.finder.extension.reddot.ra f185101b3;

    /* renamed from: c2 */
    public ViewGroup f185102c2;

    /* renamed from: c3 */
    public kr2 f185103c3;

    /* renamed from: d2 */
    public View f185104d2;

    /* renamed from: d3 */
    public com.tencent.mm.plugin.finder.extension.reddot.ra f185105d3;

    /* renamed from: e2 */
    public View f185106e2;

    /* renamed from: f2 */
    public View f185107f2;

    /* renamed from: g2 */
    public View f185108g2;

    /* renamed from: h2 */
    public ImageView f185109h2;

    /* renamed from: i2 */
    public ImageView f185110i2;

    /* renamed from: j2 */
    public ImageView f185111j2;

    /* renamed from: k2 */
    public ImageView f185112k2;

    /* renamed from: l2 */
    public ImageView f185113l2;

    /* renamed from: m2 */
    public ImageView f185114m2;

    /* renamed from: n2 */
    public WeImageView f185115n2;

    /* renamed from: o2 */
    public TextView f185116o2;

    /* renamed from: p2 */
    public TextView f185117p2;

    /* renamed from: q2 */
    public ImageView f185118q2;

    /* renamed from: r2 */
    public ArrayList f185119r2;

    /* renamed from: s2 */
    public ArrayList f185120s2;

    /* renamed from: t2 */
    public TextView f185121t2;

    /* renamed from: u2 */
    public View f185122u2;

    /* renamed from: v2 */
    public ImageView f185123v2;

    /* renamed from: w2 */
    public ImageView f185124w2;

    /* renamed from: x2 */
    public ImageView f185125x2;

    /* renamed from: y2 */
    public ImageView f185126y2;

    /* renamed from: z2 */
    public m00.q0 f185127z2;

    public FinderIconViewTipPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final int A0() throws Resources.NotFoundException {
        float dimension;
        float dimension2;
        int iMeasureText;
        if (this.D2 <= 0) {
            return 0;
        }
        String strE0 = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke().E0(this.D2);
        Context context = this.R1.getContext();
        int i16 = this.D2;
        if (Float.compare(is4.a.q(context), is4.a.z(context)) > 0) {
            if (i16 < 10) {
                dimension2 = context.getResources().getDimension(R.dimen.cs);
                iMeasureText = (int) dimension2;
            } else {
                dimension = context.getResources().getDimension(R.dimen.bn);
                iMeasureText = ((int) dimension) * 2;
            }
        } else if (i16 < 10) {
            dimension2 = context.getResources().getDimension(R.dimen.xu);
            iMeasureText = (int) dimension2;
        } else {
            dimension = context.getResources().getDimension(R.dimen.xg);
            iMeasureText = ((int) dimension) * 2;
        }
        if (this.D2 >= 10) {
            iMeasureText += (int) this.C1.getPaint().measureText(strE0);
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f185098a2, "countWidth :" + iMeasureText + " mRedDotCount:" + this.D2, null);
        return iMeasureText;
    }

    public final void B0() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f185098a2, "dismissWidgetFrame", null);
        b1(this.f185102c2, 8);
    }

    public final int C0(String str) {
        int color;
        String str2 = this.f185098a2;
        int i16 = 0;
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        if (!str.startsWith("#")) {
            str = "#".concat(str);
        }
        try {
            if (str.length() == 9) {
                color = Color.parseColor(str.charAt(0) + str.substring(7, 9) + str.substring(1, 7));
            } else {
                color = Color.parseColor(str);
            }
            i16 = color;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n(str2, e16, "getColor", new Object[0]);
        }
        com.tencent.mm.sdk.platformtools.m2.j(str2, "getColor  color:" + str + " colorInt:" + i16, null);
        return i16;
    }

    public int D0() {
        m00.q0 q0Var = this.f185127z2;
        if (q0Var != null && q0Var.getView().getVisibility() == 0) {
            return this.f185127z2.getDropStat();
        }
        m00.q0 q0Var2 = this.A2;
        if (q0Var2 == null || q0Var2.getView().getVisibility() != 0) {
            return 0;
        }
        return this.A2.getDropStat();
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public pp2.h9 E0() {
        /*
            Method dump skipped, instructions count: 246
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.FinderIconViewTipPreference.E0():pp2.h9");
    }

    @Override // com.tencent.mm.ui.base.preference.IconPreference, com.tencent.mm.ui.base.preference.Preference
    public void F(View view) throws JSONException, Resources.NotFoundException {
        super.F(view);
        this.R1 = view;
        this.O2 = (WeImageView) view.findViewById(R.id.m3d);
        this.P2 = (LinearLayout) this.R1.findViewById(R.id.mg2);
        this.Q2 = (RelativeLayout) this.R1.findViewById(R.id.o66);
        O0();
        com.tencent.mm.sdk.platformtools.m2.j(this.f185098a2, "onBindView mStyle:" + this.B2 + " mTipsInfo:" + this.E2, null);
        f96 f96Var = this.E2;
        if (f96Var == null) {
            int i16 = this.B2;
            if (i16 == 999) {
                c1(this.C2, false, this.L2, i16, this.D2);
                return;
            }
            return;
        }
        int i17 = this.B2;
        if (i17 == 9) {
            k(this.C2, f96Var);
            return;
        }
        if (i17 > 0 && i17 <= 7) {
            d1(this.C2, f96Var, i17, this.F2, this.H2, this.I2, this.J2, this.D2);
            return;
        }
        if (i17 == 10 || ((i17 >= 11 && i17 < 12) || i17 == 14)) {
            d1(this.C2, f96Var, i17, this.F2, this.H2, this.I2, this.J2, this.D2);
        } else if (i17 == 999) {
            c1(this.C2, false, this.L2, i17, this.D2);
        }
    }

    @Override // com.tencent.mm.plugin.newtips.NormalIconNewTipPreference, com.tencent.mm.ui.base.preference.NormalIconPreference, com.tencent.mm.ui.base.preference.IconPreference, com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        View viewG = super.G(viewGroup);
        com.tencent.mm.sdk.platformtools.m2.j(this.f185098a2, "onCreateView title:" + ((Object) this.f186184h) + " hashCode:" + hashCode() + " view:" + viewG, null);
        RelativeLayout relativeLayout = (RelativeLayout) this.R1.findViewById(R.id.o66);
        TextView textView = (TextView) viewG.findViewById(R.id.o58);
        String strH0 = H0();
        if (relativeLayout != null && (strH0.equals("FinderEntrance") || strH0.equals("FinderLiveEntrance") || strH0.equals("NearbyEntrance"))) {
            U0(relativeLayout, strH0, J0(strH0));
        }
        if (textView != null && strH0.equals("FinderEntrance")) {
            U0(textView, "FinderMentionEntrance", J0("FinderMentionEntrance"));
        }
        return viewG;
    }

    public final ImageView G0(int i16) {
        if (i16 == 0) {
            return this.f185123v2;
        }
        if (i16 == 1) {
            return this.f185124w2;
        }
        if (i16 != 2) {
            return null;
        }
        return this.f185125x2;
    }

    public String H0() {
        String str = this.f186190q;
        str.getClass();
        switch (str) {
            case "find_friends_by_finder_live_above_look":
            case "find_friends_by_finder_live":
                return "FinderLiveEntrance";
            case "find_friends_by_look":
                return "NewLife.Entrance";
            case "find_live_friends_by_near":
                return "NearbyEntrance";
            case "find_friends_by_finder":
            default:
                return "FinderEntrance";
        }
    }

    public final String J0(String str) {
        str.getClass();
        switch (str) {
            case "FinderEntrance":
                return "finder_entrance";
            case "FinderLiveEntrance":
                return "finder_live_entrance";
            case "FinderMentionEntrance":
                return "finder_mention_entrance";
            case "NearbyEntrance":
                return "nearby_entrance";
            default:
                return null;
        }
    }

    public int K0() {
        m00.q0 q0Var = this.f185127z2;
        if (q0Var == null || q0Var.getView().getVisibility() != 0) {
            return 1;
        }
        return this.f185127z2.getRowCount();
    }

    public final int L0(d6 d6Var) {
        int iA0;
        View viewFindViewById;
        TextView textView;
        int i16;
        View view;
        View view2;
        d6 d6Var2 = d6.ORIGINAL;
        Boolean bool = this.Y2;
        String str = this.f185098a2;
        if (d6Var != d6Var2) {
            int width = this.R1.getWidth();
            if (width <= 0) {
                com.tencent.mm.sdk.platformtools.m2.s(str, "[getDslMaxWidth] screenWidth=%s", Integer.valueOf(width));
                width = this.R1.getContext().getResources().getDisplayMetrics().widthPixels;
            }
            TextView textView2 = (TextView) this.R1.findViewById(android.R.id.title);
            Resources resources = textView2.getResources();
            Rect rect = new Rect();
            textView2.getGlobalVisibleRect(rect);
            p42.k kVar = (p42.k) this.K2;
            int width2 = (!kVar.b() || (viewFindViewById = this.R1.findViewById(R.id.o58)) == null) ? 0 : viewFindViewById.getWidth();
            int i17 = rect.right;
            if (width > 0 && i17 > width) {
                com.tencent.mm.sdk.platformtools.m2.o(str, "[getDslMaxWidth] error thread:%s", Thread.currentThread().getName());
                i17 %= width;
            }
            int dimension = (int) resources.getDimension(R.dimen.dv);
            iA0 = (!kVar.b() || width2 <= 0) ? A0() : 0;
            int dimension2 = (int) resources.getDimension(R.dimen.cs);
            int dimension3 = (int) resources.getDimension(R.dimen.cn);
            int iRound = Math.round(this.W2.floatValue());
            if (bool.booleanValue()) {
                float fB = js4.b.b(this.Q1);
                if (fB > 0.0f) {
                    iRound = (int) (iRound / fB);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j(str, "[getDslMaxWidth] fontSize:%s", Float.valueOf(fB));
                }
            }
            int i18 = ((((((width - i17) - dimension) - iA0) - iRound) - dimension2) - dimension3) - width2;
            com.tencent.mm.sdk.platformtools.m2.j(str, "[getDslMaxWidth] screenWidth=%s availableWidth=%s occupiedWidth=%s titleText=%s textSize=%s titleTextEnd=%s titleTextEndPadding=%s countRedDotWidth=%s mentionReddotWidth=%s rightArrowArea=%s endPadding=%s", Integer.valueOf(width), Integer.valueOf(i18), Integer.valueOf(iRound), textView2.getText(), Float.valueOf(textView2.getTextSize()), Integer.valueOf(i17), Integer.valueOf(dimension), Integer.valueOf(iA0), Integer.valueOf(width2), Integer.valueOf(dimension2), Integer.valueOf(dimension3));
            return i18;
        }
        Resources resources2 = this.f185117p2.getResources();
        int dimension4 = (int) resources2.getDimension(R.dimen.d9);
        RelativeLayout relativeLayout = this.N2;
        int dimension5 = (relativeLayout == null || relativeLayout.getVisibility() != 0 || (((view = this.f185104d2) == null || view.getVisibility() != 0) && ((view2 = this.f185106e2) == null || view2.getVisibility() != 0))) ? 0 : 0 + dimension4;
        View view3 = this.f185122u2;
        if (view3 != null && view3.getVisibility() == 0) {
            ImageView imageView = this.f185123v2;
            if (imageView != null && imageView.getVisibility() == 0) {
                dimension5 += dimension4;
            }
            ImageView imageView2 = this.f185124w2;
            if (imageView2 != null && imageView2.getVisibility() == 0) {
                dimension5 += dimension4;
            }
            ImageView imageView3 = this.f185125x2;
            if (imageView3 != null && imageView3.getVisibility() == 0) {
                dimension5 += dimension4;
            }
        }
        ImageView imageView4 = this.f185114m2;
        if (imageView4 != null && imageView4.getVisibility() == 0) {
            dimension5 += (int) resources2.getDimension(R.dimen.dv);
        }
        WeImageView weImageView = this.f185115n2;
        if (weImageView != null && weImageView.getVisibility() == 0) {
            dimension5 += (int) resources2.getDimension(R.dimen.cs);
        }
        pg pgVarA = qg.a(com.tencent.mm.sdk.platformtools.a3.f181960a);
        System.nanoTime();
        iA0 = (oj.y() || oj.Q() || oj.A()) ? 1 : 0;
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        int i19 = pgVarA.f196354a;
        if (iA0 == 0 && i19 > (i16 = pgVarA.f196355b)) {
            i19 = i16;
        }
        int iMeasureText = (int) ((TextView) this.R1.findViewById(android.R.id.title)).getPaint().measureText(this.f186184h.toString());
        int iRound2 = Math.round(this.X2.floatValue());
        if (bool.booleanValue()) {
            float fB2 = js4.b.b(com.tencent.mm.sdk.platformtools.a3.f181960a);
            if (fB2 > 0.0f) {
                iRound2 = Math.round(iRound2 / fB2);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j(str, "[getNewTitleMaxWidth] fontSize:%s", Float.valueOf(fB2));
            }
        }
        int dimension6 = (int) resources2.getDimension(R.dimen.c4);
        Boolean bool2 = this.V2;
        if (bool2.booleanValue()) {
            dimension6 = ((int) resources2.getDimension(R.dimen.bx)) + iRound2;
        }
        TextView textView3 = this.f185116o2;
        if ((textView3 != null && textView3.getVisibility() == 0) || ((textView = this.f185121t2) != null && textView.getVisibility() == 0)) {
            dimension6 = (int) resources2.getDimension(R.dimen.c2);
            if (bool2.booleanValue()) {
                dimension6 = ((int) resources2.getDimension(R.dimen.bv)) + iRound2;
            }
        }
        return (((i19 - dimension6) - iMeasureText) - dimension5) - A0();
    }

    public final void M0(int i16) {
        if (i16 > 0) {
            g0(0);
            l0(((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke().E0(i16), com.tencent.mm.ui.tools.tb.b(this.f186180d, i16));
        } else {
            i0(8);
            h0(8);
            d0(8);
            g0(8);
        }
    }

    public final void N0(m00.q0 q0Var) throws JSONException {
        if (q0Var != null && q0Var.getView().getVisibility() == 0 && q0Var.getDropStat() == 2) {
            String str = this.f185098a2;
            com.tencent.mm.sdk.platformtools.m2.j(str, "handleDropAll: " + q0Var, null);
            b1(q0Var.getView(), 8);
            if ("find_friends_by_finder".equals(this.f186190q)) {
                z0(true);
                return;
            }
            if ("find_friends_by_look".equals(this.f186190q)) {
                z0(true);
                fc3.n0 n0Var = (fc3.n0) ((f60.x) bv4.n0.c(f60.x.class));
                n0Var.getClass();
                com.tencent.mm.plugin.finder.extension.reddot.ra raVarI0 = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke().I0("NewLife.Entrance");
                kr2 kr2VarG0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().G0("NewLife.Entrance");
                if (raVarI0 == null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewLifeReporter", "report render failed, invalid params, redDotCtrInfo is null.", null);
                    return;
                }
                HashSet hashSet = n0Var.f227756h;
                if (hashSet.contains(raVarI0.field_tipsId)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewLifeReporter", "reportExposeFailed, duplicated, path: NewLife.Entrance", null);
                    return;
                }
                String str2 = raVarI0.field_tipsId;
                if (str2 != null) {
                    hashSet.add(str2);
                }
                HashMap map = new HashMap();
                map.put("show_path", "NewLife.Entrance");
                map.put("tipsid", str2);
                n0Var.Ba("red_dot_render_failed", raVarI0, kr2VarG0, 99);
                return;
            }
            if ("find_friends_by_search".equals(this.f186190q)) {
                z0(true);
                vb0.a aVar = (vb0.a) ((sb0.a3) ((tb0.a1) bv4.n0.c(tb0.a1.class))).Fa();
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) aVar.f380741b;
                if (((String) concurrentHashMap.get("Search.Entrance")) != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearchRedDotReporter", "reportExposeFailed, duplicated, path: ".concat("Search.Entrance"), null);
                    return;
                }
                com.tencent.mm.plugin.finder.extension.reddot.ra raVarI02 = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke().I0("Search.Entrance");
                String str3 = raVarI02 != null ? raVarI02.field_tipsId : null;
                if (str3 != null) {
                    concurrentHashMap.put("Search.Entrance", str3);
                }
                HashMap map2 = new HashMap();
                map2.put("show_path", "Search.Entrance");
                aVar.a("red_dot_render_failed", null, null, map2);
                return;
            }
            String key = this.f186190q;
            ArrayList arrayList = b15.q.f11133i;
            kotlin.jvm.internal.o.g(key, "key");
            if (kotlin.jvm.internal.o.b(key, "find_friends_by_ting") || kotlin.jvm.internal.o.b(key, "find_friends_by_ting_play_state")) {
                z0(true);
                return;
            }
            if (this instanceof NewCardPackageTipPreference) {
                f96 f96Var = this.E2;
                String str4 = f96Var == null ? "" : f96Var.f398895e;
                String str5 = f96Var != null ? f96Var.f398907t : "";
                com.tencent.mm.sdk.platformtools.m2.j(str, "handleDropAll cardPackage title:%s, tipsId:%s", str4, str5);
                z0(true);
                ((nx.x0) ((ox.h2) bv4.n0.c(ox.h2.class))).aa("cardPackageExposeFail", 0, str5);
                return;
            }
            this.E2.f398895e = this.f185100b2.getString(R.string.esk);
            f96 f96Var2 = this.E2;
            f96Var2.f398898h = "";
            f96Var2.f398900m = "";
            X0(q0Var);
            d1(true, this.E2, this.B2, true, this.H2, this.I2, this.J2, this.D2);
        }
    }

    public void O0() {
        LinearLayout linearLayout;
        ViewGroup viewGroup;
        com.tencent.mm.sdk.platformtools.m2.j(this.f185098a2, "initContentLayoutParam mThirdLayoutContainer\uff1a" + this.Q2, null);
        View view = this.R1;
        if (view != null) {
            if (this.T2 == null && (viewGroup = (ViewGroup) view.findViewById(R.id.cgi)) != null) {
                this.T2 = (LinearLayout.LayoutParams) viewGroup.getLayoutParams();
            }
            if (this.U2 == null && this.T2 != null) {
                this.U2 = new LinearLayout.LayoutParams(-2, this.T2.height, 0.0f);
            }
            if (this.R2 == null && (linearLayout = this.P2) != null) {
                this.R2 = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
            }
            if (this.S2 == null) {
                this.S2 = new LinearLayout.LayoutParams(-1, -1, 0.0f);
            }
        }
    }

    public final boolean P0(int i16, lq2 lq2Var, boolean z16) {
        kr2 kr2Var;
        View view = this.O1;
        ViewGroup viewGroup = (ViewGroup) (view == null ? null : view.findViewById(android.R.id.widget_frame));
        O0();
        String str = this.f185098a2;
        if (viewGroup == null) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "[initWidgetFrame] fail,WidgetFrame has child!", null);
            return false;
        }
        this.f185102c2 = viewGroup;
        Context context = this.f186180d;
        if (i16 == 2 || i16 == 5 || i16 == 1 || i16 == 4 || i16 == 6 || i16 == 7 || i16 == 10 || i16 == 11 || i16 == 12 || i16 == 14 || i16 == 15) {
            if (viewGroup.getChildCount() != 1 || !"singleAvatar".equals(viewGroup.getChildAt(0).getTag())) {
                viewGroup.removeAllViews();
                View.inflate(context, R.layout.c0y, viewGroup).findViewById(R.id.fwo).setTag("singleAvatar");
            }
            this.f185104d2 = viewGroup.findViewById(R.id.ge6);
            this.f185106e2 = viewGroup.findViewById(R.id.geg);
            this.f185109h2 = (ImageView) viewGroup.findViewById(R.id.ge5);
            this.f185110i2 = (ImageView) viewGroup.findViewById(R.id.gex);
            this.f185113l2 = (ImageView) viewGroup.findViewById(R.id.m47);
            b0(8);
            this.f185118q2 = (ImageView) viewGroup.findViewById(R.id.m4e);
            this.f185116o2 = (TextView) viewGroup.findViewById(R.id.m4j);
            this.f185117p2 = (TextView) viewGroup.findViewById(R.id.i0j);
            this.f185114m2 = (ImageView) viewGroup.findViewById(R.id.kdj);
            this.f185115n2 = (WeImageView) viewGroup.findViewById(R.id.m4l);
            this.N2 = (RelativeLayout) viewGroup.findViewById(R.id.a9w);
            this.f185122u2 = viewGroup.findViewById(R.id.juj);
            this.f185123v2 = (ImageView) viewGroup.findViewById(R.id.gf0);
            this.f185126y2 = (ImageView) viewGroup.findViewById(R.id.m4d);
            this.f185124w2 = (ImageView) viewGroup.findViewById(R.id.gf1);
            this.f185125x2 = (ImageView) viewGroup.findViewById(R.id.gf2);
            this.f185127z2 = (m00.q0) viewGroup.findViewById(R.id.k9n);
            this.A2 = (m00.q0) viewGroup.findViewById(R.id.k9y);
            this.f185121t2 = (TextView) viewGroup.findViewById(R.id.g5b);
        } else if (i16 == 3) {
            viewGroup.removeAllViews();
            View viewInflate = View.inflate(context, R.layout.c0o, viewGroup);
            this.f185104d2 = viewInflate.findViewById(R.id.ge6);
            this.f185107f2 = viewInflate.findViewById(R.id.ge8);
            this.f185108g2 = viewInflate.findViewById(R.id.ge_);
            ArrayList arrayList = new ArrayList(3);
            this.f185119r2 = arrayList;
            arrayList.add(this.f185104d2);
            this.f185119r2.add(this.f185107f2);
            this.f185119r2.add(this.f185108g2);
            this.f185109h2 = (ImageView) viewInflate.findViewById(R.id.ge5);
            this.f185111j2 = (ImageView) viewInflate.findViewById(R.id.ge7);
            this.f185112k2 = (ImageView) viewInflate.findViewById(R.id.ge9);
            ArrayList arrayList2 = new ArrayList(3);
            this.f185120s2 = arrayList2;
            arrayList2.add(this.f185109h2);
            this.f185120s2.add(this.f185111j2);
            this.f185120s2.add(this.f185112k2);
            this.f185113l2 = (ImageView) viewInflate.findViewById(R.id.m47);
        } else {
            boolean z17 = this.C2;
            p42.h hVar = this.K2;
            if (!z17) {
                viewGroup.removeAllViews();
                if (hVar != null) {
                    p42.k kVar = (p42.k) hVar;
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.Renderer", "initDslView".concat(" resetDslRenderViewInfo"), null);
                    kVar.f324291c = null;
                    kVar.f324292d = null;
                    kVar.f324293e = null;
                    kVar.f324294f = null;
                }
            } else if (lq2Var != null) {
                p42.k kVar2 = (p42.k) hVar;
                List listA = kVar2.a(lq2Var);
                p42.e eVar = new p42.e(L0(d6.DSL), false, true);
                if (com.tencent.mm.plugin.finder.extension.reddot.j2.f99808b.contains(this.f186190q)) {
                    eVar.f324242d = p42.c.f324215d;
                }
                eVar.f324241c = H0() == "FinderLiveEntrance";
                TextView textView = (TextView) this.R1.findViewById(android.R.id.title);
                if (textView != null) {
                    this.Z2 = textView.getText();
                }
                boolean zC = kVar2.c(eVar, listA);
                if (viewGroup.getChildCount() == 1 && "dslTag".equals(viewGroup.getChildAt(0).getTag()) && !zC) {
                    com.tencent.mm.sdk.platformtools.m2.j(str, "reuse last view! isShouldUpdate:" + zC, null);
                } else {
                    viewGroup.removeAllViews();
                    String str2 = this.f186190q;
                    if (str2 != null) {
                        String str3 = (String) com.tencent.mm.plugin.finder.extension.reddot.j2.f99807a.get(str2);
                        if (str3 != null) {
                            com.tencent.mm.plugin.finder.extension.reddot.ra raVar = this.f185101b3;
                            if (raVar == null || !raVar.G0(str3) || (kr2Var = this.f185099a3) == null || !com.tencent.mm.sdk.platformtools.x8.m(kr2Var.f403377i, str3)) {
                                com.tencent.mm.plugin.finder.extension.reddot.ra raVarI0 = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke().I0(str3);
                                if (raVarI0 != null) {
                                    eVar.f324243e = raVarI0;
                                    eVar.f324244f = raVarI0.P0(str3);
                                } else {
                                    com.tencent.mm.sdk.platformtools.m2.j(str, "fillDslRenderCtrlInfo key=%s but ctrlInfo is null!", str2);
                                }
                            } else {
                                eVar.f324243e = this.f185101b3;
                                eVar.f324244f = this.f185099a3;
                            }
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.j(str, "fillDslRenderCtrlInfo key=%s but path is null!", str2);
                        }
                    }
                    ViewGroup viewGroupD = kVar2.d(this.Z2, eVar, listA, lq2Var, new c6(this, z16));
                    if (viewGroupD.getParent() != null && (viewGroupD.getParent() instanceof ViewGroup)) {
                        ((ViewGroup) viewGroupD.getParent()).removeView(viewGroupD);
                    }
                    viewGroup.addView(viewGroupD);
                    com.tencent.mm.sdk.platformtools.m2.j(str, "dslView shown:%s", Boolean.valueOf(viewGroupD.isShown()));
                }
                z0(false);
                String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                if (vs4.c.a()) {
                    int childCount = viewGroup.getChildCount();
                    for (int i17 = 0; i17 < childCount; i17++) {
                        View childAt = viewGroup.getChildAt(i17);
                        Object[] objArr = new Object[4];
                        objArr[0] = childAt;
                        objArr[1] = Boolean.valueOf(childAt.getVisibility() == 0);
                        objArr[2] = Integer.valueOf(childAt.getWidth());
                        objArr[3] = Integer.valueOf(childAt.getHeight());
                        com.tencent.mm.sdk.platformtools.m2.j(str, "view %s,visible:%s,size:%s*%s", objArr);
                    }
                }
            }
        }
        return true;
    }

    public final boolean Q0(f96 f96Var) {
        if (f96Var != null) {
            return (TextUtils.isEmpty(f96Var.f398898h) && TextUtils.isEmpty(f96Var.f398900m)) ? false : true;
        }
        return false;
    }

    public final boolean R0(f96 f96Var) {
        return TextUtils.isEmpty(f96Var.f398895e) && TextUtils.isEmpty(f96Var.f398898h) && TextUtils.isEmpty(f96Var.f398900m);
    }

    public final boolean S0() {
        String strF = com.tencent.mm.sdk.platformtools.k2.f(com.tencent.mm.sdk.platformtools.a3.f181960a);
        ((dz0.a7) ((m00.k0) bv4.n0.c(m00.k0.class))).getClass();
        int iIntValue = ((Number) ((o32.g) ((oh5.n) a20.f119032g2).getValue()).p()).intValue();
        com.tencent.mm.sdk.platformtools.m2.j(this.f185098a2, "isZh language:" + strF + " testValue:" + iIntValue, null);
        return (!TextUtils.isEmpty(strF) && strF.startsWith("zh")) || iIntValue == 1;
    }

    public void T0(int i16) {
        RelativeLayout relativeLayout;
        kr2 kr2Var;
        String strH0 = H0();
        kr2 kr2VarG0 = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke().G0(strH0);
        com.tencent.mm.plugin.finder.extension.reddot.ra raVarI0 = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke().I0(strH0);
        if (LauncherUI.getCurrentTabIndex() == 2 && (relativeLayout = this.Q2) != null && relativeLayout.getVisibility() == 0) {
            Context context = this.f186180d;
            if ((context instanceof LauncherUI) && ((LauncherUI) context).getLifecycle().b().a(androidx.lifecycle.n.RESUMED) && (kr2Var = this.f185099a3) != kr2VarG0 && kr2Var != null) {
                com.tencent.mm.sdk.platformtools.m2.j(this.f185098a2, "onChangeRedDotInfo", null);
                this.f185103c3 = this.f185099a3;
                this.f185105d3 = this.f185101b3;
                this.f185099a3 = kr2VarG0;
                this.f185101b3 = raVarI0;
                lq1.z zVar = (lq1.z) bv4.n0.c(lq1.z.class);
                final RelativeLayout relativeLayout2 = this.Q2;
                final qr1.e eVar = (qr1.e) zVar;
                eVar.getClass();
                if (relativeLayout2 != null) {
                    final boolean z16 = false;
                    zr1.i.a(new Runnable() { // from class: qr1.e$$o
                        @Override // java.lang.Runnable
                        public final void run() {
                            final e eVar2 = eVar;
                            final View view = relativeLayout2;
                            long jGa = eVar2.ga(view);
                            boolean z17 = z16;
                            if (jGa <= 0) {
                                bs1.a aVar = eVar2.f339251f;
                                boolean zContains = aVar.contains(view);
                                if (zContains && !z17) {
                                    eVar2.Na(view, 0);
                                    aVar.e(view);
                                    return;
                                } else {
                                    if (zContains || !z17) {
                                        return;
                                    }
                                    zr1.i.c(new Runnable() { // from class: qr1.e$$d
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            eVar2.Ma(view, 0);
                                        }
                                    });
                                    aVar.add(view);
                                    return;
                                }
                            }
                            bs1.a aVar2 = eVar2.f339258p;
                            boolean zContains2 = aVar2.contains(view);
                            if (zContains2 && !z17) {
                                eVar2.Na(view, 0);
                                aVar2.e(view);
                            } else if (!zContains2 && z17) {
                                zr1.i.c(new Runnable() { // from class: qr1.e$$e
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        eVar2.Ma(view, 0);
                                    }
                                });
                                aVar2.add(view);
                            }
                            if (view == null) {
                                return;
                            }
                            ((WeakHashMap) eVar2.f339259q).remove(view);
                        }
                    });
                }
                lq1.z zVar2 = (lq1.z) bv4.n0.c(lq1.z.class);
                final RelativeLayout relativeLayout3 = this.Q2;
                final qr1.e eVar2 = (qr1.e) zVar2;
                eVar2.getClass();
                if (relativeLayout3 == null) {
                    return;
                }
                final boolean z17 = true;
                zr1.i.a(new Runnable() { // from class: qr1.e$$o
                    @Override // java.lang.Runnable
                    public final void run() {
                        final e eVar22 = eVar2;
                        final View view = relativeLayout3;
                        long jGa = eVar22.ga(view);
                        boolean z172 = z17;
                        if (jGa <= 0) {
                            bs1.a aVar = eVar22.f339251f;
                            boolean zContains = aVar.contains(view);
                            if (zContains && !z172) {
                                eVar22.Na(view, 0);
                                aVar.e(view);
                                return;
                            } else {
                                if (zContains || !z172) {
                                    return;
                                }
                                zr1.i.c(new Runnable() { // from class: qr1.e$$d
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        eVar22.Ma(view, 0);
                                    }
                                });
                                aVar.add(view);
                                return;
                            }
                        }
                        bs1.a aVar2 = eVar22.f339258p;
                        boolean zContains2 = aVar2.contains(view);
                        if (zContains2 && !z172) {
                            eVar22.Na(view, 0);
                            aVar2.e(view);
                        } else if (!zContains2 && z172) {
                            zr1.i.c(new Runnable() { // from class: qr1.e$$e
                                @Override // java.lang.Runnable
                                public final void run() {
                                    eVar22.Ma(view, 0);
                                }
                            });
                            aVar2.add(view);
                        }
                        if (view == null) {
                            return;
                        }
                        ((WeakHashMap) eVar22.f339259q).remove(view);
                    }
                });
                return;
            }
        }
        this.f185099a3 = kr2VarG0;
        this.f185101b3 = raVarI0;
    }

    public final void U0(View view, final String str, String str2) {
        com.tencent.mm.plugin.finder.extension.reddot.ra raVarI0 = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke().I0(str);
        if (raVarI0 != null) {
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Fe(view, raVarI0.field_tipsId);
        }
        kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar.pe(view, str2);
        ((kq1.a) aVar.ae(view, 128, 27166)).da(view, new tq1.a() { // from class: com.tencent.mm.ui.FinderIconViewTipPreference$$a
            @Override // tq1.a
            public final Map b(String str3) {
                kr2 kr2Var;
                com.tencent.mm.plugin.finder.extension.reddot.ra raVarI02;
                String str4;
                String str5;
                String str6;
                String string;
                l70 l70Var;
                FinderIconViewTipPreference finderIconViewTipPreference = this.f185128a;
                finderIconViewTipPreference.getClass();
                String str7 = str;
                Integer numValueOf = null;
                if (str7.equals("FinderMentionEntrance")) {
                    kr2Var = null;
                    raVarI02 = null;
                } else {
                    kr2Var = finderIconViewTipPreference.f185103c3;
                    if (kr2Var == null || (raVarI02 = finderIconViewTipPreference.f185105d3) == null) {
                        kr2Var = finderIconViewTipPreference.f185099a3;
                        raVarI02 = finderIconViewTipPreference.f185101b3;
                    }
                    finderIconViewTipPreference.f185103c3 = null;
                    finderIconViewTipPreference.f185105d3 = null;
                }
                if (kr2Var == null || raVarI02 == null) {
                    kr2 kr2VarG0 = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke().G0(str7);
                    raVarI02 = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke().I0(str7);
                    kr2Var = kr2VarG0;
                }
                String str8 = finderIconViewTipPreference.f185098a2;
                if (kr2Var == null) {
                    com.tencent.mm.sdk.platformtools.m2.e(str8, "no showInfo %s", str7);
                    return null;
                }
                if (raVarI02 == null) {
                    com.tencent.mm.sdk.platformtools.m2.e(str8, "no ctrInfo %s", str7);
                    return null;
                }
                int i16 = (kr2Var.f403372d != 999 || (l70Var = kr2Var.B) == null || l70Var.f403811d == null) ? 0 : finderIconViewTipPreference.E0().f329471a.f404737d;
                pp2.i9 i9Var = (pp2.i9) bv4.n0.c(pp2.i9.class);
                pp2.h9 h9VarE0 = finderIconViewTipPreference.E0();
                ((dz0.a8) i9Var).getClass();
                fk2.q2 q2Var = fk2.q2.f230565a;
                HashMap map = new HashMap();
                map.put("reddot_show_info_type", Integer.valueOf(kr2Var.f403372d));
                map.put("reddot_showinfo_count_num", Long.valueOf(kr2Var.f403373e));
                String strA = q2Var.a(kr2Var, h9VarE0, null);
                String str9 = "";
                if (strA == null) {
                    strA = "";
                }
                map.put("reddot_showinfo_title", strA);
                map.put("reddot_count_num_detail", q2Var.b(raVarI02, kr2Var));
                map.put("showtitle_completetype", Integer.valueOf(i16));
                q10 q10Var = kr2Var.f403382q;
                map.put("expose_order", Integer.valueOf(q10Var != null ? q10Var.f407905d : 0));
                map.put("reddot_ctrltype", Long.valueOf(raVarI02.field_ctrInfo.f404135e));
                String field_tipsId = raVarI02.field_tipsId;
                kotlin.jvm.internal.o.f(field_tipsId, "field_tipsId");
                map.put("reddot_tipsid", field_tipsId);
                String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
                if (strYa == null) {
                    strYa = "";
                }
                map.put("behaviour_session_id", strYa);
                nz.r rVar = (nz.r) bv4.n0.c(nz.r.class);
                long j16 = raVarI02.c1().getLong(0);
                ((mz.m) rVar).getClass();
                String strS = fx1.b.s(j16);
                kotlin.jvm.internal.o.f(strS, "long2UnsignedString(...)");
                map.put("feed_id", strS);
                String str10 = kr2Var.f403377i;
                if (str10 == null) {
                    str10 = "";
                }
                map.put("reddot_path", str10);
                Object[] objArr = new Object[1];
                FinderTipsShowEntranceExtInfo finderTipsShowEntranceExtInfo = raVarI02.field_tipsShowEntranceExtInfo;
                objArr[0] = (finderTipsShowEntranceExtInfo == null || (string = finderTipsShowEntranceExtInfo.getString(5)) == null) ? null : Integer.valueOf(string.length());
                com.tencent.mm.sdk.platformtools.m2.j("FinderRedDotReporter", "old ext %d", objArr);
                Object[] objArr2 = new Object[1];
                lk2 lk2Var = raVarI02.field_ctrInfo;
                if (lk2Var != null && (str6 = lk2Var.f404147t) != null) {
                    numValueOf = Integer.valueOf(str6.length());
                }
                objArr2[0] = numValueOf;
                com.tencent.mm.sdk.platformtools.m2.j("FinderRedDotReporter", "new ext %d", objArr2);
                lk2 lk2Var2 = raVarI02.field_ctrInfo;
                if (lk2Var2 == null || (str4 = lk2Var2.f404147t) == null) {
                    str4 = "";
                }
                map.put("reddot_report_exinfo", str4);
                lk2 lk2Var3 = raVarI02.field_ctrInfo;
                if (lk2Var3 != null && (str5 = lk2Var3.f404151x) != null) {
                    str9 = str5;
                }
                map.put("reddot_tipsuuid", str9);
                return map;
            }
        });
    }

    public final void V0(f96 f96Var, int i16) {
        for (int size = f96Var.f398897g.size(); size > i16; size--) {
            f96Var.f398897g.removeLast();
        }
    }

    public boolean W0(String str) {
        com.tencent.mm.plugin.finder.extension.reddot.ra ctrlInfo;
        p42.h hVar = this.K2;
        if (hVar != null) {
            p42.k kVar = (p42.k) hVar;
            RenderView renderView = kVar.f324292d;
            if (kotlin.jvm.internal.o.b((renderView == null || (ctrlInfo = renderView.getCtrlInfo()) == null) ? null : ctrlInfo.field_tips_uuid, str)) {
                String source = "resetDslRenderInfo " + str;
                kotlin.jvm.internal.o.g(source, "source");
                com.tencent.mm.sdk.platformtools.m2.j("Finder.Renderer", source.concat(" resetDslRenderViewInfo"), null);
                kVar.f324291c = null;
                kVar.f324292d = null;
                kVar.f324293e = null;
                kVar.f324294f = null;
                return true;
            }
        }
        return false;
    }

    public final void X0(m00.q0 q0Var) {
        if (q0Var == null || q0Var.getView().getVisibility() != 0) {
            return;
        }
        q0Var.setDropStat(0);
    }

    public final void Z0(f96 f96Var, boolean z16, boolean z17) throws JSONException, Resources.NotFoundException {
        m00.q0 q0Var;
        int i16;
        int color;
        if (z17) {
            b1(this.f185115n2, 0);
        } else {
            b1(this.f185115n2, 8);
        }
        if (R0(f96Var)) {
            b1(this.f185116o2, 8);
            b1(this.f185117p2, 8);
            b1(this.f185127z2.getView(), 8);
            b1(this.A2.getView(), 8);
            return;
        }
        if (z16) {
            b1(this.f185117p2, 8);
            b1(this.f185127z2.getView(), 8);
        } else {
            b1(this.f185116o2, 8);
            b1(this.A2.getView(), 8);
        }
        boolean z18 = f96Var.f398902o;
        m00.q0 q0Var2 = this.f185127z2;
        m00.q0 q0Var3 = this.A2;
        if (!z16) {
            q0Var3 = q0Var2;
            q0Var2 = q0Var3;
        }
        TextView textView = null;
        com.tencent.mm.sdk.platformtools.m2.j(this.f185098a2, "setNewTitleView: isZh" + S0(), null);
        if (z16) {
            ViewGroup.LayoutParams layoutParams = this.f185116o2.getLayoutParams();
            if (layoutParams.width != -2) {
                layoutParams.width = -2;
                this.f185116o2.setLayoutParams(layoutParams);
            }
            textView = this.f185116o2;
        } else if (S0()) {
            View view = this.f185117p2;
            if (view != null) {
                b1(view, 8);
            }
        } else {
            textView = this.f185117p2;
        }
        if (R0(f96Var)) {
            b1(textView, 8);
            b1(this.f185127z2.getView(), 8);
            b1(this.A2.getView(), 8);
        } else if (textView != null) {
            b1(textView, 0);
            b1(this.f185127z2.getView(), 8);
            b1(this.A2.getView(), 8);
            textView.setText(f96Var.f398895e);
        } else {
            b1(q0Var2.getView(), 8);
            b1(q0Var3.getView(), 0);
            String str = f96Var.f398899i;
            if (oj.C()) {
                str = f96Var.f398901n;
            }
            String str2 = f96Var.f398905r;
            if (oj.C()) {
                str2 = f96Var.f398906s;
            }
            if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                str2 = str;
            }
            int iC0 = C0(str);
            int iC02 = C0(str2);
            if (z18) {
                i16 = iC0;
                color = iC02;
            } else {
                Context context = this.f185100b2;
                int color2 = context.getResources().getColor(R.color.FG_1);
                color = context.getResources().getColor(R.color.FG_1);
                i16 = color2;
            }
            if (f96Var.f398895e == null) {
                f96Var.f398895e = "";
            }
            if (f96Var.f398898h == null) {
                f96Var.f398898h = "";
            }
            if (f96Var.f398900m == null) {
                f96Var.f398900m = "";
            }
            ((FinderRedDotTextView) q0Var3).m(L0(d6.ORIGINAL), f96Var.f398895e, f96Var.f398898h, R.dimen.ja, i16, color, f96Var.f398900m, true);
        }
        m00.q0 q0Var4 = this.f185127z2;
        if ((q0Var4 != null && q0Var4.getView().getVisibility() == 0 && this.f185127z2.getDropStat() == 1) || ((q0Var = this.A2) != null && q0Var.getView().getVisibility() == 0 && this.A2.getDropStat() == 1 && Q0(f96Var))) {
            f96Var.f398898h = "";
            f96Var.f398900m = "";
            X0(this.f185127z2);
            X0(this.A2);
            d1(this.C2, f96Var, this.B2, true, this.H2, this.I2, this.J2, this.D2);
        }
        if (z16) {
            N0(this.A2);
        } else {
            N0(this.f185127z2);
        }
    }

    public final void a1(int i16) {
        if (i16 != this.B2) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            if (vs4.c.a()) {
                com.tencent.mm.sdk.platformtools.m2.o(this.f185098a2, "style from %s to %s", Integer.valueOf(this.B2), Integer.valueOf(i16));
            }
        }
        this.B2 = i16;
    }

    public void b1(View view, int i16) {
        if (view != null && view.getVisibility() != i16) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/FinderIconViewTipPreference", "setViewVisibility", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/FinderIconViewTipPreference", "setViewVisibility", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            if (vs4.c.a()) {
                Object[] objArr = new Object[2];
                objArr[0] = view;
                objArr[1] = Boolean.valueOf(i16 == 0);
                com.tencent.mm.sdk.platformtools.m2.j(this.f185098a2, "%s visibility=%s", objArr);
            }
        }
        if (view != null && view == this.f185102c2 && i16 == 8) {
            z0(true);
        }
    }

    public void c1(boolean z16, boolean z17, kr2 kr2Var, int i16, int i17) {
        lq2 lq2Var;
        String str = this.f185098a2;
        if (kr2Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e(str, "[showDslView] fail,show info is null!", null);
            return;
        }
        if (kr2Var.B == null) {
            com.tencent.mm.sdk.platformtools.m2.e(str, "[showDslView] fail,show info 's dslRender is null!", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "[showDslView] show=%s, infoPath=%s, redDotCount:%s", Boolean.valueOf(z16), kr2Var.f403377i, Integer.valueOf(i17));
        this.C2 = z16;
        this.L2 = kr2Var;
        a1(i16);
        if (!oj.C() || (lq2Var = kr2Var.B.f403812e) == null || lq2Var.f404318d.size() <= 0) {
            this.M2 = kr2Var.B.f403811d;
        } else {
            this.M2 = kr2Var.B.f403812e;
        }
        this.D2 = i17;
        if (P0(i16, this.M2, z17)) {
            M0(i17);
        } else {
            com.tencent.mm.sdk.platformtools.m2.s(str, "showDslView return for initWidgetFrame", null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:333:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:489:0x05de  */
    /* JADX WARN: Removed duplicated region for block: B:490:0x05e0  */
    /* JADX WARN: Removed duplicated region for block: B:515:0x06a4  */
    /* JADX WARN: Removed duplicated region for block: B:520:0x06b2  */
    /* JADX WARN: Removed duplicated region for block: B:523:0x06b7  */
    /* JADX WARN: Removed duplicated region for block: B:526:0x06ce  */
    /* JADX WARN: Removed duplicated region for block: B:527:0x06d0  */
    /* JADX WARN: Removed duplicated region for block: B:529:0x06d3  */
    /* JADX WARN: Removed duplicated region for block: B:566:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d1(boolean r29, wq4.f96 r30, int r31, boolean r32, boolean r33, boolean r34, boolean r35, int r36) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1916
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.FinderIconViewTipPreference.d1(boolean, wq4.f96, int, boolean, boolean, boolean, boolean, int):void");
    }

    @Override // com.tencent.mm.plugin.newtips.NormalIconNewTipPreference, com.tencent.mm.plugin.newtips.model.a
    public boolean i(boolean z16) {
        if (z16) {
            B0();
        } else {
            z0(true);
        }
        a1(8);
        super.i(z16);
        return true;
    }

    @Override // com.tencent.mm.plugin.newtips.NormalIconNewTipPreference, com.tencent.mm.plugin.newtips.model.a
    public boolean k(boolean z16, f96 f96Var) {
        B0();
        com.tencent.mm.sdk.platformtools.m2.j(this.f185098a2, "showCounter() show:%s", Boolean.valueOf(z16));
        if (z16) {
            g0(0);
            l0(((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke().E0(f96Var.f398894d), com.tencent.mm.ui.tools.tb.b(this.f186180d, f96Var.f398894d));
        } else {
            i0(8);
            h0(8);
            d0(8);
            g0(8);
        }
        this.C2 = z16;
        a1(9);
        this.E2 = f96Var;
        o0();
        return true;
    }

    @Override // com.tencent.mm.plugin.newtips.NormalIconNewTipPreference, com.tencent.mm.plugin.newtips.model.a
    public boolean m(boolean z16, f96 f96Var) {
        B0();
        a1(8);
        super.m(z16, f96Var);
        return true;
    }

    @Override // com.tencent.mm.plugin.newtips.NormalIconNewTipPreference, com.tencent.mm.plugin.newtips.model.a
    public boolean o(boolean z16) {
        B0();
        a1(8);
        if (z16) {
            i0(4);
        }
        super.o(z16);
        return true;
    }

    public final void t0(boolean z16, f96 f96Var, boolean z17, boolean z18, boolean z19, boolean z26) throws JSONException {
        i0(8);
        h0(8);
        d0(8);
        g0(8);
        b1(this.f185121t2, 8);
        k0(false);
        if (z16) {
            u0(f96Var, true, z17, z18, z19, z26);
        } else {
            b1(this.f185102c2, 8);
        }
        o0();
    }

    public final void u0(f96 f96Var, boolean z16, boolean z17, boolean z18, boolean z19, boolean z26) throws JSONException {
        int i16;
        m00.q0 q0Var;
        int i17;
        boolean z27 = true;
        if (z16) {
            TextView textView = this.f185117p2;
            if (textView != null) {
                textView.setMaxLines(2);
                pg pgVarA = qg.a(com.tencent.mm.sdk.platformtools.a3.f181960a);
                System.nanoTime();
                boolean z28 = oj.y() || oj.Q() || oj.A();
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                int i18 = pgVarA.f196354a;
                if (!z28 && i18 > (i17 = pgVarA.f196355b)) {
                    i18 = i17;
                }
                this.f185117p2.setMaxWidth((int) (i18 * 0.4d));
            }
        } else {
            this.f185117p2.setMaxLines(1);
            pg pgVarA2 = qg.a(com.tencent.mm.sdk.platformtools.a3.f181960a);
            System.nanoTime();
            boolean z29 = oj.y() || oj.Q() || oj.A();
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            int i19 = pgVarA2.f196354a;
            if (!z29 && i19 > (i16 = pgVarA2.f196355b)) {
                i19 = i16;
            }
            this.f185117p2.setMaxWidth(i19);
        }
        b1(this.f185117p2, 8);
        if (z26) {
            b1(this.f185127z2.getView(), 8);
            b1(this.A2.getView(), 0);
        } else {
            b1(this.f185127z2.getView(), 0);
            b1(this.A2.getView(), 8);
        }
        b1(this.f185114m2, 8);
        b1(this.f185116o2, 8);
        b1(this.f185115n2, 8);
        if (!z19) {
            b1(this.N2, 8);
            b1(this.f185122u2, 8);
        }
        b1(this.f185121t2, 8);
        m00.q0 q0Var2 = this.f185127z2;
        if (z26) {
            q0Var2 = this.A2;
        }
        String str3 = f96Var.f398905r;
        if (oj.C()) {
            str3 = f96Var.f398906s;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
            str3 = f96Var.f398899i;
        }
        int iC0 = C0(str3);
        if (q0Var2 != null) {
            boolean zIsEmpty = TextUtils.isEmpty(f96Var.f398898h);
            d6 d6Var = d6.ORIGINAL;
            if (zIsEmpty && TextUtils.isEmpty(f96Var.f398900m)) {
                if (z17) {
                    b1(this.f185114m2, 0);
                }
                if (z18) {
                    View view = this.f185122u2;
                    if (view == null || view.getVisibility() != 0) {
                        b1(this.f185118q2, 0);
                    } else {
                        b1(this.f185126y2, 0);
                    }
                }
                FinderRedDotTextView finderRedDotTextView = (FinderRedDotTextView) q0Var2;
                finderRedDotTextView.m(L0(d6Var), f96Var.f398895e, "", R.dimen.ja, C0(f96Var.f398899i), iC0, "", !z26);
                N0(finderRedDotTextView);
                return;
            }
            FinderRedDotTextView finderRedDotTextView2 = (FinderRedDotTextView) q0Var2;
            finderRedDotTextView2.m(L0(d6Var), f96Var.f398895e, f96Var.f398898h, R.dimen.ja, C0(f96Var.f398899i), iC0, f96Var.f398900m, !z26);
            if (finderRedDotTextView2.getDropStat() == 1 && Q0(f96Var)) {
                f96Var.f398898h = "";
                f96Var.f398900m = "";
                q0Var = finderRedDotTextView2;
                u0(f96Var, z16, !z19, this.G2, z19, z26);
            } else {
                q0Var = finderRedDotTextView2;
                N0(q0Var);
                z27 = false;
            }
            com.tencent.mm.sdk.platformtools.m2.j(this.f185098a2, "getDropStat:" + D0() + " checkResult:" + z27, null);
            if (z27) {
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) q0Var.getView().getLayoutParams();
            marginLayoutParams.setMarginEnd(0);
            q0Var.getView().setLayoutParams(marginLayoutParams);
        }
    }

    public final void v0(boolean z16, f96 f96Var, boolean z17, boolean z18, boolean z19, Boolean bool, Boolean bool2, boolean z26) throws JSONException, Resources.NotFoundException {
        i0(8);
        h0(8);
        d0(8);
        g0(8);
        k0(false);
        b1(this.f185115n2, 8);
        b1(this.f185122u2, 8);
        if (z16) {
            boolean zBooleanValue = bool.booleanValue();
            if (this.f185109h2 != null && this.f185104d2 != null) {
                b1(this.N2, 0);
                b1(this.f185114m2, 8);
                if (z17) {
                    ViewGroup.LayoutParams layoutParams = this.f185109h2.getLayoutParams();
                    if (bool2.booleanValue()) {
                        int dimension = (int) this.f185109h2.getContext().getResources().getDimension(R.dimen.y4);
                        layoutParams.width = dimension;
                        layoutParams.height = dimension;
                        int dimensionPixelOffset = this.f185109h2.getContext().getResources().getDimensionPixelOffset(R.dimen.bl);
                        this.f185109h2.setPadding(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
                        ViewGroup.LayoutParams layoutParams2 = this.f185104d2.getLayoutParams();
                        if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
                            ((RelativeLayout.LayoutParams) layoutParams2).rightMargin = this.f185109h2.getContext().getResources().getDimensionPixelOffset(R.dimen.xd) + 1;
                        }
                        TextView textView = this.f185117p2;
                        if (textView != null) {
                            ViewGroup.LayoutParams layoutParams3 = textView.getLayoutParams();
                            if (layoutParams3 instanceof LinearLayout.LayoutParams) {
                                ((LinearLayout.LayoutParams) layoutParams3).rightMargin = this.f185109h2.getContext().getResources().getDimensionPixelOffset(R.dimen.bl) + this.f185109h2.getContext().getResources().getDimensionPixelOffset(R.dimen.xd) + 1;
                            }
                        }
                        this.f185109h2.setBackground(this.f185109h2.getContext().getResources().getDrawable(R.drawable.v5));
                    } else {
                        int dimension2 = (int) this.f185109h2.getContext().getResources().getDimension(R.dimen.d7);
                        layoutParams.width = dimension2;
                        layoutParams.height = dimension2;
                        this.f185109h2.setPadding(0, 0, 0, 0);
                        ViewGroup.LayoutParams layoutParams4 = this.f185104d2.getLayoutParams();
                        if (layoutParams4 instanceof RelativeLayout.LayoutParams) {
                            ((RelativeLayout.LayoutParams) layoutParams4).rightMargin = this.f185109h2.getContext().getResources().getDimensionPixelOffset(R.dimen.bl) + 1;
                        }
                        TextView textView2 = this.f185117p2;
                        if (textView2 != null) {
                            ViewGroup.LayoutParams layoutParams5 = textView2.getLayoutParams();
                            if (layoutParams5 instanceof LinearLayout.LayoutParams) {
                                ((LinearLayout.LayoutParams) layoutParams5).rightMargin = this.f185109h2.getContext().getResources().getDimensionPixelOffset(R.dimen.dv);
                            }
                        }
                        this.f185109h2.setBackground(null);
                    }
                    this.f185109h2.setLayoutParams(layoutParams);
                } else {
                    ViewGroup.LayoutParams layoutParams6 = this.f185109h2.getLayoutParams();
                    int dimension3 = (int) this.f185109h2.getContext().getResources().getDimension(R.dimen.cs);
                    layoutParams6.width = dimension3;
                    layoutParams6.height = dimension3;
                    this.f185109h2.setLayoutParams(layoutParams6);
                }
                boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(f96Var.f398896f);
                String str = this.f185098a2;
                if (zK0) {
                    try {
                        this.f185109h2.setImageBitmap(com.tencent.mm.sdk.platformtools.j.c(this.f185100b2.getAssets().open("avatar/default_nor_avatar.png"), is4.a.g(null)));
                    } catch (IOException e16) {
                        com.tencent.mm.sdk.platformtools.m2.s(str, "[bindSingleAvatarTask] e:" + e16.toString(), null);
                    }
                    com.tencent.mm.sdk.platformtools.m2.s(str, "[bindSingleAvatarTask] tipsInfo.url is null.", null);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j(str, "[bindSingleAvatarTask] load=%s isBigAvatar=%s isWithRedDot=%s", f96Var.f398896f, Boolean.valueOf(z17), Boolean.valueOf(z18));
                    ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                    ImageView view = this.f185109h2;
                    String url = f96Var.f398896f;
                    f40 f40Var = f40.W;
                    kotlin.jvm.internal.o.g(view, "view");
                    kotlin.jvm.internal.o.g(url, "url");
                    oe2.p1 p1Var = oe2.p1.f319052a;
                    p1Var.a().c(new oe2.w(url, f40Var), view, p1Var.h(oe2.o1.f319029h));
                    this.f185109h2.setVisibility(0);
                }
                b1(this.f185104d2, 0);
                b1(this.f185106e2, 8);
                b1(this.f185110i2, 8);
                b1(this.f185118q2, 8);
                b1(this.f185102c2, 0);
                if (z18) {
                    b1(this.f185113l2, 0);
                    if (!zBooleanValue) {
                        ViewGroup.LayoutParams layoutParams7 = this.f185113l2.getLayoutParams();
                        layoutParams7.width = -2;
                        layoutParams7.height = -2;
                        this.f185113l2.setLayoutParams(layoutParams7);
                        this.f185113l2.setImageResource(R.drawable.b8i);
                    } else if (bool2.booleanValue()) {
                        this.f185113l2.setVisibility(8);
                    } else {
                        ViewGroup.LayoutParams layoutParams8 = this.f185113l2.getLayoutParams();
                        int iA = (int) (s65.x.a(this.f185113l2.getContext(), 11.1f) * is4.a.q(this.f186180d));
                        layoutParams8.width = iA;
                        layoutParams8.height = iA;
                        this.f185113l2.setLayoutParams(layoutParams8);
                        this.f185113l2.setImageResource(R.raw.finder_live_icon);
                    }
                } else {
                    b1(this.f185113l2, 8);
                }
                int i16 = f96Var.f398904q;
                boolean z27 = i16 == 2;
                boolean z28 = i16 == 1;
                if (z27) {
                    b1(this.f185113l2, 0);
                }
                if (z28) {
                    b1(this.f185113l2, 8);
                }
                Z0(f96Var, z19, z26);
            }
        } else {
            b1(this.f185102c2, 8);
        }
        o0();
    }

    public final void w0(boolean z16, f96 f96Var, boolean z17, boolean z18, boolean z19, boolean z26, boolean z27) throws JSONException, Resources.NotFoundException {
        e96 e96Var;
        i0(8);
        h0(8);
        d0(8);
        g0(8);
        k0(false);
        b1(this.f185115n2, 8);
        b1(this.f185121t2, 8);
        b1(this.f185122u2, 8);
        if (!z16) {
            b1(this.f185102c2, 8);
        } else if (this.f185110i2 != null && this.f185106e2 != null) {
            b1(this.N2, 0);
            b1(this.f185114m2, 8);
            Boolean boolValueOf = Boolean.valueOf(f96Var.f398910w == 29 && (e96Var = f96Var.f398911x) != null && e96Var.f398059d > 0 && e96Var.f398060e > 0);
            if (boolValueOf.booleanValue()) {
                ViewGroup.LayoutParams layoutParams = this.f185110i2.getLayoutParams();
                layoutParams.width = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, f96Var.f398911x.f398059d);
                layoutParams.height = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, f96Var.f398911x.f398060e);
                this.f185110i2.setLayoutParams(layoutParams);
            } else if (z17) {
                ViewGroup.LayoutParams layoutParams2 = this.f185110i2.getLayoutParams();
                int dimension = (int) this.f185110i2.getContext().getResources().getDimension(R.dimen.d7);
                layoutParams2.width = dimension;
                layoutParams2.height = dimension;
                this.f185110i2.setLayoutParams(layoutParams2);
            } else {
                ViewGroup.LayoutParams layoutParams3 = this.f185110i2.getLayoutParams();
                int dimension2 = (int) this.f185110i2.getContext().getResources().getDimension(R.dimen.cs);
                layoutParams3.width = dimension2;
                layoutParams3.height = dimension2;
                this.f185110i2.setLayoutParams(layoutParams3);
            }
            boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(f96Var.f398896f);
            String str = this.f185098a2;
            if (zK0) {
                try {
                    this.f185110i2.setImageBitmap(com.tencent.mm.sdk.platformtools.j.c(this.f185100b2.getAssets().open("avatar/default_nor_avatar.png"), is4.a.g(null)));
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.s(str, "[bindSingleSquareAvatarTask] e:" + e16.toString(), null);
                }
                com.tencent.mm.sdk.platformtools.m2.s(str, "[bindSingleSquareAvatarTask] tipsInfo.url is null.", null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j(str, "[bindSingleSquareAvatarTask] load=%s isBigAvatar=%s isCustomIcon=%s isWithRedDot=%s", f96Var.f398896f, Boolean.valueOf(z17), boolValueOf, Boolean.valueOf(z18));
                boolean zBooleanValue = boolValueOf.booleanValue();
                oe2.p1 p1Var = oe2.p1.f319052a;
                if (zBooleanValue) {
                    fj0.d dVarE = p1Var.e();
                    ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                    dVarE.c(new oe2.w(f96Var.f398896f, f40.V), this.f185110i2, p1Var.h(oe2.o1.f319033o));
                } else {
                    fj0.d dVarL = p1Var.l();
                    ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                    dVarL.c(new oe2.w(f96Var.f398896f, f40.W), this.f185110i2, p1Var.h(oe2.o1.f319033o));
                }
            }
            b1(this.f185104d2, 8);
            b1(this.f185106e2, 0);
            b1(this.f185110i2, 0);
            b1(this.f185113l2, 8);
            b1(this.f185102c2, 0);
            if (z18) {
                b1(this.f185118q2, 0);
                if (z26) {
                    ViewGroup.LayoutParams layoutParams4 = this.f185113l2.getLayoutParams();
                    int iA = (int) (s65.x.a(this.f185113l2.getContext(), 11.1f) * is4.a.q(this.f186180d));
                    layoutParams4.width = iA;
                    layoutParams4.height = iA;
                    this.f185118q2.setLayoutParams(layoutParams4);
                    this.f185118q2.setImageResource(R.raw.finder_live_icon);
                } else {
                    ViewGroup.LayoutParams layoutParams5 = this.f185118q2.getLayoutParams();
                    layoutParams5.width = -2;
                    layoutParams5.height = -2;
                    this.f185118q2.setLayoutParams(layoutParams5);
                    this.f185118q2.setImageResource(R.drawable.b8i);
                }
            } else {
                b1(this.f185118q2, 8);
            }
            int i16 = f96Var.f398904q;
            boolean z28 = i16 == 2;
            boolean z29 = i16 == 1;
            if (z28) {
                this.G2 = true;
                b1(this.f185118q2, 0);
            }
            if (z29) {
                this.G2 = false;
                b1(this.f185118q2, 8);
            }
            Z0(f96Var, z19, z27);
        }
        o0();
    }

    public final void y0(boolean z16, f96 f96Var) {
        i0(8);
        h0(8);
        d0(8);
        g0(8);
        k0(false);
        if (this.f185121t2 == null || !z16 || com.tencent.mm.sdk.platformtools.x8.K0(f96Var.f398903p)) {
            b1(this.f185121t2, 8);
        } else {
            oj.o0(this.f185121t2.getPaint(), 0.8f);
            this.f185121t2.setText(f96Var.f398903p);
            this.f185121t2.setBackgroundResource(R.drawable.asx);
            b1(this.f185121t2, 0);
        }
        o0();
    }

    public void z0(boolean z16) {
        View view = this.R1;
        if (view != null) {
            ViewGroup viewGroup = (ViewGroup) view.findViewById(R.id.cgi);
            if (z16) {
                if (viewGroup != null) {
                    viewGroup.setLayoutParams(this.T2);
                }
                LinearLayout linearLayout = this.P2;
                if (linearLayout != null) {
                    linearLayout.setLayoutParams(this.R2);
                }
                b1(this.Q2, 8);
                b1(this.O2, 0);
            } else {
                if (viewGroup != null) {
                    viewGroup.setLayoutParams(this.U2);
                }
                LinearLayout linearLayout2 = this.P2;
                if (linearLayout2 != null) {
                    linearLayout2.setLayoutParams(this.S2);
                }
                b1(this.Q2, 0);
                b1(this.f185102c2, 0);
                b1(this.O2, 8);
                ViewGroup viewGroup2 = this.f185102c2;
                if (viewGroup2 != null) {
                    b1(viewGroup2.findViewById(R.id.fwo), 0);
                }
            }
            RelativeLayout relativeLayout = this.Q2;
            if (relativeLayout != null) {
                relativeLayout.requestLayout();
            }
        }
    }

    public FinderIconViewTipPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        StringBuilder sb6 = new StringBuilder("FinderIconViewTipPreference_");
        String str = this.f186190q;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            str = "";
        } else {
            try {
                String str2 = (String) com.tencent.mm.plugin.finder.extension.reddot.j2.f99807a.get(str);
                if (!com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                    str = str2;
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n(this.f185098a2, e16, "getTagPostfix", new Object[0]);
            }
        }
        sb6.append(str);
        String string = sb6.toString();
        this.f185098a2 = string;
        this.f185100b2 = context;
        ((dz0.x7) ((pp2.w8) bv4.n0.c(pp2.w8.class))).getClass();
        kotlin.jvm.internal.o.g(context, "context");
        this.K2 = new p42.k(context);
        this.N1 = true;
        this.G = R.layout.b3d;
        ((dz0.a7) ((m00.k0) bv4.n0.c(m00.k0.class))).getClass();
        Boolean boolValueOf = Boolean.valueOf((oc0.f120146a.D() ? ((Number) g20.f(g20.f119691a, a20.f118939a, "\u53d1\u73b0\u9875\u53f3\u4fa7\u7ea2\u70b9\u6700\u5927\u5bbd\u5ea6\u662f\u5426\u4f7f\u7528DSL\u5bbd\u5ea6", iw1.c0.clicfg_finder_entrance_using_dsl_title_max_width, 1, false, t80.f120443d, 8, null)).intValue() : ((Number) ((o32.g) ((oh5.n) oc0.f120168s).getValue()).p()).intValue()) == 1);
        this.V2 = boolValueOf;
        Float fValueOf = Float.valueOf(((dz0.a7) ((m00.k0) bv4.n0.c(m00.k0.class))).da(context.getResources().getDimension(R.dimen.cn)));
        this.W2 = fValueOf;
        Float fValueOf2 = Float.valueOf(((dz0.a7) ((m00.k0) bv4.n0.c(m00.k0.class))).da(context.getResources().getDimension(R.dimen.dv)));
        this.X2 = fValueOf2;
        Boolean boolValueOf2 = Boolean.valueOf(((dz0.a7) ((m00.k0) bv4.n0.c(m00.k0.class))).Ka());
        this.Y2 = boolValueOf2;
        com.tencent.mm.sdk.platformtools.m2.j(string, "init mUsingDslTitleMaxWidth:%s, mDslRedDotSafeSpaceWidth:%s, mStyleRedDotSafeSpaceWidth:%s, mOccupiedWidthNotChangeWithFont:%s", boolValueOf, fValueOf, fValueOf2, boolValueOf2);
    }
}
