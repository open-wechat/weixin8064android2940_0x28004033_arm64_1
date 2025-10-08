package ko1;

import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanCacheUI;
import com.tencent.mm.ui.widget.listview.AnimatedExpandableListView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public final class f0 extends n55.d {

    /* renamed from: d, reason: collision with root package name */
    public final CleanCacheUI f291978d;

    /* renamed from: e, reason: collision with root package name */
    public long[] f291979e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f291980f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f291981g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f291982h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[][] f291983i;

    /* renamed from: j, reason: collision with root package name */
    public final List[] f291984j;

    public f0(CleanCacheUI activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f291978d = activity;
        Integer[][] numArr = h2.f292031a;
        this.f291979e = new long[12];
        this.f291980f = new boolean[12];
        this.f291981g = new boolean[12];
        int i16 = 0;
        for (boolean z16 : h2.f292032b) {
            if (z16) {
                i16++;
            }
        }
        this.f291982h = new ArrayList(i16 + 12);
        Integer[][] numArr2 = h2.f292031a;
        this.f291983i = new boolean[12][];
        this.f291984j = new List[12];
        h(new long[21]);
    }

    @Override // n55.d
    public View b(int i16, int i17, boolean z16, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f291978d.getLayoutInflater().inflate(R.layout.f44724yl, viewGroup, false);
            View viewFindViewById = view.findViewById(R.id.bxf);
            kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
            View viewFindViewById2 = view.findViewById(R.id.odf);
            kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
            View viewFindViewById3 = view.findViewById(R.id.mzv);
            kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
            view.setTag(new c0((CheckBox) viewFindViewById, (TextView) viewFindViewById2, (TextView) viewFindViewById3));
        }
        Object tag = view.getTag();
        kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.plugin.clean.ui.fileindexui.CleanCacheAdapter.ChildViewHolder");
        c0 c0Var = (c0) tag;
        Object obj = this.f291982h.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        int iIntValue = ((Number) obj).intValue();
        List list = this.f291984j[iIntValue];
        kotlin.jvm.internal.o.d(list);
        boolean[] zArr = this.f291983i[iIntValue];
        c0Var.f291864a.setChecked(zArr != null ? zArr[i17] : false);
        c0Var.f291865b.setText(((j) list.get(i17)).f292067b);
        c0Var.f291866c.setText(ho1.l0.b(((j) list.get(i17)).f292068c));
        return view;
    }

    @Override // n55.d
    public int c(int i16) {
        List list;
        Object obj = this.f291982h.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue >= 0 && (list = this.f291984j[iIntValue]) != null) {
            return list.size();
        }
        return 0;
    }

    public final void d(boolean z16) {
        ph5.v.u(this.f291980f, z16, 0, 0, 6, null);
        for (boolean[] zArr : this.f291983i) {
            if (zArr != null) {
                ph5.v.u(zArr, z16, 0, 0, 6, null);
            }
        }
        notifyDataSetChanged();
    }

    public final List e(int i16, boolean z16) {
        List list;
        boolean[] zArr = this.f291983i[i16];
        ph5.p0 p0Var = ph5.p0.f327427d;
        if (zArr == null || (list = this.f291984j[i16]) == null) {
            return p0Var;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int length = zArr.length;
        for (int i17 = 0; i17 < length; i17++) {
            if (zArr[i17] == z16) {
                Object obj = list.get(i17);
                kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.clean.ui.fileindexui.ChildData<T of com.tencent.mm.plugin.clean.ui.fileindexui.CleanCacheAdapter.getCheckedChildren>");
                arrayList.add((j) obj);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long f() {
        /*
            r10 = this;
            long[] r0 = r10.f291979e
            int r0 = r0.length
            r1 = 0
            r3 = 0
            r4 = r3
        L7:
            if (r4 >= r0) goto L41
            boolean[] r5 = r10.f291980f
            boolean r5 = r5[r4]
            if (r5 == 0) goto L15
            long[] r5 = r10.f291979e
            r6 = r5[r4]
            long r1 = r1 + r6
            goto L3e
        L15:
            java.util.List[] r5 = r10.f291984j
            r5 = r5[r4]
            if (r5 != 0) goto L1c
            goto L3e
        L1c:
            int r6 = r5.size()
            r7 = r3
        L21:
            if (r7 >= r6) goto L3e
            boolean[][] r8 = r10.f291983i
            r8 = r8[r4]
            if (r8 == 0) goto L2f
            boolean r8 = r8[r7]
            r9 = 1
            if (r8 != r9) goto L2f
            goto L30
        L2f:
            r9 = r3
        L30:
            if (r9 == 0) goto L3b
            java.lang.Object r8 = r5.get(r7)
            ko1.j r8 = (ko1.j) r8
            long r8 = r8.f292068c
            long r1 = r1 + r8
        L3b:
            int r7 = r7 + 1
            goto L21
        L3e:
            int r4 = r4 + 1
            goto L7
        L41:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ko1.f0.f():long");
    }

    public final void g(int i16, List data) {
        kotlin.jvm.internal.o.g(data, "data");
        this.f291984j[i16] = data;
        boolean z16 = this.f291980f[i16];
        int size = data.size();
        boolean[] zArr = new boolean[size];
        for (int i17 = 0; i17 < size; i17++) {
            zArr[i17] = z16;
        }
        this.f291983i[i16] = zArr;
        boolean[] zArr2 = this.f291981g;
        if (zArr2[i16]) {
            Iterator it = this.f291982h.iterator();
            int i18 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i18 = -1;
                    break;
                } else if (((Number) it.next()).intValue() == i16) {
                    break;
                } else {
                    i18++;
                }
            }
            if (i18 >= 0) {
                AnimatedExpandableListView animatedExpandableListView = this.f291978d.f90296e;
                kotlin.jvm.internal.o.d(animatedExpandableListView);
                animatedExpandableListView.d(i18);
            }
            zArr2[i16] = false;
        }
        notifyDataSetChanged();
    }

    @Override // android.widget.ExpandableListAdapter
    public Object getChild(int i16, int i17) {
        Object obj = this.f291982h.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        List list = this.f291984j[((Number) obj).intValue()];
        kotlin.jvm.internal.o.d(list);
        return list.get(i17);
    }

    @Override // android.widget.ExpandableListAdapter
    public long getChildId(int i16, int i17) {
        StringBuilder sb6 = new StringBuilder(">>> getChildId: ");
        sb6.append(i16);
        sb6.append(", ");
        sb6.append(i17);
        sb6.append(", ");
        ArrayList arrayList = this.f291982h;
        sb6.append(arrayList);
        sb6.append(", ");
        List[] listArr = this.f291984j;
        sb6.append(listArr);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CleanCacheUI", sb6.toString(), null);
        Object obj = arrayList.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        List list = listArr[((Number) obj).intValue()];
        kotlin.jvm.internal.o.d(list);
        return ((j) list.get(i17)).f292066a;
    }

    @Override // android.widget.ExpandableListAdapter
    public Object getGroup(int i16) {
        Object obj = this.f291982h.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue < 0) {
            return null;
        }
        return Long.valueOf(this.f291979e[iIntValue]);
    }

    @Override // android.widget.ExpandableListAdapter
    public int getGroupCount() {
        return this.f291982h.size();
    }

    @Override // android.widget.ExpandableListAdapter
    public long getGroupId(int i16) {
        return ((Number) this.f291982h.get(i16)).intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x02e7  */
    @Override // android.widget.ExpandableListAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View getGroupView(int r33, boolean r34, android.view.View r35, android.view.ViewGroup r36) {
        /*
            Method dump skipped, instructions count: 747
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ko1.f0.getGroupView(int, boolean, android.view.View, android.view.ViewGroup):android.view.View");
    }

    public final void h(long[] tagsResult) {
        kotlin.jvm.internal.o.g(tagsResult, "tagsResult");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CleanCacheUI", "setGroupData: " + tagsResult, null);
        Integer[][] numArr = h2.f292031a;
        long[] jArr = new long[12];
        int i16 = 0;
        while (true) {
            long j16 = 0;
            if (i16 >= 12) {
                break;
            }
            for (Integer num : h2.f292031a[i16]) {
                j16 += tagsResult[num.intValue()];
            }
            jArr[i16] = j16;
            i16++;
        }
        this.f291979e = jArr;
        ArrayList arrayList = new ArrayList(jArr.length);
        int length = jArr.length;
        int i17 = 0;
        int i18 = 0;
        while (i17 < length) {
            arrayList.add(new oh5.l(Integer.valueOf(i18), Long.valueOf(jArr[i17])));
            i17++;
            i18++;
        }
        ArrayList arrayList2 = new ArrayList(this.f291979e.length);
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((Number) ((oh5.l) next).f319908e).longValue() > 0) {
                arrayList2.add(next);
            }
        }
        if (arrayList2.size() > 1) {
            ph5.g0.t(arrayList2, new e0());
        }
        ArrayList arrayList3 = this.f291982h;
        arrayList3.clear();
        Iterator it5 = arrayList2.iterator();
        while (it5.hasNext()) {
            int iIntValue = ((Number) ((oh5.l) it5.next()).f319907d).intValue();
            arrayList3.add(Integer.valueOf(iIntValue));
            if (h2.f292032b[iIntValue]) {
                arrayList3.add(-1);
            }
        }
        notifyDataSetChanged();
    }

    @Override // android.widget.ExpandableListAdapter
    public boolean hasStableIds() {
        return true;
    }

    @Override // android.widget.ExpandableListAdapter
    public boolean isChildSelectable(int i16, int i17) {
        return true;
    }
}
