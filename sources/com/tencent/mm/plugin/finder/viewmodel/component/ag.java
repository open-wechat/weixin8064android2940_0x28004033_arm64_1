package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.ui.component.UIComponent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public final class ag extends UIComponent implements pp2.m6 {

    /* renamed from: d, reason: collision with root package name */
    public boolean f125745d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f125746e;

    /* renamed from: f, reason: collision with root package name */
    public FinderItem f125747f;

    /* renamed from: g, reason: collision with root package name */
    public String f125748g;

    /* renamed from: h, reason: collision with root package name */
    public tw4.d5 f125749h;

    /* renamed from: i, reason: collision with root package name */
    public final ConcurrentHashMap f125750i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f125751m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f125752n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f125753o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f125754p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ag(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f125748g = "";
        this.f125750i = new ConcurrentHashMap();
        com.tencent.mm.plugin.finder.storage.a20 a20Var = com.tencent.mm.plugin.finder.storage.a20.f118939a;
        this.f125751m = ((Number) ((o32.g) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.F2).getValue()).p()).intValue() == 1;
        this.f125752n = oh5.h.a(lf.f127018d);
        this.f125754p = oh5.h.a(new of(this));
    }

    public final void B3() {
        D3(false);
        tw4.d5 d5Var = this.f125749h;
        if (d5Var != null) {
            d5Var.dismiss();
        }
        this.f125749h = null;
        this.f125753o = false;
    }

    public final void C3(View view, String str, String str2, String str3, int i16) {
        kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar.pe(view, str);
        aVar.ae(view, i16, 25496);
        aVar.Xd(view, ph5.c1.j(new oh5.l("feed_id", str2), new oh5.l("comment_text", str3)));
        pp2.k9 k9VarWc = ((dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class))).Wc(getActivity());
        aVar.da(view, new mf(k9VarWc != null ? ((jz) k9VarWc).J3() : null));
    }

    public final void D3(boolean z16) {
        FinderItem finderItem = this.f125747f;
        if (finderItem != null) {
            Long lValueOf = Long.valueOf(finderItem.getId());
            ConcurrentHashMap concurrentHashMap = this.f125750i;
            kf kfVar = (kf) concurrentHashMap.get(lValueOf);
            if (kfVar == null) {
                kfVar = (kf) concurrentHashMap.get(Long.valueOf(finderItem.getLocalId()));
            }
            if (kfVar != null) {
                View viewN = ((com.tencent.mm.plugin.finder.convert.z7) kfVar).f99377b.n(R.id.f41053ee3);
                if (z16) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Float.valueOf(0.3f));
                    Collections.reverse(arrayList);
                    ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$addShareSnsToCommentCallback$1", "onShowTips", "(Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    viewN.setAlpha(((Float) arrayList.get(0)).floatValue());
                    ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$addShareSnsToCommentCallback$1", "onShowTips", "(Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(Float.valueOf(1.0f));
                Collections.reverse(arrayList2);
                ie0.a.d(viewN, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$addShareSnsToCommentCallback$1", "onShowTips", "(Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                viewN.setAlpha(((Float) arrayList2.get(0)).floatValue());
                ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$addShareSnsToCommentCallback$1", "onShowTips", "(Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            }
        }
    }

    public final void E3() {
        if (this.f125751m) {
            B3();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        getRootView().removeCallbacks((Runnable) ((oh5.n) this.f125754p).getValue());
        this.f125750i.clear();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        this.f125746e = true;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        this.f125746e = false;
        if (this.f125745d) {
            View rootView = getRootView();
            oh5.n nVar = (oh5.n) this.f125754p;
            rootView.removeCallbacks((Runnable) nVar.getValue());
            getRootView().postDelayed((Runnable) nVar.getValue(), 500L);
            this.f125745d = false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ag(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f125748g = "";
        this.f125750i = new ConcurrentHashMap();
        com.tencent.mm.plugin.finder.storage.a20 a20Var = com.tencent.mm.plugin.finder.storage.a20.f118939a;
        this.f125751m = ((Number) ((o32.g) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.F2).getValue()).p()).intValue() == 1;
        this.f125752n = oh5.h.a(lf.f127018d);
        this.f125754p = oh5.h.a(new of(this));
    }
}
