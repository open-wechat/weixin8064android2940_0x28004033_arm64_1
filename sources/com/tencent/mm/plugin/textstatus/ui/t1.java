package com.tencent.mm.plugin.textstatus.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.textstatus.ui.card.TextStatusCardFeedUIC;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.wj;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public final class t1 extends FrameLayout implements s44.s0 {

    /* renamed from: d */
    public final s44.m0 f164327d;

    /* renamed from: e */
    public final String f164328e;

    /* renamed from: f */
    public final ArrayList f164329f;

    /* renamed from: g */
    public final boolean f164330g;

    /* renamed from: h */
    public final String f164331h;

    /* renamed from: i */
    public final oh5.g f164332i;

    /* renamed from: m */
    public final oh5.g f164333m;

    /* renamed from: n */
    public final oh5.g f164334n;

    /* renamed from: o */
    public final oh5.g f164335o;

    /* renamed from: p */
    public x54.i f164336p;

    /* renamed from: q */
    public final oh5.g f164337q;

    /* renamed from: r */
    public String f164338r;

    /* renamed from: s */
    public int f164339s;

    /* JADX WARN: Illegal instructions before constructor call */
    public t1(Context context, AttributeSet attributeSet, s44.m0 m0Var, String str, ArrayList arrayList, boolean z16, int i16, kotlin.jvm.internal.i iVar) {
        attributeSet = (i16 & 2) != 0 ? null : attributeSet;
        m0Var = (i16 & 4) != 0 ? null : m0Var;
        str = (i16 & 8) != 0 ? "SCENE_DEFAULT" : str;
        arrayList = (i16 & 16) != 0 ? new ArrayList() : arrayList;
        z16 = (i16 & 32) != 0 ? false : z16;
        kotlin.jvm.internal.o.g(context, "context");
        super(context, attributeSet);
        this.f164327d = m0Var;
        this.f164328e = str;
        this.f164329f = arrayList;
        this.f164330g = z16;
        String str2 = "MicroMsg.MultipleStatusCardView@" + hashCode();
        this.f164331h = str2;
        this.f164332i = oh5.h.a(new i1(this));
        this.f164333m = oh5.h.a(new o1(this));
        this.f164334n = oh5.h.a(new p1(this, context));
        this.f164335o = oh5.h.a(new j1(this));
        this.f164337q = oh5.h.a(new g1(context));
        this.f164338r = "";
        this.f164339s = -1;
        final int iA = s65.x.a(getContext(), 0.5f);
        getRecyclerView().setOverScrollMode(2);
        final Context context2 = getContext();
        getRecyclerView().setLayoutManager(new LinearLayoutManager(context2) { // from class: com.tencent.mm.plugin.textstatus.ui.MultipleStatusCardView$initRecyclerView$layoutManager$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager
            public int G(androidx.recyclerview.widget.e3 e3Var) {
                return iA;
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            /* renamed from: canScrollHorizontally */
            public boolean getF92972n() {
                return this.f163523v.b();
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            /* renamed from: canScrollVertically */
            public boolean getF116385r() {
                return false;
            }
        });
        getRecyclerView().setHasFixedSize(true);
        getRecyclerView().setAdapter(getRvAdapter());
        x54.i iVar2 = new x54.i(false, 1, null);
        iVar2.b(getRecyclerView());
        iVar2.f264329n = new l1(this);
        iVar2.f264330o = new m1(this);
        iVar2.f264331p = new n1(this);
        c(null);
        iVar2.f264324i = 20.0f;
        this.f164336p = iVar2;
        ViewGroup.LayoutParams layoutParams = getIndicator().getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (!kotlin.jvm.internal.o.b(str, "SCENE_MULTIPLE_DIALOG") && !kotlin.jvm.internal.o.b(str, "SCENE_MORE_TAB") && !kotlin.jvm.internal.o.b(str, "SCENE_CONTACT_PROFILE")) {
            marginLayoutParams.bottomMargin += nk.c(getContext());
        }
        getIndicator().setLayoutParams(marginLayoutParams);
        getIndicator().setOnClickListener(new k1(this));
        l();
        com.tencent.mm.sdk.platformtools.m2.j(str2, "create new instance", null);
    }

    public final TextStatusCardFeedUIC getCardFeedUIC() {
        return (TextStatusCardFeedUIC) ((oh5.n) this.f164337q).getValue();
    }

    private final StatusIndicator getIndicator() {
        Object value = ((oh5.n) this.f164335o).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (StatusIndicator) value;
    }

    private final WxRecyclerView getRecyclerView() {
        Object value = ((oh5.n) this.f164333m).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (WxRecyclerView) value;
    }

    private final a getRvAdapter() {
        return (a) ((oh5.n) this.f164334n).getValue();
    }

    public final boolean b() {
        return !(getCardFeedUIC() != null ? r0.f163842s : false);
    }

    public final void c(di5.a aVar) {
        getRecyclerView().post(new h1(this, aVar));
    }

    public final void d(di5.l matchFilter, di5.l checkRefreshListCallback) {
        kotlin.jvm.internal.o.g(matchFilter, "matchFilter");
        kotlin.jvm.internal.o.g(checkRefreshListCallback, "checkRefreshListCallback");
        int size = getRvAdapter().H.size();
        String str = this.f164331h;
        if (size <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "findDeleteStatusByFilter: no data", null);
            checkRefreshListCallback.invoke(0);
            return;
        }
        int size2 = getRvAdapter().H.size();
        for (int i16 = 0; i16 < size2; i16++) {
            Object obj = getRvAdapter().H.get(i16);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            c75.c cVar = (c75.c) obj;
            if ((cVar instanceof x54.d) && ((Boolean) matchFilter.invoke(((x54.d) cVar).f420878d)).booleanValue()) {
                getRvAdapter().H.remove(cVar);
                if (((Boolean) checkRefreshListCallback.invoke(Integer.valueOf(getRealDataSize()))).booleanValue()) {
                    com.tencent.mm.sdk.platformtools.m2.j(str, "findDeleteStatusByFilter: refresh pos=" + i16, null);
                    getRvAdapter().notifyDataSetChanged();
                    this.f164338r = "";
                    h(getInitScrollIndex());
                    return;
                }
                return;
            }
        }
    }

    public final void e(String statusId, int i16) {
        kotlin.jvm.internal.o.g(statusId, "statusId");
        Iterator it = getRvAdapter().H.iterator();
        while (it.hasNext()) {
            c75.c cVar = (c75.c) it.next();
            if (cVar instanceof x54.d) {
                x54.d dVar = (x54.d) cVar;
                if (kotlin.jvm.internal.o.b(dVar.f420878d.field_StatusID, statusId)) {
                    com.tencent.mm.sdk.platformtools.m2.j(this.f164331h, "markStatusExpired[" + dVar.f420878d.hashCode() + "]: " + statusId + ", " + i16, null);
                    dVar.f420878d.field_ExpireTime = i16;
                    getRvAdapter().notifyDataSetChanged();
                    return;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:97:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f(int r7) {
        /*
            Method dump skipped, instructions count: 251
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.textstatus.ui.t1.f(int):void");
    }

    @Override // s44.s0
    public void f3(String str) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f164331h, "updateByStatusId: " + str, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:198:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x01ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g(int r23, boolean r24) {
        /*
            Method dump skipped, instructions count: 616
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.textstatus.ui.t1.g(int, boolean):void");
    }

    public final ArrayList<c75.c> getAdapterConvertData() {
        return getRvAdapter().H;
    }

    public final s44.m0 getCardEventListener() {
        return this.f164327d;
    }

    public final View getContentView$plugin_textstatus_release() {
        Object value = ((oh5.n) this.f164332i).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final String getIdentify() {
        return String.valueOf(hashCode());
    }

    public final int getInitScrollIndex() {
        if (getRealDataSize() <= getRvAdapter().I) {
            return 0;
        }
        return 1073741823 - (1073741823 % getRealDataSize());
    }

    public final String getKeyForListenDB() {
        Object objX = ph5.n0.X(getRvAdapter().H);
        x54.d dVar = objX instanceof x54.d ? (x54.d) objX : null;
        b64.f fVar = dVar != null ? dVar.f420878d : null;
        String str = fVar != null ? fVar.field_UserName : null;
        if (str == null) {
            str = "";
        }
        Boolean boolValueOf = fVar != null ? Boolean.valueOf(fVar.K0()) : null;
        if (kotlin.jvm.internal.o.b(str, p64.f1.a()) && kotlin.jvm.internal.o.b(boolValueOf, Boolean.FALSE)) {
            return str;
        }
        return null;
    }

    public final ArrayList<String> getLikedStatusIdList() {
        return this.f164329f;
    }

    public final int getRealDataSize() {
        return getRvAdapter().H.size();
    }

    public final String getScene() {
        return this.f164328e;
    }

    public final boolean getShouldMultipleStatusCardViewListenDB() {
        return this.f164330g;
    }

    public final void h(int i16) {
        String str;
        this.f164339s = i16;
        int realDataSize = getRealDataSize();
        int realDataSize2 = getRealDataSize() == 0 ? 0 : i16 % getRealDataSize();
        getIndicator().setSelect(realDataSize2);
        Object objY = ph5.n0.Y(getRvAdapter().H, realDataSize2);
        x54.d dVar = objY instanceof x54.d ? (x54.d) objY : null;
        b64.f fVar = dVar != null ? dVar.f420878d : null;
        if (fVar == null || (str = fVar.field_StatusID) == null) {
            str = "";
        }
        this.f164338r = str;
        com.tencent.mm.sdk.platformtools.m2.j(this.f164331h, "refreshIndicator: to " + i16 + ", realPos=" + realDataSize2 + ", realDataSize=" + realDataSize + ", curDisplayStatusId=" + this.f164338r, null);
        if (realDataSize > 1) {
            getIndicator().setVisibility(0);
        } else {
            getIndicator().setVisibility(8);
        }
    }

    public final void i(int i16, boolean z16, boolean z17) {
        String str;
        String str2 = "scrollToPosition: pos=" + i16 + ", itemCount=" + getRvAdapter().v();
        String str3 = this.f164331h;
        com.tencent.mm.sdk.platformtools.m2.j(str3, str2, null);
        if (getRvAdapter().v() <= i16) {
            return;
        }
        int realDataSize = getRealDataSize() == 0 ? 0 : i16 % getRealDataSize();
        Object objY = ph5.n0.Y(getRvAdapter().H, realDataSize);
        x54.d dVar = objY instanceof x54.d ? (x54.d) objY : null;
        b64.f fVar = dVar != null ? dVar.f420878d : null;
        if (fVar == null || (str = fVar.field_StatusID) == null) {
            str = "";
        }
        if (kotlin.jvm.internal.o.b(str, this.f164338r)) {
            com.tencent.mm.sdk.platformtools.m2.j(str3, "scrollToPosition: statusId same=" + this.f164338r + ", realPos=" + realDataSize + ", forceNotifyPageSettle=" + z16 + ", skip", null);
            if (z16) {
                g(i16, false);
                return;
            }
            return;
        }
        if (z17) {
            WxRecyclerView recyclerView = getRecyclerView();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/ui/MultipleStatusCardView", "scrollToPosition", "(IZZ)V", "Undefined", "smoothScrollToPosition", "(I)V");
            recyclerView.b1(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(recyclerView, "com/tencent/mm/plugin/textstatus/ui/MultipleStatusCardView", "scrollToPosition", "(IZZ)V", "Undefined", "smoothScrollToPosition", "(I)V");
        } else {
            WxRecyclerView recyclerView2 = getRecyclerView();
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Integer.valueOf(i16));
            Collections.reverse(arrayList2);
            ie0.a.d(recyclerView2, arrayList2.toArray(), "com/tencent/mm/plugin/textstatus/ui/MultipleStatusCardView", "scrollToPosition", "(IZZ)V", "Undefined", "scrollToPosition", "(I)V");
            recyclerView2.Z0(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(recyclerView2, "com/tencent/mm/plugin/textstatus/ui/MultipleStatusCardView", "scrollToPosition", "(IZZ)V", "Undefined", "scrollToPosition", "(I)V");
        }
        getRecyclerView().post(new q1(this, i16));
    }

    public final boolean k(List newDataList) {
        boolean z16;
        String keyForListenDB;
        kotlin.jvm.internal.o.g(newDataList, "newDataList");
        ArrayList<c75.c> arrayList = getRvAdapter().H;
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        for (c75.c cVar : arrayList) {
            kotlin.jvm.internal.o.e(cVar, "null cannot be cast to non-null type com.tencent.mm.plugin.textstatus.model.feed.CardFeedItem");
            arrayList2.add(((x54.d) cVar).f420878d);
        }
        if (arrayList2.size() != newDataList.size()) {
            z16 = true;
            break;
        }
        Iterator it = arrayList2.iterator();
        Iterator it5 = newDataList.iterator();
        while (it.hasNext() && it5.hasNext()) {
            if (!((b64.f) it.next()).equals(((b64.f) it5.next()).field_StatusID)) {
                z16 = true;
                break;
            }
        }
        z16 = false;
        int size = getRvAdapter().H.size();
        boolean z17 = newDataList.size() != size;
        com.tencent.mm.sdk.platformtools.m2.j(this.f164331h, "update: shouldUpdate=" + z16 + ", oldSize=" + size + ", newSize=" + newDataList.size() + ", currentPos=" + this.f164339s, null);
        if (!z16) {
            return false;
        }
        a rvAdapter = getRvAdapter();
        rvAdapter.getClass();
        ArrayList arrayList3 = new ArrayList();
        Iterator it6 = newDataList.iterator();
        while (it6.hasNext()) {
            arrayList3.add(new x54.d((b64.f) it6.next()));
        }
        ArrayList arrayList4 = rvAdapter.H;
        arrayList4.clear();
        rvAdapter.notifyDataSetChanged();
        arrayList4.addAll(arrayList3);
        rvAdapter.notifyDataSetChanged();
        if (z17 || this.f164339s < 0) {
            StatusIndicator indicator = getIndicator();
            int size2 = newDataList.size();
            indicator.f163537g = size2;
            if (size2 > indicator.getChildCount() && indicator.getChildCount() < 5) {
                while (indicator.getChildCount() < Math.min(size2, 5)) {
                    View viewInflate = View.inflate(indicator.getContext(), indicator.f163535e, null);
                    viewInflate.setTag(Integer.valueOf(indicator.getChildCount()));
                    indicator.addView(viewInflate);
                }
            } else if (indicator.getChildCount() > size2) {
                while (indicator.getChildCount() > size2) {
                    indicator.removeViewAt(0);
                }
            }
            int childCount = indicator.getChildCount();
            for (int i16 = 0; i16 < childCount; i16++) {
                indicator.getChildAt(i16).setTag(Integer.valueOf(i16));
                indicator.getChildAt(i16).setSelected(false);
            }
            if (size2 > 5) {
                View childAt = indicator.getChildAt(4);
                kotlin.jvm.internal.o.f(childAt, "getChildAt(...)");
                indicator.b(childAt, false);
            }
            getIndicator().setSelect(0);
            if (newDataList.size() > 1) {
                getIndicator().setVisibility(0);
            } else {
                getIndicator().setVisibility(8);
            }
            this.f164338r = "";
            int initScrollIndex = getInitScrollIndex();
            if (newDataList.size() > getRvAdapter().I) {
                WxRecyclerView recyclerView = getRecyclerView();
                ArrayList arrayList5 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList5.add(Integer.valueOf(initScrollIndex));
                Collections.reverse(arrayList5);
                ie0.a.d(recyclerView, arrayList5.toArray(), "com/tencent/mm/plugin/textstatus/ui/MultipleStatusCardView", "updateData", "(Ljava/util/List;)Z", "Undefined", "scrollToPosition", "(I)V");
                recyclerView.Z0(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(recyclerView, "com/tencent/mm/plugin/textstatus/ui/MultipleStatusCardView", "updateData", "(Ljava/util/List;)Z", "Undefined", "scrollToPosition", "(I)V");
                newDataList.size();
            }
            if (!newDataList.isEmpty()) {
                getRecyclerView().post(new r1(this, initScrollIndex));
            }
        } else {
            WxRecyclerView recyclerView2 = getRecyclerView();
            int i17 = this.f164339s;
            ArrayList arrayList6 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList6.add(Integer.valueOf(i17));
            Collections.reverse(arrayList6);
            ie0.a.d(recyclerView2, arrayList6.toArray(), "com/tencent/mm/plugin/textstatus/ui/MultipleStatusCardView", "updateData", "(Ljava/util/List;)Z", "Undefined", "scrollToPosition", "(I)V");
            recyclerView2.Z0(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(recyclerView2, "com/tencent/mm/plugin/textstatus/ui/MultipleStatusCardView", "updateData", "(Ljava/util/List;)Z", "Undefined", "scrollToPosition", "(I)V");
            getIndicator().setSelect(getRealDataSize() != 0 ? this.f164339s % getRealDataSize() : 0);
            if (!newDataList.isEmpty()) {
                getRecyclerView().post(new s1(this));
            }
        }
        if (this.f164330g && (keyForListenDB = getKeyForListenDB()) != null) {
            new t54.s(keyForListenDB, this);
        }
        return true;
    }

    public final void l() {
        TextStatusCardFeedUIC cardFeedUIC = getCardFeedUIC();
        if (cardFeedUIC != null ? cardFeedUIC.f163830d : false) {
            wj.d(getIndicator(), is4.a.h(getContext(), R.dimen.bw));
            return;
        }
        int iH = is4.a.h(getContext(), R.dimen.dv);
        String str = this.f164328e;
        if (!kotlin.jvm.internal.o.b(str, "SCENE_MULTIPLE_DIALOG") && !kotlin.jvm.internal.o.b(str, "SCENE_MORE_TAB") && !kotlin.jvm.internal.o.b(str, "SCENE_CONTACT_PROFILE")) {
            iH += nk.c(getContext());
        }
        wj.d(getIndicator(), iH);
    }

    @Override // s44.s0
    public void o2(String str) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f164331h, "update: db notify " + str, null);
        k(r44.f0.f341985a.H().n(str));
    }
}
