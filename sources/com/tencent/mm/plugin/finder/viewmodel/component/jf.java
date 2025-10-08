package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import wq4.a02;

/* loaded from: classes2.dex */
public final class jf extends UIComponent {

    /* renamed from: d */
    public a02 f126768d;

    /* renamed from: e */
    public com.tencent.mm.protobuf.g f126769e;

    /* renamed from: f */
    public long f126770f;

    /* renamed from: g */
    public kotlinx.coroutines.q2 f126771g;

    /* renamed from: h */
    public boolean f126772h;

    /* renamed from: i */
    public IListener f126773i;

    /* renamed from: m */
    public final oh5.g f126774m;

    /* renamed from: n */
    public final oh5.g f126775n;

    /* renamed from: o */
    public int f126776o;

    /* renamed from: p */
    public int f126777p;

    /* renamed from: q */
    public final oh5.g f126778q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jf(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f126770f = System.currentTimeMillis();
        this.f126772h = true;
        this.f126774m = oh5.h.a(new af(this));
        this.f126775n = oh5.h.a(bf.f125860d);
        this.f126776o = -1;
        this.f126777p = -1;
        this.f126778q = oh5.h.a(new cf(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:178:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x03ca  */
    /* JADX WARN: Type inference failed for: r0v10, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object B3(com.tencent.mm.plugin.finder.viewmodel.component.jf r23, kotlin.coroutines.Continuation r24) {
        /*
            Method dump skipped, instructions count: 1003
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.jf.B3(com.tencent.mm.plugin.finder.viewmodel.component.jf, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final RefreshLoadMoreLayout C3(ViewGroup viewGroup) {
        RefreshLoadMoreLayout refreshLoadMoreLayoutC3;
        int childCount = viewGroup.getChildCount();
        int i16 = 0;
        while (true) {
            if (i16 >= childCount) {
                return null;
            }
            View childAt = viewGroup.getChildAt(i16);
            if (childAt != null) {
                if (childAt instanceof RefreshLoadMoreLayout) {
                    return (RefreshLoadMoreLayout) childAt;
                }
                ViewGroup viewGroup2 = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
                if (viewGroup2 != null && (refreshLoadMoreLayoutC3 = C3(viewGroup2)) != null) {
                    return refreshLoadMoreLayoutC3;
                }
            }
            i16++;
        }
    }

    public final int D3() {
        return ((Number) this.f126774m.getValue()).intValue();
    }

    public final int E3() {
        oh5.g gVar = this.f126775n;
        if (((Number) ((oh5.n) gVar).getValue()).intValue() > 0) {
            return ((Number) ((oh5.n) gVar).getValue()).intValue();
        }
        int i16 = this.f126776o;
        return i16 == -1 ? rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_FEED_SAFE_CHECK_INTERVAL_SEC_INT_SYNC, 0) : i16;
    }

    public final int F3() {
        int i16 = this.f126777p;
        return i16 == -1 ? rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_FEED_SAFE_CHECK_LAST_COUNT_INT_SYNC, 0) : i16;
    }

    public final void G3(boolean z16) {
        if (E3() <= 0 || F3() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.s("FinderFeedSafeCheckUIC", "startNextSafeCheck: not support feed safe check 1, intervalSce=" + E3() + ", lastFeedCount=" + F3(), null);
            kotlinx.coroutines.q2 q2Var = this.f126771g;
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
            this.f126771g = null;
            return;
        }
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderFeedSafeCheckUIC", "startNextSafeCheck: notify from remote, cancle cur job", null);
            kotlinx.coroutines.q2 q2Var2 = this.f126771g;
            if (q2Var2 != null) {
                kotlinx.coroutines.o2.a(q2Var2, null, 1, null);
            }
            this.f126771g = null;
        }
        kotlinx.coroutines.q2 q2Var3 = this.f126771g;
        if (q2Var3 != null && q2Var3.a()) {
            return;
        }
        this.f126771g = kotlinx.coroutines.l.d(getLifecycleScope(), null, null, new Cif(z16, this, null), 3, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        com.tencent.mm.sdk.platformtools.m2.j("FinderFeedSafeCheckUIC", "onPause: activity=" + getActivity().getClass().getSimpleName() + ", commentScene=" + D3(), null);
        IListener iListener = this.f126773i;
        if (iListener != null) {
            iListener.dead();
        }
        this.f126773i = null;
        kotlinx.coroutines.q2 q2Var = this.f126771g;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        this.f126771g = null;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        com.tencent.mm.sdk.platformtools.m2.j("FinderFeedSafeCheckUIC", "onResume: activity=" + getActivity().getClass().getSimpleName() + ", commentScene=" + D3() + ", isUserVisibleFocused=" + getIsUserVisibleFocused(), null);
        if (getIsUserVisibleFocused()) {
            IListener iListener = this.f126773i;
            if (iListener != null) {
                iListener.dead();
            }
            FinderFeedSafeCheckNewUIC$registNotifyEventListner$1 finderFeedSafeCheckNewUIC$registNotifyEventListner$1 = new FinderFeedSafeCheckNewUIC$registNotifyEventListner$1(this, com.tencent.mm.app.b0.f50648d);
            this.f126773i = finderFeedSafeCheckNewUIC$registNotifyEventListner$1;
            finderFeedSafeCheckNewUIC$registNotifyEventListner$1.alive();
            G3(false);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onUserVisibleFocused() {
        super.onUserVisibleFocused();
        com.tencent.mm.sdk.platformtools.m2.j("FinderFeedSafeCheckUIC", "onUserVisibleFocused: activity=" + getActivity().getClass().getSimpleName() + ", commentScene=" + D3() + ", isFirstUserVisibleFocus=" + this.f126772h, null);
        if (this.f126772h) {
            this.f126770f = System.currentTimeMillis();
            this.f126772h = false;
        }
        IListener iListener = this.f126773i;
        if (iListener != null) {
            iListener.dead();
        }
        FinderFeedSafeCheckNewUIC$registNotifyEventListner$1 finderFeedSafeCheckNewUIC$registNotifyEventListner$1 = new FinderFeedSafeCheckNewUIC$registNotifyEventListner$1(this, com.tencent.mm.app.b0.f50648d);
        this.f126773i = finderFeedSafeCheckNewUIC$registNotifyEventListner$1;
        finderFeedSafeCheckNewUIC$registNotifyEventListner$1.alive();
        G3(false);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onUserVisibleUnFocused() {
        super.onUserVisibleUnFocused();
        com.tencent.mm.sdk.platformtools.m2.j("FinderFeedSafeCheckUIC", "onUserVisibleUnFocused: activity=" + getActivity().getClass().getSimpleName() + ", commentScene=" + D3(), null);
        IListener iListener = this.f126773i;
        if (iListener != null) {
            iListener.dead();
        }
        this.f126773i = null;
        kotlinx.coroutines.q2 q2Var = this.f126771g;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        this.f126771g = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jf(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f126770f = System.currentTimeMillis();
        this.f126772h = true;
        this.f126774m = oh5.h.a(new af(this));
        this.f126775n = oh5.h.a(bf.f125860d);
        this.f126776o = -1;
        this.f126777p = -1;
        this.f126778q = oh5.h.a(new cf(this));
    }
}
