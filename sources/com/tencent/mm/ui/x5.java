package com.tencent.mm.ui;

import com.tencent.mm.sdk.event.IListener;

/* loaded from: classes9.dex */
public class x5 {

    /* renamed from: a, reason: collision with root package name */
    public FindMoreFriendsUI f199155a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f199156b;

    /* renamed from: c, reason: collision with root package name */
    public final IListener f199157c;

    public x5(FindMoreFriendsUI findMoreFriendsUI) {
        Object obj = new Object();
        this.f199156b = obj;
        FindMoreGameRedLogic$1 findMoreGameRedLogic$1 = new FindMoreGameRedLogic$1(this, com.tencent.mm.app.b0.f50648d);
        this.f199157c = findMoreGameRedLogic$1;
        synchronized (obj) {
            this.f199155a = findMoreFriendsUI;
            findMoreGameRedLogic$1.alive();
        }
        findMoreFriendsUI.getLifecycle().a(new androidx.lifecycle.v() { // from class: com.tencent.mm.ui.FindMoreGameRedLogic$2
            @Override // androidx.lifecycle.v
            public void onStateChanged(androidx.lifecycle.y yVar, androidx.lifecycle.m mVar) {
                if (mVar == androidx.lifecycle.m.ON_DESTROY) {
                    synchronized (this.f185097d.f199156b) {
                        this.f185097d.f199157c.dead();
                        this.f185097d.f199155a = null;
                    }
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a() {
        /*
            r5 = this;
            boolean r0 = r5.b()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            java.lang.Class<pp2.f5> r0 = pp2.f5.class
            bv4.m r2 = bv4.n0.c(r0)
            pp2.f5 r2 = (pp2.f5) r2
            dz0.w6 r2 = (dz0.w6) r2
            pp2.z8 r2 = r2.ke()
            java.lang.String r3 = "Game.Entrance"
            wq4.kr2 r2 = r2.G0(r3)
            if (r2 != 0) goto L1f
            goto L25
        L1f:
            int r2 = r2.f403384s
            r4 = 1
            if (r2 != r4) goto L25
            goto L26
        L25:
            r4 = r1
        L26:
            if (r4 == 0) goto L29
            return r1
        L29:
            bv4.m r1 = bv4.n0.c(r0)
            pp2.f5 r1 = (pp2.f5) r1
            dz0.w6 r1 = (dz0.w6) r1
            pp2.z8 r1 = r1.ke()
            bv4.m r0 = bv4.n0.c(r0)
            pp2.f5 r0 = (pp2.f5) r0
            dz0.w6 r0 = (dz0.w6) r0
            pp2.z8 r0 = r0.ke()
            com.tencent.mm.plugin.finder.extension.reddot.ra r0 = r0.I0(r3)
            boolean r0 = r1.s(r3, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.x5.a():boolean");
    }

    public boolean b() {
        return ((com.tencent.mm.plugin.game.m1) ((vt2.r1) bv4.n0.c(vt2.r1.class))).fa().a();
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(com.tencent.mm.autogen.events.QueryGameMessageEvent r18) {
        /*
            Method dump skipped, instructions count: 936
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.x5.c(com.tencent.mm.autogen.events.QueryGameMessageEvent):void");
    }
}
