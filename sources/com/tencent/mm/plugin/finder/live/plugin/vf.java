package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.box.viewpager.FinderLiveBoxConstraintLayout;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import com.tencent.mm.plugin.finder.live.view.FinderLiveFoldTextView;
import com.tencent.mm.plugin.finder.live.view.FinderLiveOverScrollRecyclerView;
import com.tencent.mm.plugin.finder.live.view.FinderMaxSizeLayout;
import com.tencent.mm.plugin.finder.live.widget.manager.FinderLiveMsgLinearLayoutManager;
import com.tencent.mm.ui.widget.MMNeat7extView;
import com.tencent.wcdb.core.Database;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class vf extends i implements f62.b {
    public qb2.fd A;
    public final View B;
    public final qb2.i4 C;
    public final oh5.g D;
    public boolean E;
    public final od2.i2 F;
    public final oh5.g G;
    public final oh5.g H;
    public boolean I;

    /* renamed from: J */
    public boolean f108686J;
    public long K;
    public int L;
    public int M;
    public boolean N;
    public View P;
    public volatile boolean Q;
    public final oh5.g R;
    public float S;
    public final oh5.g T;
    public int U;
    public int V;
    public kotlinx.coroutines.q2 W;
    public final oh5.g X;
    public Rect Y;
    public oh5.l Z;

    /* renamed from: p */
    public final aj0.c f108687p;

    /* renamed from: p0 */
    public final oh5.g f108688p0;

    /* renamed from: q */
    public final ViewGroup f108689q;

    /* renamed from: r */
    public final ViewGroup f108690r;

    /* renamed from: s */
    public final TextView f108691s;

    /* renamed from: t */
    public final View f108692t;

    /* renamed from: u */
    public final View f108693u;

    /* renamed from: v */
    public final od2.b2 f108694v;

    /* renamed from: w */
    public final FinderMaxSizeLayout f108695w;

    /* renamed from: x */
    public final View f108696x;

    /* renamed from: x0 */
    public final oh5.g f108697x0;

    /* renamed from: y */
    public final View f108698y;

    /* renamed from: z */
    public final ViewGroup f108699z;

    /* renamed from: y0 */
    public static final ae f108684y0 = new ae(null);

    /* renamed from: l1 */
    public static final List f108674l1 = ph5.c0.i(1, 20002, 20035, 1000066, 20112, 20124);

    /* renamed from: p1 */
    public static final List f108675p1 = ph5.c0.i(1, 20002, 20035, 1000066, 20124);

    /* renamed from: q1 */
    public static final List f108676q1 = ph5.c0.i(1, 20002, 20035, 1000066, 20124);

    /* renamed from: r1 */
    public static final float f108677r1 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.cn);

    /* renamed from: s1 */
    public static final int f108678s1 = (int) com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.br);

    /* renamed from: t1 */
    public static final int f108679t1 = 1;

    /* renamed from: u1 */
    public static final int f108680u1 = 2;

    /* renamed from: v1 */
    public static final int f108681v1 = 3;

    /* renamed from: w1 */
    public static final Set f108682w1 = ph5.z.y0(new Integer[]{Integer.valueOf(x61.r0.CTRL_INDEX), 158, 161});

    /* renamed from: x1 */
    public static final Set f108683x1 = ph5.z.y0(new Integer[]{165, 166, 154, 155, 156});

    /* renamed from: y1 */
    public static final float f108685y1 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.cz);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vf(ViewGroup root, aj0.c statusMonitor, ViewGroup viewGroup) {
        ViewGroup viewGroup2;
        double d16;
        double d17;
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f108687p = statusMonitor;
        this.f108689q = viewGroup;
        View viewFindViewById = root.findViewById(R.id.i8o);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        ViewGroup viewGroup3 = (ViewGroup) viewFindViewById;
        this.f108690r = viewGroup3;
        View viewFindViewById2 = root.findViewById(R.id.i8p);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f108691s = (TextView) viewFindViewById2;
        View viewFindViewById3 = root.findViewById(R.id.i8j);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f108692t = viewFindViewById3;
        View viewFindViewById4 = root.findViewById(R.id.td9);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f108693u = viewFindViewById4;
        this.f108694v = new od2.b2(viewFindViewById4);
        View viewFindViewById5 = root.findViewById(R.id.ev2);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        FinderMaxSizeLayout finderMaxSizeLayout = (FinderMaxSizeLayout) viewFindViewById5;
        this.f108695w = finderMaxSizeLayout;
        if (viewGroup == null) {
            ViewParent parent = root.getParent();
            viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        } else {
            viewGroup2 = viewGroup;
        }
        this.f108696x = viewGroup2 != null ? viewGroup2.findViewById(R.id.f8w) : null;
        ViewParent parent2 = root.getParent();
        ViewGroup viewGroup4 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
        this.f108698y = viewGroup4 != null ? viewGroup4.findViewById(R.id.eqz) : null;
        ViewParent parent3 = root.getParent();
        ViewGroup viewGroup5 = parent3 instanceof ViewGroup ? (ViewGroup) parent3 : null;
        this.f108699z = viewGroup5 != null ? (ViewGroup) viewGroup5.findViewById(R.id.rdu) : null;
        this.B = viewGroup != null ? viewGroup.findViewById(R.id.f8w) : null;
        Context context = root.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        this.C = new qb2.i4(context, S0());
        this.D = oh5.h.a(new ie(root, this));
        this.E = true;
        od2.i2 i2Var = new od2.i2(((r62.l) P0(r62.l.class)).f342840g);
        this.F = i2Var;
        this.G = oh5.h.a(new ee(root, this));
        this.H = oh5.h.a(new ne(root, this));
        this.f108686J = true;
        this.N = true;
        oh5.h.a(lf.f107316d);
        this.Q = true;
        this.R = oh5.h.a(new me(this));
        md2.k4 k4Var = md2.k4.f304092a;
        if (!k4Var.A1() || ((zd2.c6) P0(zd2.c6.class)).A3() || ((qe2.z2) P0(qe2.z2.class)).f336343q || ((zd2.d4) P0(zd2.d4.class)).U3()) {
            d17 = 0.25d;
        } else {
            d17 = 0.29d;
        }
        this.M = (int) (d16 * d17);
        if (v0()) {
            int iA = f108684y0.a();
            root.getLayoutParams().width = iA;
            B1().getLayoutParams().width = iA;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveCommentPlugin", "init comment width = " + iA, null);
            int i16 = (int) (((double) com.tencent.mm.ui.nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a).y) * 0.3d);
            int i17 = FinderMaxSizeLayout.f109750n;
            finderMaxSizeLayout.b(i16, true);
            ((r62.l) S0().a(r62.l.class)).f342842i = iA;
        } else {
            int i18 = (int) (this.M + f108677r1);
            int i19 = FinderMaxSizeLayout.f109750n;
            finderMaxSizeLayout.b(i18, true);
            Point pointB = com.tencent.mm.ui.nk.b(root.getContext());
            if (pointB.x >= (pointB.y / 3) * 2) {
                ViewGroup.LayoutParams layoutParams = root.getLayoutParams();
                layoutParams.width = pointB.x / 2;
                root.setLayoutParams(layoutParams);
            } else {
                r62.l lVar = (r62.l) S0().a(r62.l.class);
                int i26 = com.tencent.mm.ui.nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a).x;
                ViewGroup.LayoutParams layoutParams2 = root.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                int marginStart = i26 - ((ViewGroup.MarginLayoutParams) layoutParams2).getMarginStart();
                ViewGroup.LayoutParams layoutParams3 = root.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                lVar.f342842i = marginStart - ((ViewGroup.MarginLayoutParams) layoutParams3).getMarginEnd();
            }
        }
        this.L = finderMaxSizeLayout.getF109754g();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveCommentPlugin", "commentListWidth : " + ((r62.l) S0().a(r62.l.class)).f342842i, null);
        FinderLiveOverScrollRecyclerView finderLiveOverScrollRecyclerViewB1 = B1();
        Context context2 = root.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        finderLiveOverScrollRecyclerViewB1.setLayoutManager(new FinderLiveMsgLinearLayoutManager(context2));
        B1().setAdapter(i2Var);
        s65.a1.h(B1(), new sd(this));
        i2Var.f318258n = new td(this);
        i2Var.f318259o = new ud(this);
        i2Var.f318260p = new vd(this);
        B1().f(new wd(this));
        if (!(((Number) x52.nl.f420417b6.p()).intValue() == 1) || k4Var.A1() || v0()) {
            viewGroup3.setOnClickListener(new yd(this));
        } else {
            viewGroup3.setOnTouchListener(new xd(this));
        }
        k4Var.f(this, true);
        finderMaxSizeLayout.setOnClickListener(new zd(this));
        finderMaxSizeLayout.setOnTouchListener(qd.f107977d);
        this.T = oh5.h.a(new ef(root));
        this.X = oh5.h.a(de.f106373d);
        this.f108688p0 = oh5.h.a(je.f107076d);
        this.f108697x0 = oh5.h.a(ke.f107167d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [int] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    public static void P1(vf vfVar, List msgList, boolean z16, boolean z17, Boolean bool, int i16, Object obj) throws Resources.NotFoundException {
        if ((i16 & 2) != 0) {
            z16 = true;
        }
        ?? r56 = z17;
        if ((i16 & 4) != 0) {
            r56 = 0;
        }
        if ((i16 & 8) != 0) {
            bool = Boolean.TRUE;
        }
        vfVar.getClass();
        kotlin.jvm.internal.o.g(msgList, "msgList");
        vfVar.f3734d.getVisibility();
        vfVar.f3734d.getAlpha();
        vfVar.f3734d.isShown();
        vfVar.B1().getVisibility();
        vfVar.B1().isShown();
        if (!z16) {
            Message messageObtainMessage = vfVar.D1().obtainMessage();
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(msgList);
            messageObtainMessage.obj = arrayList;
            messageObtainMessage.arg1 = r56;
            int i17 = f108680u1;
            messageObtainMessage.what = i17;
            vfVar.D1().removeMessages(i17);
            vfVar.D1().sendMessage(messageObtainMessage);
            return;
        }
        if (!msgList.isEmpty()) {
            vfVar.v1();
        }
        if (vfVar.Q) {
            if (!vfVar.B1().isShown()) {
                vfVar.Q = false;
                com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveCommentPlugin", "updateMessages return ,isMsgListViewVisible is not real.correct it", null);
                return;
            }
        } else {
            if (!vfVar.B1().isShown()) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveCommentPlugin", "updateMessages return ,RecyclerView is invisible", null);
                return;
            }
            vfVar.Q = true;
        }
        Message messageObtainMessage2 = vfVar.D1().obtainMessage();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(msgList);
        messageObtainMessage2.obj = arrayList2;
        messageObtainMessage2.arg1 = r56;
        messageObtainMessage2.arg2 = kotlin.jvm.internal.o.b(bool, Boolean.TRUE) ? 1 : 0;
        int i18 = f108679t1;
        messageObtainMessage2.what = i18;
        vfVar.D1().removeMessages(i18);
        vfVar.D1().sendMessage(messageObtainMessage2);
    }

    public static final void s1(vf vfVar) throws JSONException {
        List listA0;
        Object next;
        vfVar.J1(true);
        vfVar.f108690r.setVisibility(8);
        if (!((zd2.t4) vfVar.P0(zd2.t4.class)).f444096t) {
            x1(vfVar, null, 0, 3, null);
            return;
        }
        int i16 = ((zd2.t4) vfVar.P0(zd2.t4.class)).f444092p;
        int size = ((zd2.t4) vfVar.P0(zd2.t4.class)).f444085f.size() - 1;
        List list = ((zd2.t4) vfVar.P0(zd2.t4.class)).f444085f;
        kotlin.jvm.internal.o.f(list, "<get-msgList>(...)");
        ji5.k kVar = new ji5.k(i16, size);
        synchronized (list) {
            listA0 = ph5.n0.A0(list, kVar);
        }
        synchronized (listA0) {
            Iterator it = listA0.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                qb2.fd fdVar = (qb2.fd) next;
                md2.k4 k4Var = md2.k4.f304092a;
                kotlin.jvm.internal.o.d(fdVar);
                if (k4Var.z(fdVar)) {
                    break;
                }
            }
        }
        qb2.fd fdVar2 = (qb2.fd) next;
        if (fdVar2 != null) {
            int iIndexOf = ((zd2.t4) vfVar.P0(zd2.t4.class)).f444085f.indexOf(fdVar2);
            if (iIndexOf != -1) {
                bv4.m mVarC = bv4.n0.c(yc2.p0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                yc2.p0 p0Var = (yc2.p0) mVarC;
                String strA = fdVar2.a();
                if (strA == null) {
                    strA = "";
                }
                p0Var.Ze(strA, 0, "");
                FinderLiveOverScrollRecyclerView finderLiveOverScrollRecyclerViewB1 = vfVar.B1();
                if (iIndexOf < 0) {
                    iIndexOf = 0;
                }
                int itemCount = vfVar.F.getItemCount() - 1;
                if (iIndexOf > itemCount) {
                    iIndexOf = itemCount;
                }
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(iIndexOf));
                Collections.reverse(arrayList);
                ie0.a.d(finderLiveOverScrollRecyclerViewB1, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveCommentPlugin", "onNewTipsClick", "()V", "Undefined", "scrollToPosition", "(I)V");
                finderLiveOverScrollRecyclerViewB1.Z0(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(finderLiveOverScrollRecyclerViewB1, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveCommentPlugin", "onNewTipsClick", "()V", "Undefined", "scrollToPosition", "(I)V");
            } else {
                x1(vfVar, null, 0, 3, null);
            }
        }
        ((zd2.t4) vfVar.P0(zd2.t4.class)).f444096t = false;
    }

    public static final void t1(vf vfVar, qb2.fd fdVar) throws Exception {
        String string;
        View view = vfVar.f108693u;
        if (view.isShown()) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveCommentPlugin", "#showStickTopTitleMsg execute. stickTopWelcomeTitleLayout.width=" + view.getWidth(), null);
        View view2 = vfVar.f108693u;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveCommentPlugin", "showStickTopTitleMsg", "(Lcom/tencent/mm/plugin/finder/live/model/IFinderLiveMsg;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveCommentPlugin", "showStickTopTitleMsg", "(Lcom/tencent/mm/plugin/finder/live/model/IFinderLiveMsg;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        od2.b2 b2Var = vfVar.f108694v;
        MMNeat7extView mMNeat7extView = b2Var.f318002e;
        FinderLiveFoldTextView finderLiveFoldTextView = mMNeat7extView instanceof FinderLiveFoldTextView ? (FinderLiveFoldTextView) mMNeat7extView : null;
        if (finderLiveFoldTextView != null) {
            finderLiveFoldTextView.setUnFoldListener(null);
        }
        b2Var.itemView.setOnClickListener(null);
        int type = fdVar.getType();
        if (type == 10001) {
            sb2.i2 i2Var = new sb2.i2(((r62.l) vfVar.S0().a(r62.l.class)).f342840g.d());
            Context context = view.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            sb2.p2.r(i2Var, fdVar, context, vfVar.f108694v, fdVar.j(), null, 16, null);
        } else if (type == 20036 || type == 100000) {
            if (fdVar.v().length() > 0) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.d4h));
                sb6.append(' ');
                String strJ = fdVar.j();
                sb6.append(wk5.n0.q0(strJ != null ? strJ : "").toString());
                sb6.append('\n');
                sb6.append(wk5.n0.q0(fdVar.v()).toString());
                string = sb6.toString();
            } else {
                StringBuilder sb7 = new StringBuilder();
                sb7.append(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.d4h));
                sb7.append(' ');
                String strJ2 = fdVar.j();
                sb7.append(strJ2 != null ? strJ2 : "");
                string = sb7.toString();
            }
            String str = string;
            MMNeat7extView mMNeat7extView2 = b2Var.f318002e;
            mMNeat7extView2.setPadding(0, 0, 0, 0);
            ViewGroup.LayoutParams layoutParams = mMNeat7extView2.getLayoutParams();
            if (layoutParams != null) {
                if (layoutParams instanceof RelativeLayout.LayoutParams) {
                    ((RelativeLayout.LayoutParams) layoutParams).addRule(15, -1);
                }
                mMNeat7extView2.setLayoutParams(layoutParams);
            }
            sb2.h hVar = sb2.k.f354506i;
            kotlin.jvm.internal.o.e(mMNeat7extView2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.view.FinderLiveFoldTextView");
            hVar.a(str, (FinderLiveFoldTextView) mMNeat7extView2, vfVar.B1().getWidth(), 14, true, vfVar.f108694v);
            ((FinderLiveFoldTextView) mMNeat7extView2).setUnFoldListener(new gf(vfVar, fdVar));
            b2Var.itemView.setOnClickListener(new hf(vfVar, fdVar));
        }
        if (fdVar.getType() == 100000 || fdVar.getType() == 20036) {
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.p0 p0Var = (yc2.p0) mVarC;
            yc2.q3 q3Var = yc2.q3.f434384t2;
            lf0.g gVar = new lf0.g();
            gVar.o("type", 1);
            yc2.p0.Ma(p0Var, q3Var, gVar.toString(), 0L, null, null, null, null, null, 252, null);
        }
    }

    public static final void u1(vf vfVar, qb2.fd fdVar) {
        try {
            ((zd2.t4) vfVar.P0(zd2.t4.class)).A3(fdVar);
            RecyclerView.LayoutManager layoutManager = vfVar.B1().getLayoutManager();
            kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            int iW = ((LinearLayoutManager) layoutManager).w();
            List list = ((zd2.t4) vfVar.P0(zd2.t4.class)).f444085f;
            int iMin = Math.min(iW, list.size());
            list.add(iMin, fdVar);
            List list2 = ((zd2.t4) vfVar.P0(zd2.t4.class)).f444085f;
            kotlin.jvm.internal.o.f(list2, "<get-msgList>(...)");
            P1(vfVar, list2, false, false, null, 14, null);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveCommentPlugin", "#onTextClick click, insert to " + iW, null);
            vfVar.F1();
            kotlinx.coroutines.q2 q2Var = vfVar.W;
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
            vfVar.B1().post(new Cif(vfVar, iMin));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.LiveCommentPlugin", e16.toString(), null);
        }
        if (fdVar.getType() == 100000 || fdVar.getType() == 20036) {
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.p0 p0Var = (yc2.p0) mVarC;
            yc2.q3 q3Var = yc2.q3.f434384t2;
            lf0.g gVar = new lf0.g();
            gVar.o("type", 2);
            yc2.p0.Ma(p0Var, q3Var, gVar.toString(), 0L, null, null, null, null, null, 252, null);
        }
    }

    public static /* synthetic */ void x1(vf vfVar, Boolean bool, int i16, int i17, Object obj) {
        if ((i17 & 1) != 0) {
            bool = Boolean.FALSE;
        }
        if ((i17 & 2) != 0) {
            i16 = -1;
        }
        vfVar.w1(bool, i16);
    }

    public final int A1() {
        ViewGroup viewGroup;
        wc wcVar = (wc) W0(wc.class);
        if (wcVar == null) {
            return 0;
        }
        if (!(wcVar.u0() == 0)) {
            wcVar = null;
        }
        if (wcVar == null || (viewGroup = wcVar.f3734d) == null) {
            return 0;
        }
        return viewGroup.getHeight();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i
    public void B(Bundle bundle, Object obj, long j16) {
        String string = bundle != null ? bundle.getString("ACTION_POST_PORTRAIT", "") : null;
        if (kotlin.jvm.internal.o.b(string != null ? string : "", "PORTRAIT_ACTION_GOTO_PROFILE_COMMENT")) {
            ye yeVar = new ye(this, bundle, obj, j16);
            Pattern pattern = ah0.v.f3296a;
            com.tencent.mm.sdk.platformtools.x3.i(yeVar, j16);
        }
    }

    public final FinderLiveOverScrollRecyclerView B1() {
        return (FinderLiveOverScrollRecyclerView) this.D.getValue();
    }

    public final int C1() {
        return ((Number) ((oh5.n) this.f108688p0).getValue()).intValue();
    }

    @Override // aj0.a
    public void D0(LinkedHashMap micUserMap) {
        kotlin.jvm.internal.o.g(micUserMap, "micUserMap");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveCommentPlugin", "onAudienceMicUserChanged commentAdapter micEnable true", null);
        sb2.f0.f354481m = true;
    }

    public final com.tencent.mm.sdk.platformtools.q3 D1() {
        return (com.tencent.mm.sdk.platformtools.q3) this.R.getValue();
    }

    public final int E1() {
        return ((Number) ((oh5.n) this.T).getValue()).intValue();
    }

    public final void F1() {
        View view = this.f108693u;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveCommentPlugin", "hideStickTopTitleMsg", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveCommentPlugin", "hideStickTopTitleMsg", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    public final void G1(List bulletCommentList) {
        kotlin.jvm.internal.o.g(bulletCommentList, "bulletCommentList");
        z1().f(bulletCommentList, true);
    }

    public final void H1() {
        if (this.K > 0) {
            zd2.t4 t4Var = (zd2.t4) P0(zd2.t4.class);
            RecyclerView.LayoutManager layoutManager = B1().getLayoutManager();
            kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            t4Var.f444094r = ((LinearLayoutManager) layoutManager).x() == this.F.getItemCount() - 1;
            zd2.t4 t4Var2 = (zd2.t4) P0(zd2.t4.class);
            long j16 = ((zd2.t4) P0(zd2.t4.class)).f444095s;
            long j17 = this.K;
            if (j16 < j17) {
                j16 = j17;
            }
            t4Var2.f444095s = j16;
        }
    }

    public void I1() {
        od2.i2 i2Var = this.F;
        try {
            i2Var.f318257m.clear();
            i2Var.notifyDataSetChanged();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveCommentPlugin", "[reset] err = " + e16.getMessage(), null);
        }
    }

    public final void J1(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveCommentPlugin", "forceReachLast set to " + z16, null);
        this.E = z16;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void K0(int i16) {
        ((zd2.x0) S0().a(zd2.x0.class)).f444317q.getLong(0);
        ViewGroup viewGroup = this.f3734d;
        viewGroup.getAlpha();
        if (((zd2.b2) P0(zd2.b2.class)).D3(v0())) {
            super.K0(8);
            this.f106922i = i16;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveCommentPlugin", "danmaku intercept visible:" + i16, null);
            return;
        }
        if (i16 == 0 && u0() != 0) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveCommentPlugin", "[commentHeightChange] commentPlugin visible change", null);
            viewGroup.postDelayed(new ff(this), 100L);
        }
        x52.nl nlVar = x52.nl.f420402a;
        if (((Boolean) ((q32.a) ((oh5.n) x52.nl.P4).getValue()).p()).booleanValue()) {
            i16 = 8;
        }
        super.K0(i16);
    }

    public final void K1(long j16) throws Resources.NotFoundException {
        ViewGroup viewGroup = this.f108690r;
        if (j16 <= 0 || !((zd2.v0) P0(zd2.v0.class)).f444232v) {
            viewGroup.setVisibility(8);
            return;
        }
        viewGroup.setVisibility(0);
        boolean z16 = ((zd2.t4) P0(zd2.t4.class)).f444096t;
        ViewGroup viewGroup2 = this.f3734d;
        TextView textView = this.f108691s;
        if (z16) {
            String string = viewGroup2.getContext().getResources().getString(R.string.d_j);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[0], 0));
            kotlin.jvm.internal.o.f(str, "format(...)");
            textView.setText(str);
            return;
        }
        String strValueOf = j16 <= 99 ? String.valueOf(j16) : "99+";
        String string2 = viewGroup2.getContext().getResources().getString(R.string.dzs);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        String str2 = String.format(string2, Arrays.copyOf(new Object[]{strValueOf}, 1));
        kotlin.jvm.internal.o.f(str2, "format(...)");
        textView.setText(str2);
    }

    public final void L1(boolean z16) throws Resources.NotFoundException {
        if (!z16) {
            List list = ((zd2.t4) P0(zd2.t4.class)).f444085f;
            kotlin.jvm.internal.o.f(list, "<get-msgList>(...)");
            P1(this, list, false, false, null, 14, null);
            K1(0L);
            if (((zd2.v0) P0(zd2.v0.class)).V1 != 2) {
                he2.o0 o0VarZ1 = z1();
                List list2 = ((zd2.t4) P0(zd2.t4.class)).f444086g;
                kotlin.jvm.internal.o.f(list2, "<get-bulletCommetList>(...)");
                o0VarZ1.f(list2, true);
                return;
            }
            return;
        }
        z1().f260869i.clear();
        z1().c(1);
        this.f108690r.setVisibility(8);
        J1(true);
        kotlinx.coroutines.q2 q2Var = this.W;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        int[] msgType = (int[]) ((oh5.n) this.X).getValue();
        od2.i2 i2Var = this.F;
        i2Var.getClass();
        kotlin.jvm.internal.o.g(msgType, "msgType");
        ah0.v.a0(i2Var.f318257m, new od2.h2(msgType));
        i2Var.notifyDataSetChanged();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        kotlin.jvm.internal.o.g(status, "status");
        int iOrdinal = status.ordinal();
        if (iOrdinal == 7) {
            if (((zd2.v0) P0(zd2.v0.class)).f444232v) {
                if ((bundle != null && bundle.getBoolean("PARAM_FINDER_LIVE_START_BY_MINI_WINDOW")) || v0()) {
                    List list = ((zd2.t4) P0(zd2.t4.class)).f444085f;
                    kotlin.jvm.internal.o.f(list, "<get-msgList>(...)");
                    Q1(list);
                }
            }
            System.currentTimeMillis();
        }
        if (iOrdinal == 21) {
            H1();
            return;
        }
        if (iOrdinal == 33) {
            this.f108690r.setVisibility(8);
            B1().postDelayed(new xe(this), 100L);
            J1(true);
            return;
        }
        if (iOrdinal == 42) {
            this.N = !(bundle != null ? bundle.getBoolean("PARAM_IS_ENTERING_COMMENT") : false);
            return;
        }
        if (iOrdinal == 120) {
            int i16 = bundle != null ? bundle.getInt("PARAM_FINDER_LIVE_COMMENT_MOVE_DISTANCE") : 0;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveCommentPlugin", "comment move distance:" + i16 + ",has change:" + this.I, null);
            boolean z16 = this.I;
            if ((z16 || i16 <= 0) && (!z16 || i16 >= 0)) {
                return;
            }
            this.I = !z16;
            ViewGroup viewGroup = this.f3734d;
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin += i16;
            viewGroup.requestLayout();
            return;
        }
        if (iOrdinal == 183) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveCommentPlugin", "FINDER_LIVE_MODE_SWITCH isAudioMode:" + (bundle != null ? bundle.getBoolean("PARAM_FINDER_LIVE_AUDIO_MODE", false) : false) + ", isShareMode:" + (bundle != null ? bundle.getBoolean("PARAM_FINDER_LIVE_IS_SHARE_MODE", false) : false) + ", isLinkMic: " + (((zd2.d4) P0(zd2.d4.class)).L3().size() > 0), null);
            return;
        }
        switch (iOrdinal) {
            case 128:
            case 129:
                if (bundle != null) {
                    String string = bundle.getString("PARAM_FINDER_LIVE_COMMENT");
                    if (string == null) {
                        string = "";
                    }
                    List list2 = ((zd2.t4) P0(zd2.t4.class)).f444085f;
                    kotlin.jvm.internal.o.f(list2, "<get-msgList>(...)");
                    ph5.h0.A(list2, new jf(string));
                    ah0.v.V(new kf(this));
                    break;
                }
                break;
            case 130:
                if (!(bundle != null ? bundle.getBoolean("PARAM_FINDER_LIVE_SCREEN_CLEAR") : false)) {
                    List list3 = ((zd2.t4) P0(zd2.t4.class)).f444085f;
                    kotlin.jvm.internal.o.f(list3, "<get-msgList>(...)");
                    Q1(list3);
                    break;
                } else {
                    H1();
                    break;
                }
        }
    }

    public final void M1(List list, Boolean bool, boolean z16) throws Resources.NotFoundException {
        boolean z17 = !com.tencent.mm.plugin.finder.view.nb.f124668a.b() && this.E;
        long j16 = ((zd2.v0) P0(zd2.v0.class)).Q1 - this.K;
        int iN1 = N1(list, z16);
        if (this.F.getItemCount() > 0) {
            if (z17) {
                B1().post(new pf(this, bool, iN1));
            } else if (j16 > 0) {
                K1(j16);
            }
        }
    }

    public final int N1(List list, boolean z16) {
        kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
        f0Var.f292775d = -1;
        if (z16 && !B1().isShown()) {
            this.Q = false;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveCommentPlugin", "[updateComments] RecyclerView is invisible, return", null);
            return f0Var.f292775d;
        }
        if (((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode()) {
            int size = list.size();
            ah0.v.F(list, qf.f107982d);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveCommentPlugin", "updateComments  before size:" + size + " afterSize:" + list.size(), null);
        }
        androidx.recyclerview.widget.h0.a(new sf(this, list), false).a(new rf(this, list, f0Var));
        return f0Var.f292775d;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
        Context context = this.f3734d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        wd2.n nVar = (wd2.n) zVar.a((AppCompatActivity) context).a(wd2.n.class);
        long j16 = ((zd2.x0) S0().a(zd2.x0.class)).f444317q.getLong(0);
        List list = ((zd2.t4) P0(zd2.t4.class)).f444085f;
        kotlin.jvm.internal.o.f(list, "<get-msgList>(...)");
        nVar.getClass();
        if (nVar.f390971e && j16 == nVar.f390970d && (!list.isEmpty())) {
            List list2 = s72.a.f352762c;
            list2.clear();
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                qb2.fd fdVar = (qb2.fd) obj;
                if ((fdVar.l() == 0 && ph5.z.D(s72.a.f352763d, fdVar.getType())) ? false : true) {
                    arrayList.add(obj);
                }
            }
            list2.addAll(arrayList);
            s72.a.f352761b = j16;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.CommentDataTransfer", "passToFeed liveId:" + ah0.v.t(j16) + ", cache size:" + list2.size(), null);
        }
        com.tencent.mm.plugin.finder.view.nb.f124668a.a();
        H1();
        this.N = true;
        this.Q = true;
        z1().c(4);
        qb2.w4 w4VarA3 = ((r62.l) S0().a(r62.l.class)).A3();
        w4VarA3.f335055b = Database.DictDefaultMatchValue;
        w4VarA3.f335056c = -1;
        w4VarA3.f335057d = Long.MIN_VALUE;
        w4VarA3.f335058e = false;
        w4VarA3.f335059f = true;
        w4VarA3.f335062i = null;
        w4VarA3.f335061h = null;
        ((he2.x0) ((oh5.n) this.H).getValue()).d();
        this.Y = null;
        this.Z = null;
        kotlinx.coroutines.q2 q2Var = this.W;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        F1();
    }

    public final void O1(List list, boolean z16, boolean z17, Boolean bool) throws Resources.NotFoundException {
        ViewGroup viewGroup;
        if (list == null || list.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.j("ken_comment", "updateMessageInrtetnal else\uff0c" + this, null);
        } else if (kotlin.jvm.internal.o.b(((zd2.v0) P0(zd2.v0.class)).f444235v3, Boolean.FALSE) && z16) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (ph5.z.D((int[]) ((oh5.n) this.X).getValue(), ((qb2.fd) obj).getType())) {
                    arrayList2.add(obj);
                }
            }
            arrayList.addAll(arrayList2);
            M1(arrayList, bool, z16);
        } else {
            M1(list, bool, z16);
        }
        if (this.A != null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveCommentPlugin", "try update bottom sticky, but has one showing", null);
        } else {
            List list2 = ((zd2.t4) P0(zd2.t4.class)).f444091o;
            kotlin.jvm.internal.o.f(list2, "<get-stickBottomMsgList>(...)");
            qb2.fd fdVar = (qb2.fd) ph5.h0.B(list2);
            if (fdVar != null && (viewGroup = this.f108699z) != null) {
                this.A = fdVar;
                ViewGroup viewGroup2 = this.f3734d;
                View viewInflate = View.inflate(viewGroup2.getContext(), R.layout.apg, null);
                kotlin.jvm.internal.o.d(viewInflate);
                od2.b2 b2Var = new od2.b2(viewInflate);
                r62.i iVar = ((r62.l) P0(r62.l.class)).f342840g;
                Context context = viewGroup2.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                iVar.a(context, b2Var, fdVar, -1, new ArrayList());
                viewInflate.setOnClickListener(new nf(iVar, fdVar));
                viewGroup.removeAllViews();
                viewGroup.addView(viewInflate);
                int iX = fdVar.x();
                int i16 = iX != 1 ? iX != 2 ? iX != 999 ? 0 : 3 : 1 : 2;
                y62.zt ztVar = y62.ju.f431037w;
                oh5.l[] lVarArr = new oh5.l[2];
                String strE = fdVar.e();
                if (strE == null) {
                    strE = "";
                }
                lVarArr[0] = new oh5.l("msg_id", strE);
                lVarArr[1] = new oh5.l("reply_type", String.valueOf(i16));
                ztVar.a(4, ph5.c1.j(lVarArr));
                ld2.u.n(this, null, null, new of(this, viewGroup, fdVar, null), 3, null);
            }
        }
        if (!z17 && kotlin.jvm.internal.o.b(((zd2.v0) P0(zd2.v0.class)).f444235v3, Boolean.TRUE) && ((zd2.v0) P0(zd2.v0.class)).V1 != 2) {
            kotlin.jvm.internal.o.f(((zd2.t4) P0(zd2.t4.class)).f444087h, "<get-bulletListFromJoinLive>(...)");
            if (!r0.isEmpty()) {
                he2.o0 o0VarZ1 = z1();
                List list3 = ((zd2.t4) P0(zd2.t4.class)).f444087h;
                kotlin.jvm.internal.o.f(list3, "<get-bulletListFromJoinLive>(...)");
                o0VarZ1.f(list3, true);
                ((zd2.t4) P0(zd2.t4.class)).f444087h.clear();
            }
            he2.o0 o0VarZ12 = z1();
            List list4 = ((zd2.t4) P0(zd2.t4.class)).f444086g;
            kotlin.jvm.internal.o.f(list4, "<get-bulletCommetList>(...)");
            o0VarZ12.f(list4, true);
        }
        if (z16 && (!list.isEmpty())) {
            v1();
        }
    }

    public final void Q1(List list) {
        if (!(list == null || list.isEmpty()) && ((zd2.t4) P0(zd2.t4.class)).f444092p != -1) {
            B1().post(new uf(list, this));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveCommentPlugin", "[updateMessagesOnViewAttach] curVisiableFirstPosition:" + ((zd2.t4) P0(zd2.t4.class)).f444093q, null);
    }

    @Override // f62.b
    public View W() {
        ViewGroup relativeLayout;
        ViewGroup viewGroup = this.f3734d;
        ViewGroup viewGroup2 = this.f108689q;
        if (viewGroup2 == null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveCommentPlugin", "getCommentRootView rootParent null", null);
            return viewGroup;
        }
        if (this.P != null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveCommentPlugin", "getCommentRootView viewPagerRootView not null", null);
            View view = this.P;
            kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type android.view.View");
            return view;
        }
        LinearLayout linearLayout = (LinearLayout) viewGroup2.findViewById(R.id.eqz);
        LinearLayout linearLayout2 = (LinearLayout) viewGroup2.findViewById(R.id.f8w);
        if (v0() && linearLayout2 == null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveCommentPlugin", "getCommentRootView getLandscapeRootView", null);
            ViewParent parent = viewGroup.getParent();
            ViewGroup viewGroup3 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup3 != null) {
                viewGroup3.removeView(viewGroup);
            }
            relativeLayout = new RelativeLayout(viewGroup.getContext());
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams.removeRule(2);
            layoutParams.addRule(12);
            viewGroup.setLayoutParams(layoutParams);
            relativeLayout.addView(viewGroup);
        } else {
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveCommentPlugin", "getCommentRootView getPortraitRootView", null);
            if (linearLayout2 != null) {
                ViewParent parent2 = viewGroup.getParent();
                ViewGroup viewGroup4 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
                if (viewGroup4 != null) {
                    viewGroup4.removeView(viewGroup);
                }
                ViewParent parent3 = linearLayout2.getParent();
                ViewGroup viewGroup5 = parent3 instanceof ViewGroup ? (ViewGroup) parent3 : null;
                if (viewGroup5 != null) {
                    viewGroup5.removeView(linearLayout2);
                }
                Context context = viewGroup.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                FinderLiveBoxConstraintLayout finderLiveBoxConstraintLayout = new FinderLiveBoxConstraintLayout(context);
                ViewGroup viewGroup6 = (ViewGroup) linearLayout2.findViewById(R.id.fac);
                ViewGroup.LayoutParams layoutParams2 = viewGroup6 != null ? viewGroup6.getLayoutParams() : null;
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.bottomMargin = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 16);
                }
                LinearLayout linearLayout3 = (LinearLayout) linearLayout2.findViewById(R.id.eqz);
                ViewGroup.LayoutParams layoutParams3 = linearLayout3 != null ? linearLayout3.getLayoutParams() : null;
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
                if (marginLayoutParams2 != null) {
                    marginLayoutParams2.bottomMargin = 0;
                }
                finderLiveBoxConstraintLayout.addView(linearLayout2, new ConstraintLayout.LayoutParams(-1, -2));
                androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
                cVar.c(finderLiveBoxConstraintLayout);
                cVar.d(linearLayout2.getId(), 1, 0, 1);
                cVar.d(linearLayout2.getId(), 2, 0, 2);
                cVar.d(linearLayout2.getId(), 4, 0, 4);
                cVar.a(finderLiveBoxConstraintLayout);
                finderLiveBoxConstraintLayout.setConstraintSet(null);
                ConstraintLayout.LayoutParams layoutParams4 = new ConstraintLayout.LayoutParams(-1, -2);
                ((ViewGroup.MarginLayoutParams) layoutParams4).leftMargin = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 12);
                ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 16);
                finderLiveBoxConstraintLayout.addView(viewGroup, layoutParams4);
                androidx.constraintlayout.widget.c cVar2 = new androidx.constraintlayout.widget.c();
                cVar2.c(finderLiveBoxConstraintLayout);
                cVar2.d(viewGroup.getId(), 1, 0, 1);
                cVar2.d(viewGroup.getId(), 2, 0, 2);
                cVar2.d(viewGroup.getId(), 4, linearLayout2.getId(), 3);
                cVar2.a(finderLiveBoxConstraintLayout);
                finderLiveBoxConstraintLayout.setConstraintSet(null);
                viewGroup = finderLiveBoxConstraintLayout;
            }
            relativeLayout = viewGroup;
        }
        this.P = relativeLayout;
        kotlin.jvm.internal.o.d(relativeLayout);
        return relativeLayout;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i
    public void f1(Configuration configuration) {
        if (v0()) {
            return;
        }
        ViewGroup viewGroup = this.f3734d;
        Point pointB = com.tencent.mm.ui.nk.b(viewGroup.getContext());
        if (pointB.x >= (pointB.y / 3) * 2) {
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            layoutParams.width = pointB.x / 2;
            viewGroup.setLayoutParams(layoutParams);
            return;
        }
        r62.l lVar = (r62.l) S0().a(r62.l.class);
        int i16 = com.tencent.mm.ui.nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a).x;
        ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        int marginStart = i16 - ((ViewGroup.MarginLayoutParams) layoutParams2).getMarginStart();
        ViewGroup.LayoutParams layoutParams3 = viewGroup.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        lVar.f342842i = marginStart - ((ViewGroup.MarginLayoutParams) layoutParams3).getMarginEnd();
    }

    @Override // f62.b
    public void i(boolean z16) {
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i
    public void i1(Bundle bundle) {
        B1().post(new we(this));
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return v0() || this.N;
    }

    @Override // f62.b
    public void v(int i16) {
        if (v0()) {
            FinderMaxSizeLayout finderMaxSizeLayout = this.f108695w;
            if (i16 == -2) {
                finderMaxSizeLayout.b(i16, false);
            } else {
                int i17 = FinderMaxSizeLayout.f109750n;
                finderMaxSizeLayout.b(0, true);
            }
        }
    }

    public final void v1() throws Resources.NotFoundException {
        Boolean bool = ((zd2.v0) P0(zd2.v0.class)).f444235v3;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            if (this.f108686J != zBooleanValue) {
                System.currentTimeMillis();
                this.f108686J = zBooleanValue;
                if (zBooleanValue) {
                    L1(false);
                    x1(this, Boolean.TRUE, 0, 2, null);
                    B1().setVisibility(0);
                } else {
                    L1(true);
                }
                com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveCommentPlugin", "enableLiveRoomComment:" + zBooleanValue, null);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void w1(java.lang.Boolean r23, int r24) {
        /*
            Method dump skipped, instructions count: 289
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.vf.w1(java.lang.Boolean, int):void");
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        LiveMutableData liveMutableData;
        super.y0();
        ((r62.l) S0().a(r62.l.class)).A3().f335062i = new ce(new SoftReference(this));
        ((r62.l) S0().a(r62.l.class)).A3().f335061h = new be(new SoftReference(this));
        ((zd2.x0) S0().a(zd2.x0.class)).f444315o.observe(this, new oe(this));
        ((zd2.t4) S0().a(zd2.t4.class)).f444101y.observe(this, new pe(this));
        ((h62.h) P0(h62.h.class)).f259271f.observe(this, new qe(this));
        y62.r7 r7Var = (y62.r7) T0(y62.r7.class);
        if (r7Var != null && (liveMutableData = r7Var.A) != null) {
            liveMutableData.observe(this, new se(this));
        }
        ((zd2.t4) S0().a(zd2.t4.class)).A.observe(this, new te(this));
        ld2.u.n(this, null, null, new ve(this, null), 3, null);
    }

    public final int y1() {
        v40 v40Var = (v40) W0(v40.class);
        if (v40Var != null) {
            if (!(v40Var.u0() == 0)) {
                v40Var = null;
            }
            if (v40Var != null) {
                ul0 ul0Var = v40Var.f108632u;
                if (ul0Var == null) {
                    ul0Var = v40Var.f108633v;
                }
                if (ul0Var == null) {
                    return 0;
                }
                View viewFindViewById = ul0Var.getView().findViewById(ul0Var.m0());
                return viewFindViewById != null ? viewFindViewById.getHeight() : (int) ul0Var.getView().getResources().getDimension(R.dimen.br);
            }
        }
        View view = this.B;
        if (view != null) {
            return view.getHeight();
        }
        return 0;
    }

    public final he2.o0 z1() {
        return (he2.o0) ((oh5.n) this.G).getValue();
    }
}
