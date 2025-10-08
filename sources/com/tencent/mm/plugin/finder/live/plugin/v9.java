package com.tencent.mm.plugin.finder.live.plugin;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.ui.FinderLiveAnchorSecondaryDeviceAffinityUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderLiveAnchorSecondaryDeviceUI;
import com.tencent.mm.plugin.finder.live.widget.FinderLiveDescEditView;
import java.util.LinkedList;
import org.json.JSONException;
import wq4.kx1;
import wq4.lx1;

/* loaded from: classes.dex */
public final class v9 extends i implements yk2.a {

    /* renamed from: p, reason: collision with root package name */
    public final String f108656p;

    /* renamed from: q, reason: collision with root package name */
    public final nc2.f f108657q;

    /* renamed from: r, reason: collision with root package name */
    public final rc2.f0 f108658r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v9(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f108656p = "FinderLiveAnchorPromotionPlugin";
        if (md2.k4.f304092a.A1() && ((zd2.v0) P0(zd2.v0.class)).O4) {
            root.setElevation(root.getContext().getResources().getDimensionPixelSize(R.dimen.f37359a43));
        }
        Context context = root.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        nc2.f fVar = new nc2.f(context);
        fVar.f309898e = this;
        this.f108657q = fVar;
        Context context2 = root.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        rc2.f0 f0Var = new rc2.f0(context2);
        f0Var.Z(this, fVar.f309896c, this);
        this.f108658r = f0Var;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // aj0.a
    public void J0() throws JSONException {
        Context context = this.f3734d.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        s1(activity != null ? activity.getIntent() : null);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void K0(int i16) {
        super.K0(i16);
        if (th0.q.Q1 != null) {
            com.tencent.mm.plugin.finder.live.viewmodel.i5 i5Var = (com.tencent.mm.plugin.finder.live.viewmodel.i5) T0(com.tencent.mm.plugin.finder.live.viewmodel.i5.class);
            FinderLiveDescEditView finderLiveDescEditView = i5Var != null ? (FinderLiveDescEditView) i5Var.F3(R.id.fg6) : null;
            if (finderLiveDescEditView == null) {
                return;
            }
            finderLiveDescEditView.setIntecerptKeyBoardEvent(i16 == 0);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) throws JSONException {
        kotlin.jvm.internal.o.g(status, "status");
        int iOrdinal = status.ordinal();
        if (iOrdinal == 7) {
            Context context = this.f3734d.getContext();
            Activity activity = context instanceof Activity ? (Activity) context : null;
            s1(activity != null ? activity.getIntent() : null);
        } else if (iOrdinal == 113) {
            t1(bundle);
        } else {
            if (iOrdinal != 114) {
                return;
            }
            z0();
        }
    }

    @Override // yk2.a
    public LinkedList O() {
        return this.f108657q.f309897d;
    }

    @Override // yk2.a
    public void Q(kx1 info, di5.l lVar) {
        kotlin.jvm.internal.o.g(info, "info");
        this.f108657q.c(info, lVar);
    }

    @Override // yk2.a
    public void c3(lx1 info, di5.l lVar) {
        kotlin.jvm.internal.o.g(info, "info");
        this.f108657q.b(info, lVar);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i
    public void k1(Intent intent) throws JSONException {
        s1(intent);
    }

    @Override // yk2.a
    public void l2() {
        nc2.h.a(this.f108657q, null, 1, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    public final void s1(Intent intent) throws JSONException {
        Intent intent2;
        int intExtra = intent != null ? intent.getIntExtra("KEY_PARAMS_DO_ACTION", 0) : 0;
        StringBuilder sb6 = new StringBuilder("checkAutoShow intent:");
        sb6.append(intent != null ? Integer.valueOf(intent.hashCode()) : null);
        sb6.append(", doAction:");
        sb6.append(intExtra);
        String string = sb6.toString();
        String str = this.f108656p;
        com.tencent.mm.sdk.platformtools.m2.j(str, string, null);
        if (intExtra == 5) {
            ViewGroup viewGroup = this.f3734d;
            if (((viewGroup.getContext() instanceof FinderLiveAnchorSecondaryDeviceUI) || (viewGroup.getContext() instanceof FinderLiveAnchorSecondaryDeviceAffinityUI)) && !((zd2.v0) P0(zd2.v0.class)).W4()) {
                com.tencent.mm.sdk.platformtools.m2.j(str, "secondary device ui, but has not joinLive", null);
                return;
            }
            t1(null);
            Context context = viewGroup.getContext();
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity == null || (intent2 = activity.getIntent()) == null) {
                return;
            }
            intent2.putExtra("KEY_PARAMS_DO_ACTION", 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void t1(android.os.Bundle r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 249
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.v9.t1(android.os.Bundle):void");
    }

    @Override // yk2.a
    public void z(Context context, kx1 item) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(item, "item");
        this.f108657q.d(context, item);
    }

    @Override // yk2.a
    public void z0() {
        rc2.f0.Y(this.f108658r, false, 1, null);
    }
}
