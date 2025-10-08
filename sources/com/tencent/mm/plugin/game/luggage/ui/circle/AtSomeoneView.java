package com.tencent.mm.plugin.game.luggage.ui.circle;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import bv4.n0;
import c65.b;
import c65.c;
import com.tencent.mm.R;
import com.tencent.mm.ipcinvoker.wx_extension.x;
import com.tencent.mm.plugin.appbrand.widget.recyclerview.MRecyclerView;
import com.tencent.mm.sdk.platformtools.a3;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import ma5.g;
import mn0.h;
import ov2.m;
import ov2.n;
import rd5.t0;
import rj.j;
import xt2.f;
import z30.i;

/* loaded from: classes9.dex */
public class AtSomeoneView extends MRecyclerView implements b {
    public final c Y1;
    public Context Z1;

    /* renamed from: a2 */
    public m f131553a2;

    /* renamed from: b2 */
    public LinearLayoutManager f131554b2;

    /* renamed from: c2 */
    public j f131555c2;

    /* renamed from: d2 */
    public final List f131556d2;

    /* renamed from: e2 */
    public final List f131557e2;

    /* renamed from: f2 */
    public final List f131558f2;

    /* renamed from: g2 */
    public List f131559g2;

    /* renamed from: h2 */
    public Bundle f131560h2;

    /* renamed from: i2 */
    public int f131561i2;

    /* renamed from: j2 */
    public boolean f131562j2;

    public AtSomeoneView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.Y1 = new c();
        this.f131556d2 = new LinkedList();
        this.f131557e2 = new LinkedList();
        this.f131558f2 = new LinkedList();
        this.f131559g2 = new LinkedList();
        this.f131561i2 = -1;
        this.f131562j2 = false;
        g1();
    }

    public final void g1() {
        this.Z1 = getContext();
        this.f131555c2 = new h(30, getClass());
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.Z1);
        this.f131554b2 = linearLayoutManager;
        linearLayoutManager.Q(0);
        setLayoutManager(this.f131554b2);
        m mVar = new m(this);
        this.f131553a2 = mVar;
        setAdapter(mVar);
    }

    public m getmAdapter() {
        return this.f131553a2;
    }

    public void j1(int i16) {
        View viewFindViewByPosition = this.f131554b2.findViewByPosition(i16);
        if (viewFindViewByPosition == null) {
            return;
        }
        View viewFindViewById = viewFindViewByPosition.findViewById(R.id.a5w);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/game/luggage/ui/circle/AtSomeoneView", "cancelAt", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(viewFindViewById, "com/tencent/mm/plugin/game/luggage/ui/circle/AtSomeoneView", "cancelAt", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public void k1(n nVar) {
        cv2.a aVar = new cv2.a(this.f131560h2);
        if (a3.q()) {
            g gVarJ = aVar.j();
            gVarJ.m(this);
            gVarJ.s(new ov2.g(this, nVar));
        } else {
            ((i) ((x) n0.c(x.class))).da(aVar.f66557f, new ov2.h(this, nVar), this);
        }
    }

    @Override // c65.b
    public void keep(c65.a aVar) {
        this.Y1.keep(aVar);
    }

    public void l1(String str) {
        List list;
        if (Objects.equals(str, "")) {
            list = this.f131556d2;
            this.f131562j2 = false;
        } else {
            this.f131562j2 = true;
            this.f131561i2 = -1;
            LinkedList linkedList = new LinkedList();
            for (f fVar : this.f131556d2) {
                if (fVar.f427620e.contains(str)) {
                    if (((LinkedList) this.f131557e2).contains(fVar)) {
                        this.f131561i2++;
                    }
                    linkedList.add(fVar);
                }
            }
            list = linkedList;
        }
        ((t0) t0.f344539d).B(new ov2.j(this, list));
    }

    public void m1(List list, List list2) {
        boolean z16;
        ((LinkedList) this.f131556d2).clear();
        ((LinkedList) this.f131556d2).addAll(list);
        if (list.size() != 0) {
            this.f131561i2 = list.size() - 1;
        } else {
            this.f131561i2 = -1;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            f fVar = (f) it.next();
            Iterator it5 = list.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    z16 = true;
                    break;
                } else if (((f) it5.next()).f427619d.equals(fVar.f427619d)) {
                    z16 = false;
                    break;
                }
            }
            if (z16) {
                ((LinkedList) this.f131556d2).add(fVar);
            }
        }
        ((t0) t0.f344539d).B(new ov2.i(this));
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Iterator it = ((h) this.f131555c2).values().iterator();
        while (it.hasNext()) {
            ((Bitmap) it.next()).recycle();
        }
        ((on0.f) this.f131555c2).clear();
        this.Y1.dead();
    }

    public void setSelectedDatas(List<String> list) {
        this.f131559g2 = list;
    }

    public AtSomeoneView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.Y1 = new c();
        this.f131556d2 = new LinkedList();
        this.f131557e2 = new LinkedList();
        this.f131558f2 = new LinkedList();
        this.f131559g2 = new LinkedList();
        this.f131561i2 = -1;
        this.f131562j2 = false;
        g1();
    }
}
