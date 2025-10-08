package com.tencent.mm.plugin.downloader_app.ui;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.plugin.appbrand.widget.recyclerview.MRecyclerView;
import com.tencent.mm.plugin.downloader_app.model.p;
import com.tencent.mm.plugin.downloader_app.model.q;
import com.tencent.mm.plugin.downloader_app.model.q0;
import com.tencent.mm.plugin.downloader_app.model.s;
import com.tencent.mm.plugin.downloader_app.model.t;
import com.tencent.mm.plugin.downloader_app.model.x;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import r75.a0;
import vu2.d;
import vu2.e;
import ys1.a1;
import ys1.m;
import ys1.m0;
import ys1.n0;
import ys1.r0;
import ys1.t0;
import ys1.u0;
import ys1.v;
import ys1.v0;
import ys1.w;
import ys1.w0;
import ys1.x0;
import ys1.y0;
import ys1.z;
import ys1.z0;

/* loaded from: classes9.dex */
public class TaskListView extends MRecyclerView implements a0 {

    /* renamed from: l2 */
    public static final /* synthetic */ int f92043l2 = 0;
    public r0 Y1;
    public final Map Z1;

    /* renamed from: a2 */
    public w f92044a2;

    /* renamed from: b2 */
    public v f92045b2;

    /* renamed from: c2 */
    public boolean f92046c2;

    /* renamed from: d2 */
    public m0 f92047d2;

    /* renamed from: e2 */
    public final s f92048e2;

    /* renamed from: f2 */
    public final p f92049f2;

    /* renamed from: g2 */
    public final q f92050g2;

    /* renamed from: h2 */
    public final com.tencent.mm.plugin.downloader_app.model.v f92051h2;

    /* renamed from: i2 */
    public final t f92052i2;

    /* renamed from: j2 */
    public final com.tencent.mm.plugin.downloader_app.model.w f92053j2;

    /* renamed from: k2 */
    public boolean f92054k2;

    public TaskListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.Z1 = new HashMap();
        this.f92048e2 = new t0(this);
        this.f92049f2 = new u0(this);
        this.f92050g2 = new v0(this);
        this.f92051h2 = new w0(this);
        this.f92052i2 = new x0(this);
        this.f92053j2 = new y0(this);
        this.f92054k2 = true;
    }

    public int getSize() {
        return this.Y1.f439187d.size();
    }

    public void j1() {
        this.f92046c2 = false;
        w wVar = this.f92044a2;
        if (wVar != null) {
            ((m) wVar).a(false);
        }
        this.Y1.getClass();
        if (this.Y1.f439187d.size() <= 5) {
            ((DownloadMainUI) getContext()).N6(true);
            return;
        }
        for (q0 q0Var : ((HashMap) this.Z1).values()) {
            q0Var.f91940a = false;
            q0Var.f91941b = false;
        }
        r0 r0Var = this.Y1;
        r0Var.f439193m = true;
        r0Var.notifyDataSetChanged();
        this.f92054k2 = true;
    }

    public final void k1(q0 q0Var) {
        r0 r0Var = this.Y1;
        r0Var.f439187d.remove(q0Var);
        e eVar = r0Var.f439187d;
        synchronized (eVar.f386198d) {
            boolean z16 = false;
            int size = 0;
            while (true) {
                try {
                    if (size >= eVar.size()) {
                        size = 0;
                        break;
                    }
                    if (Integer.compare(q0Var.f91942c, Integer.valueOf(((q0) ((d) eVar.get(size))).f91942c).intValue()) <= 0) {
                        z16 = true;
                        break;
                    }
                    size++;
                } catch (Throwable th6) {
                    throw th6;
                }
            }
            if (!z16) {
                size = eVar.size();
            }
            eVar.add(size, q0Var);
        }
        com.tencent.mm.ipcinvoker.w0.c(true, new n0(r0Var));
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        s sVar = this.f92048e2;
        LinkedList linkedList = x.f91965f;
        if (!linkedList.contains(sVar)) {
            linkedList.add(sVar);
        }
        x.f91960a.add(this.f92049f2);
        x.f91961b.add(this.f92050g2);
        x.f91963d.add(this.f92051h2);
        t tVar = this.f92052i2;
        LinkedList linkedList2 = x.f91964e;
        if (!linkedList2.contains(tVar)) {
            linkedList2.add(tVar);
        }
        com.tencent.mm.plugin.downloader_app.model.w wVar = this.f92053j2;
        LinkedList linkedList3 = x.f91966g;
        if (linkedList3.contains(wVar)) {
            return;
        }
        linkedList3.add(wVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        x.f91965f.remove(this.f92048e2);
        x.f91960a.remove(this.f92049f2);
        x.f91961b.remove(this.f92050g2);
        x.f91963d.remove(this.f92051h2);
        x.f91964e.remove(this.f92052i2);
        x.f91966g.remove(this.f92053j2);
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        setLayoutManager(new LinearLayoutManager(getContext()));
        r0 r0Var = new r0(getContext());
        this.Y1 = r0Var;
        r0Var.f439194n = this.f92047d2;
        setAdapter(r0Var);
        N(new z(getResources()));
        setOnItemLongClickListener(new z0(this));
        setOnItemClickListener(new a1(this));
    }

    public void setData(LinkedList<q0> linkedList) {
        Iterator<q0> it = linkedList.iterator();
        while (it.hasNext()) {
            q0 next = it.next();
            if (!x8.K0(next.f91945f)) {
                ((HashMap) this.Z1).put(next.f91945f, next);
            }
        }
        r0 r0Var = this.Y1;
        e eVar = r0Var.f439187d;
        eVar.clear();
        Iterator<q0> it5 = linkedList.iterator();
        while (it5.hasNext()) {
            eVar.e(it5.next());
        }
        eVar.e(new q0(1));
        eVar.e(new q0(3));
        eVar.e(new q0(5));
        eVar.e(new q0(7));
        r0Var.notifyDataSetChanged();
    }

    public void setOnItemButtonClickListener(m0 m0Var) {
        this.f92047d2 = m0Var;
        r0 r0Var = this.Y1;
        if (r0Var != null) {
            r0Var.f439194n = m0Var;
        }
    }
}
