package com.tencent.mm.plugin.finder.live.plugin;

import android.view.ViewGroup;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.aq2;
import wq4.bq2;
import wq4.d62;
import wq4.jp1;

/* loaded from: classes3.dex */
public final class hv extends i {

    /* renamed from: p, reason: collision with root package name */
    public final aj0.c f106912p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f106913q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hv(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f106912p = statusMonitor;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
        this.f106913q = false;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveLogoReceivePlugin", "#unMount", null);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }

    public final void s1() {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveLogoReceivePlugin", "#startPollingBannerData", null);
        if (((zd2.w) P0(zd2.w.class)).C3()) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveLogoReceivePlugin", "#startPollingBannerData return for playing adVideo", null);
            return;
        }
        aq2 aq2Var = new aq2();
        qb2.nc ncVar = qb2.nc.f334681a;
        qb2.nc.f334695h.e(11, aq2Var, new gv(this, bq2.class), false);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        d62 d62Var;
        boolean zA;
        jp1 liveInfo;
        Object next;
        jp1 liveInfo2;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveLogoReceivePlugin", "#mount", null);
        this.f106913q = true;
        long jC = nt0.kc.c();
        FinderObject finderObject = ((zd2.v0) P0(zd2.v0.class)).f444180m;
        LinkedList list = (finderObject == null || (liveInfo2 = finderObject.getLiveInfo()) == null) ? null : liveInfo2.getList(52);
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                d62 d62Var2 = (d62) next;
                if (d62Var2.getLong(1) <= jC && jC <= d62Var2.getLong(5)) {
                    break;
                }
            }
            d62Var = (d62) next;
        } else {
            d62Var = null;
        }
        FinderObject finderObject2 = ((zd2.v0) P0(zd2.v0.class)).f444180m;
        Long lValueOf = (finderObject2 == null || (liveInfo = finderObject2.getLiveInfo()) == null) ? null : Long.valueOf(liveInfo.getLong(0));
        String string = d62Var != null ? d62Var.getString(0) : null;
        if (d62Var != null && d62Var.getBoolean(6)) {
            zA = zd2.w.f444276u.b(lValueOf + '_' + string);
        } else {
            zA = zd2.w.f444276u.a(String.valueOf(lValueOf));
        }
        if (d62Var != null && !zA) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveLogoReceivePlugin", "#mount has ad video, delay to start.", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveLogoReceivePlugin", "#mount no ad video.", null);
            s1();
        }
    }
}
