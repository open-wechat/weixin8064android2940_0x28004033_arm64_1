package s65;

import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes9.dex */
public final class p4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q3 f352582d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RefreshLoadMoreLayout f352583e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p4(q3 q3Var, RefreshLoadMoreLayout refreshLoadMoreLayout) {
        super(0);
        this.f352582d = q3Var;
        this.f352583e = refreshLoadMoreLayout;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("[onPreFinishLoadMoreSmooth] reason=");
        q3 q3Var = this.f352582d;
        sb6.append(q3Var);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RLMoreLayout", sb6.toString(), null);
        RefreshLoadMoreLayout refreshLoadMoreLayout = this.f352583e;
        refreshLoadMoreLayout.setLoadingMore(false);
        RefreshLoadMoreLayout refreshLoadMoreLayout2 = this.f352583e;
        o4 o4Var = new o4(refreshLoadMoreLayout2, q3Var);
        if (!q3Var.f352593f) {
            refreshLoadMoreLayout2.H(q3Var);
            if (q3Var.f352595h <= 0) {
                o3 actionCallback = refreshLoadMoreLayout.getActionCallback();
                if (actionCallback != null) {
                    actionCallback.c(q3Var);
                }
            } else if (q3Var.f352594g) {
                RefreshLoadMoreLayout refreshLoadMoreLayout3 = this.f352583e;
                RefreshLoadMoreLayout.r(refreshLoadMoreLayout3, false, null, new m4(o4Var, refreshLoadMoreLayout3, q3Var), 3, null);
            } else {
                o4Var.invoke();
                o3 actionCallback2 = refreshLoadMoreLayout.getActionCallback();
                if (actionCallback2 != null) {
                    actionCallback2.c(q3Var);
                }
            }
        } else if (q3Var.f352594g) {
            RefreshLoadMoreLayout.r(refreshLoadMoreLayout2, false, null, new n4(o4Var, refreshLoadMoreLayout2, q3Var), 3, null);
        } else {
            o4Var.invoke();
            o3 actionCallback3 = refreshLoadMoreLayout.getActionCallback();
            if (actionCallback3 != null) {
                actionCallback3.c(q3Var);
            }
        }
        return oh5.f0.f319900a;
    }
}
