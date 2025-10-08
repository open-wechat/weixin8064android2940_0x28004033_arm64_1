package com.tencent.mm.plugin.taskbar.ui.section.weapp;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.feature.appbrand.support.c0;
import com.tencent.mm.plugin.appbrand.appusage.LocalUsageInfo;
import com.tencent.mm.plugin.appbrand.appusage.y5;
import com.tencent.mm.plugin.appbrand.widget.desktop.AppBrandDesktopDragView;
import com.tencent.mm.plugin.appbrand.widget.desktop.DragFeatureView;
import com.tencent.mm.plugin.appbrand.widget.desktop.DragRecyclerView;
import com.tencent.mm.plugin.appbrand.widget.recent.h;
import com.tencent.mm.plugin.appbrand.widget.recent.v;
import com.tencent.mm.plugin.taskbar.ui.section.weapp.TaskBarSectionWeAppRecyclerView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.g0;
import i44.b0;
import i44.d0;
import i44.e0;
import i44.f0;
import i44.i0;
import i44.j0;
import is4.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import l44.a0;
import oy1.e;
import td1.k0;
import td1.l0;
import td1.m0;
import td1.n0;
import tw4.e1;
import wq4.w20;
import xr.c;
import yr.i3;
import yr.j;
import yr.j3;

/* loaded from: classes9.dex */
public class TaskBarSectionWeAppRecyclerView extends DragRecyclerView {

    /* renamed from: m2 */
    public static final /* synthetic */ int f162805m2 = 0;
    public List X1;
    public final List Y1;
    public c2 Z1;

    /* renamed from: a2 */
    public b0 f162806a2;

    /* renamed from: b2 */
    public boolean f162807b2;

    /* renamed from: c2 */
    public j0 f162808c2;

    /* renamed from: d2 */
    public int f162809d2;

    /* renamed from: e2 */
    public Toast f162810e2;

    /* renamed from: f2 */
    public m0 f162811f2;

    /* renamed from: g2 */
    public int f162812g2;

    /* renamed from: h2 */
    public int f162813h2;

    /* renamed from: i2 */
    public int f162814i2;

    /* renamed from: j2 */
    public int f162815j2;

    /* renamed from: k2 */
    public final k0 f162816k2;

    /* renamed from: l2 */
    public final l0 f162817l2;

    public TaskBarSectionWeAppRecyclerView(Context context) throws Resources.NotFoundException {
        super(context);
        this.X1 = new ArrayList();
        this.Y1 = new ArrayList();
        this.Z1 = null;
        this.f162807b2 = false;
        this.f162809d2 = 0;
        this.f162812g2 = 1;
        this.f162813h2 = -1;
        this.f162814i2 = -1;
        this.f162815j2 = 0;
        this.f162816k2 = new e0(this);
        this.f162817l2 = new f0(this);
        i1(context);
    }

    private void i1(Context context) throws Resources.NotFoundException {
        setLayoutManager(new d0(this, context, 4, 1, false));
        i0 i0Var = new i0(this);
        this.Z1 = i0Var;
        setAdapter(i0Var);
        j1();
        u1(context, a.B(getContext()));
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i16) {
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.desktop.DragRecyclerView, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            h1();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final boolean f1(n0 n0Var) {
        ((c) ((i3) bv4.n0.c(i3.class))).getClass();
        h hVarA = v.f86786a.a();
        LocalUsageInfo localUsageInfo = n0Var.f363664a;
        if (hVarA == null || localUsageInfo == null) {
            return false;
        }
        m2.j("MicroMsg.TaskBarSectionWeAppRecyclerView", "addStarImpl %s", localUsageInfo.f71958h);
        int i16 = n0Var.f363665b;
        int i17 = localUsageInfo.f71956f;
        String str = localUsageInfo.f71954d;
        int iFc = i16 == 7 ? hVarA.Fc(str, i17, false) : hVarA.Fc(str, i17, true);
        if (iFc == 0) {
            m2.j("MicroMsg.TaskBarSectionWeAppRecyclerView", "jacob add ok", null);
            t1(true);
        } else if (iFc == -2) {
            g0 g0VarX = e1.x(getContext(), getContext().getResources().getString(R.string.ky, Integer.valueOf(((y5) bv4.n0.c(y5.class)).P6())), "", getContext().getResources().getString(R.string.x1), null);
            if (g0VarX != null) {
                g0VarX.l(true);
                g0VarX.setCanceledOnTouchOutside(false);
                g0VarX.show();
            }
        } else if (iFc == -3) {
            g0 g0VarX2 = e1.x(getContext(), getContext().getResources().getString(R.string.j6), "", getContext().getResources().getString(R.string.x1), null);
            if (g0VarX2 != null) {
                g0VarX2.l(true);
                g0VarX2.setCanceledOnTouchOutside(false);
                g0VarX2.show();
            }
        } else {
            co.a.makeText(getContext(), getContext().getString(R.string.ke), 0).show();
        }
        return iFc == 0;
    }

    public void g1(int i16, n0 n0Var) {
        this.f162808c2.c(n0Var, i16);
    }

    public List<n0> getDataList() {
        return this.X1;
    }

    public int getMaxCount() {
        if (!this.f162808c2.m()) {
            return 8;
        }
        ((c0) ((j) bv4.n0.c(j.class))).getClass();
        int i16 = com.tencent.mm.plugin.appbrand.appusage.j0.f72063b;
        if (i16 == 0) {
            w20 w20VarB = com.tencent.mm.plugin.appbrand.appusage.j0.b();
            i16 = w20VarB != null ? w20VarB.f413086f : 0;
            com.tencent.mm.plugin.appbrand.appusage.j0.f72063b = i16;
        }
        return i16 == 1 ? 4 : 8;
    }

    public int getShowCount() {
        return this.Y1.size();
    }

    public int getShowDataSize() {
        return this.Y1.size();
    }

    public int getShowLines() {
        return this.f162812g2;
    }

    public List<n0> getShowList() {
        return this.Y1;
    }

    public void h1() {
        if (this.f162811f2 == null) {
            View rootView = getRootView();
            if (rootView == null) {
                return;
            } else {
                this.f162811f2 = (m0) rootView.findViewById(R.id.d4h);
            }
        }
        m2.j("MicroMsg.TaskBarSectionWeAppRecyclerView", "configDragFeatureView", null);
        this.f162811f2.setRecyclerView(this);
        this.f162811f2.setList(this.Y1);
        this.f162811f2.setAppBrandDragCallback(this.f162816k2);
        this.f162811f2.setViewWidth(this.f162809d2);
        if (((e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_weapp_reorder, 1) == 1) {
            this.f162811f2.setCanMyWeAppMove(true);
        } else {
            this.f162811f2.setCanMyWeAppMove(false);
        }
        j0 j0Var = this.f162808c2;
        if (j0Var == null || !j0Var.m()) {
            ((DragFeatureView) this.f162811f2).e(false);
        } else {
            ((DragFeatureView) this.f162811f2).e(true);
        }
        this.f162811f2.setShouldDoDeleteAnimation(false);
        this.f162811f2.setSectionCallback(this.f162817l2);
        this.V1 = (DragFeatureView) this.f162811f2;
    }

    public void j1() {
        this.f162806a2 = new b0();
        setItemAnimator(this.f162806a2);
    }

    public final boolean k1() {
        return ((a0) bv4.n0.c(a0.class)).isTeenMode() && ((a0) bv4.n0.c(a0.class)).Ob() != 1;
    }

    public void l1() {
        m2.j("MicroMsg.TaskBarSectionWeAppRecyclerView", "notifyDataChanged", null);
        getAdapter().notifyDataSetChanged();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/taskbar/ui/section/weapp/TaskBarSectionWeAppRecyclerView", "notifyDataChanged", "()V", "Undefined", "scrollToPosition", "(I)V");
        Z0(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(this, "com/tencent/mm/plugin/taskbar/ui/section/weapp/TaskBarSectionWeAppRecyclerView", "notifyDataChanged", "()V", "Undefined", "scrollToPosition", "(I)V");
    }

    public void m1(h3 h3Var, View view, n0 n0Var, int i16) {
        j0 j0Var = this.f162808c2;
        if (j0Var != null) {
            j0Var.o(h3Var, view, n0Var, i16);
        }
    }

    public void n1(int i16, boolean z16, boolean z17) {
        m2.j("MicroMsg.TaskBarSectionWeAppRecyclerView", "onDragStateChange %d %b %b", Integer.valueOf(i16), Boolean.valueOf(z16), Boolean.valueOf(z17));
        if (k1()) {
            return;
        }
        j0 j0Var = this.f162808c2;
        if (j0Var == null || !j0Var.m()) {
            j0 j0Var2 = this.f162808c2;
            if (j0Var2 != null) {
                j0Var2.n(z16);
            }
            if (!z16 && !z17 && this.f162807b2) {
                n0 n0Var = (n0) ((ArrayList) this.Y1).get(i16);
                boolean zF1 = f1(n0Var);
                m2.j("MicroMsg.TaskBarSectionWeAppRecyclerView", "addStar %d\uff0c add:%b", Integer.valueOf(i16), Boolean.valueOf(zF1));
                if (zF1) {
                    this.f162808c2.d(i16, new n0(n0Var));
                }
            }
            this.f162807b2 = false;
        }
    }

    public void o1(float f16, float f17) {
        if (k1()) {
            return;
        }
        j0 j0Var = this.f162808c2;
        if (j0Var != null) {
            this.f162807b2 = j0Var.a(f16, f17);
        }
        if (this.f162808c2.m()) {
            AppBrandDesktopDragView appBrandDesktopDragView = (AppBrandDesktopDragView) this.f162811f2;
            this.f162807b2 = appBrandDesktopDragView.c(f16, f17) && appBrandDesktopDragView.d(f16);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        setClipChildren(false);
        View rootView = getRootView();
        for (View view = (View) getParent(); view != rootView && (view instanceof ViewGroup); view = (View) view.getParent()) {
            ((ViewGroup) view).setClipChildren(false);
            if (view instanceof RecyclerView) {
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onMeasure(int i16, int i17) throws Resources.NotFoundException {
        super.onMeasure(i16, i17);
        if (getMeasuredWidth() != this.f162809d2) {
            int measuredWidth = getMeasuredWidth();
            this.f162809d2 = measuredWidth;
            m0 m0Var = this.f162811f2;
            if (m0Var != null) {
                m0Var.setViewWidth(measuredWidth);
            }
            this.f162815j2 = 0;
            if (D0() || getScrollState() != 0) {
                v1();
            } else {
                u1(getContext(), this.f162809d2);
            }
        }
    }

    public void p1() {
        j0 j0Var = this.f162808c2;
        if (j0Var != null) {
            j0Var.e();
        }
    }

    public void q1(td1.a aVar) {
        this.f162808c2.h((n0) this.X1.get(aVar.getAdapterPosition()), false);
    }

    public void r1(int i16) {
        m2.j("MicroMsg.TaskBarSectionWeAppRecyclerView", "remove item %d", Integer.valueOf(i16));
        t1(false);
        List list = this.Y1;
        ArrayList arrayList = (ArrayList) list;
        arrayList.remove(i16);
        n0 n0Var = (n0) this.X1.remove(i16);
        if (this.X1.size() > arrayList.size()) {
            arrayList.add((n0) this.X1.get(arrayList.size()));
        }
        this.Z1.notifyItemRemoved(i16);
        if (this.X1.size() >= getMaxCount()) {
            this.Z1.notifyItemInserted(getMaxCount() - 1);
        }
        c2 c2Var = this.Z1;
        c2Var.notifyItemRangeChanged(0, c2Var.getItemCount(), Boolean.TRUE);
        g1(i16, n0Var);
        this.f162812g2 = ((ArrayList) list).size() > 3 ? 2 : 1;
    }

    public boolean s1() {
        return true;
    }

    public void setDataList(List<n0> list) {
        Integer numValueOf = Integer.valueOf(this.X1.size());
        List list2 = this.Y1;
        ArrayList arrayList = (ArrayList) list2;
        m2.j("MicroMsg.TaskBarSectionWeAppRecyclerView", "setDateList now:%d showing:%d new:%d", numValueOf, Integer.valueOf(arrayList.size()), Integer.valueOf(list.size()));
        this.X1 = new ArrayList(list);
        arrayList.clear();
        this.f162812g2 = ((ArrayList) list2).size() > 3 ? 2 : 1;
        int iMin = Math.min(this.X1.size(), getMaxCount());
        for (int i16 = 0; i16 < iMin; i16++) {
            arrayList.add((n0) this.X1.get(i16));
        }
    }

    public void setItemTitleColor(int i16) {
        m2.j("MicroMsg.TaskBarSectionWeAppRecyclerView", "setItemTitleColor, itemTitleColor: %d", Integer.valueOf(i16));
        this.f162814i2 = i16;
    }

    public void setLineGap(int i16) throws Resources.NotFoundException {
        m2.j("MicroMsg.TaskBarSectionWeAppRecyclerView", "setLineGap, lineGap: %d", Integer.valueOf(i16));
        this.f162813h2 = i16;
        u1(getContext(), this.f162809d2);
    }

    public void setWeAppCallback(j0 j0Var) throws Resources.NotFoundException {
        this.f162808c2 = j0Var;
        u1(getContext(), this.f162809d2);
    }

    public final void t1(boolean z16) {
        Toast toast = this.f162810e2;
        if (toast != null) {
            toast.cancel();
        }
        this.f162810e2 = co.a.makeText(getContext(), "", 0);
        View viewInflate = View.inflate(getContext(), R.layout.rq, null);
        this.f162810e2.setGravity(17, 0, 0);
        this.f162810e2.setView(viewInflate);
        ((TextView) this.f162810e2.getView().findViewById(R.id.oe3)).setText(z16 ? R.string.rz : R.string.l3);
        this.f162810e2.show();
    }

    public final void u1(Context context, int i16) throws Resources.NotFoundException {
        int iF = this.f162813h2;
        if (-1 == iF) {
            iF = a.f(context, R.dimen.dv);
        }
        int i17 = iF;
        j3 j3Var = (j3) bv4.n0.c(j3.class);
        float f16 = a.f(context, R.dimen.d7);
        ((xr.e) j3Var).getClass();
        float fA = vd1.c.f380968a.a(this, f16, i16, i17, 0, 0);
        j0 j0Var = this.f162808c2;
        if (j0Var != null) {
            j0Var.g(fA);
        }
    }

    public final void v1() {
        int i16 = this.f162815j2;
        if (i16 > 3) {
            m2.j("MicroMsg.TaskBarSectionWeAppRecyclerView", "update item offset delay count reach max", null);
        } else {
            this.f162815j2 = i16 + 1;
            postDelayed(new Runnable() { // from class: i44.c0$$a
                @Override // java.lang.Runnable
                public final void run() throws Resources.NotFoundException {
                    int i17 = TaskBarSectionWeAppRecyclerView.f162805m2;
                    TaskBarSectionWeAppRecyclerView taskBarSectionWeAppRecyclerView = this.f266761d;
                    if (taskBarSectionWeAppRecyclerView.D0() || taskBarSectionWeAppRecyclerView.getScrollState() != 0) {
                        taskBarSectionWeAppRecyclerView.v1();
                    } else {
                        taskBarSectionWeAppRecyclerView.u1(taskBarSectionWeAppRecyclerView.getContext(), taskBarSectionWeAppRecyclerView.f162809d2);
                    }
                }
            }, 300L);
        }
    }

    public TaskBarSectionWeAppRecyclerView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.X1 = new ArrayList();
        this.Y1 = new ArrayList();
        this.Z1 = null;
        this.f162807b2 = false;
        this.f162809d2 = 0;
        this.f162812g2 = 1;
        this.f162813h2 = -1;
        this.f162814i2 = -1;
        this.f162815j2 = 0;
        this.f162816k2 = new e0(this);
        this.f162817l2 = new f0(this);
        i1(context);
    }

    public TaskBarSectionWeAppRecyclerView(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        this.X1 = new ArrayList();
        this.Y1 = new ArrayList();
        this.Z1 = null;
        this.f162807b2 = false;
        this.f162809d2 = 0;
        this.f162812g2 = 1;
        this.f162813h2 = -1;
        this.f162814i2 = -1;
        this.f162815j2 = 0;
        this.f162816k2 = new e0(this);
        this.f162817l2 = new f0(this);
        i1(context);
    }
}
