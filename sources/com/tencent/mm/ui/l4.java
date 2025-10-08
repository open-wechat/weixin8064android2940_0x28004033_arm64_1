package com.tencent.mm.ui;

/* loaded from: classes9.dex */
public class l4 extends v55.d1 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FindMoreFriendsUI f195908b;

    public l4(FindMoreFriendsUI findMoreFriendsUI) {
        this.f195908b = findMoreFriendsUI;
    }

    @Override // v55.d1
    public Object a() {
        return new at4.a() { // from class: com.tencent.mm.ui.l4$$a
            @Override // at4.a
            public final void onChanged(Object obj) {
                final l4 l4Var = this.f195909d;
                l4Var.getClass();
                ((ub0.x) obj).b(tb0.c1.class, new ft4.l() { // from class: com.tencent.mm.ui.l4$$b
                    @Override // ft4.l
                    public final void a(ft4.d dVar) {
                        final l4 l4Var2 = l4Var;
                        final tb0.c1 c1Var = (tb0.c1) dVar;
                        l4Var2.getClass();
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "webSearchObserver, received a WebSearchRedDotControlAction.", null);
                        ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.ui.l4$$c
                            /* JADX WARN: Removed duplicated region for block: B:40:0x00c1 A[PHI: r8
  0x00c1: PHI (r8v8 com.tencent.mm.plugin.finder.extension.reddot.ra) = (r8v7 com.tencent.mm.plugin.finder.extension.reddot.ra), (r8v12 com.tencent.mm.plugin.finder.extension.reddot.ra) binds: [B:33:0x00a9, B:35:0x00b5] A[DONT_GENERATE, DONT_INLINE]] */
                            /* JADX WARN: Removed duplicated region for block: B:50:0x00df A[PHI: r5
  0x00df: PHI (r5v7 com.tencent.mm.plugin.finder.extension.reddot.ra) = (r5v6 com.tencent.mm.plugin.finder.extension.reddot.ra), (r5v12 com.tencent.mm.plugin.finder.extension.reddot.ra) binds: [B:41:0x00c2, B:43:0x00ce] A[DONT_GENERATE, DONT_INLINE]] */
                            @Override // java.lang.Runnable
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct code enable 'Show inconsistent code' option in preferences
                            */
                            public final void run() {
                                /*
                                    Method dump skipped, instructions count: 305
                                    To view this dump change 'Code comments level' option to 'DEBUG'
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.l4$$c.run():void");
                            }
                        });
                    }
                });
            }
        };
    }
}
