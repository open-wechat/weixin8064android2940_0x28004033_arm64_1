package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;

/* loaded from: classes3.dex */
public final class mx extends i implements v52.e5 {

    /* renamed from: p */
    public final RelativeLayout f107479p;

    /* renamed from: q */
    public final View f107480q;

    /* renamed from: r */
    public final View f107481r;

    /* renamed from: s */
    public boolean f107482s;

    /* renamed from: t */
    public boolean f107483t;

    /* renamed from: u */
    public int f107484u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mx(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        RelativeLayout relativeLayout = (RelativeLayout) root.findViewById(R.id.c8q);
        this.f107479p = relativeLayout;
        this.f107480q = root.findViewById(R.id.c8r);
        TextView textView = (TextView) root.findViewById(R.id.c8s);
        View viewFindViewById = root.findViewById(R.id.c8p);
        this.f107481r = viewFindViewById;
        this.f107483t = true;
        viewFindViewById.setOnClickListener(new gx(this));
        relativeLayout.setOnClickListener(new hx(this));
        textView.setText(root.getContext().getResources().getString(R.string.dz1));
    }

    @Override // v52.e5
    public void C0() {
        K0(8);
    }

    @Override // v52.e5
    public void F2() {
        K0(0);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        kotlin.jvm.internal.o.g(status, "status");
        if (ix.f107031a[status.ordinal()] == 1) {
            ah0.v.T(100L, new lx(this));
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
        K0(8);
        this.f107482s = false;
        this.f107483t = true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }

    @Override // v52.e5
    public int priority() {
        return 3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:138:0x00e3, code lost:
    
        if (r3 != 0) goto L141;
     */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void s1() {
        /*
            Method dump skipped, instructions count: 499
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.mx.s1():void");
    }

    public final String t1() {
        return "MultiStream_" + ((zd2.x0) P0(zd2.x0.class)).f444317q.getLong(0);
    }

    public final void u1() {
        y62.ct ctVar = (y62.ct) T0(y62.ct.class);
        if (ctVar != null) {
            ctVar.P3(this);
        }
    }

    public final void v1() {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMultiStreamBubblePlugin", "markUse hasMarkUse: " + this.f107482s + " key: " + t1(), null);
        u1();
        if (this.f107482s) {
            return;
        }
        this.f107482s = true;
        md2.k4.f304092a.L0().putInt(t1(), 1);
    }

    @Override // v52.e5
    public String y() {
        return "FinderLiveMultiStreamBubblePlugin";
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        LiveMutableData liveMutableData;
        super.y0();
        e72.d0 d0Var = (e72.d0) T0(e72.d0.class);
        if (d0Var == null || (liveMutableData = d0Var.f219530v) == null) {
            return;
        }
        liveMutableData.f105769d = true;
        liveMutableData.observe(this, new jx(this));
    }
}
