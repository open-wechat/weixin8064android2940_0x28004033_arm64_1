package com.tencent.mm.ui;

import android.content.res.Resources;
import org.json.JSONException;

/* loaded from: classes9.dex */
public class u5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FindMoreFriendsUI f197704d;

    public u5(FindMoreFriendsUI findMoreFriendsUI) {
        this.f197704d = findMoreFriendsUI;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException, Resources.NotFoundException {
        int iQ = nt0.w1.q();
        FindMoreFriendsUI findMoreFriendsUI = this.f197704d;
        findMoreFriendsUI.N = iQ;
        findMoreFriendsUI.Q = nt0.w1.o();
        findMoreFriendsUI.P = nt0.w1.k();
        findMoreFriendsUI.R = nt0.w1.i();
        long jCurrentTimeMillis = System.currentTimeMillis();
        findMoreFriendsUI.i1();
        if (!findMoreFriendsUI.I1 && !findMoreFriendsUI.J1) {
            if (findMoreFriendsUI.w0()) {
                findMoreFriendsUI.Q0(true, null, ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke().G0("FinderEntrance"));
                wp2.c.e("finder");
            }
            if (findMoreFriendsUI.y0()) {
                ((fc3.n0) ((f60.x) bv4.n0.c(f60.x.class))).Na(f60.b0.f226066f, f60.b0.f226067g, true, 109);
                int iS = ((g94.m) ((h94.v) bv4.n0.c(h94.v.class))).aa().s();
                if (iS > 0) {
                    ((fc3.n0) ((f60.x) bv4.n0.c(f60.x.class))).Ra(iS, ((g94.m) ((h94.v) bv4.n0.c(h94.v.class))).aa().r().f398926d, true);
                }
            }
            b15.h hVar = findMoreFriendsUI.F1;
            boolean zD = hVar != null ? hVar.d() : true;
            findMoreFriendsUI.S0("onTabSwitchIn", Boolean.TRUE);
            if (zD) {
                wp2.c.e("live");
            }
            if ((findMoreFriendsUI.Q & 32768) == 0) {
                wp2.c.e("sns");
            }
            findMoreFriendsUI.I1 = true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "[updateStatus] cost:%sms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }
}
