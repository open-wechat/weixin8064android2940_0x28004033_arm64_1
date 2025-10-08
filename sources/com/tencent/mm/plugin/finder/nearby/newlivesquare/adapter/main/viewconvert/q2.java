package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.app.Application;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.x8;
import dz0.qa;
import java.util.LinkedList;
import java.util.List;
import qb2.fe;
import wq4.jp1;
import wq4.q04;
import wq4.ug1;
import wq4.vh1;

/* loaded from: classes2.dex */
public class q2 extends c75.r {

    /* renamed from: n */
    public static final b2 f114951n = new b2(null);

    /* renamed from: e */
    public final boolean f114952e;

    /* renamed from: f */
    public final int f114953f;

    /* renamed from: g */
    public final float f114954g;

    /* renamed from: h */
    public final rg2.j f114955h;

    /* renamed from: i */
    public final di5.p f114956i;

    /* renamed from: m */
    public ViewGroup f114957m;

    public q2(boolean z16, int i16, float f16, rg2.j jVar, di5.p jumProfileCallback) {
        kotlin.jvm.internal.o.g(jumProfileCallback, "jumProfileCallback");
        this.f114952e = z16;
        this.f114953f = i16;
        this.f114954g = f16;
        this.f114955h = jVar;
        this.f114956i = jumProfileCallback;
    }

    @Override // c75.r
    public int e() {
        return R.layout.c63;
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        holder.n(R.id.fs4).setBackground(fv4.a.e(holder.f20431e.getResources(), R.raw.nearby_living_card_btm_bg, 0.0f));
    }

    @Override // c75.r
    public void l(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LivingConvert", "#onViewRecycled holder=" + holder, null);
        q(holder);
    }

    public final void n(c75.s0 s0Var, q04 q04Var, vg2.b bVar) {
        String string;
        ImageView imageView = (ImageView) s0Var.n(R.id.o70);
        ViewGroup viewGroup = (ViewGroup) s0Var.n(R.id.icp);
        TextView textView = (TextView) s0Var.n(R.id.e_l);
        View viewFindViewWithTag = viewGroup != null ? viewGroup.findViewWithTag("nearby-live-fluent-preview-view-tag") : null;
        if (viewFindViewWithTag != null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LivingConvert", "bindCover remove fluentView", null);
            if (viewGroup != null) {
                viewGroup.removeView(viewFindViewWithTag);
            }
        }
        if (imageView == null) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.LivingConvert", "bindCover return for thumbIv is null.", null);
            return;
        }
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        int i16 = this.f114953f;
        layoutParams.width = i16;
        float f16 = i16;
        float f17 = this.f114954g;
        layoutParams.height = (int) (f17 * f16);
        imageView.setLayoutParams(layoutParams);
        ViewGroup viewGroup2 = (ViewGroup) s0Var.n(R.id.k68);
        ViewGroup.LayoutParams layoutParams2 = viewGroup2 != null ? viewGroup2.getLayoutParams() : null;
        if (layoutParams2 != null) {
            layoutParams2.width = i16;
        }
        ViewGroup viewGroup3 = (ViewGroup) s0Var.n(R.id.k68);
        ViewGroup.LayoutParams layoutParams3 = viewGroup3 != null ? viewGroup3.getLayoutParams() : null;
        if (layoutParams3 != null) {
            layoutParams3.height = (int) (f17 * f16);
        }
        String strY = bVar.f381533q;
        if (strY == null) {
            strY = "";
        }
        boolean z16 = false;
        if (strY.length() == 0) {
            strY = md2.j4.f304079a.y(q04Var, 1);
            if (!(strY.length() > 0) && (strY = bVar.f381533q) == null) {
                String string2 = q04Var.getString(16);
                boolean z17 = x8.f182599a;
                if (string2 == null) {
                    string2 = "";
                }
                String string3 = q04Var.getString(20);
                if (string3 == null) {
                    string3 = "";
                }
                strY = string2.concat(string3);
            }
        }
        if (x8.K0(strY)) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(q04Var.getString(1));
            String string4 = q04Var.getString(19);
            sb6.append(string4 != null ? string4 : "");
            string = sb6.toString();
        } else {
            string = strY;
        }
        ((ImageView) s0Var.n(R.id.o70)).setTag(Long.valueOf(bVar.getFeedObject().getFeedObject().getId()));
        jp1 liveInfo = bVar.getFeedObject().getLiveInfo();
        if (liveInfo != null && liveInfo.getInteger(2) == 1) {
            z16 = true;
        }
        u(bVar, z16, string, imageView, textView, true);
    }

    public final void o(c75.s0 s0Var, vg2.b bVar) {
        Object obj;
        ug1 ug1Var = (ug1) bVar.f381530n.getCustom(11);
        if (ug1Var == null) {
            obj = null;
        } else if (ug1Var.getBoolean(5)) {
            ((ViewGroup) s0Var.n(R.id.f4p)).setVisibility(8);
            obj = oh5.f0.f319900a;
        } else {
            ViewGroup viewGroup = (ViewGroup) s0Var.n(R.id.f4p);
            viewGroup.setVisibility(0);
            ld2.t2 t2Var = ld2.t2.f297801a;
            t2Var.a(viewGroup, ug1Var);
            TextView textView = (TextView) s0Var.n(R.id.f4q);
            textView.setText(ug1Var.getString(0));
            LinkedList list = ug1Var.getList(1);
            kotlin.jvm.internal.o.f(list, "getWording_color(...)");
            ld2.t2.e(t2Var, textView, list, null, null, 6, null);
            Object objN = s0Var.n(R.id.r6b);
            ImageView imageView = (ImageView) objN;
            kotlin.jvm.internal.o.d(imageView);
            t2Var.b(imageView, ug1Var);
            obj = objN;
        }
        if (obj == null) {
            ((ViewGroup) s0Var.n(R.id.f4p)).setVisibility(8);
        }
    }

    public boolean p(vg2.b item, c75.s0 holder, List list) {
        Object objY;
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(holder, "holder");
        if (list != null && (objY = ph5.n0.Y(list, 0)) != null && (objY instanceof fe)) {
            fe feVar = (fe) objY;
            item.f355341i = feVar.f334372e;
            ug1 ug1Var = feVar.f334368a;
            if (ug1Var != null) {
                item.f381530n.set(11, ug1Var);
                o(holder, item);
                return true;
            }
        }
        return false;
    }

    public final void q(c75.s0 s0Var) {
        Object obj = s0Var.f20434h;
        if (obj != null && (obj instanceof d2)) {
            d2 d2Var = (d2) obj;
            kotlinx.coroutines.y0.e(d2Var.f114696a, null, 1, null);
            Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = d2Var.f114698c;
            if (activityLifecycleCallbacks != null) {
                Context applicationContext = com.tencent.mm.sdk.platformtools.a3.f181960a.getApplicationContext();
                Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
                if (application != null) {
                    application.unregisterActivityLifecycleCallbacks(activityLifecycleCallbacks);
                }
            }
        }
        s0Var.f20434h = null;
    }

    public final String r(vg2.b bVar) {
        String str = bVar.f381532p;
        if (!(str == null || str.length() == 0)) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LivingConvert", "cur live enable extDesc", null);
            return bVar.f381532p;
        }
        rg2.j jVar = this.f114955h;
        if (jVar != null && jVar.k()) {
            if (!(bVar.getFeedObject().getDescription().length() == 0)) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.LivingConvert", "cur live enable finderDesc", null);
                return bVar.getFeedObject().getDescription();
            }
        }
        StringBuilder sb6 = new StringBuilder("disable desc, ");
        sb6.append(jVar != null ? Boolean.valueOf(jVar.k()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LivingConvert", sb6.toString(), null);
        return null;
    }

    public void s(vg2.b item, c75.s0 holder, boolean z16) {
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(holder, "holder");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:475:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:509:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:529:0x0408  */
    /* JADX WARN: Type inference failed for: r10v5, types: [com.tencent.mm.protobuf.e, wq4.jp1] */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18, types: [android.app.Application] */
    /* JADX WARN: Type inference failed for: r1v60 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [com.tencent.mm.plugin.finder.viewmodel.component.jz] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.Integer, java.lang.Object] */
    @Override // c75.r
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r32, vg2.b r33, int r34, int r35, boolean r36, java.util.List r37) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 2973
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.q2.h(c75.s0, vg2.b, int, int, boolean, java.util.List):void");
    }

    public final void u(vg2.b bVar, boolean z16, String str, ImageView imageView, TextView textView, boolean z17) {
        String string;
        vh1 vh1Var;
        vh1 vh1Var2;
        if (imageView == null) {
            return;
        }
        FinderObject feedObject = bVar.getFeedObject().getFeedObject();
        if (!z16) {
            bv4.m mVarC = bv4.n0.c(qa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa.ye((qa) mVarC, imageView, str, 0, 4, null);
            if (textView == null) {
                return;
            }
            textView.setVisibility(8);
            return;
        }
        jp1 liveInfo = feedObject.getLiveInfo();
        if (!((liveInfo == null || (vh1Var2 = (vh1) liveInfo.getCustom(43)) == null || vh1Var2.getInteger(0) != 1) ? false : true)) {
            oe2.p1 p1Var = oe2.p1.f319052a;
            gj0.c cVarB = p1Var.e().b(new oe2.z3(str, f40.f119621e), this.f114952e ? p1Var.h(oe2.o1.f319041w) : p1Var.h(oe2.o1.f319025d));
            n2 n2Var = new n2(z17, feedObject, str, bVar);
            cVarB.getClass();
            cVarB.f247288g = n2Var;
            cVarB.f247287f = new o2(z17, feedObject, str, bVar);
            cVarB.c(imageView);
            if (textView == null) {
                return;
            }
            textView.setVisibility(8);
            return;
        }
        bv4.m mVarC2 = bv4.n0.c(v52.d5.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        v52.d5.U7((v52.d5) mVarC2, str, imageView, null, 4, null);
        if (textView != null) {
            jp1 liveInfo2 = feedObject.getLiveInfo();
            if (liveInfo2 == null || (vh1Var = (vh1) liveInfo2.getCustom(43)) == null || (string = vh1Var.getString(1)) == null) {
                string = "";
            }
            textView.setText(string);
        }
        if (textView == null) {
            return;
        }
        textView.setVisibility(0);
    }

    public final void v(TextView textView, String str, int i16) {
        rg2.j jVar = this.f114955h;
        Integer numValueOf = jVar != null ? Integer.valueOf(jVar.e()) : null;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LivingConvert", "renderWatchCountHistoryTv: bottomExtraInfo=" + numValueOf, null);
        boolean z16 = true;
        if (numValueOf != null && numValueOf.intValue() == 1) {
            textView.setVisibility(8);
            return;
        }
        if ((str == null || str.length() == 0) && i16 > 0) {
            str = com.tencent.mm.plugin.finder.assist.w2.f(i16);
        }
        if (str != null && str.length() != 0) {
            z16 = false;
        }
        if (z16) {
            textView.setVisibility(8);
        } else {
            textView.setText(str);
            textView.setVisibility(0);
        }
    }
}
