package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import com.tencent.mm.plugin.finder.live.widget.FinderLiveDescEditView;
import wq4.iy3;
import wq4.jy3;

/* loaded from: classes3.dex */
public final class j5 extends i {

    /* renamed from: p, reason: collision with root package name */
    public final aj0.c f107047p;

    /* renamed from: q, reason: collision with root package name */
    public FinderLiveDescEditView f107048q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j5(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f107047p = statusMonitor;
        root.setOnClickListener(e5.f106470d);
    }

    @Override // aj0.a
    public boolean B0() {
        FinderLiveDescEditView finderLiveDescEditView;
        if (u0() != 0 || (finderLiveDescEditView = this.f107048q) == null || finderLiveDescEditView.getVisibility() != 0) {
            return false;
        }
        finderLiveDescEditView.a();
        di5.a aVar = finderLiveDescEditView.f111129g;
        if (aVar != null) {
            aVar.invoke();
        }
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        kotlin.jvm.internal.o.g(status, "status");
        if (f5.f106599a[status.ordinal()] == 1) {
            if (bundle == null) {
                t1(null);
                return;
            }
            byte[] byteArray = bundle.getByteArray("PARAM_LIVE_AI_ASSISTANT_INFO");
            iy3 iy3Var = new iy3();
            if (byteArray != null) {
                try {
                    iy3Var.parseFrom(byteArray);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                }
            }
            t1(iy3Var);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    public final void s1(boolean z16) {
        ((zd2.v0) P0(zd2.v0.class)).D1 = z16;
        aj0.b bVar = aj0.b.S2;
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_FINDER_LIVE_SCREEN_CLEAR", ((zd2.v0) P0(zd2.v0.class)).D1);
        this.f107047p.statusChange(bVar, bundle);
    }

    public final void t1(iy3 iy3Var) {
        String str;
        s1(true);
        String str2 = ((zd2.v0) S0().a(zd2.v0.class)).L1;
        String string = ((zd2.v0) S0().a(zd2.v0.class)).M1;
        if (iy3Var != null) {
            jy3 jy3Var = new jy3();
            com.tencent.mm.protobuf.g byteString = iy3Var.getByteString(1);
            byte[] bArrG = byteString != null ? byteString.g() : null;
            if (bArrG != null) {
                try {
                    jy3Var.parseFrom(bArrG);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                }
            }
            String string2 = jy3Var.getString(0);
            string = jy3Var.getString(1);
            str = string2;
        } else {
            str = str2;
        }
        String str3 = string;
        FinderLiveDescEditView finderLiveDescEditView = this.f107048q;
        ViewGroup viewGroup = this.f3734d;
        if (finderLiveDescEditView == null) {
            Context context = viewGroup.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            FinderLiveDescEditView finderLiveDescEditView2 = new FinderLiveDescEditView(context);
            this.f107048q = finderLiveDescEditView2;
            viewGroup.addView(finderLiveDescEditView2);
        }
        FinderLiveDescEditView finderLiveDescEditView3 = this.f107048q;
        if (finderLiveDescEditView3 != null) {
            finderLiveDescEditView3.c(((zd2.v0) S0().a(zd2.v0.class)).N1, str, str3, ((zd2.v0) P0(zd2.v0.class)).Q, new h5(this), new i5(this), true);
        }
        Object systemService = viewGroup.getContext().getSystemService("input_method");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).showSoftInput(this.f107048q, 1);
        K0(0);
    }
}
