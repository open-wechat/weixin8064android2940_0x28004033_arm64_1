package y62;

import android.content.Context;
import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.ui.MMActivity;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public final class ct extends d72.b implements d72.e {

    /* renamed from: m */
    public final String f430398m;

    /* renamed from: n */
    public final LinkedList f430399n;

    /* renamed from: o */
    public final byte[] f430400o;

    /* renamed from: p */
    public v52.e5 f430401p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ct(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f430398m = "LiveViewConflictController";
        this.f430399n = new LinkedList();
        this.f430400o = new byte[0];
    }

    public final void N3(v52.e5 e5Var) {
        synchronized (this.f430400o) {
            if (!this.f430399n.contains(e5Var)) {
                this.f430399n.add(e5Var);
                LinkedList linkedList = this.f430399n;
                if (linkedList.size() > 1) {
                    ph5.g0.t(linkedList, new bt());
                }
            }
        }
    }

    public final void O3(String str) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f430398m, "[clearAll] scene:" + str, null);
        synchronized (this.f430400o) {
            this.f430399n.clear();
            this.f430401p = null;
        }
    }

    public final void P3(v52.e5 view) {
        kotlin.jvm.internal.o.g(view, "view");
        synchronized (this.f430400o) {
            if (kotlin.jvm.internal.o.b(view, this.f430401p)) {
                com.tencent.mm.sdk.platformtools.m2.j(this.f430398m, "[hideViewSelf] hide curShowingView: " + view.y(), null);
                view.C0();
                this.f430401p = null;
                Q3();
            } else if (this.f430399n.contains(view)) {
                com.tencent.mm.sdk.platformtools.m2.j(this.f430398m, "[hideViewSelf] remove which is waiting: " + view.y(), null);
                this.f430399n.remove(view);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j(this.f430398m, "[hideViewSelf] view: " + view.y() + " not in viewConflict, hide itself", null);
                view.C0();
            }
        }
    }

    public final void Q3() {
        Object objPollFirst;
        String strY;
        synchronized (this.f430400o) {
            objPollFirst = this.f430399n.pollFirst();
        }
        String str = this.f430398m;
        v52.e5 e5Var = (v52.e5) objPollFirst;
        if (e5Var == null || (strY = e5Var.y()) == null) {
            strY = "null";
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "[pollNextAndNotifyShow] get next to Show:  ".concat(strY), null);
        if (e5Var != null) {
            e5Var.F2();
        }
        this.f430401p = e5Var;
    }

    public final void R3(v52.e5 view) {
        kotlin.jvm.internal.o.g(view, "view");
        synchronized (this.f430400o) {
            if (kotlin.jvm.internal.o.b(this.f430401p, view)) {
                com.tencent.mm.sdk.platformtools.m2.j(this.f430398m, "[tryToShow] view:" + view.y() + " showing already", null);
                return;
            }
            if (this.f430401p == null) {
                com.tencent.mm.sdk.platformtools.m2.j(this.f430398m, "[tryToShow] curShowingView is null , " + view.y() + " show", null);
                this.f430401p = view;
                view.F2();
            } else {
                int iPriority = view.priority();
                v52.e5 e5Var = this.f430401p;
                kotlin.jvm.internal.o.d(e5Var);
                if (iPriority < e5Var.priority()) {
                    String str = this.f430398m;
                    StringBuilder sb6 = new StringBuilder("[tryToShow]  ");
                    sb6.append(view.y());
                    sb6.append(" is higher than curShowingView:");
                    v52.e5 e5Var2 = this.f430401p;
                    kotlin.jvm.internal.o.d(e5Var2);
                    sb6.append(e5Var2.y());
                    com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
                    v52.e5 e5Var3 = this.f430401p;
                    if (e5Var3 != null) {
                        e5Var3.C0();
                    }
                    v52.e5 e5Var4 = this.f430401p;
                    kotlin.jvm.internal.o.d(e5Var4);
                    N3(e5Var4);
                    this.f430401p = view;
                    view.F2();
                } else {
                    int iPriority2 = view.priority();
                    v52.e5 e5Var5 = this.f430401p;
                    kotlin.jvm.internal.o.d(e5Var5);
                    if (iPriority2 == e5Var5.priority()) {
                        String str2 = this.f430398m;
                        StringBuilder sb7 = new StringBuilder("[tryToShow]  ");
                        sb7.append(view.y());
                        sb7.append(" is eqauls than curShowingView:");
                        v52.e5 e5Var6 = this.f430401p;
                        kotlin.jvm.internal.o.d(e5Var6);
                        sb7.append(e5Var6.y());
                        com.tencent.mm.sdk.platformtools.m2.j(str2, sb7.toString(), null);
                        this.f430401p = view;
                        view.F2();
                    } else {
                        String str3 = this.f430398m;
                        StringBuilder sb8 = new StringBuilder("[tryToShow]  ");
                        sb8.append(view.y());
                        sb8.append(" is lower than curShowingView:");
                        v52.e5 e5Var7 = this.f430401p;
                        kotlin.jvm.internal.o.d(e5Var7);
                        sb8.append(e5Var7.y());
                        com.tencent.mm.sdk.platformtools.m2.j(str3, sb8.toString(), null);
                        view.C0();
                        N3(view);
                    }
                }
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveDeactivate() {
        super.onLiveDeactivate();
        O3("onLiveDeactivate");
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        Context contextB3 = B3();
        MMActivity mMActivity = contextB3 instanceof MMActivity ? (MMActivity) contextB3 : null;
        boolean z16 = false;
        if (mMActivity != null) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f430398m, "[onViewUnmount] isFinishing:" + mMActivity.isFinishing() + ", isDestroyed:" + mMActivity.isDestroyed(), null);
            if (mMActivity.isFinishing() || mMActivity.isDestroyed()) {
                z16 = true;
            }
        }
        if (z16) {
            O3("onViewUnmount");
        }
    }
}
