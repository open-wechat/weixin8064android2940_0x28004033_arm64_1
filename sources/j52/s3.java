package j52;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.widget.ku;
import com.tencent.mm.plugin.finder.live.widget.rt;
import com.tencent.mm.plugin.finder.live.widget.st;
import com.tencent.mm.plugin.finder.live.widget.x7;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import dz0.pa;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.k7;
import pp2.n7;
import pp2.qa;
import qb2.nc;
import wq4.ic2;
import wq4.it1;
import wq4.ms0;
import x52.nl;

/* loaded from: classes.dex */
public final class s3 extends UIComponent implements k7 {

    /* renamed from: p */
    public static ic2 f277217p;

    /* renamed from: d */
    public v72.l1 f277218d;

    /* renamed from: e */
    public final ArrayList f277219e;

    /* renamed from: f */
    public final oh5.g f277220f;

    /* renamed from: g */
    public final ArrayList f277221g;

    /* renamed from: h */
    public ku f277222h;

    /* renamed from: i */
    public x7 f277223i;

    /* renamed from: m */
    public rt f277224m;

    /* renamed from: n */
    public st f277225n;

    /* renamed from: o */
    public View f277226o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s3(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f277219e = new ArrayList();
        this.f277220f = oh5.h.a(new r2(this));
        this.f277221g = new ArrayList();
    }

    public static final void B3(s3 s3Var, Context context, long j16) {
        s3Var.getClass();
        qp2.f fVarA = qp2.c.a(qp2.f.f338740d, context, null, 0L, null, 14, null);
        fVarA.a();
        bv4.m mVarC = bv4.n0.c(pa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pa paVar = (pa) mVarC;
        Activity context2 = s3Var.getContext();
        kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        pa.o5(paVar, (MMActivity) context2, j16, "", 0, 2, "", true, null, null, 0L, null, false, false, null, null, false, 0, new a3(fVarA, s3Var, context), 114560, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object C3(j52.s3 r5, java.lang.String r6, kotlin.coroutines.Continuation r7) {
        /*
            Method dump skipped, instructions count: 216
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j52.s3.C3(j52.s3, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void D3(s3 s3Var, Context context, long j16, long j17, boolean z16, boolean z17, boolean z18, boolean z19, di5.p pVar) {
        s3Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePersonalCente", "[setLongFeedGen] needDanmu = " + z16 + ", onlyMember = " + z17 + ",genHighlight = " + z18 + ", enableAutoGen = " + z19, null);
        ms0 ms0Var = new ms0();
        ms0Var.set(0, 0);
        it1 it1Var = new it1();
        it1Var.set(0, 1);
        it1Var.set(1, 0);
        it1Var.set(2, Integer.valueOf(z16 ? 1 : 0));
        it1Var.set(3, Integer.valueOf(z17 ? 1 : 0));
        it1Var.set(4, Integer.valueOf(z18 ? 1 : 0));
        it1Var.set(5, 0);
        it1Var.set(6, Integer.valueOf(z19 ? 1 : 0));
        ms0Var.set(1, com.tencent.mm.protobuf.g.b(it1Var.toByteArray()));
        s3Var.E3(context, j16, j17, ms0Var, pVar);
    }

    public final void E3(Context context, long j16, long j17, ms0 ms0Var, di5.p pVar) {
        rb2.f1 f1Var = new rb2.f1(j16, j17, 0, ms0Var);
        f1Var.q(getContext(), null, 0L);
        ah0.v.S(f1Var.j(), new d2(context, pVar));
    }

    public final void F3(ArrayList arrayList, View view) {
        Iterator it = arrayList.iterator();
        boolean z16 = false;
        while (it.hasNext()) {
            if (((lc2.g) it.next()).f297456d.getVisibility() == 0) {
                z16 = true;
            }
        }
        if (z16) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLivePersonalCenterUIC", "checkLayoutVisibility", "(Ljava/util/ArrayList;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLivePersonalCenterUIC", "checkLayoutVisibility", "(Ljava/util/ArrayList;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLivePersonalCenterUIC", "checkLayoutVisibility", "(Ljava/util/ArrayList;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLivePersonalCenterUIC", "checkLayoutVisibility", "(Ljava/util/ArrayList;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:250:0x035d  */
    /* JADX WARN: Type inference failed for: r14v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void G3(wq4.ic2 r33) {
        /*
            Method dump skipped, instructions count: 954
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j52.s3.G3(wq4.ic2):void");
    }

    public void I3() {
        String string;
        L3(2);
        ((yc2.h0) ((qa) bv4.n0.c(qa.class))).getClass();
        yc2.h4 h4Var = yc2.h0.f433913i;
        yc2.n3 n3Var = yc2.n3.f434166n;
        h4Var.getClass();
        h4Var.f433944c0 = n3Var;
        ((yc2.h0) ((qa) bv4.n0.c(qa.class))).getClass();
        h4Var.m(n3Var);
        oh5.g gVar = this.f277220f;
        ((wd2.p4) ((n7) ((oh5.n) gVar).getValue())).f391033r.f288469b = 6;
        n7 n7Var = (n7) ((oh5.n) gVar).getValue();
        Intent intent = new Intent();
        intent.putExtra("POST_BTN_CLICK_SCENE_KEY", 3);
        ((wd2.p4) n7Var).C3(intent, true);
        com.tencent.mm.plugin.finder.assist.z3 z3Var = com.tencent.mm.plugin.finder.assist.z3.f97244a;
        Activity context = getContext();
        MMFinderUI mMFinderUI = context instanceof MMFinderUI ? (MMFinderUI) context : null;
        if (mMFinderUI == null || (string = Integer.valueOf(mMFinderUI.getA()).toString()) == null) {
            string = "";
        }
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        z3Var.b(string, fx1.b.c(), "person_page_start_live", "");
    }

    public final void J3(ViewGroup viewGroup) {
        View viewFindViewById;
        View viewFindViewById2;
        View viewFindViewById3;
        TextView textView;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.e59, viewGroup, false);
        this.f277226o = viewInflate;
        if (viewInflate != null && (textView = (TextView) viewInflate.findViewById(R.id.spb)) != null) {
            sj.a(textView);
        }
        View view = this.f277226o;
        if (view != null && (viewFindViewById3 = view.findViewById(R.id.spa)) != null) {
            viewFindViewById3.setOnClickListener(new k2(this));
        }
        View view2 = this.f277226o;
        if (view2 != null && (viewFindViewById2 = view2.findViewById(R.id.sp_)) != null) {
            viewFindViewById2.setOnClickListener(new l2(this));
        }
        View view3 = this.f277226o;
        if (view3 != null && (viewFindViewById = view3.findViewById(R.id.rhl)) != null) {
            viewFindViewById.setOnClickListener(new m2(this));
        }
        K3();
        View view4 = this.f277226o;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = (int) getContext().getResources().getDimension(R.dimen.dv);
        viewGroup.addView(view4, layoutParams);
    }

    public final void K3() {
        View viewFindViewById;
        TextView textView;
        ImageView imageView;
        View view = this.f277226o;
        if (view == null || (viewFindViewById = view.findViewById(R.id.spc)) == null) {
            return;
        }
        q12.b bVarV2 = k12.a.v2(k12.b.f285577e, false, 1, null);
        if (bVarV2 == null) {
            View view2 = this.f277226o;
            View viewFindViewById2 = view2 != null ? view2.findViewById(R.id.tn8) : null;
            if (viewFindViewById2 != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLivePersonalCenterUIC", "renderFakeCreateLiveEntranceData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLivePersonalCenterUIC", "renderFakeCreateLiveEntranceData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view3 = this.f277226o;
            View viewFindViewById3 = view3 != null ? view3.findViewById(R.id.tn7) : null;
            if (viewFindViewById3 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLivePersonalCenterUIC", "renderFakeCreateLiveEntranceData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLivePersonalCenterUIC", "renderFakeCreateLiveEntranceData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view4 = this.f277226o;
            View viewFindViewById4 = view4 != null ? view4.findViewById(R.id.spa) : null;
            if (viewFindViewById4 != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(viewFindViewById4, arrayList3.toArray(), "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLivePersonalCenterUIC", "renderFakeCreateLiveEntranceData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById4.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLivePersonalCenterUIC", "renderFakeCreateLiveEntranceData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById, arrayList4.toArray(), "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLivePersonalCenterUIC", "renderFakeCreateLiveEntranceData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLivePersonalCenterUIC", "renderFakeCreateLiveEntranceData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view5 = this.f277226o;
        View viewFindViewById5 = view5 != null ? view5.findViewById(R.id.tn8) : null;
        if (viewFindViewById5 != null) {
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal5 = je0.c.f279565a;
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(viewFindViewById5, arrayList5.toArray(), "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLivePersonalCenterUIC", "renderFakeCreateLiveEntranceData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(viewFindViewById5, "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLivePersonalCenterUIC", "renderFakeCreateLiveEntranceData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view6 = this.f277226o;
        View viewFindViewById6 = view6 != null ? view6.findViewById(R.id.tn7) : null;
        if (viewFindViewById6 != null) {
            ArrayList arrayList6 = new ArrayList();
            ThreadLocal threadLocal6 = je0.c.f279565a;
            arrayList6.add(8);
            Collections.reverse(arrayList6);
            ie0.a.d(viewFindViewById6, arrayList6.toArray(), "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLivePersonalCenterUIC", "renderFakeCreateLiveEntranceData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById6.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(viewFindViewById6, "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLivePersonalCenterUIC", "renderFakeCreateLiveEntranceData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view7 = this.f277226o;
        View viewFindViewById7 = view7 != null ? view7.findViewById(R.id.spa) : null;
        if (viewFindViewById7 != null) {
            ArrayList arrayList7 = new ArrayList();
            ThreadLocal threadLocal7 = je0.c.f279565a;
            arrayList7.add(8);
            Collections.reverse(arrayList7);
            ie0.a.d(viewFindViewById7, arrayList7.toArray(), "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLivePersonalCenterUIC", "renderFakeCreateLiveEntranceData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById7.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(viewFindViewById7, "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLivePersonalCenterUIC", "renderFakeCreateLiveEntranceData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ArrayList arrayList8 = new ArrayList();
        ThreadLocal threadLocal8 = je0.c.f279565a;
        arrayList8.add(0);
        Collections.reverse(arrayList8);
        ie0.a.d(viewFindViewById, arrayList8.toArray(), "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLivePersonalCenterUIC", "renderFakeCreateLiveEntranceData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList8.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLivePersonalCenterUIC", "renderFakeCreateLiveEntranceData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view8 = this.f277226o;
        if (view8 != null && (imageView = (ImageView) view8.findViewById(R.id.sp9)) != null) {
            oe2.p1 p1Var = oe2.p1.f319052a;
            p1Var.a().c(new oe2.w(bVarV2.field_avatarUrl, null, 2, null), imageView, p1Var.h(oe2.o1.f319029h));
        }
        View view9 = this.f277226o;
        if (view9 == null || (textView = (TextView) view9.findViewById(R.id.spd)) == null) {
            return;
        }
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Activity context = getContext();
        String str = bVarV2.field_nickname;
        float textSize = textView.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, str, textSize));
    }

    public void L3(int i16) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        jSONObject.put("entrance_type", 6);
        jSONObject.put("entrance_id", ((wd2.p4) ((n7) ((oh5.n) this.f277220f).getValue())).f391033r.f288470c);
        tb2.e eVar = nc.E;
        if (eVar != null) {
            zd2.z0 z0Var = (zd2.z0) eVar.a(zd2.z0.class);
            Integer num = z0Var.f444376w;
            Long l16 = z0Var.f444377x;
            String str = z0Var.f444378y;
            if (num != null && l16 != null && str != null) {
                long jLongValue = l16.longValue();
                jSONObject.put("strategy_id", num.intValue());
                jSONObject.put("guide_live_id", jLongValue);
                jSONObject.put("guide_finderusername", str);
            }
        }
        jSONObject.put("finder_username", ((k00.f) ((l00.e) bv4.n0.c(l00.e.class))).sa(getContext()));
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa qaVar = (qa) mVarC;
        yc2.a1 a1Var = yc2.a1.f433727e;
        qa.wf(qaVar, 36L, jSONObject.toString(), null, 4, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.aww;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) throws JSONException {
        super.onActivityResult(i16, i17, intent);
        if (i17 == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLivePersonalCente", "onActivityResult, create account success", null);
            L3(15);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        this.f277226o = null;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        K3();
        ic2 ic2Var = f277217p;
        if (ic2Var != null) {
            G3(ic2Var);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onViewCreated(View contentView) {
        kotlin.jvm.internal.o.g(contentView, "contentView");
        super.onViewCreated(contentView);
        View viewFindViewById = contentView.findViewById(R.id.ffk);
        int i16 = R.id.uo;
        LinearLayout linearLayout = (LinearLayout) q5.b.a(viewFindViewById, R.id.uo);
        if (linearLayout != null) {
            i16 = R.id.uq;
            TextView textView = (TextView) q5.b.a(viewFindViewById, R.id.uq);
            if (textView != null) {
                i16 = R.id.t06;
                WeImageView weImageView = (WeImageView) q5.b.a(viewFindViewById, R.id.t06);
                if (weImageView != null) {
                    i16 = R.id.t07;
                    TextView textView2 = (TextView) q5.b.a(viewFindViewById, R.id.t07);
                    if (textView2 != null) {
                        i16 = R.id.t08;
                        TextView textView3 = (TextView) q5.b.a(viewFindViewById, R.id.t08);
                        if (textView3 != null) {
                            i16 = R.id.t09;
                            TextView textView4 = (TextView) q5.b.a(viewFindViewById, R.id.t09);
                            if (textView4 != null) {
                                i16 = R.id.t0_;
                                TextView textView5 = (TextView) q5.b.a(viewFindViewById, R.id.t0_);
                                if (textView5 != null) {
                                    LinearLayout linearLayout2 = (LinearLayout) viewFindViewById;
                                    i16 = R.id.g5h;
                                    TextView textView6 = (TextView) q5.b.a(viewFindViewById, R.id.g5h);
                                    if (textView6 != null) {
                                        i16 = R.id.g5i;
                                        TextView textView7 = (TextView) q5.b.a(viewFindViewById, R.id.g5i);
                                        if (textView7 != null) {
                                            i16 = R.id.g5j;
                                            TextView textView8 = (TextView) q5.b.a(viewFindViewById, R.id.g5j);
                                            if (textView8 != null) {
                                                i16 = R.id.t5v;
                                                TextView textView9 = (TextView) q5.b.a(viewFindViewById, R.id.t5v);
                                                if (textView9 != null) {
                                                    i16 = R.id.taz;
                                                    LinearLayout linearLayout3 = (LinearLayout) q5.b.a(viewFindViewById, R.id.taz);
                                                    if (linearLayout3 != null) {
                                                        i16 = R.id.hpm;
                                                        LinearLayout linearLayout4 = (LinearLayout) q5.b.a(viewFindViewById, R.id.hpm);
                                                        if (linearLayout4 != null) {
                                                            i16 = R.id.hpn;
                                                            LinearLayout linearLayout5 = (LinearLayout) q5.b.a(viewFindViewById, R.id.hpn);
                                                            if (linearLayout5 != null) {
                                                                i16 = R.id.hps;
                                                                LinearLayout linearLayout6 = (LinearLayout) q5.b.a(viewFindViewById, R.id.hps);
                                                                if (linearLayout6 != null) {
                                                                    i16 = R.id.tb0;
                                                                    LinearLayout linearLayout7 = (LinearLayout) q5.b.a(viewFindViewById, R.id.tb0);
                                                                    if (linearLayout7 != null) {
                                                                        i16 = R.id.klf;
                                                                        LinearLayout linearLayout8 = (LinearLayout) q5.b.a(viewFindViewById, R.id.klf);
                                                                        if (linearLayout8 != null) {
                                                                            i16 = R.id.l7d;
                                                                            TextView textView10 = (TextView) q5.b.a(viewFindViewById, R.id.l7d);
                                                                            if (textView10 != null) {
                                                                                i16 = R.id.l7e;
                                                                                WeImageView weImageView2 = (WeImageView) q5.b.a(viewFindViewById, R.id.l7e);
                                                                                if (weImageView2 != null) {
                                                                                    i16 = R.id.l7f;
                                                                                    TextView textView11 = (TextView) q5.b.a(viewFindViewById, R.id.l7f);
                                                                                    if (textView11 != null) {
                                                                                        i16 = R.id.ma2;
                                                                                        LinearLayout linearLayout9 = (LinearLayout) q5.b.a(viewFindViewById, R.id.ma2);
                                                                                        if (linearLayout9 != null) {
                                                                                            this.f277218d = new v72.l1(linearLayout2, linearLayout, textView, weImageView, textView2, textView3, textView4, textView5, linearLayout2, textView6, textView7, textView8, textView9, linearLayout3, linearLayout4, linearLayout5, linearLayout6, linearLayout7, linearLayout8, textView10, weImageView2, textView11, linearLayout9);
                                                                                            ArrayList arrayList = this.f277219e;
                                                                                            arrayList.add(new lc2.l(linearLayout7));
                                                                                            v72.l1 l1Var = this.f277218d;
                                                                                            if (l1Var == null) {
                                                                                                kotlin.jvm.internal.o.o("uiBinding");
                                                                                                throw null;
                                                                                            }
                                                                                            LinearLayout jumpFinderPrivateMsg = l1Var.f379828e;
                                                                                            kotlin.jvm.internal.o.f(jumpFinderPrivateMsg, "jumpFinderPrivateMsg");
                                                                                            arrayList.add(new lc2.h(jumpFinderPrivateMsg));
                                                                                            v72.l1 l1Var2 = this.f277218d;
                                                                                            if (l1Var2 == null) {
                                                                                                kotlin.jvm.internal.o.o("uiBinding");
                                                                                                throw null;
                                                                                            }
                                                                                            LinearLayout jumpFinderLiveMoreOption = l1Var2.f379826c;
                                                                                            kotlin.jvm.internal.o.f(jumpFinderLiveMoreOption, "jumpFinderLiveMoreOption");
                                                                                            arrayList.add(new lc2.f(jumpFinderLiveMoreOption));
                                                                                            nl nlVar = nl.f420402a;
                                                                                            if (((Number) ((o32.g) ((oh5.n) nl.M6).getValue()).p()).intValue() == 1) {
                                                                                                v72.l1 l1Var3 = this.f277218d;
                                                                                                if (l1Var3 == null) {
                                                                                                    kotlin.jvm.internal.o.o("uiBinding");
                                                                                                    throw null;
                                                                                                }
                                                                                                l1Var3.f379825b.setVisibility(0);
                                                                                                v72.l1 l1Var4 = this.f277218d;
                                                                                                if (l1Var4 == null) {
                                                                                                    kotlin.jvm.internal.o.o("uiBinding");
                                                                                                    throw null;
                                                                                                }
                                                                                                LinearLayout jumpFinderLiveMentions = l1Var4.f379825b;
                                                                                                kotlin.jvm.internal.o.f(jumpFinderLiveMentions, "jumpFinderLiveMentions");
                                                                                                arrayList.add(new lc2.e(jumpFinderLiveMentions));
                                                                                            }
                                                                                            int iIntValue = ((Number) ((o32.g) ((oh5.n) nl.f420594y).getValue()).p()).intValue();
                                                                                            ArrayList arrayList2 = this.f277221g;
                                                                                            if (iIntValue == 0) {
                                                                                                v72.l1 l1Var5 = this.f277218d;
                                                                                                if (l1Var5 == null) {
                                                                                                    kotlin.jvm.internal.o.o("uiBinding");
                                                                                                    throw null;
                                                                                                }
                                                                                                LinearLayout jumpFinderLiveProductOrderCenter = l1Var5.f379827d;
                                                                                                kotlin.jvm.internal.o.f(jumpFinderLiveProductOrderCenter, "jumpFinderLiveProductOrderCenter");
                                                                                                arrayList2.add(new lc2.i(jumpFinderLiveProductOrderCenter));
                                                                                            }
                                                                                            v72.l1 l1Var6 = this.f277218d;
                                                                                            if (l1Var6 == null) {
                                                                                                kotlin.jvm.internal.o.o("uiBinding");
                                                                                                throw null;
                                                                                            }
                                                                                            LinearLayout scanSettingLayout = l1Var6.f379830g;
                                                                                            kotlin.jvm.internal.o.f(scanSettingLayout, "scanSettingLayout");
                                                                                            F3(arrayList, scanSettingLayout);
                                                                                            v72.l1 l1Var7 = this.f277218d;
                                                                                            if (l1Var7 == null) {
                                                                                                kotlin.jvm.internal.o.o("uiBinding");
                                                                                                throw null;
                                                                                            }
                                                                                            LinearLayout orderRecordLayout = l1Var7.f379829f;
                                                                                            kotlin.jvm.internal.o.f(orderRecordLayout, "orderRecordLayout");
                                                                                            F3(arrayList2, orderRecordLayout);
                                                                                            kotlinx.coroutines.l.d(us4.m.b(getActivity()), null, null, new u2(this, null), 3, null);
                                                                                            return;
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewFindViewById.getResources().getResourceName(i16)));
    }
}
