package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.content.res.Resources;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.LiveBottomSheetPanel;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import wq4.al2;

/* loaded from: classes8.dex */
public final class qy extends UIComponent implements t21.a {
    public kotlinx.coroutines.q2 A;
    public kotlinx.coroutines.q2 B;
    public long C;
    public int D;
    public long E;
    public WeakReference F;
    public final oh5.g G;
    public int H;
    public boolean I;

    /* renamed from: J */
    public final oh5.g f127538J;
    public final int K;
    public int L;
    public final oh5.g M;

    /* renamed from: d */
    public final oh5.g f127539d;

    /* renamed from: e */
    public final oh5.g f127540e;

    /* renamed from: f */
    public final oh5.g f127541f;

    /* renamed from: g */
    public final oh5.g f127542g;

    /* renamed from: h */
    public final oh5.g f127543h;

    /* renamed from: i */
    public final oh5.g f127544i;

    /* renamed from: m */
    public final oh5.g f127545m;

    /* renamed from: n */
    public final oh5.g f127546n;

    /* renamed from: o */
    public final oh5.g f127547o;

    /* renamed from: p */
    public final oh5.g f127548p;

    /* renamed from: q */
    public final oh5.g f127549q;

    /* renamed from: r */
    public final oh5.g f127550r;

    /* renamed from: s */
    public final oh5.g f127551s;

    /* renamed from: t */
    public final oh5.g f127552t;

    /* renamed from: u */
    public final oh5.g f127553u;

    /* renamed from: v */
    public final oh5.g f127554v;

    /* renamed from: w */
    public t21.h f127555w;

    /* renamed from: x */
    public long f127556x;

    /* renamed from: y */
    public long f127557y;

    /* renamed from: z */
    public final oh5.g f127558z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qy(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f127539d = oh5.h.a(new fy(activity));
        this.f127540e = oh5.h.a(new uw(this));
        this.f127541f = oh5.h.a(new ny(this));
        this.f127542g = oh5.h.a(new tw(this));
        this.f127543h = oh5.h.a(new sw(this));
        this.f127544i = oh5.h.a(new gy(this));
        this.f127545m = oh5.h.a(new px(this));
        this.f127546n = oh5.h.a(new qx(this));
        this.f127547o = oh5.h.a(new ww(this));
        this.f127548p = oh5.h.a(new xw(this));
        this.f127549q = oh5.h.a(new mx(this));
        this.f127550r = oh5.h.a(new lx(this));
        this.f127551s = oh5.h.a(new kx(this));
        this.f127552t = oh5.h.a(vw.f128136d);
        this.f127553u = oh5.h.a(new rw(this));
        this.f127554v = oh5.h.a(new ox(this));
        this.f127558z = oh5.h.a(ax.f125792d);
        this.D = 1;
        this.G = oh5.h.a(new py(activity, this));
        this.H = -1;
        this.f127538J = oh5.h.a(new my(this));
        this.K = 10;
        this.M = oh5.h.a(new zw(this));
    }

    public static final void B3(qy qyVar, String str, String str2) {
        qyVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("FinderProjectionScreenUIC", "internalPlay: source=" + str2 + ", videoUrl=" + str + ", feedId=" + ah0.v.t(qyVar.f127556x), null);
        t21.h hVar = qyVar.f127555w;
        if (hVar != null) {
            hVar.f360321e.f360333a = t21.j.Stopped;
        }
        if (hVar != null) {
            hVar.d(str, new jx(qyVar));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void C3(com.tencent.mm.plugin.finder.viewmodel.component.qy r11, boolean r12) {
        /*
            if (r12 != 0) goto L7
            r11.getClass()
            goto Lc0
        L7:
            java.lang.ref.WeakReference r0 = r11.F
            java.lang.String r1 = "processProjectionResult success="
            java.lang.String r2 = "FinderProjectionScreenUIC"
            r3 = 0
            if (r0 == 0) goto La9
            java.lang.Object r0 = r0.get()
            c75.s0 r0 = (c75.s0) r0
            if (r0 == 0) goto La9
            java.lang.Object r4 = r0.f20435i
            boolean r5 = r4 instanceof com.tencent.mm.plugin.finder.model.BaseFinderFeed
            if (r5 == 0) goto L21
            com.tencent.mm.plugin.finder.model.BaseFinderFeed r4 = (com.tencent.mm.plugin.finder.model.BaseFinderFeed) r4
            goto L22
        L21:
            r4 = r3
        L22:
            if (r4 == 0) goto L2d
            long r4 = r4.getItemId()
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            goto L2e
        L2d:
            r4 = r3
        L2e:
            r5 = 2131307058(0x7f092a32, float:1.8232333E38)
            android.view.View r5 = r0.n(r5)
            com.tencent.mm.plugin.finder.view.FinderMediaLayout r5 = (com.tencent.mm.plugin.finder.view.FinderMediaLayout) r5
            r6 = 2131304498(0x7f092032, float:1.822714E38)
            android.view.View r0 = r0.n(r6)
            com.tencent.mm.plugin.finder.video.FinderVideoLayout r0 = (com.tencent.mm.plugin.finder.video.FinderVideoLayout) r0
            if (r0 == 0) goto L4a
            boolean r0 = r0.K()
            r6 = 1
            if (r0 != r6) goto L4a
            goto L4b
        L4a:
            r6 = 0
        L4b:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r1)
            r0.append(r12)
            java.lang.String r7 = ", itemId="
            r0.append(r7)
            if (r4 == 0) goto L5f
            long r7 = r4.longValue()
            goto L61
        L5f:
            r7 = 0
        L61:
            java.lang.String r7 = ah0.v.t(r7)
            r0.append(r7)
            java.lang.String r7 = ",projectionFeedId="
            r0.append(r7)
            long r7 = r11.f127556x
            java.lang.String r7 = ah0.v.t(r7)
            r0.append(r7)
            java.lang.String r7 = ",mediaLayout="
            r0.append(r7)
            r0.append(r5)
            java.lang.String r7 = ",videoPlaying="
            r0.append(r7)
            r0.append(r6)
            r7 = 33
            r0.append(r7)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r3)
            long r7 = r11.f127556x
            if (r4 != 0) goto L97
            goto La6
        L97:
            long r9 = r4.longValue()
            int r11 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r11 != 0) goto La6
            if (r6 == 0) goto La6
            if (r5 == 0) goto La6
            r5.onSingleTapConfirmed(r3)
        La6:
            oh5.f0 r11 = oh5.f0.f319900a
            goto Laa
        La9:
            r11 = r3
        Laa:
            if (r11 != 0) goto Lc0
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>(r1)
            r11.append(r12)
            java.lang.String r12 = ", but viewHolder is null!"
            r11.append(r12)
            java.lang.String r11 = r11.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r2, r11, r3)
        Lc0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.qy.C3(com.tencent.mm.plugin.finder.viewmodel.component.qy, boolean):void");
    }

    public final void D3() {
        com.tencent.mm.sdk.platformtools.m2.j("FinderProjectionScreenUIC", "cleanUp", null);
        try {
            ((com.tencent.mm.sdk.platformtools.e4) ((oh5.n) this.M).getValue()).d();
            F3().clear();
            E3().notifyDataSetChanged();
            t21.b bVarB = t21.b.b();
            bVarB.f360300a = true;
            for (t21.h hVar : ((HashMap) bVarB.f360301b).values()) {
                kotlin.jvm.internal.o.d(hVar);
                hVar.h();
                hVar.i();
                hVar.f360324h = null;
            }
            bVarB.e(this);
            bVarB.a();
            try {
                int i16 = u21.i0.f369134h;
                u21.h0.f369130a.a();
            } catch (x21.a unused) {
            }
            u21.n.f369155a.a();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderProjectionScreenUIC", "Error happen while cleaning up " + e16.getMessage(), null);
        }
    }

    public final ow E3() {
        return (ow) ((oh5.n) this.f127553u).getValue();
    }

    public final ArrayList F3() {
        return (ArrayList) ((oh5.n) this.f127552t).getValue();
    }

    public final TextView G3() {
        return (TextView) ((oh5.n) this.f127546n).getValue();
    }

    public final View I3() {
        return (View) ((oh5.n) this.f127539d).getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String J3(long r5) {
        /*
            r4 = this;
            oh5.g r0 = r4.f127558z
            oh5.n r0 = (oh5.n) r0
            java.lang.Object r0 = r0.getValue()
            java.util.HashMap r0 = (java.util.HashMap) r0
            java.lang.Long r5 = java.lang.Long.valueOf(r5)
            java.lang.Object r5 = r0.get(r5)
            wq4.hm4 r5 = (wq4.hm4) r5
            r6 = 0
            if (r5 == 0) goto L4b
            r0 = 2
            long r0 = r5.getLong(r0)
            r2 = 1000(0x3e8, float:1.401E-42)
            long r2 = (long) r2
            long r0 = r0 * r2
            long r2 = nt0.kc.c()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 0
            r2 = 1
            if (r0 <= 0) goto L41
            java.lang.String r0 = r5.getString(r2)
            if (r0 == 0) goto L3d
            int r0 = r0.length()
            if (r0 <= 0) goto L38
            r0 = r2
            goto L39
        L38:
            r0 = r1
        L39:
            if (r0 != r2) goto L3d
            r0 = r2
            goto L3e
        L3d:
            r0 = r1
        L3e:
            if (r0 == 0) goto L41
            r1 = r2
        L41:
            if (r1 == 0) goto L44
            goto L45
        L44:
            r5 = r6
        L45:
            if (r5 == 0) goto L4b
            java.lang.String r6 = r5.getString(r2)
        L4b:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.qy.J3(long):java.lang.String");
    }

    public final boolean K3() {
        return this.I && I3().getVisibility() == 0;
    }

    public final void L3(int i16) {
        t21.c cVar;
        String str = null;
        com.tencent.mm.sdk.platformtools.m2.j("FinderProjectionScreenUIC", "refreshByMode oldMode=" + this.H + ",newMode=" + i16 + ",showLinkedViewSource=" + this.D + '!', null);
        int i17 = this.H;
        if (i16 != i17) {
            this.H = i16;
            oh5.g gVar = this.f127549q;
            oh5.g gVar2 = this.f127547o;
            oh5.g gVar3 = this.f127545m;
            oh5.g gVar4 = this.f127544i;
            oh5.g gVar5 = this.f127541f;
            if (i16 == 0) {
                View view = (View) ((oh5.n) gVar5).getValue();
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderProjectionScreenUIC", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/viewmodel/component/FinderProjectionScreenUIC", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view2 = (View) ((oh5.n) gVar4).getValue();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderProjectionScreenUIC", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderProjectionScreenUIC", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view3 = (View) ((oh5.n) gVar3).getValue();
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderProjectionScreenUIC", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderProjectionScreenUIC", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view4 = (View) ((oh5.n) gVar2).getValue();
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderProjectionScreenUIC", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/finder/viewmodel/component/FinderProjectionScreenUIC", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view5 = (View) ((oh5.n) gVar).getValue();
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(8);
                Collections.reverse(arrayList5);
                ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderProjectionScreenUIC", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(view5, "com/tencent/mm/plugin/finder/viewmodel/component/FinderProjectionScreenUIC", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                this.L = 0;
                oh5.n nVar = (oh5.n) this.M;
                ((com.tencent.mm.sdk.platformtools.e4) nVar.getValue()).d();
                ((com.tencent.mm.sdk.platformtools.e4) nVar.getValue()).c(0L, 3000L);
            } else if (i16 == 1) {
                View view6 = (View) ((oh5.n) gVar5).getValue();
                ArrayList arrayList6 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList6.add(0);
                Collections.reverse(arrayList6);
                ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderProjectionScreenUIC", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
                ie0.a.f(view6, "com/tencent/mm/plugin/finder/viewmodel/component/FinderProjectionScreenUIC", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view7 = (View) ((oh5.n) gVar4).getValue();
                ArrayList arrayList7 = new ArrayList();
                arrayList7.add(8);
                Collections.reverse(arrayList7);
                ie0.a.d(view7, arrayList7.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderProjectionScreenUIC", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view7.setVisibility(((Integer) arrayList7.get(0)).intValue());
                ie0.a.f(view7, "com/tencent/mm/plugin/finder/viewmodel/component/FinderProjectionScreenUIC", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view8 = (View) ((oh5.n) gVar3).getValue();
                ArrayList arrayList8 = new ArrayList();
                arrayList8.add(0);
                Collections.reverse(arrayList8);
                ie0.a.d(view8, arrayList8.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderProjectionScreenUIC", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view8.setVisibility(((Integer) arrayList8.get(0)).intValue());
                ie0.a.f(view8, "com/tencent/mm/plugin/finder/viewmodel/component/FinderProjectionScreenUIC", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view9 = (View) ((oh5.n) gVar2).getValue();
                ArrayList arrayList9 = new ArrayList();
                arrayList9.add(8);
                Collections.reverse(arrayList9);
                ie0.a.d(view9, arrayList9.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderProjectionScreenUIC", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view9.setVisibility(((Integer) arrayList9.get(0)).intValue());
                ie0.a.f(view9, "com/tencent/mm/plugin/finder/viewmodel/component/FinderProjectionScreenUIC", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view10 = (View) ((oh5.n) gVar).getValue();
                ArrayList arrayList10 = new ArrayList();
                arrayList10.add(8);
                Collections.reverse(arrayList10);
                ie0.a.d(view10, arrayList10.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderProjectionScreenUIC", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view10.setVisibility(((Integer) arrayList10.get(0)).intValue());
                ie0.a.f(view10, "com/tencent/mm/plugin/finder/viewmodel/component/FinderProjectionScreenUIC", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                SpannableString spannableString = new SpannableString(I3().getContext().getResources().getString(R.string.cwr));
                int I = wk5.n0.I(spannableString, "\uff0c", 0, false, 6, null);
                if (I != -1 && I > 0 && I < spannableString.length() - 1) {
                    spannableString.setSpan(new ay(), I + 1, spannableString.length(), 33);
                    G3().setText(spannableString);
                    G3().setOnClickListener(new zx(this));
                }
            } else if (i16 == 2) {
                View view11 = (View) ((oh5.n) gVar5).getValue();
                ArrayList arrayList11 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList11.add(0);
                Collections.reverse(arrayList11);
                ie0.a.d(view11, arrayList11.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderProjectionScreenUIC", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view11.setVisibility(((Integer) arrayList11.get(0)).intValue());
                ie0.a.f(view11, "com/tencent/mm/plugin/finder/viewmodel/component/FinderProjectionScreenUIC", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view12 = (View) ((oh5.n) gVar4).getValue();
                ArrayList arrayList12 = new ArrayList();
                arrayList12.add(8);
                Collections.reverse(arrayList12);
                ie0.a.d(view12, arrayList12.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderProjectionScreenUIC", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view12.setVisibility(((Integer) arrayList12.get(0)).intValue());
                ie0.a.f(view12, "com/tencent/mm/plugin/finder/viewmodel/component/FinderProjectionScreenUIC", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view13 = (View) ((oh5.n) gVar3).getValue();
                ArrayList arrayList13 = new ArrayList();
                arrayList13.add(8);
                Collections.reverse(arrayList13);
                ie0.a.d(view13, arrayList13.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderProjectionScreenUIC", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view13.setVisibility(((Integer) arrayList13.get(0)).intValue());
                ie0.a.f(view13, "com/tencent/mm/plugin/finder/viewmodel/component/FinderProjectionScreenUIC", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view14 = (View) ((oh5.n) gVar2).getValue();
                ArrayList arrayList14 = new ArrayList();
                arrayList14.add(0);
                Collections.reverse(arrayList14);
                ie0.a.d(view14, arrayList14.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderProjectionScreenUIC", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view14.setVisibility(((Integer) arrayList14.get(0)).intValue());
                ie0.a.f(view14, "com/tencent/mm/plugin/finder/viewmodel/component/FinderProjectionScreenUIC", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view15 = (View) ((oh5.n) gVar).getValue();
                ArrayList arrayList15 = new ArrayList();
                arrayList15.add(8);
                Collections.reverse(arrayList15);
                ie0.a.d(view15, arrayList15.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderProjectionScreenUIC", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view15.setVisibility(((Integer) arrayList15.get(0)).intValue());
                ie0.a.f(view15, "com/tencent/mm/plugin/finder/viewmodel/component/FinderProjectionScreenUIC", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else if (i16 == 3) {
                if (i17 == 2) {
                    this.D = 2;
                }
                View view16 = (View) ((oh5.n) gVar5).getValue();
                ArrayList arrayList16 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList16.add(8);
                Collections.reverse(arrayList16);
                ie0.a.d(view16, arrayList16.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderProjectionScreenUIC", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view16.setVisibility(((Integer) arrayList16.get(0)).intValue());
                ie0.a.f(view16, "com/tencent/mm/plugin/finder/viewmodel/component/FinderProjectionScreenUIC", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view17 = (View) ((oh5.n) gVar4).getValue();
                ArrayList arrayList17 = new ArrayList();
                arrayList17.add(8);
                Collections.reverse(arrayList17);
                ie0.a.d(view17, arrayList17.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderProjectionScreenUIC", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view17.setVisibility(((Integer) arrayList17.get(0)).intValue());
                ie0.a.f(view17, "com/tencent/mm/plugin/finder/viewmodel/component/FinderProjectionScreenUIC", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view18 = (View) ((oh5.n) gVar3).getValue();
                ArrayList arrayList18 = new ArrayList();
                arrayList18.add(8);
                Collections.reverse(arrayList18);
                ie0.a.d(view18, arrayList18.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderProjectionScreenUIC", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view18.setVisibility(((Integer) arrayList18.get(0)).intValue());
                ie0.a.f(view18, "com/tencent/mm/plugin/finder/viewmodel/component/FinderProjectionScreenUIC", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view19 = (View) ((oh5.n) gVar2).getValue();
                ArrayList arrayList19 = new ArrayList();
                arrayList19.add(8);
                Collections.reverse(arrayList19);
                ie0.a.d(view19, arrayList19.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderProjectionScreenUIC", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view19.setVisibility(((Integer) arrayList19.get(0)).intValue());
                ie0.a.f(view19, "com/tencent/mm/plugin/finder/viewmodel/component/FinderProjectionScreenUIC", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view20 = (View) ((oh5.n) gVar).getValue();
                ArrayList arrayList20 = new ArrayList();
                arrayList20.add(0);
                Collections.reverse(arrayList20);
                ie0.a.d(view20, arrayList20.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderProjectionScreenUIC", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view20.setVisibility(((Integer) arrayList20.get(0)).intValue());
                ie0.a.f(view20, "com/tencent/mm/plugin/finder/viewmodel/component/FinderProjectionScreenUIC", "refreshByMode", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                TextView textView = (TextView) ((oh5.n) this.f127550r).getValue();
                Resources resources = I3().getContext().getResources();
                Object[] objArr = new Object[1];
                t21.h hVar = this.f127555w;
                if (hVar != null && (cVar = hVar.f360317a) != null) {
                    str = cVar.f360309g;
                }
                objArr[0] = str;
                textView.setText(resources.getString(R.string.d8d, objArr));
            }
            int i18 = this.H;
            if (i18 != 2 && i18 != 0) {
                M3();
            } else if (this.C == 0) {
                this.C = nt0.kc.c();
            }
        }
    }

    public final void M3() {
        com.tencent.mm.sdk.platformtools.m2.j("FinderProjectionScreenUIC", "reportProjectionSearchExp startSearchTimeMs=" + this.C, null);
        if (this.C > 0) {
            long jC = nt0.kc.c() - this.C;
            this.C = 0L;
            Activity context = getContext();
            kotlin.jvm.internal.o.g(context, "context");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
            lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
            oh5.l[] lVarArr = new oh5.l[4];
            lVarArr[0] = new oh5.l("view_id", "projection_search");
            lVarArr[1] = new oh5.l("feed_id", ah0.v.t(this.f127557y));
            lVarArr[2] = new oh5.l("projection_search_time", Long.valueOf(jC));
            lVarArr[3] = new oh5.l("comment_scene", al2VarJ3 != null ? Integer.valueOf(al2VarJ3.getInteger(5)) : null);
            ((kq1.a) vVar).lc("view_exp", ph5.c1.j(lVarArr), 25496);
        }
    }

    @Override // t21.a
    public void N2(t21.h hVar) {
        ah0.v.V(new xx(hVar, this));
    }

    public final void N3(t21.h hVar) {
        kotlinx.coroutines.q2 q2Var = this.B;
        boolean z16 = false;
        if (q2Var != null && q2Var.a()) {
            z16 = true;
        }
        if (z16) {
            return;
        }
        this.B = kotlinx.coroutines.l.d(getMainScope(), null, null, new hy(this, hVar, null), 3, null);
    }

    public final void O3(long j16, WeakReference weakReference) {
        this.F = weakReference;
        ((FinderProjectionScreenUIC$videoEndListener$2$1) ((oh5.n) this.G).getValue()).alive();
        if (J3(j16) == null) {
            this.A = kotlinx.coroutines.l.d(getMainScope(), null, null, new ey(this, j16, null), 3, null);
        }
        if (!this.I) {
            this.I = true;
            oh5.g gVar = this.f127548p;
            ((RecyclerView) ((oh5.n) gVar).getValue()).setLayoutManager(new LinearLayoutManager(I3().getContext()));
            ((RecyclerView) ((oh5.n) gVar).getValue()).setAdapter(E3());
            I3().setOnTouchListener(cx.f126039d);
            ((View) ((oh5.n) this.f127543h).getValue()).setOnClickListener(new dx(this));
            ((View) ((oh5.n) this.f127542g).getValue()).setOnClickListener(new ex(this));
            oh5.g gVar2 = this.f127551s;
            ((TextView) ((oh5.n) gVar2).getValue()).setOnClickListener(new fx(this));
            kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
            aVar.pe((TextView) ((oh5.n) gVar2).getValue(), "projection_break");
            aVar.ae((TextView) ((oh5.n) gVar2).getValue(), 32, 25496);
            aVar.da((TextView) ((oh5.n) gVar2).getValue(), new gx(this));
            kq1.a aVar2 = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
            aVar2.pe(G3(), "search_again");
            aVar2.ae(G3(), 40, 25496);
            aVar2.da(G3(), new hx(this));
        }
        this.f127557y = j16;
        View viewI3 = I3();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewI3, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderProjectionScreenUIC", "showPanel", "(JLjava/lang/ref/WeakReference;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewI3.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewI3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderProjectionScreenUIC", "showPanel", "(JLjava/lang/ref/WeakReference;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (I3().getParent() != null) {
            ViewParent parent = I3().getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(I3());
            }
        }
        View decorView = getActivity().getWindow().getDecorView();
        kotlin.jvm.internal.o.e(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) decorView).addView(I3(), -1, -1);
        View viewFindViewById = I3().findViewById(R.id.g0y);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        com.tencent.mm.ui.sj.a((TextView) viewFindViewById);
        oh5.g gVar3 = this.f127540e;
        ((LiveBottomSheetPanel) ((oh5.n) gVar3).getValue()).setTranslationY(com.tencent.mm.ui.nk.b(getContext()).y);
        ((LiveBottomSheetPanel) ((oh5.n) gVar3).getValue()).f();
        t21.h hVar = this.f127555w;
        if (hVar == null) {
            this.H = -1;
            com.tencent.mm.sdk.platformtools.m2.j("FinderProjectionScreenUIC", "prepare", null);
            try {
                int i16 = u21.i0.f369134h;
                u21.h0.f369130a.b();
                u21.n.f369155a.b();
                t21.b.b().c(this);
            } catch (x21.a e16) {
                com.tencent.mm.sdk.platformtools.m2.s("FinderProjectionScreenUIC", "RouterException: " + e16.getMessage(), null);
            }
            L3(0);
        } else if (j16 != this.f127556x) {
            N3(hVar);
        }
        this.D = 1;
    }

    @Override // t21.a
    public void o(t21.h hVar) {
        ah0.v.V(new vx(hVar, this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() {
        if (!K3()) {
            return false;
        }
        z0();
        return true;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        D3();
    }

    public final void z0() {
        if (this.f127555w == null) {
            D3();
        }
        M3();
        this.f127557y = 0L;
        oh5.g gVar = this.f127540e;
        ((LiveBottomSheetPanel) ((oh5.n) gVar).getValue()).setOnVisibilityListener(new bx(this));
        LiveBottomSheetPanel liveBottomSheetPanel = (LiveBottomSheetPanel) ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(liveBottomSheetPanel, "<get-contentGroup>(...)");
        LiveBottomSheetPanel.b(liveBottomSheetPanel, null, 1, null);
    }

    @Override // t21.a
    public void z2(t21.h hVar) {
        ah0.v.V(new rx(hVar, this));
    }
}
