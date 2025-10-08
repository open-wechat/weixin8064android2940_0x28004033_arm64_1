package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.view.LayoutInflater;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public abstract class xi extends n55.d {

    /* renamed from: w, reason: collision with root package name */
    public static int f161648w = 0;

    /* renamed from: x, reason: collision with root package name */
    public static int f161649x = 1;

    /* renamed from: y, reason: collision with root package name */
    public static int f161650y = 2;

    /* renamed from: f, reason: collision with root package name */
    public final p04.o f161654f;

    /* renamed from: g, reason: collision with root package name */
    public ArrayList f161655g;

    /* renamed from: h, reason: collision with root package name */
    public final Context f161656h;

    /* renamed from: i, reason: collision with root package name */
    public final LayoutInflater f161657i;

    /* renamed from: j, reason: collision with root package name */
    public int f161658j;

    /* renamed from: t, reason: collision with root package name */
    public yi f161668t;

    /* renamed from: u, reason: collision with root package name */
    public CharSequence f161669u;

    /* renamed from: v, reason: collision with root package name */
    public CharSequence f161670v;

    /* renamed from: z, reason: collision with root package name */
    public static final String f161651z = com.tencent.mm.sdk.platformtools.a3.j(R.string.jbm);
    public static String A = "";
    public static List B = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public boolean f161652d = false;

    /* renamed from: e, reason: collision with root package name */
    public boolean f161653e = false;

    /* renamed from: k, reason: collision with root package name */
    public int f161659k = 0;

    /* renamed from: l, reason: collision with root package name */
    public boolean f161660l = false;

    /* renamed from: m, reason: collision with root package name */
    public boolean f161661m = false;

    /* renamed from: n, reason: collision with root package name */
    public final ArrayList f161662n = new ArrayList();

    /* renamed from: o, reason: collision with root package name */
    public final ArrayList f161663o = new ArrayList();

    /* renamed from: p, reason: collision with root package name */
    public ArrayList f161664p = new ArrayList();

    /* renamed from: q, reason: collision with root package name */
    public ArrayList f161665q = new ArrayList();

    /* renamed from: r, reason: collision with root package name */
    public ArrayList f161666r = new ArrayList();

    /* renamed from: s, reason: collision with root package name */
    public ArrayList f161667s = new ArrayList();

    public xi(Context context, p04.o oVar) {
        new ArrayList();
        new ArrayList();
        this.f161668t = null;
        this.f161669u = "";
        this.f161670v = "";
        this.f161656h = context;
        this.f161657i = (LayoutInflater) context.getSystemService("layout_inflater");
        this.f161654f = oVar == null ? new p04.s() : oVar;
        SnsMethodCalculate.markStartTimeMs("initWithConfig", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_sns_from_chatroom_enable, 1) == 1) {
            f161648w = 0;
            f161649x = 1;
            f161650y = 2;
        } else {
            f161648w = -1;
            f161649x = 0;
            f161650y = 1;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AnimatedExpandableListAdapter", "initWithConfig %s %s %s %s", Integer.valueOf(f161648w), Integer.valueOf(f161649x), Integer.valueOf(f161650y), Integer.valueOf(f()));
        SnsMethodCalculate.markEndTimeMs("initWithConfig", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.CharSequence k(java.util.ArrayList r11, boolean r12, int r13) {
        /*
            java.lang.String r0 = "packageLabelInfo"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            android.text.SpannableStringBuilder r2 = new android.text.SpannableStringBuilder
            r2.<init>()
            r3 = 0
        Le:
            int r4 = r11.size()
            if (r3 >= r4) goto Lc8
            int r4 = r2.length()
            java.lang.Object r5 = r11.get(r3)
            java.lang.String r5 = (java.lang.String) r5
            lz2.b r6 = lz2.a.a()
            kz2.b r6 = (kz2.b) r6
            java.lang.String r6 = r6.g(r5)
            boolean r7 = android.text.TextUtils.isEmpty(r6)
            if (r7 == 0) goto L30
            goto Lc4
        L30:
            lz2.b r7 = lz2.a.a()
            kz2.b r7 = (kz2.b) r7
            java.util.List r7 = r7.j(r5)
            java.lang.String r8 = "MicroMsg.Sns.AnimatedExpandableListAdapter"
            if (r7 == 0) goto L44
            boolean r9 = r7.isEmpty()
            if (r9 == 0) goto L6a
        L44:
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.lang.String r9 = com.tencent.mm.plugin.sns.ui.xi.A
            boolean r9 = r5.equals(r9)
            if (r9 == 0) goto L56
            java.util.List r9 = com.tencent.mm.plugin.sns.ui.xi.B
            r7.addAll(r9)
        L56:
            java.lang.String r9 = com.tencent.mm.plugin.sns.ui.xi.A
            boolean r9 = r5.equals(r9)
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r9)
            java.lang.Object[] r9 = new java.lang.Object[]{r9, r6, r5}
            java.lang.String r10 = "packageLabelInfo nameList empty,new create:%b, label name:%s id:%s "
            com.tencent.mm.sdk.platformtools.m2.j(r8, r10, r9)
        L6a:
            int r7 = r7.size()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.Object[] r5 = new java.lang.Object[]{r6, r5, r7}
            java.lang.String r7 = "packageLabelInfo label name:%s id:%s size:%d"
            com.tencent.mm.sdk.platformtools.m2.j(r8, r7, r5)
            int r5 = r11.size()
            int r5 = r5 + (-1)
            if (r3 == r5) goto L96
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r6)
            java.lang.String r7 = com.tencent.mm.plugin.sns.ui.xi.f161651z
            r5.append(r7)
            java.lang.String r5 = r5.toString()
            goto L97
        L96:
            r5 = r6
        L97:
            java.lang.Class<x90.x> r7 = x90.x.class
            bv4.m r7 = bv4.n0.c(r7)
            x90.x r7 = (x90.x) r7
            android.content.Context r8 = com.tencent.mm.sdk.platformtools.a3.f181960a
            w90.e r7 = (w90.e) r7
            r7.getClass()
            android.text.SpannableString r5 = com.tencent.mm.pluginsdk.ui.span.a0.i(r8, r5)
            r2.append(r5)
            if (r12 == 0) goto Lc4
            android.text.style.ForegroundColorSpan r5 = new android.text.style.ForegroundColorSpan
            android.content.Context r7 = com.tencent.mm.sdk.platformtools.a3.f181960a
            int r7 = is4.a.d(r7, r13)
            r5.<init>(r7)
            int r6 = r6.length()
            int r6 = r6 + r4
            r7 = 17
            r2.setSpan(r5, r4, r6, r7)
        Lc4:
            int r3 = r3 + 1
            goto Le
        Lc8:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.xi.k(java.util.ArrayList, boolean, int):java.lang.CharSequence");
    }

    @Override // n55.d
    public int c(int i16) {
        SnsMethodCalculate.markStartTimeMs("getRealChildrenCount", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
        p04.o oVar = this.f161654f;
        int iN = oVar.n(i16);
        if (!oVar.o(iN, 2) && (!oVar.o(iN, 3) || this.f161655g == null)) {
            SnsMethodCalculate.markEndTimeMs("getRealChildrenCount", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
            return 0;
        }
        SnsMethodCalculate.markStartTimeMs("isEnableUseNewGroup", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUIAdapter");
        SnsMethodCalculate.markEndTimeMs("isEnableUseNewGroup", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUIAdapter");
        int iF = f();
        SnsMethodCalculate.markEndTimeMs("getRealChildrenCount", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
        return iF;
    }

    public void d() {
        SnsMethodCalculate.markStartTimeMs("clearExcludeSelectedOtherUsers", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
        this.f161665q.clear();
        this.f161670v = "";
        SnsMethodCalculate.markEndTimeMs("clearExcludeSelectedOtherUsers", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
    }

    public void e() {
        SnsMethodCalculate.markStartTimeMs("clearIncludeSelectedOtherUsers", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
        this.f161664p.clear();
        this.f161669u = "";
        SnsMethodCalculate.markEndTimeMs("clearIncludeSelectedOtherUsers", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
    }

    public int f() {
        SnsMethodCalculate.markStartTimeMs("getChildExtraIndexCount", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
        if (this.f161652d) {
            int i16 = f161650y + 1;
            SnsMethodCalculate.markEndTimeMs("getChildExtraIndexCount", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
            return i16;
        }
        int i17 = f161649x + 1;
        SnsMethodCalculate.markEndTimeMs("getChildExtraIndexCount", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
        return i17;
    }

    public final List g() {
        SnsMethodCalculate.markStartTimeMs("getTopFive", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
        rg0.j1.i();
        String str = (String) rg0.j1.u().d().l(335875, null);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("getTopFive", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
            return null;
        }
        ArrayList arrayListP1 = com.tencent.mm.sdk.platformtools.x8.P1(str.split(","));
        SnsMethodCalculate.markEndTimeMs("getTopFive", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
        return arrayListP1;
    }

    @Override // android.widget.ExpandableListAdapter
    public Object getChild(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("getChild", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
        Object obj = this.f161655g.get(i17);
        SnsMethodCalculate.markEndTimeMs("getChild", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
        return obj;
    }

    @Override // android.widget.ExpandableListAdapter
    public long getChildId(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("getChildId", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
        SnsMethodCalculate.markEndTimeMs("getChildId", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
        return 0L;
    }

    @Override // android.widget.ExpandableListAdapter
    public Object getGroup(int i16) {
        SnsMethodCalculate.markStartTimeMs("getGroup", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
        SnsMethodCalculate.markEndTimeMs("getGroup", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
        return null;
    }

    @Override // android.widget.ExpandableListAdapter
    public int getGroupCount() {
        SnsMethodCalculate.markStartTimeMs("getGroupCount", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
        SnsMethodCalculate.markEndTimeMs("getGroupCount", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
        return 4;
    }

    @Override // android.widget.ExpandableListAdapter
    public long getGroupId(int i16) {
        SnsMethodCalculate.markStartTimeMs("getGroupId", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
        SnsMethodCalculate.markEndTimeMs("getGroupId", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
        return 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01d9  */
    @Override // android.widget.ExpandableListAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View getGroupView(int r22, boolean r23, android.view.View r24, android.view.ViewGroup r25) {
        /*
            Method dump skipped, instructions count: 696
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.xi.getGroupView(int, boolean, android.view.View, android.view.ViewGroup):android.view.View");
    }

    public final boolean h(int i16, String str) {
        SnsMethodCalculate.markStartTimeMs("isContain", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
        if (i16 == 1) {
            boolean zI = i(this.f161662n, str);
            SnsMethodCalculate.markEndTimeMs("isContain", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
            return zI;
        }
        boolean zI2 = i(this.f161663o, str);
        SnsMethodCalculate.markEndTimeMs("isContain", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
        return zI2;
    }

    @Override // android.widget.ExpandableListAdapter
    public boolean hasStableIds() {
        SnsMethodCalculate.markStartTimeMs("hasStableIds", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
        SnsMethodCalculate.markEndTimeMs("hasStableIds", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
        return false;
    }

    public final boolean i(List list, String str) {
        SnsMethodCalculate.markStartTimeMs("isContains", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).equals(str)) {
                SnsMethodCalculate.markEndTimeMs("isContains", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
                return true;
            }
        }
        SnsMethodCalculate.markEndTimeMs("isContains", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
        return false;
    }

    @Override // android.widget.ExpandableListAdapter
    public boolean isChildSelectable(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("isChildSelectable", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
        SnsMethodCalculate.markEndTimeMs("isChildSelectable", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.CharSequence j(java.util.ArrayList r11, int r12) {
        /*
            r10 = this;
            java.lang.String r0 = "packageContactName"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            android.text.SpannableStringBuilder r2 = new android.text.SpannableStringBuilder
            r2.<init>()
            r3 = 2131777011(0x7f1055f3, float:1.918551E38)
            java.lang.String r3 = com.tencent.mm.sdk.platformtools.a3.j(r3)
            r4 = 0
        L15:
            int r5 = r11.size()
            r6 = 1
            if (r4 >= r5) goto L9a
            int r5 = r2.length()
            java.lang.Object r7 = r11.get(r4)
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Class<p53.u0> r8 = p53.u0.class
            bv4.m r8 = bv4.n0.c(r8)
            p53.u0 r8 = (p53.u0) r8
            o53.a r8 = (o53.a) r8
            r8.getClass()
            java.lang.String r8 = nt0.x1.e(r7)
            boolean r9 = si.f.f(r8)
            if (r9 == 0) goto L62
            rg0.j1.i()
            java.lang.Class<r53.i3> r8 = r53.i3.class
            wg0.a r8 = rg0.j1.s(r8)
            r53.i3 r8 = (r53.i3) r8
            com.tencent.mm.plugin.messenger.foundation.u1 r8 = (com.tencent.mm.plugin.messenger.foundation.u1) r8
            com.tencent.mm.storage.o3 r8 = r8.fa()
            com.tencent.mm.storage.d3 r7 = r8.n(r7, r6)
            if (r7 == 0) goto L96
            java.lang.String r8 = r7.k2()
            boolean r8 = android.text.TextUtils.isEmpty(r8)
            if (r8 != 0) goto L96
            java.lang.String r8 = r7.l2()
        L62:
            int r7 = r11.size()
            int r7 = r7 - r6
            if (r4 == r7) goto L6b
            r6 = r3
            goto L6d
        L6b:
            java.lang.String r6 = ""
        L6d:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r8)
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            android.text.style.ForegroundColorSpan r7 = new android.text.style.ForegroundColorSpan
            r7.<init>(r12)
            r2.append(r6)
            int r6 = r8.length()
            int r6 = r6 + r5
            r9 = 17
            r2.setSpan(r7, r5, r6, r9)
            int r6 = r8.length()
            int r6 = r6 + r5
            r2.subSequence(r5, r6)
        L96:
            int r4 = r4 + 1
            goto L15
        L9a:
            com.tencent.mm.smiley.w1 r11 = com.tencent.mm.smiley.w1.ga()
            android.text.SpannableString r11 = r11.sa(r2, r6)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.xi.j(java.util.ArrayList, int):java.lang.CharSequence");
    }

    public void l(ArrayList arrayList) {
        SnsMethodCalculate.markStartTimeMs("setmLabelNames", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
        List listG = g();
        ArrayList arrayList2 = new ArrayList();
        if (listG == null || arrayList == null) {
            this.f161655g = arrayList;
        } else {
            Iterator it = ((ArrayList) listG).iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (i(arrayList, str)) {
                    arrayList.remove(str);
                    arrayList2.add(str);
                }
            }
            arrayList.addAll(0, arrayList2);
            String strC1 = com.tencent.mm.sdk.platformtools.x8.c1(arrayList2, ",");
            rg0.j1.i();
            rg0.j1.u().d().w(335875, strC1);
            this.f161655g = arrayList;
        }
        SnsMethodCalculate.markEndTimeMs("setmLabelNames", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
    }

    @Override // android.widget.BaseExpandableListAdapter
    public void notifyDataSetChanged() {
        SnsMethodCalculate.markStartTimeMs("notifyDataSetChanged", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
        super.notifyDataSetChanged();
        SnsMethodCalculate.markEndTimeMs("notifyDataSetChanged", "com.tencent.mm.plugin.sns.ui.SnsLabelUIAdapter");
    }
}
