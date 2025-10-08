package gq0;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.k2;
import androidx.recyclerview.widget.l3;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ad;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import ph5.n0;

/* loaded from: classes6.dex */
public final class i0 extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public final RecyclerView f255318d;

    /* renamed from: e, reason: collision with root package name */
    public final RecyclerView f255319e;

    /* renamed from: f, reason: collision with root package name */
    public final RecyclerView f255320f;

    /* renamed from: g, reason: collision with root package name */
    public final RecyclerView f255321g;

    /* renamed from: h, reason: collision with root package name */
    public final View f255322h;

    /* renamed from: i, reason: collision with root package name */
    public final View f255323i;

    /* renamed from: m, reason: collision with root package name */
    public final View f255324m;

    /* renamed from: n, reason: collision with root package name */
    public final TextView f255325n;

    /* renamed from: o, reason: collision with root package name */
    public final TextView f255326o;

    /* renamed from: p, reason: collision with root package name */
    public final TextView f255327p;

    /* renamed from: q, reason: collision with root package name */
    public final int f255328q;

    /* renamed from: r, reason: collision with root package name */
    public final int f255329r;

    /* renamed from: s, reason: collision with root package name */
    public final Drawable f255330s;

    /* renamed from: t, reason: collision with root package name */
    public final aq0.m f255331t;

    /* renamed from: u, reason: collision with root package name */
    public final aq0.q f255332u;

    /* renamed from: v, reason: collision with root package name */
    public final aq0.s f255333v;

    /* renamed from: w, reason: collision with root package name */
    public final aq0.o f255334w;

    /* renamed from: x, reason: collision with root package name */
    public d0 f255335x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(Context context) {
        super(context, null, -1);
        kotlin.jvm.internal.o.g(context, "context");
        this.f255328q = js4.m.a(context).getColor(R.color.acs, null);
        this.f255329r = js4.m.a(context).getColor(R.color.ac_, null);
        this.f255330s = js4.m.a(context).getDrawable(R.drawable.cvp, null);
        aq0.m mVar = new aq0.m(new e0(this));
        this.f255331t = mVar;
        aq0.q qVar = new aq0.q(new g0(this));
        this.f255332u = qVar;
        aq0.s sVar = new aq0.s(new h0(this));
        this.f255333v = sVar;
        aq0.o oVar = new aq0.o(new f0(this));
        this.f255334w = oVar;
        ad.b(context).inflate(R.layout.dgc, this);
        View viewFindViewById = findViewById(R.id.q_l);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        this.f255318d = recyclerView;
        View viewFindViewById2 = findViewById(R.id.q_m);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        RecyclerView recyclerView2 = (RecyclerView) viewFindViewById2;
        this.f255319e = recyclerView2;
        View viewFindViewById3 = findViewById(R.id.q_n);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        RecyclerView recyclerView3 = (RecyclerView) viewFindViewById3;
        this.f255320f = recyclerView3;
        View viewFindViewById4 = findViewById(R.id.s3e);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        RecyclerView recyclerView4 = (RecyclerView) viewFindViewById4;
        this.f255321g = recyclerView4;
        View viewFindViewById5 = findViewById(R.id.qaw);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f255322h = viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.qax);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f255323i = viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.s9c);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f255324m = viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.s9w);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById8;
        this.f255325n = textView;
        View viewFindViewById9 = findViewById(R.id.s9x);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById9;
        this.f255326o = textView2;
        View viewFindViewById10 = findViewById(R.id.s9v);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById10;
        this.f255327p = textView3;
        textView.setOnClickListener(new x(this));
        textView2.setOnClickListener(new y(this));
        textView3.setOnClickListener(new z(this));
        textView.performClick();
        recyclerView.N(new wo0.c(js4.m.a(context).getDimensionPixelSize(R.dimen.f36492cb), js4.m.a(context).getDimensionPixelSize(R.dimen.f36490c9), js4.m.a(context).getDimensionPixelSize(R.dimen.f36490c9), 0, 0, null, 56, null));
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
        recyclerView.setAdapter(mVar);
        k2 itemAnimator = recyclerView.getItemAnimator();
        l3 l3Var = itemAnimator instanceof l3 ? (l3) itemAnimator : null;
        if (l3Var != null) {
            l3Var.f7827g = false;
        }
        recyclerView2.N(new wo0.c(js4.m.a(context).getDimensionPixelSize(R.dimen.f36490c9), js4.m.a(context).getDimensionPixelSize(R.dimen.f36511cs), js4.m.a(context).getDimensionPixelSize(R.dimen.f36511cs), 0, 0, null, 56, null));
        recyclerView2.setLayoutManager(new LinearLayoutManager(context, 0, false));
        recyclerView2.setAdapter(qVar);
        k2 itemAnimator2 = recyclerView2.getItemAnimator();
        l3 l3Var2 = itemAnimator2 instanceof l3 ? (l3) itemAnimator2 : null;
        if (l3Var2 != null) {
            l3Var2.f7827g = false;
        }
        recyclerView3.N(new wo0.c(js4.m.a(context).getDimensionPixelSize(R.dimen.f36490c9), js4.m.a(context).getDimensionPixelSize(R.dimen.f36511cs), js4.m.a(context).getDimensionPixelSize(R.dimen.f36511cs), 0, 0, null, 56, null));
        recyclerView3.setLayoutManager(new LinearLayoutManager(context, 0, false));
        recyclerView3.setAdapter(sVar);
        k2 itemAnimator3 = recyclerView3.getItemAnimator();
        l3 l3Var3 = itemAnimator3 instanceof l3 ? (l3) itemAnimator3 : null;
        if (l3Var3 != null) {
            l3Var3.f7827g = false;
        }
        recyclerView4.N(new wo0.c(js4.m.a(context).getDimensionPixelSize(R.dimen.f36490c9), js4.m.a(context).getDimensionPixelSize(R.dimen.f36511cs), js4.m.a(context).getDimensionPixelSize(R.dimen.f36511cs), 0, 0, null, 56, null));
        recyclerView4.setLayoutManager(new LinearLayoutManager(context, 0, false));
        recyclerView4.setAdapter(oVar);
        k2 itemAnimator4 = recyclerView4.getItemAnimator();
        l3 l3Var4 = itemAnimator4 instanceof l3 ? (l3) itemAnimator4 : null;
        if (l3Var4 != null) {
            l3Var4.f7827g = false;
        }
        viewFindViewById5.setOnClickListener(new a0(this));
        viewFindViewById6.setOnClickListener(new b0(this));
        viewFindViewById7.setOnClickListener(new c0(this));
    }

    public static final void a(i0 i0Var, TextView textView) {
        TextView textView2 = i0Var.f255325n;
        int i16 = i0Var.f255329r;
        textView2.setTextColor(i16);
        textView2.setBackground(null);
        TextView textView3 = i0Var.f255326o;
        textView3.setTextColor(i16);
        textView3.setBackground(null);
        TextView textView4 = i0Var.f255327p;
        textView4.setTextColor(i16);
        textView4.setBackground(null);
        textView.setTextColor(i0Var.f255328q);
        textView.setBackground(i0Var.f255330s);
    }

    public final void b(dq0.g selectedPack) {
        aq0.o oVar = this.f255334w;
        oVar.getClass();
        kotlin.jvm.internal.o.g(selectedPack, "selectedPack");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = oVar.f347609d;
        int i16 = 0;
        for (Object obj : arrayList) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            dq0.d dVar = (dq0.d) obj;
            if (dVar.f215430c) {
                linkedHashMap.put(Integer.valueOf(i16), dq0.d.a(dVar, null, null, false, null, 11, null));
            }
            i16 = i17;
        }
        Iterator it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            dq0.d dVar2 = (dq0.d) linkedHashMap.get(Integer.valueOf(iIntValue));
            if (dVar2 != null) {
                arrayList.set(iIntValue, dVar2);
                oVar.notifyItemChanged(iIntValue);
            }
        }
        int i18 = selectedPack.f215441b;
        dq0.d dVar3 = (dq0.d) n0.Y(arrayList, i18);
        if (dVar3 != null) {
            oVar.v(i18, dq0.d.a(dVar3, null, null, true, null, 11, null));
        }
        if (dVar3 != null) {
            or0.f.b(this.f255321g, selectedPack.f215441b, false, 2, null);
        }
    }

    public final void c(dq0.g selectedPack) {
        aq0.q qVar = this.f255332u;
        qVar.getClass();
        kotlin.jvm.internal.o.g(selectedPack, "selectedPack");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = qVar.f347609d;
        int i16 = 0;
        for (Object obj : arrayList) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            dq0.d dVar = (dq0.d) obj;
            if (dVar.f215430c) {
                linkedHashMap.put(Integer.valueOf(i16), dq0.d.a(dVar, null, null, false, null, 11, null));
            }
            i16 = i17;
        }
        Iterator it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            dq0.d dVar2 = (dq0.d) linkedHashMap.get(Integer.valueOf(iIntValue));
            if (dVar2 != null) {
                arrayList.set(iIntValue, dVar2);
                qVar.notifyItemChanged(iIntValue);
            }
        }
        int i18 = selectedPack.f215441b;
        dq0.d dVar3 = (dq0.d) n0.Y(arrayList, i18);
        if (dVar3 != null) {
            qVar.v(i18, dq0.d.a(dVar3, null, null, true, null, 11, null));
        }
        if (dVar3 != null) {
            or0.f.b(this.f255319e, selectedPack.f215441b, false, 2, null);
        }
    }

    public final void d(dq0.g selectedPack) {
        aq0.s sVar = this.f255333v;
        sVar.getClass();
        kotlin.jvm.internal.o.g(selectedPack, "selectedPack");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = sVar.f347609d;
        int i16 = 0;
        for (Object obj : arrayList) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            dq0.d dVar = (dq0.d) obj;
            if (dVar.f215430c) {
                linkedHashMap.put(Integer.valueOf(i16), dq0.d.a(dVar, null, null, false, null, 11, null));
            }
            i16 = i17;
        }
        Iterator it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            dq0.d dVar2 = (dq0.d) linkedHashMap.get(Integer.valueOf(iIntValue));
            if (dVar2 != null) {
                arrayList.set(iIntValue, dVar2);
                sVar.notifyItemChanged(iIntValue);
            }
        }
        int i18 = selectedPack.f215441b;
        dq0.d dVar3 = (dq0.d) n0.Y(arrayList, i18);
        if (dVar3 != null) {
            sVar.v(i18, dq0.d.a(dVar3, null, null, true, null, 11, null));
        }
        if (dVar3 != null) {
            or0.f.b(this.f255320f, selectedPack.f215441b, false, 2, null);
        }
    }

    public final void e(dq0.g selectedPack) {
        aq0.m mVar = this.f255331t;
        mVar.getClass();
        kotlin.jvm.internal.o.g(selectedPack, "selectedPack");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = mVar.f347609d;
        int i16 = 0;
        for (Object obj : arrayList) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            dq0.d dVar = (dq0.d) obj;
            if (dVar.f215430c) {
                linkedHashMap.put(Integer.valueOf(i16), dq0.d.a(dVar, null, null, false, null, 11, null));
            }
            i16 = i17;
        }
        Iterator it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            dq0.d dVar2 = (dq0.d) linkedHashMap.get(Integer.valueOf(iIntValue));
            if (dVar2 != null) {
                arrayList.set(iIntValue, dVar2);
                mVar.notifyItemChanged(iIntValue);
            }
        }
        int i18 = selectedPack.f215441b;
        dq0.d dVar3 = (dq0.d) n0.Y(arrayList, i18);
        if (dVar3 != null) {
            mVar.v(i18, dq0.d.a(dVar3, null, null, true, null, 11, null));
        }
        if (dVar3 != null) {
            or0.f.b(this.f255318d, selectedPack.f215441b, false, 2, null);
        }
    }

    public final d0 getSelectedTextStyleCallback() {
        return this.f255335x;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setAnimStyleState$plugin_mj_template_release(dq0.e r12) {
        /*
            r11 = this;
            java.lang.String r0 = "textMaterialUiState"
            kotlin.jvm.internal.o.g(r12, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "setAnimDataList: textMaterialUiState "
            r0.<init>(r1)
            dq0.m r1 = r12.f215434c
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "TextStyleView"
            r3 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r3)
            boolean r0 = r1 instanceof dq0.i
            aq0.o r4 = r11.f255334w
            dq0.g r5 = r12.f215433b
            if (r0 == 0) goto Laa
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "setAnimDataList: "
            r0.<init>(r1)
            java.util.List r12 = r12.f215432a
            int r1 = r12.size()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r3)
            r4.w(r12)
            r11.b(r5)
            java.util.ArrayList r12 = r4.f347609d
            boolean r12 = r12.isEmpty()
            r0 = 0
            if (r12 == 0) goto L5b
            androidx.recyclerview.widget.RecyclerView r12 = r11.f255320f
            int r12 = r12.getVisibility()
            r1 = 1
            if (r12 != 0) goto L57
            r12 = r1
            goto L58
        L57:
            r12 = r0
        L58:
            if (r12 == 0) goto L5b
            goto L5c
        L5b:
            r1 = r0
        L5c:
            android.view.View r12 = r11.f255323i
            if (r1 == 0) goto L62
            r1 = r0
            goto L64
        L62:
            r1 = 8
        L64:
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.lang.ThreadLocal r2 = je0.c.f279565a
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r10.add(r1)
            java.util.Collections.reverse(r10)
            java.lang.Object[] r3 = r10.toArray()
            java.lang.String r4 = "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/TextStyleView"
            java.lang.String r5 = "showAnimLoadFailedHintIfDataListEmpty"
            java.lang.String r6 = "()V"
            java.lang.String r7 = "android/view/View_EXEC_"
            java.lang.String r8 = "setVisibility"
            java.lang.String r9 = "(I)V"
            r2 = r12
            ie0.a.d(r2, r3, r4, r5, r6, r7, r8, r9)
            java.lang.Object r0 = r10.get(r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r12.setVisibility(r0)
            java.lang.String r3 = "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/TextStyleView"
            java.lang.String r4 = "showAnimLoadFailedHintIfDataListEmpty"
            java.lang.String r5 = "()V"
            java.lang.String r6 = "android/view/View_EXEC_"
            java.lang.String r7 = "setVisibility"
            java.lang.String r8 = "(I)V"
            ie0.a.f(r2, r3, r4, r5, r6, r7, r8)
            goto Ld0
        Laa:
            boolean r12 = r1 instanceof dq0.l
            if (r12 == 0) goto Lb2
            r11.b(r5)
            goto Ld0
        Lb2:
            boolean r12 = r1 instanceof dq0.j
            if (r12 == 0) goto Lc0
            dq0.j r1 = (dq0.j) r1
            int r12 = r1.f215444a
            lo0.i r0 = r1.f215445b
            r4.x(r12, r0)
            goto Ld0
        Lc0:
            boolean r12 = r1 instanceof dq0.k
            if (r12 == 0) goto Ld0
            r11.b(r5)
            dq0.k r1 = (dq0.k) r1
            int r12 = r1.f215446a
            lo0.i r0 = r1.f215447b
            r4.x(r12, r0)
        Ld0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: gq0.i0.setAnimStyleState$plugin_mj_template_release(dq0.e):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setColorStyleState$plugin_mj_template_release(dq0.e r12) {
        /*
            r11 = this;
            java.lang.String r0 = "textMaterialUiState"
            kotlin.jvm.internal.o.g(r12, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "setColorDataList: textMaterialUiState "
            r0.<init>(r1)
            dq0.m r1 = r12.f215434c
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "TextStyleView"
            r3 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r3)
            boolean r0 = r1 instanceof dq0.i
            aq0.q r4 = r11.f255332u
            dq0.g r5 = r12.f215433b
            if (r0 == 0) goto Laa
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "setColorDataList: "
            r0.<init>(r1)
            java.util.List r12 = r12.f215432a
            int r1 = r12.size()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r3)
            r4.w(r12)
            r11.c(r5)
            java.util.ArrayList r12 = r4.f347609d
            boolean r12 = r12.isEmpty()
            r0 = 0
            if (r12 == 0) goto L5b
            androidx.recyclerview.widget.RecyclerView r12 = r11.f255319e
            int r12 = r12.getVisibility()
            r1 = 1
            if (r12 != 0) goto L57
            r12 = r1
            goto L58
        L57:
            r12 = r0
        L58:
            if (r12 == 0) goto L5b
            goto L5c
        L5b:
            r1 = r0
        L5c:
            android.view.View r12 = r11.f255322h
            if (r1 == 0) goto L62
            r1 = r0
            goto L64
        L62:
            r1 = 8
        L64:
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.lang.ThreadLocal r2 = je0.c.f279565a
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r10.add(r1)
            java.util.Collections.reverse(r10)
            java.lang.Object[] r3 = r10.toArray()
            java.lang.String r4 = "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/TextStyleView"
            java.lang.String r5 = "showColorLoadFailedHintIfDataListEmpty"
            java.lang.String r6 = "()V"
            java.lang.String r7 = "android/view/View_EXEC_"
            java.lang.String r8 = "setVisibility"
            java.lang.String r9 = "(I)V"
            r2 = r12
            ie0.a.d(r2, r3, r4, r5, r6, r7, r8, r9)
            java.lang.Object r0 = r10.get(r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r12.setVisibility(r0)
            java.lang.String r3 = "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/TextStyleView"
            java.lang.String r4 = "showColorLoadFailedHintIfDataListEmpty"
            java.lang.String r5 = "()V"
            java.lang.String r6 = "android/view/View_EXEC_"
            java.lang.String r7 = "setVisibility"
            java.lang.String r8 = "(I)V"
            ie0.a.f(r2, r3, r4, r5, r6, r7, r8)
            goto Ld0
        Laa:
            boolean r12 = r1 instanceof dq0.l
            if (r12 == 0) goto Lb2
            r11.c(r5)
            goto Ld0
        Lb2:
            boolean r12 = r1 instanceof dq0.j
            if (r12 == 0) goto Lc0
            dq0.j r1 = (dq0.j) r1
            int r12 = r1.f215444a
            lo0.i r0 = r1.f215445b
            r4.x(r12, r0)
            goto Ld0
        Lc0:
            boolean r12 = r1 instanceof dq0.k
            if (r12 == 0) goto Ld0
            r11.c(r5)
            dq0.k r1 = (dq0.k) r1
            int r12 = r1.f215446a
            lo0.i r0 = r1.f215447b
            r4.x(r12, r0)
        Ld0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: gq0.i0.setColorStyleState$plugin_mj_template_release(dq0.e):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setFontStyleState(dq0.e r12) {
        /*
            r11 = this;
            java.lang.String r0 = "textMaterialUiState"
            kotlin.jvm.internal.o.g(r12, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "setFontDataList: textMaterialUiState "
            r0.<init>(r1)
            dq0.m r1 = r12.f215434c
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r2 = 0
            java.lang.String r3 = "TextStyleView"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r2)
            boolean r0 = r1 instanceof dq0.i
            aq0.s r2 = r11.f255333v
            dq0.g r3 = r12.f215433b
            if (r0 == 0) goto L94
            java.util.List r12 = r12.f215432a
            r2.w(r12)
            r11.d(r3)
            java.util.ArrayList r12 = r2.f347609d
            boolean r12 = r12.isEmpty()
            r0 = 0
            if (r12 == 0) goto L45
            androidx.recyclerview.widget.RecyclerView r12 = r11.f255320f
            int r12 = r12.getVisibility()
            r1 = 1
            if (r12 != 0) goto L41
            r12 = r1
            goto L42
        L41:
            r12 = r0
        L42:
            if (r12 == 0) goto L45
            goto L46
        L45:
            r1 = r0
        L46:
            android.view.View r12 = r11.f255323i
            if (r1 == 0) goto L4c
            r1 = r0
            goto L4e
        L4c:
            r1 = 8
        L4e:
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.lang.ThreadLocal r2 = je0.c.f279565a
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r10.add(r1)
            java.util.Collections.reverse(r10)
            java.lang.Object[] r3 = r10.toArray()
            java.lang.String r4 = "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/TextStyleView"
            java.lang.String r5 = "showFontLoadFailedHintIfDataListEmpty"
            java.lang.String r6 = "()V"
            java.lang.String r7 = "android/view/View_EXEC_"
            java.lang.String r8 = "setVisibility"
            java.lang.String r9 = "(I)V"
            r2 = r12
            ie0.a.d(r2, r3, r4, r5, r6, r7, r8, r9)
            java.lang.Object r0 = r10.get(r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r12.setVisibility(r0)
            java.lang.String r3 = "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/TextStyleView"
            java.lang.String r4 = "showFontLoadFailedHintIfDataListEmpty"
            java.lang.String r5 = "()V"
            java.lang.String r6 = "android/view/View_EXEC_"
            java.lang.String r7 = "setVisibility"
            java.lang.String r8 = "(I)V"
            ie0.a.f(r2, r3, r4, r5, r6, r7, r8)
            goto Lba
        L94:
            boolean r12 = r1 instanceof dq0.l
            if (r12 == 0) goto L9c
            r11.d(r3)
            goto Lba
        L9c:
            boolean r12 = r1 instanceof dq0.j
            if (r12 == 0) goto Laa
            dq0.j r1 = (dq0.j) r1
            int r12 = r1.f215444a
            lo0.i r0 = r1.f215445b
            r2.x(r12, r0)
            goto Lba
        Laa:
            boolean r12 = r1 instanceof dq0.k
            if (r12 == 0) goto Lba
            r11.d(r3)
            dq0.k r1 = (dq0.k) r1
            int r12 = r1.f215446a
            lo0.i r0 = r1.f215447b
            r2.x(r12, r0)
        Lba:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: gq0.i0.setFontStyleState(dq0.e):void");
    }

    public final void setSelectedTextStyleCallback(d0 d0Var) {
        this.f255335x = d0Var;
    }

    public final void setTextStyleState(dq0.e textMaterialUiState) {
        kotlin.jvm.internal.o.g(textMaterialUiState, "textMaterialUiState");
        StringBuilder sb6 = new StringBuilder("setTextStyleData: textStyleUiState ");
        dq0.m mVar = textMaterialUiState.f215434c;
        sb6.append(mVar);
        m2.j("TextStyleView", sb6.toString(), null);
        boolean z16 = mVar instanceof dq0.i;
        aq0.m mVar2 = this.f255331t;
        dq0.g gVar = textMaterialUiState.f215433b;
        if (z16) {
            mVar2.w(textMaterialUiState.f215432a);
            e(gVar);
            return;
        }
        if (mVar instanceof dq0.l) {
            e(gVar);
            return;
        }
        if (mVar instanceof dq0.j) {
            dq0.j jVar = (dq0.j) mVar;
            mVar2.x(jVar.f215444a, jVar.f215445b);
        } else if (mVar instanceof dq0.k) {
            e(gVar);
            dq0.k kVar = (dq0.k) mVar;
            mVar2.x(kVar.f215446a, kVar.f215447b);
        }
    }
}
