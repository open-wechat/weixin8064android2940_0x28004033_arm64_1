package com.tencent.mm.pluginsdk.ui.otherway;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.model.d2;
import com.tencent.mm.pluginsdk.model.j2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.mm.ui.widget.dialog.k3;
import com.tencent.mm.ui.widget.dialog.o3;
import com.tencent.mm.ui.widget.dialog.x3;
import com.tencent.mm.view.recyclerview.MaxHeightWxRecyclerView;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import ph5.c1;

/* loaded from: classes6.dex */
public class t implements j2, bq4.a {

    /* renamed from: a */
    public final Context f180565a;

    /* renamed from: b */
    public d2 f180566b;

    /* renamed from: c */
    public final String f180567c;

    /* renamed from: d */
    public String f180568d;

    /* renamed from: e */
    public final ArrayList f180569e;

    /* renamed from: f */
    public ArrayList f180570f;

    /* renamed from: g */
    public WeakReference f180571g;

    /* renamed from: h */
    public o3 f180572h;

    /* renamed from: i */
    public HashMap f180573i;

    /* renamed from: j */
    public y60.b f180574j;

    /* renamed from: k */
    public y60.g f180575k;

    /* renamed from: l */
    public final HashMap f180576l;

    /* renamed from: m */
    public o55.r f180577m;

    public t(Context context, d2 params) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(params, "params");
        this.f180565a = context;
        this.f180566b = params;
        this.f180567c = "MicroMsg.BaseBottomSheetOpenWayEnhance";
        this.f180568d = params.f178978a;
        this.f180569e = new ArrayList();
        this.f180570f = new ArrayList();
        this.f180573i = new HashMap();
        h();
        this.f180576l = new HashMap();
    }

    public void a(ArrayList openWayList) throws PackageManager.NameNotFoundException {
        ArrayList<String> stringArrayList;
        i1 i1Var;
        c2 adapter;
        kotlin.jvm.internal.o.g(openWayList, "openWayList");
        if (openWayList.isEmpty()) {
            return;
        }
        if (a3.q()) {
            Iterator it = openWayList.iterator();
            while (it.hasNext()) {
                u uVar = (u) it.next();
                String strAa = ((o10.u) ((q10.q) bv4.n0.c(q10.q.class))).aa(uVar.a());
                if (strAa == null) {
                    strAa = uVar.a();
                }
                uVar.f180590s = strAa;
            }
        } else {
            Bundle bundle = new Bundle();
            ArrayList arrayList = new ArrayList(ph5.d0.q(openWayList, 10));
            Iterator it5 = openWayList.iterator();
            while (it5.hasNext()) {
                arrayList.add(((u) it5.next()).a());
            }
            bundle.putStringArrayList("name_list", new ArrayList<>(arrayList));
            Bundle bundle2 = (Bundle) com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, bundle, b.class);
            if (bundle2 != null && (stringArrayList = bundle2.getStringArrayList("pin_yin_list")) != null) {
                int i16 = 0;
                for (Object obj : stringArrayList) {
                    int i17 = i16 + 1;
                    if (i16 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    String str = (String) obj;
                    u uVar2 = (u) ph5.n0.Y(openWayList, i16);
                    if (uVar2 != null) {
                        kotlin.jvm.internal.o.d(str);
                        uVar2.f180590s = str;
                    }
                    i16 = i17;
                }
            }
        }
        ArrayList arrayList2 = this.f180569e;
        arrayList2.addAll(openWayList);
        this.f180570f = d0.f180499a.d(arrayList2, this.f180568d);
        WeakReference weakReference = this.f180571g;
        if (weakReference == null || (i1Var = (i1) weakReference.get()) == null) {
            return;
        }
        e(i1Var);
        RecyclerView recyclerView = i1Var.f198485x1;
        if (recyclerView == null || (adapter = recyclerView.getAdapter()) == null) {
            return;
        }
        adapter.notifyDataSetChanged();
    }

    public final void b(Context context, u data) {
        oh5.f0 f0Var;
        di5.l lVar;
        i1 i1Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(data, "data");
        WeakReference weakReference = this.f180571g;
        if (weakReference != null && (i1Var = (i1) weakReference.get()) != null) {
            i1Var.t();
        }
        o3 o3Var = this.f180572h;
        if (o3Var != null) {
            o3Var.z();
        }
        com.tencent.mm.pluginsdk.model.c2 c2Var = this.f180566b.f178987j;
        if (c2Var == null || (lVar = c2Var.f178967c) == null) {
            f0Var = null;
        } else {
            lVar.invoke(new d(this, context, data));
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            c(context, data);
        }
    }

    public final void c(Context context, u uVar) {
        oh5.f0 f0Var;
        m2.j(g(), "clickItem " + uVar.a() + ", " + uVar.h() + ' ' + uVar.b(), null);
        bq4.b bVar = (bq4.b) this.f180573i.get(Integer.valueOf(uVar.h()));
        if (bVar != null) {
            bVar.c(context, uVar);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            if (uVar.f180582h) {
                k(context);
                return;
            }
            m2.s(g(), "clickItem, unknown item type: " + uVar.h(), null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(com.tencent.mm.ui.widget.dialog.i1 r8) throws android.content.pm.PackageManager.NameNotFoundException {
        /*
            r7 = this;
            y60.b r0 = r7.f180574j
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L1e
            if (r8 == 0) goto Ld
            int r3 = r8.hashCode()
            goto Le
        Ld:
            r3 = r2
        Le:
            int r4 = r0.f430142c
            if (r4 != r3) goto L14
            r0 = r1
            goto L17
        L14:
            r0.f430142c = r3
            r0 = r2
        L17:
            if (r0 != 0) goto L1b
            r0 = r1
            goto L1c
        L1b:
            r0 = r2
        L1c:
            if (r0 == 0) goto Lb4
        L1e:
            com.tencent.mm.pluginsdk.model.d2 r0 = r7.f180566b
            r3 = 0
            r0.f178988k = r3
            java.util.ArrayList r0 = r7.f180569e
            java.util.Iterator r0 = r0.iterator()
        L29:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L3b
            java.lang.Object r4 = r0.next()
            r5 = r4
            com.tencent.mm.pluginsdk.ui.otherway.u r5 = (com.tencent.mm.pluginsdk.ui.otherway.u) r5
            boolean r5 = r5.f180583i
            if (r5 == 0) goto L29
            goto L3c
        L3b:
            r4 = r3
        L3c:
            com.tencent.mm.pluginsdk.ui.otherway.u r4 = (com.tencent.mm.pluginsdk.ui.otherway.u) r4
            y60.b r0 = new y60.b
            y60.j r5 = y60.j.f430161a
            com.tencent.mm.pluginsdk.model.d2 r6 = r7.f180566b
            java.util.HashMap r5 = r5.b(r6)
            java.util.HashMap r6 = r7.f180576l
            r0.<init>(r5, r6, r4)
            r7.f180574j = r0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            oh5.l r4 = new oh5.l
            java.lang.String r5 = "style_type"
            r4.<init>(r5, r1)
            oh5.l[] r1 = new oh5.l[]{r4}
            java.util.HashMap r1 = ph5.c1.h(r1)
            java.util.HashMap r0 = r0.f430140a
            r1.putAll(r0)
            java.lang.Class<lq1.v> r0 = lq1.v.class
            bv4.m r0 = bv4.n0.c(r0)
            lq1.v r0 = (lq1.v) r0
            kq1.a r0 = (kq1.a) r0
            java.lang.String r4 = "view_exp"
            r5 = 35480(0x8a98, float:4.9718E-41)
            java.lang.String r6 = "view_share_sheet"
            r0.yc(r6, r4, r1, r5)
            y60.b r0 = r7.f180574j
            if (r0 == 0) goto La3
            if (r8 == 0) goto L86
            androidx.recyclerview.widget.RecyclerView r3 = r8.f198485x1
        L86:
            java.lang.ref.WeakReference r1 = r0.f430144e
            androidx.recyclerview.widget.t2 r4 = r0.f430145f
            if (r1 == 0) goto L97
            java.lang.Object r1 = r1.get()
            androidx.recyclerview.widget.RecyclerView r1 = (androidx.recyclerview.widget.RecyclerView) r1
            if (r1 == 0) goto L97
            r1.U0(r4)
        L97:
            java.lang.ref.WeakReference r1 = new java.lang.ref.WeakReference
            r1.<init>(r3)
            r0.f430144e = r1
            if (r3 == 0) goto La3
            r3.f(r4)
        La3:
            y60.b r0 = r7.f180574j
            if (r0 == 0) goto Lb4
            if (r8 == 0) goto Lad
            int r2 = r8.hashCode()
        Lad:
            int r1 = r0.f430142c
            if (r1 != r2) goto Lb2
            goto Lb4
        Lb2:
            r0.f430142c = r2
        Lb4:
            r7.e(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.ui.otherway.t.d(com.tencent.mm.ui.widget.dialog.i1):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0186 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r13v23, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v24, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r18v0, types: [com.tencent.mm.ui.widget.dialog.i1, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(com.tencent.mm.ui.widget.dialog.i1 r18) throws android.content.pm.PackageManager.NameNotFoundException {
        /*
            Method dump skipped, instructions count: 432
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.ui.otherway.t.e(com.tencent.mm.ui.widget.dialog.i1):void");
    }

    public final ArrayList f() {
        ArrayList arrayList = new ArrayList(this.f180570f);
        u uVar = new u();
        uVar.f180582h = true;
        arrayList.add(uVar);
        return arrayList;
    }

    public String g() {
        return this.f180567c;
    }

    public final void h() {
        HashMap mapH = c1.h(new oh5.l(2, new bq4.s(this.f180566b, this)), new oh5.l(3, new bq4.u(this.f180566b, this)), new oh5.l(4, new bq4.l(this.f180566b, this)), new oh5.l(5, new bq4.g(this.f180566b, this)), new oh5.l(7, new bq4.g(this.f180566b, this)), new oh5.l(6, new bq4.d(this.f180566b, this)));
        this.f180573i = mapH;
        if (this.f180566b.f178979b != null) {
            for (Map.Entry entry : mapH.entrySet()) {
                ((Number) entry.getKey()).intValue();
                ((bq4.b) entry.getValue()).b();
            }
        }
    }

    public void i() {
        di5.a aVar = this.f180566b.f178986i;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    public final void j(RecyclerView recyclerView, int i16, int i17, String str, di5.l onMenuItemSelected) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(onMenuItemSelected, "onMenuItemSelected");
        if (recyclerView != null) {
            if (str == null || wk5.n0.K(str)) {
                return;
            }
            o55.r rVar = this.f180577m;
            if (rVar != null) {
                rVar.a();
            }
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            View viewFindViewByPosition = layoutManager != null ? layoutManager.findViewByPosition(i16) : null;
            View viewFindViewById = viewFindViewByPosition != null ? viewFindViewByPosition.findViewById(i17) : null;
            if (viewFindViewById == null) {
                viewFindViewById = viewFindViewByPosition;
            }
            if (viewFindViewById != null) {
                o55.r rVar2 = new o55.r(viewFindViewById.getContext());
                rVar2.D = true;
                rVar2.L = new k(this);
                this.f180577m = rVar2;
                int[] iArr = {0, 0};
                viewFindViewById.getLocationInWindow(iArr);
                m mVar = new m(this, str, onMenuItemSelected);
                int iF = is4.a.f(viewFindViewById.getContext(), R.dimen.bl);
                o55.r rVar3 = this.f180577m;
                if (rVar3 != null) {
                    int width = (int) (iArr[0] + (viewFindViewById.getWidth() / 2.0f));
                    int i18 = iArr[1] - iF;
                    rVar3.f316750x = mVar;
                    rVar3.f316735f = viewFindViewByPosition;
                    if (!(viewFindViewByPosition instanceof TextView) && (width == 0 || i18 == 0)) {
                        rVar3.l();
                    }
                    rVar3.f316752z.clear();
                    rVar3.f316752z.a(0, R.string.o0r);
                    if (width == 0 && i18 == 0) {
                        rVar3.m();
                    } else {
                        rVar3.n(width, i18);
                    }
                }
            }
        }
    }

    public final void k(Context context) {
        View view;
        kotlin.jvm.internal.o.g(context, "context");
        final ArrayList arrayList = this.f180569e;
        if (arrayList.isEmpty()) {
            int i16 = c4.f198366n;
            b4 b4Var = new b4(context);
            b4Var.d(R.string.o0q);
            b4Var.c();
            m2.s(g(), "dataList is empty", null);
            return;
        }
        d0.f180499a.e(arrayList, this.f180568d);
        arrayList.removeIf(n.f180549a);
        o3 o3Var = this.f180572h;
        if (o3Var == null || !o3Var.h()) {
            Iterator it = arrayList.iterator();
            int i17 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i17 = -1;
                    break;
                } else if (ph5.c0.i(2, 3, 4, 5).contains(Integer.valueOf(((u) it.next()).h()))) {
                    break;
                } else {
                    i17++;
                }
            }
            Iterator it5 = arrayList.iterator();
            int i18 = 0;
            while (it5.hasNext()) {
                Object next = it5.next();
                int i19 = i18 + 1;
                if (i18 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                u uVar = (u) next;
                uVar.f180588q = i18 == i17;
                uVar.f180589r = i17 >= 0 && i18 == arrayList.size() - 1;
                i18 = i19;
            }
            this.f180572h = new o3(context, 0, 3, true, false);
            d2 d2Var = this.f180566b;
            com.tencent.mm.pluginsdk.model.c2 c2Var = d2Var.f178987j;
            this.f180575k = new y60.g(d2Var, c2Var != null ? c2Var.f178969e : null, arrayList);
            Object obj = this.f180573i.get(6);
            bq4.d dVar = obj instanceof bq4.d ? (bq4.d) obj : null;
            if (dVar != null) {
                dVar.f17415e = this.f180575k;
            }
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.e_y, (ViewGroup) null);
            viewInflate.findViewById(R.id.qlj).setOnClickListener(new o(this));
            o3 o3Var2 = this.f180572h;
            if (o3Var2 != null && (view = o3Var2.f198538g) != null) {
                view.setBackgroundResource(R.drawable.cw_);
            }
            o3 o3Var3 = this.f180572h;
            if (o3Var3 != null) {
                o3Var3.r(viewInflate);
            }
            MaxHeightWxRecyclerView maxHeightWxRecyclerView = new MaxHeightWxRecyclerView(context, null);
            maxHeightWxRecyclerView.setMaxHeight((int) (context.getResources().getDisplayMetrics().heightPixels * 0.7d));
            WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.pluginsdk.ui.otherway.BottomSheetOpenWayEnhance$showMoreOpenWay$adapter$1
                @Override // c75.s
                public c75.r getItemConvert(int type) {
                    if (type != 6) {
                        return type != 7 ? new n0() : new o0();
                    }
                    ArrayList<u> arrayList2 = arrayList;
                    t tVar = this.this$0;
                    return new k0(new s(arrayList2, tVar), tVar.f180575k);
                }
            }, arrayList, false);
            wxRecyclerAdapter.f20416o = new p(arrayList, this, context);
            y60.g gVar = this.f180575k;
            if (gVar != null) {
                maxHeightWxRecyclerView.f(new y60.d(gVar));
            }
            View view2 = new View(context);
            view2.setLayoutParams(new ViewGroup.LayoutParams(-1, (int) context.getResources().getDimension(R.dimen.df)));
            wxRecyclerAdapter.K(view2, 2147483646, false);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context, 1, false);
            maxHeightWxRecyclerView.setAdapter(wxRecyclerAdapter);
            maxHeightWxRecyclerView.setLayoutManager(linearLayoutManager);
            maxHeightWxRecyclerView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            maxHeightWxRecyclerView.setClipToPadding(false);
            o3 o3Var4 = this.f180572h;
            if (o3Var4 != null) {
                o3Var4.k(maxHeightWxRecyclerView, 0, 0);
            }
            o3 o3Var5 = this.f180572h;
            if (o3Var5 != null) {
                q qVar = new q(this);
                x3 x3Var = o3Var5.f198535d;
                if (x3Var != null) {
                    x3Var.setOnShowListener(qVar);
                }
                k3 k3Var = o3Var5.f198536e;
                if (k3Var != null) {
                    k3Var.f198504b.f198392k = qVar;
                }
            }
            o3 o3Var6 = this.f180572h;
            if (o3Var6 != null) {
                o3Var6.l(new r(this));
            }
            o3 o3Var7 = this.f180572h;
            if (o3Var7 != null) {
                o3Var7.A();
            }
        }
    }
}
