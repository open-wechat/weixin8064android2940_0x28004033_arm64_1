package rg2;

import android.os.Looper;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import qb2.fe;
import wq4.r22;

/* loaded from: classes2.dex */
public final class t2 extends UIComponent {

    /* renamed from: d */
    public final String f345818d;

    /* renamed from: e */
    public r22 f345819e;

    /* renamed from: f */
    public RecyclerView f345820f;

    /* renamed from: g */
    public WxRecyclerAdapter f345821g;

    /* renamed from: h */
    public boolean f345822h;

    /* renamed from: i */
    public int f345823i;

    /* renamed from: m */
    public int f345824m;

    /* renamed from: n */
    public final ArrayList f345825n;

    /* renamed from: o */
    public final ConcurrentHashMap f345826o;

    /* renamed from: p */
    public final s2 f345827p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f345818d = "LiveSquareTimeRefreshingUIC_" + hashCode();
        ArrayList arrayList = new ArrayList();
        arrayList.add(8);
        arrayList.add(10);
        arrayList.add(9);
        arrayList.add(11);
        arrayList.add(13);
        this.f345825n = arrayList;
        this.f345826o = new ConcurrentHashMap();
        this.f345827p = new s2(this, Looper.getMainLooper());
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean B3(rg2.t2 r7, int r8, ah2.b r9) {
        /*
            wq4.r22 r0 = r7.f345819e
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L7
            goto L27
        L7:
            switch(r8) {
                case 8: goto L22;
                case 9: goto L1d;
                case 10: goto L17;
                case 11: goto L11;
                case 12: goto La;
                case 13: goto Lb;
                default: goto La;
            }
        La:
            goto L27
        Lb:
            r3 = 4
            int r0 = r0.getInteger(r3)
            goto L28
        L11:
            r3 = 3
            int r0 = r0.getInteger(r3)
            goto L28
        L17:
            r3 = 2
            int r0 = r0.getInteger(r3)
            goto L28
        L1d:
            int r0 = r0.getInteger(r1)
            goto L28
        L22:
            int r0 = r0.getInteger(r2)
            goto L28
        L27:
            r0 = r2
        L28:
            java.lang.String r9 = r7.F3(r9)
            if (r9 != 0) goto L2f
            goto L85
        L2f:
            java.util.concurrent.ConcurrentHashMap r3 = r7.f345826o
            java.lang.Integer r4 = java.lang.Integer.valueOf(r8)
            java.lang.Object r3 = r3.get(r4)
            java.util.concurrent.ConcurrentHashMap r3 = (java.util.concurrent.ConcurrentHashMap) r3
            if (r3 == 0) goto L45
            java.lang.Object r9 = r3.get(r9)
            java.lang.Long r9 = (java.lang.Long) r9
            if (r9 != 0) goto L4b
        L45:
            r3 = 0
            java.lang.Long r9 = java.lang.Long.valueOf(r3)
        L4b:
            long r3 = r9.longValue()
            long r5 = java.lang.System.currentTimeMillis()
            long r5 = r5 - r3
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r3 = "checkAddRequestScene scene: "
            r9.<init>(r3)
            r9.append(r8)
            java.lang.String r8 = " interval: "
            r9.append(r8)
            r9.append(r0)
            java.lang.String r8 = " offsetTime: "
            r9.append(r8)
            r9.append(r5)
            java.lang.String r8 = r9.toString()
            r9 = 0
            java.lang.String r7 = r7.f345818d
            com.tencent.mm.sdk.platformtools.m2.j(r7, r8, r9)
            long r7 = (long) r0
            r3 = 1000(0x3e8, double:4.94E-321)
            long r7 = r7 * r3
            int r7 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r7 < 0) goto L83
            if (r0 <= 0) goto L83
            goto L84
        L83:
            r1 = r2
        L84:
            r2 = r1
        L85:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: rg2.t2.B3(rg2.t2, int, ah2.b):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object C3(rg2.t2 r19, java.util.ArrayList r20, java.util.ArrayList r21, kotlin.coroutines.Continuation r22) {
        /*
            Method dump skipped, instructions count: 520
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rg2.t2.C3(rg2.t2, java.util.ArrayList, java.util.ArrayList, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void D3(t2 t2Var, int i16, ah2.b bVar) {
        String strF3 = t2Var.F3(bVar);
        if (strF3 == null) {
            return;
        }
        Integer numValueOf = Integer.valueOf(i16);
        ConcurrentHashMap concurrentHashMap = t2Var.f345826o;
        if (concurrentHashMap.get(numValueOf) == null) {
            concurrentHashMap.put(Integer.valueOf(i16), new ConcurrentHashMap());
        }
        ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) concurrentHashMap.get(Integer.valueOf(i16));
        if (concurrentHashMap2 != null) {
        }
    }

    public final void E3(RecyclerView recyclerView, WxRecyclerAdapter adapter) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(adapter, "adapter");
        this.f345820f = recyclerView;
        this.f345821g = adapter;
        com.tencent.mm.sdk.platformtools.m2.j(this.f345818d, "bindParentRecyclerView parentRecyclerView: " + this.f345820f + " adapter: " + adapter, null);
    }

    public final String F3(ah2.b bVar) {
        if (bVar instanceof ah2.d) {
            return String.valueOf(((ah2.d) bVar).f3544e.getId());
        }
        if (bVar instanceof ah2.c) {
            return ((ah2.c) bVar).f3543e.f415822d;
        }
        if (bVar instanceof ah2.e) {
            return String.valueOf(((ah2.e) bVar).f3545e);
        }
        if (bVar instanceof ah2.f) {
            return String.valueOf(((ah2.f) bVar).f3547e);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int G3() {
        r22 r22Var = this.f345819e;
        int iIntValue = 0;
        if (r22Var != null) {
            int[] iArr = {r22Var.getInteger(0), r22Var.getInteger(2), r22Var.getInteger(1), r22Var.getInteger(3), r22Var.getInteger(4)};
            ArrayList arrayList = new ArrayList();
            for (int i16 = 0; i16 < 5; i16++) {
                int i17 = iArr[i16];
                if (i17 > 0) {
                    arrayList.add(Integer.valueOf(i17));
                }
            }
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                if (!it.hasNext()) {
                    throw new NoSuchElementException();
                }
                Comparable comparable = (Comparable) it.next();
                while (it.hasNext()) {
                    Comparable comparable2 = (Comparable) it.next();
                    if (comparable.compareTo(comparable2) > 0) {
                        comparable = comparable2;
                    }
                }
                iIntValue = ((Number) comparable).intValue();
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f345818d, "getMiniRefreshInterval = " + iIntValue, null);
        return iIntValue;
    }

    public final void I3(ah2.b bVar, fe feVar) {
        boolean z16 = bVar.f3540b.isShown() && bVar.f3540b.isAttachedToWindow();
        com.tencent.mm.sdk.platformtools.m2.j(this.f345818d, "notifyItemRangeChanged feedObject: " + bVar + " isAttachShow: " + z16, null);
        if (z16) {
            bVar.f3541c.notifyItemChanged(bVar.f3539a, feVar);
        }
    }

    public final void J3(int i16, int i17) {
        ArrayList arrayListD = ph5.c0.d(13);
        RecyclerView recyclerView = this.f345820f;
        WxRecyclerAdapter wxRecyclerAdapter = this.f345821g;
        if (recyclerView == null || wxRecyclerAdapter == null) {
            return;
        }
        Iterator it = arrayListD.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            j2 j2Var = j2.f345725a;
            ArrayList arrayListD2 = ph5.c0.d(Integer.valueOf(iIntValue));
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(j2Var.a(i16, i17, recyclerView, wxRecyclerAdapter, arrayListD2));
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                ah2.b bVar = (ah2.b) it5.next();
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f345826o.get(Integer.valueOf(iIntValue));
                if (concurrentHashMap != null) {
                }
                com.tencent.mm.sdk.platformtools.m2.j(this.f345818d, "resetRequestSceneInterval for " + bVar + " from scene " + iIntValue, null);
            }
        }
    }

    public final void K3(int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f345818d, "startRequestCgi first: " + i16 + " last: " + i17, null);
        this.f345822h = true;
        this.f345823i = i16;
        this.f345824m = i17;
        RecyclerView recyclerView = this.f345820f;
        WxRecyclerAdapter wxRecyclerAdapter = this.f345821g;
        if (recyclerView == null || wxRecyclerAdapter == null) {
            return;
        }
        kotlinx.coroutines.x0 lifecycleScope = getLifecycleScope();
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.l.d(lifecycleScope, kotlinx.coroutines.internal.b0.f293133a, null, new r2(this, i16, i17, recyclerView, wxRecyclerAdapter, null), 2, null);
    }

    public final void L3() {
        boolean z16 = false;
        this.f345822h = false;
        AppCompatActivity activity = getActivity();
        MMFinderUI mMFinderUI = activity instanceof MMFinderUI ? (MMFinderUI) activity : null;
        if (mMFinderUI != null && mMFinderUI.isPaused()) {
            z16 = true;
        }
        String str = this.f345818d;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "startTimer fail, page is paused", null);
            return;
        }
        int iG3 = G3();
        s2 s2Var = this.f345827p;
        s2Var.removeMessages(1);
        com.tencent.mm.sdk.platformtools.m2.j(str, "startTimer refreshInterval: " + iG3, null);
        if (iG3 > 0) {
            this.f345826o.clear();
            s2Var.sendEmptyMessageDelayed(1, iG3 * 1000);
        }
    }

    public final void M3() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f345818d, "stopTimer", null);
        this.f345827p.removeMessages(1);
    }

    public final void N3(r22 r22Var) {
        this.f345819e = r22Var;
        StringBuilder sb6 = new StringBuilder("updateAsyncInfoConfig: highTag=");
        sb6.append(r22Var != null ? Integer.valueOf(r22Var.getInteger(0)) : null);
        sb6.append(" product=");
        sb6.append(r22Var != null ? Integer.valueOf(r22Var.getInteger(2)) : null);
        sb6.append(", agg=");
        sb6.append(r22Var != null ? Integer.valueOf(r22Var.getInteger(1)) : null);
        sb6.append(", playTogether=");
        sb6.append(r22Var != null ? Integer.valueOf(r22Var.getInteger(3)) : null);
        com.tencent.mm.sdk.platformtools.m2.o(this.f345818d, sb6.toString(), new Object[0]);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f345818d, "onDestroy", null);
        M3();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        M3();
        com.tencent.mm.sdk.platformtools.m2.j(this.f345818d, "onPause", null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f345818d, "onResume", null);
        L3();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f345818d = "LiveSquareTimeRefreshingUIC_" + hashCode();
        ArrayList arrayList = new ArrayList();
        arrayList.add(8);
        arrayList.add(10);
        arrayList.add(9);
        arrayList.add(11);
        arrayList.add(13);
        this.f345825n = arrayList;
        this.f345826o = new ConcurrentHashMap();
        this.f345827p = new s2(this, Looper.getMainLooper());
    }
}
