package xa2;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.d0;
import qb2.h4;
import xd2.p;
import zd2.d4;
import zd2.x0;

/* loaded from: classes3.dex */
public final class k extends e {

    /* renamed from: v */
    public int f421864v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Context context, tb2.e liveData, View root, n92.c pluginAbility, n92.e micUserInterface, n92.d dVar) {
        super(context, liveData, root, pluginAbility, micUserInterface, dVar);
        o.g(context, "context");
        o.g(liveData, "liveData");
        o.g(root, "root");
        o.g(pluginAbility, "pluginAbility");
        o.g(micUserInterface, "micUserInterface");
        this.f421864v = 1;
    }

    @Override // xa2.e
    public void k(String source) {
        ArrayList arrayList;
        ArrayList arrayList2;
        o.g(source, "source");
        if (this.f421864v == 2) {
            h4 h4Var = ((d4) this.f421841e.a(d4.class)).Y;
            boolean z16 = false;
            if (h4Var != null && h4Var.k()) {
                z16 = true;
            }
            if (z16) {
                this.f421852s.clear();
                LinkedList linkedList = new LinkedList();
                HashMap map = new HashMap();
                List list = ((d4) this.f421841e.a(d4.class)).f443714w;
                o.f(list, "<get-audienceLinkMicUserList>(...)");
                synchronized (list) {
                    arrayList2 = new ArrayList();
                    for (Object obj : list) {
                        if (!o.b(((p) obj).f422738t, Boolean.TRUE)) {
                            arrayList2.add(obj);
                        }
                    }
                }
                synchronized (arrayList2) {
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        p pVar = (p) it.next();
                        if (!o.b(pVar.f422719a, ((x0) this.f421841e.a(x0.class)).f444316p.f411178n)) {
                            map.put(Integer.valueOf(pVar.f422741w), pVar);
                            linkedList.add(pVar);
                        }
                    }
                }
                ArrayList arrayList3 = this.f421852s;
                ArrayList arrayList4 = new ArrayList(d0.q(linkedList, 10));
                Iterator it5 = linkedList.iterator();
                while (it5.hasNext()) {
                    arrayList4.add(new ga2.k((p) it5.next()));
                }
                arrayList3.addAll(arrayList4);
                this.f421851r.clear();
                ArrayList arrayList5 = new ArrayList();
                p pVar2 = (p) map.get(2);
                if (pVar2 != null) {
                    arrayList5.add(new ga2.k(pVar2));
                }
                p pVar3 = (p) map.get(3);
                if (pVar3 != null) {
                    arrayList5.add(new ga2.k(pVar3));
                }
                p pVar4 = (p) map.get(6);
                if (pVar4 != null) {
                    arrayList5.add(new ga2.k(pVar4));
                }
                p pVar5 = (p) map.get(7);
                if (pVar5 != null) {
                    arrayList5.add(new ga2.k(pVar5));
                }
                if (arrayList5.size() > 0) {
                    this.f421851r.add(new ga2.c(qa2.k.f334070d));
                    this.f421851r.addAll(arrayList5);
                }
                ArrayList arrayList6 = new ArrayList();
                p pVar6 = (p) map.get(4);
                if (pVar6 != null) {
                    arrayList6.add(new ga2.k(pVar6));
                }
                p pVar7 = (p) map.get(5);
                if (pVar7 != null) {
                    arrayList6.add(new ga2.k(pVar7));
                }
                p pVar8 = (p) map.get(8);
                if (pVar8 != null) {
                    arrayList6.add(new ga2.k(pVar8));
                }
                p pVar9 = (p) map.get(9);
                if (pVar9 != null) {
                    arrayList6.add(new ga2.k(pVar9));
                }
                if (arrayList6.size() > 0) {
                    this.f421851r.add(new ga2.c(qa2.k.f334071e));
                    this.f421851r.addAll(arrayList6);
                    return;
                }
                return;
            }
        }
        this.f421852s.clear();
        ArrayList arrayList7 = this.f421852s;
        List list2 = ((d4) this.f421841e.a(d4.class)).f443714w;
        o.f(list2, "<get-audienceLinkMicUserList>(...)");
        synchronized (list2) {
            arrayList = new ArrayList();
            for (Object obj2 : list2) {
                if (!o.b(((p) obj2).f422738t, Boolean.TRUE)) {
                    arrayList.add(obj2);
                }
            }
        }
        ArrayList arrayList8 = new ArrayList(d0.q(arrayList, 10));
        Iterator it6 = arrayList.iterator();
        while (it6.hasNext()) {
            arrayList8.add(new ga2.k((p) it6.next()));
        }
        arrayList7.addAll(arrayList8);
        m2.j(this.f421846m, "onSoloFillData applyRealSize: " + this.f421852s.size() + " audienceLinkMicUserList: " + ((d4) this.f421841e.a(d4.class)).f443714w, null);
        this.f421851r.clear();
        this.f421851r.addAll(this.f421852s);
    }

    @Override // xa2.e
    public String l() {
        return "PkAcceptPanelWidget";
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0075  */
    @Override // xa2.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void n(int r9, xd2.p r10) {
        /*
            r8 = this;
            java.lang.String r0 = "hungupUser"
            kotlin.jvm.internal.o.g(r10, r0)
            tb2.e r0 = r8.f421841e
            java.lang.Class<zd2.d4> r1 = zd2.d4.class
            androidx.lifecycle.c1 r0 = r0.a(r1)
            zd2.d4 r0 = (zd2.d4) r0
            qb2.h4 r0 = r0.Y
            if (r0 == 0) goto Lec
            boolean r1 = r0.h()
            if (r1 == 0) goto Lec
            int r0 = r0.f334440g
            r1 = 0
            r2 = 1
            if (r0 == r2) goto L90
            r3 = 2
            if (r0 == r3) goto L24
            goto Lec
        L24:
            tb2.e r0 = r8.f421841e
            java.lang.Class<zd2.p2> r3 = zd2.p2.class
            androidx.lifecycle.c1 r0 = r0.a(r3)
            zd2.p2 r0 = (zd2.p2) r0
            oh5.l r0 = r0.K3()
            java.lang.Object r3 = r0.f319907d
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            int r3 = r3.size()
            r4 = 0
            if (r3 != r2) goto L55
            java.lang.Object r3 = r0.f319907d
            java.util.List r3 = (java.util.List) r3
            java.lang.Object r3 = ph5.n0.Y(r3, r1)
            xd2.p r3 = (xd2.p) r3
            if (r3 == 0) goto L4c
            java.lang.String r3 = r3.f422719a
            goto L4d
        L4c:
            r3 = r4
        L4d:
            java.lang.String r5 = r10.f422719a
            boolean r3 = kotlin.jvm.internal.o.b(r3, r5)
            if (r3 != 0) goto L75
        L55:
            java.lang.Object r3 = r0.f319908e
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            int r3 = r3.size()
            if (r3 != r2) goto Lec
            java.lang.Object r0 = r0.f319908e
            java.util.List r0 = (java.util.List) r0
            java.lang.Object r0 = ph5.n0.Y(r0, r1)
            xd2.p r0 = (xd2.p) r0
            if (r0 == 0) goto L6d
            java.lang.String r4 = r0.f422719a
        L6d:
            java.lang.String r0 = r10.f422719a
            boolean r0 = kotlin.jvm.internal.o.b(r4, r0)
            if (r0 == 0) goto Lec
        L75:
            android.view.View r0 = r8.f421842f
            android.content.Context r0 = r0.getContext()
            android.view.View r2 = r8.f421842f
            android.content.Context r2 = r2.getContext()
            android.content.res.Resources r2 = r2.getResources()
            r3 = 2131764899(0x7f1026a3, float:1.9160944E38)
            java.lang.String r2 = r2.getString(r3)
            tw4.u7.makeText(r0, r2, r1)
            goto Lec
        L90:
            tb2.e r0 = r8.f421841e
            java.lang.Class<zd2.d4> r3 = zd2.d4.class
            androidx.lifecycle.c1 r0 = r0.a(r3)
            zd2.d4 r0 = (zd2.d4) r0
            java.util.List r0 = r0.f443714w
            java.lang.String r3 = "<get-audienceLinkMicUserList>(...)"
            kotlin.jvm.internal.o.f(r0, r3)
            monitor-enter(r0)
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Le9
            r3.<init>()     // Catch: java.lang.Throwable -> Le9
            java.util.Iterator r4 = r0.iterator()     // Catch: java.lang.Throwable -> Le9
        Lab:
            boolean r5 = r4.hasNext()     // Catch: java.lang.Throwable -> Le9
            if (r5 == 0) goto Lc7
            java.lang.Object r5 = r4.next()     // Catch: java.lang.Throwable -> Le9
            r6 = r5
            xd2.p r6 = (xd2.p) r6     // Catch: java.lang.Throwable -> Le9
            java.lang.Boolean r6 = r6.f422738t     // Catch: java.lang.Throwable -> Le9
            java.lang.Boolean r7 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> Le9
            boolean r6 = kotlin.jvm.internal.o.b(r6, r7)     // Catch: java.lang.Throwable -> Le9
            r6 = r6 ^ r2
            if (r6 == 0) goto Lab
            r3.add(r5)     // Catch: java.lang.Throwable -> Le9
            goto Lab
        Lc7:
            monitor-exit(r0)
            int r0 = r3.size()
            if (r0 != r2) goto Lec
            android.view.View r0 = r8.f421842f
            android.content.Context r0 = r0.getContext()
            android.view.View r2 = r8.f421842f
            android.content.Context r2 = r2.getContext()
            android.content.res.Resources r2 = r2.getResources()
            r3 = 2131764897(0x7f1026a1, float:1.916094E38)
            java.lang.String r2 = r2.getString(r3)
            tw4.u7.makeText(r0, r2, r1)
            goto Lec
        Le9:
            r9 = move-exception
            monitor-exit(r0)
            throw r9
        Lec:
            super.n(r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: xa2.k.n(int, xd2.p):void");
    }

    @Override // xa2.e
    public void p() throws Resources.NotFoundException {
        View view = this.f421850q;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/acceptpanel/FinderLiveMicVisitorPkAcceptPanelWidget", "showContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/widget/acceptpanel/FinderLiveMicVisitorPkAcceptPanelWidget", "showContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f421849p.setVisibility(0);
        this.f421848o.setText(this.f421842f.getContext().getResources().getString(R.string.lzd, Integer.valueOf(this.f421852s.size())));
    }

    @Override // xa2.e
    public void q() throws Resources.NotFoundException {
        View view = this.f421850q;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/mic/widget/acceptpanel/FinderLiveMicVisitorPkAcceptPanelWidget", "showEmptyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/mic/widget/acceptpanel/FinderLiveMicVisitorPkAcceptPanelWidget", "showEmptyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f421849p.setVisibility(8);
        this.f421848o.setText(this.f421842f.getContext().getResources().getString(R.string.lzv));
    }

    public void s() {
        h4 h4Var = ((d4) this.f421841e.a(d4.class)).Y;
        this.f421864v = h4Var != null ? h4Var.f334440g : 1;
        r("onBind");
    }
}
