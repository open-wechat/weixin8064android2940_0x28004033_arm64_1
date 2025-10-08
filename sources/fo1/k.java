package fo1;

import android.content.Context;
import android.os.Looper;
import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.choosemsgfile.logic.ui.w;
import com.tencent.mm.plugin.fav.ui.o1;
import com.tencent.mm.plugin.fav.ui.p6;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.sdk.platformtools.u2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.e2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.widget.MMPinProgressBtn;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import nt0.g9;
import nt0.w1;
import r53.i3;
import rg0.j1;
import rt.z;
import x90.x;

/* loaded from: classes13.dex */
public class k extends a {

    /* renamed from: f, reason: collision with root package name */
    public rn0.q f232290f;

    /* renamed from: g, reason: collision with root package name */
    public final String f232291g;

    /* renamed from: h, reason: collision with root package name */
    public String f232292h;

    /* renamed from: i, reason: collision with root package name */
    public String f232293i;

    /* renamed from: j, reason: collision with root package name */
    public Integer f232294j;

    /* renamed from: k, reason: collision with root package name */
    public String f232295k;

    /* renamed from: l, reason: collision with root package name */
    public String f232296l;

    public k(w wVar, i8 i8Var, String str) {
        super(wVar, i8Var);
        this.f232291g = str;
    }

    @Override // fo1.a
    public String c() {
        return m() != null ? x8.u1(m().f347455n, "") : "";
    }

    @Override // fo1.a
    public String d() {
        if (m() == null) {
            return "";
        }
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(this.f232291g, true);
        if (d3VarN != null) {
            this.f232293i = d3VarN.k2();
        }
        return m().f347423f;
    }

    @Override // fo1.a
    public long e() {
        if (m() != null) {
            return m().f347447l;
        }
        return 0L;
    }

    @Override // fo1.a
    public int h() {
        return 1;
    }

    @Override // fo1.a
    public void j(h3 h3Var, int i16, a aVar) {
        String strN;
        boolean zContainsKey;
        r rVar = (r) h3Var;
        rVar.f232317d.setTag(this);
        rVar.f232322i.setTag(this);
        ((com.tencent.mm.feature.avatar.w) ((z) n0.c(z.class))).aa(rVar.f232318e, p());
        x xVar = (x) n0.c(x.class);
        Context context = ((com.tencent.mm.plugin.choosemsgfile.logic.ui.a) this.f232273a).f90142d.getContext();
        if (!x8.K0(n())) {
            strN = n();
        } else if (x8.K0(o())) {
            if (this.f232293i == null) {
                d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(this.f232291g, true);
                if (d3VarN != null) {
                    this.f232293i = d3VarN.k2();
                } else {
                    this.f232293i = "";
                }
            }
            strN = this.f232293i;
        } else {
            strN = o();
        }
        TextView textView = rVar.f232319f;
        float textSize = textView.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(a0.j(context, strN, textSize));
        rVar.f232320g.setText(p6.c(b(), g()));
        if (this.f232294j == null) {
            r02.e eVar = (r02.e) n0.c(r02.e.class);
            String strC = c();
            ((a00.e) eVar).getClass();
            this.f232294j = Integer.valueOf(o1.d(strC));
        }
        rVar.f232324n.setImageResource(this.f232294j.intValue());
        rVar.f232325o.setText(d());
        long jE = e();
        TextView textView2 = rVar.f232326p;
        if (jE == 0) {
            textView2.setText(x8.e0(e()));
        } else {
            textView2.setText(c().toUpperCase() + " " + x8.e0(e()));
        }
        if (aVar == null || aVar.h() != 1) {
            View view = rVar.f232329s;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/choosemsgfile/logic/model/MsgItemListFile", "onBindViewHolder", "(Lcom/tencent/mm/plugin/choosemsgfile/logic/model/ViewHolderList;ILcom/tencent/mm/plugin/choosemsgfile/logic/model/MsgItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/choosemsgfile/logic/model/MsgItemListFile", "onBindViewHolder", "(Lcom/tencent/mm/plugin/choosemsgfile/logic/model/ViewHolderList;ILcom/tencent/mm/plugin/choosemsgfile/logic/model/MsgItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view2 = rVar.f232329s;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/choosemsgfile/logic/model/MsgItemListFile", "onBindViewHolder", "(Lcom/tencent/mm/plugin/choosemsgfile/logic/model/ViewHolderList;ILcom/tencent/mm/plugin/choosemsgfile/logic/model/MsgItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/choosemsgfile/logic/model/MsgItemListFile", "onBindViewHolder", "(Lcom/tencent/mm/plugin/choosemsgfile/logic/model/ViewHolderList;ILcom/tencent/mm/plugin/choosemsgfile/logic/model/MsgItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        CheckBox checkBox = rVar.f232321h;
        checkBox.setVisibility(0);
        View view3 = rVar.f232322i;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/choosemsgfile/logic/model/MsgItemListFile", "onBindViewHolder", "(Lcom/tencent/mm/plugin/choosemsgfile/logic/model/ViewHolderList;ILcom/tencent/mm/plugin/choosemsgfile/logic/model/MsgItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/choosemsgfile/logic/model/MsgItemListFile", "onBindViewHolder", "(Lcom/tencent/mm/plugin/choosemsgfile/logic/model/ViewHolderList;ILcom/tencent/mm/plugin/choosemsgfile/logic/model/MsgItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        rVar.f232327q.setVisibility(8);
        rVar.f232328r.setVisibility(8);
        rVar.f232323m.setVisibility(8);
        boolean zI = i();
        LinearLayout linearLayout = rVar.f232317d;
        if (zI) {
            linearLayout.setAlpha(1.0f);
        } else {
            linearLayout.setAlpha(0.6f);
        }
        if (Looper.getMainLooper() == Looper.myLooper()) {
            q(rVar);
        } else {
            x3.h(new j(this, rVar));
        }
        go1.b bVarA = a();
        long jF = f();
        Map map = bVarA.f254801b;
        if (map == null) {
            zContainsKey = false;
        } else {
            zContainsKey = ((ConcurrentHashMap) map).containsKey(Long.valueOf(jF));
        }
        if (zContainsKey) {
            checkBox.setChecked(true);
        } else {
            checkBox.setChecked(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001d  */
    @Override // fo1.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void k(android.view.View r5, fo1.a r6) {
        /*
            r4 = this;
            go1.b r5 = r4.a()
            long r0 = r4.f()
            monitor-enter(r5)
            java.util.Set r6 = r5.f254803d     // Catch: java.lang.Throwable -> L54
            r2 = 1
            r3 = 0
            if (r6 == 0) goto L1d
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> L54
            java.util.HashSet r6 = (java.util.HashSet) r6     // Catch: java.lang.Throwable -> L54
            boolean r6 = r6.contains(r0)     // Catch: java.lang.Throwable -> L54
            if (r6 == 0) goto L1d
            r6 = r2
            goto L1e
        L1d:
            r6 = r3
        L1e:
            monitor-exit(r5)
            if (r6 != 0) goto L53
            int r5 = r4.f232277e
            r6 = 4
            if (r5 == r6) goto L2b
            r6 = 5
            if (r5 != r6) goto L2a
            goto L2b
        L2a:
            r2 = r3
        L2b:
            if (r2 == 0) goto L2e
            goto L53
        L2e:
            boolean r5 = r4.i()
            if (r5 == 0) goto L46
            android.content.Context r5 = r4.b()
            long r0 = r4.f()
            com.tencent.mm.storage.i8 r6 = r4.f232274b
            java.lang.String r6 = r6.V0()
            go1.d.c(r5, r0, r6)
            goto L53
        L46:
            android.content.Context r5 = r4.b()
            go1.b r6 = r4.a()
            int r6 = r6.f254800a
            go1.d.h(r5, r6)
        L53:
            return
        L54:
            r6 = move-exception
            monitor-exit(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: fo1.k.k(android.view.View, fo1.a):void");
    }

    @Override // fo1.a
    public void l(h3 h3Var) {
        r rVar = (r) h3Var;
        if (Looper.getMainLooper() == Looper.myLooper()) {
            q(rVar);
        } else {
            x3.h(new j(this, rVar));
        }
    }

    public final rn0.q m() {
        if (this.f232290f == null) {
            this.f232290f = rn0.q.u(this.f232274b.j());
        }
        return this.f232290f;
    }

    public final String n() {
        if (this.f232296l == null) {
            d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(this.f232291g, true);
            if (d3VarN != null) {
                this.f232296l = d3VarN.F0();
            } else {
                this.f232296l = "";
            }
        }
        return this.f232296l;
    }

    public final String o() {
        if (this.f232295k == null) {
            String str = this.f232291g;
            e2 e2VarG0 = d3.E4(str) ? ((zn1.a) ((ao1.f) j1.s(ao1.f.class))).a().G0(str) : null;
            if (e2VarG0 != null) {
                this.f232295k = e2VarG0.I0(p());
            } else {
                this.f232295k = "";
            }
        }
        return this.f232295k;
    }

    public String p() {
        if (this.f232292h == null) {
            boolean zE4 = d3.E4(this.f232291g);
            u2 u2Var = go1.d.f254804a;
            i8 i8Var = this.f232274b;
            if (i8Var != null) {
                if (i8Var.J0() == 1) {
                    strS = w1.s();
                } else {
                    strS = zE4 ? g9.s(i8Var.j()) : null;
                    if (x8.K0(strS)) {
                        strS = i8Var.V0();
                    }
                }
            }
            this.f232292h = strS;
        }
        return this.f232292h;
    }

    public final void q(r rVar) {
        int i16 = this.f232277e;
        if (i16 == 0) {
            rVar.f232327q.setVisibility(8);
            rVar.f232328r.setVisibility(8);
            CheckBox checkBox = rVar.f232321h;
            checkBox.setVisibility(0);
            View view = rVar.f232322i;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/choosemsgfile/logic/model/MsgItemListFile", "updateStateInner", "(Lcom/tencent/mm/plugin/choosemsgfile/logic/model/ViewHolderList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/choosemsgfile/logic/model/MsgItemListFile", "updateStateInner", "(Lcom/tencent/mm/plugin/choosemsgfile/logic/model/ViewHolderList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            checkBox.setChecked(false);
            rVar.f232323m.setVisibility(8);
            return;
        }
        if (i16 == 1) {
            rVar.f232327q.setVisibility(0);
            rVar.f232328r.setVisibility(8);
            rVar.f232321h.setVisibility(8);
            View view2 = rVar.f232322i;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/choosemsgfile/logic/model/MsgItemListFile", "updateStateInner", "(Lcom/tencent/mm/plugin/choosemsgfile/logic/model/ViewHolderList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/choosemsgfile/logic/model/MsgItemListFile", "updateStateInner", "(Lcom/tencent/mm/plugin/choosemsgfile/logic/model/ViewHolderList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            rVar.f232323m.setVisibility(8);
            return;
        }
        if (i16 == 2) {
            rVar.f232327q.setVisibility(0);
            MMPinProgressBtn mMPinProgressBtn = rVar.f232328r;
            mMPinProgressBtn.setVisibility(0);
            rVar.f232321h.setVisibility(8);
            View view3 = rVar.f232322i;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/choosemsgfile/logic/model/MsgItemListFile", "updateStateInner", "(Lcom/tencent/mm/plugin/choosemsgfile/logic/model/ViewHolderList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/choosemsgfile/logic/model/MsgItemListFile", "updateStateInner", "(Lcom/tencent/mm/plugin/choosemsgfile/logic/model/ViewHolderList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            rVar.f232323m.setVisibility(8);
            long j16 = this.f232276d;
            if (j16 > 0) {
                int i17 = (int) ((this.f232275c / j16) * 100.0f);
                if (i17 == -1 || i17 >= 100) {
                    mMPinProgressBtn.setProgress(100);
                    return;
                } else {
                    mMPinProgressBtn.setProgress(i17);
                    return;
                }
            }
            return;
        }
        if (i16 == 3) {
            rVar.f232327q.setVisibility(8);
            rVar.f232328r.setVisibility(8);
            rVar.f232321h.setVisibility(0);
            View view4 = rVar.f232322i;
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/choosemsgfile/logic/model/MsgItemListFile", "updateStateInner", "(Lcom/tencent/mm/plugin/choosemsgfile/logic/model/ViewHolderList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/choosemsgfile/logic/model/MsgItemListFile", "updateStateInner", "(Lcom/tencent/mm/plugin/choosemsgfile/logic/model/ViewHolderList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            rVar.f232323m.setVisibility(8);
            return;
        }
        if (i16 == 4) {
            rVar.f232327q.setVisibility(8);
            rVar.f232328r.setVisibility(8);
            rVar.f232321h.setVisibility(8);
            View view5 = rVar.f232322i;
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal5 = je0.c.f279565a;
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/choosemsgfile/logic/model/MsgItemListFile", "updateStateInner", "(Lcom/tencent/mm/plugin/choosemsgfile/logic/model/ViewHolderList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/choosemsgfile/logic/model/MsgItemListFile", "updateStateInner", "(Lcom/tencent/mm/plugin/choosemsgfile/logic/model/ViewHolderList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            rVar.f232323m.setVisibility(0);
            rVar.f232326p.setText(c().toUpperCase() + " " + b().getString(R.string.b7_));
            return;
        }
        if (i16 != 5) {
            return;
        }
        rVar.f232327q.setVisibility(8);
        rVar.f232328r.setVisibility(8);
        rVar.f232321h.setVisibility(8);
        View view6 = rVar.f232322i;
        ArrayList arrayList6 = new ArrayList();
        ThreadLocal threadLocal6 = je0.c.f279565a;
        arrayList6.add(8);
        Collections.reverse(arrayList6);
        ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/choosemsgfile/logic/model/MsgItemListFile", "updateStateInner", "(Lcom/tencent/mm/plugin/choosemsgfile/logic/model/ViewHolderList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
        ie0.a.f(view6, "com/tencent/mm/plugin/choosemsgfile/logic/model/MsgItemListFile", "updateStateInner", "(Lcom/tencent/mm/plugin/choosemsgfile/logic/model/ViewHolderList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        rVar.f232323m.setVisibility(0);
        rVar.f232326p.setText(c().toUpperCase() + " " + b().getString(R.string.b79));
    }
}
