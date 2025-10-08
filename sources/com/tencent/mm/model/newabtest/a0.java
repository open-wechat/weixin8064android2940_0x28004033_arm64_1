package com.tencent.mm.model.newabtest;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.autogen.events.ActivateEvent;
import com.tencent.mm.sdk.event.IListener;
import ht4.o0;
import nt0.bc;
import rg0.j1;

@cv4.b
@Deprecated
/* loaded from: classes8.dex */
public class a0 extends bv4.w {

    /* renamed from: f */
    public static final bc f66282f = new v();

    /* renamed from: g */
    public static final IListener f66283g;

    /* renamed from: h */
    public static final o0 f66284h;

    /* renamed from: i */
    public static final tf1.j f66285i;

    /* renamed from: d */
    public com.tencent.mm.storage.e f66286d;

    /* renamed from: e */
    public com.tencent.mm.storage.b f66287e;

    static {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        f66283g = new IListener<ActivateEvent>(b0Var) { // from class: com.tencent.mm.model.newabtest.SubCoreNewABTest$2
            {
                this.__eventId = -1435144905;
            }

            /* JADX WARN: Removed duplicated region for block: B:29:0x00b1  */
            @Override // com.tencent.mm.sdk.event.IListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public boolean callback(com.tencent.mm.sdk.event.IEvent r13) {
                /*
                    r12 = this;
                    com.tencent.mm.autogen.events.ActivateEvent r13 = (com.tencent.mm.autogen.events.ActivateEvent) r13
                    dl.d r13 = r13.f51310g
                    boolean r13 = r13.f212526a
                    r0 = 1
                    if (r13 == 0) goto Lbe
                    boolean r13 = rg0.j1.a()
                    java.lang.String r1 = "MicroMsg.ABTestUpdater"
                    r2 = 0
                    if (r13 != 0) goto L19
                    java.lang.String r13 = "Update aborted, Account not ready."
                    com.tencent.mm.sdk.platformtools.m2.j(r1, r13, r2)
                    goto Lbe
                L19:
                    rg0.b0 r13 = rg0.j1.u()
                    com.tencent.mm.storage.r2 r13 = r13.d()
                    com.tencent.mm.storage.y2 r3 = com.tencent.mm.storage.y2.USERINFO_ABTEST_LAST_UPDATE_TIME_LONG
                    java.lang.Object r13 = r13.m(r3, r2)
                    java.lang.Long r13 = (java.lang.Long) r13
                    r3 = 0
                    if (r13 != 0) goto L2f
                    r5 = r3
                    goto L33
                L2f:
                    long r5 = r13.longValue()
                L33:
                    int r13 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
                    r3 = 86400(0x15180, float:1.21072E-40)
                    if (r13 != 0) goto L5a
                    java.util.Random r13 = new java.util.Random
                    r13.<init>()
                    int r13 = r13.nextInt(r3)
                    com.tencent.mm.model.newabtest.d.b(r13)
                    com.tencent.mm.model.newabtest.d.c()
                    com.tencent.mm.model.newabtest.d.a()
                    java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
                    java.lang.Object[] r13 = new java.lang.Object[]{r13}
                    java.lang.String r3 = "First update ignored. Next update: %d"
                    com.tencent.mm.sdk.platformtools.m2.j(r1, r3, r13)
                    goto Lad
                L5a:
                    rg0.b0 r13 = rg0.j1.u()
                    com.tencent.mm.storage.r2 r13 = r13.d()
                    com.tencent.mm.storage.y2 r4 = com.tencent.mm.storage.y2.USERINFO_ABTEST_UPDATE_TIME_INTERVAL_INT
                    java.lang.Object r13 = r13.m(r4, r2)
                    java.lang.Integer r13 = (java.lang.Integer) r13
                    if (r13 == 0) goto L77
                    int r4 = r13.intValue()
                    if (r4 != 0) goto L73
                    goto L77
                L73:
                    int r3 = r13.intValue()
                L77:
                    long r3 = (long) r3
                    long r7 = java.lang.System.currentTimeMillis()
                    r9 = 1000(0x3e8, double:4.94E-321)
                    long r7 = r7 / r9
                    r13 = 4
                    java.lang.Object[] r13 = new java.lang.Object[r13]
                    long r9 = r5 + r3
                    int r9 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
                    r10 = 0
                    if (r9 <= 0) goto L8b
                    r11 = r0
                    goto L8c
                L8b:
                    r11 = r10
                L8c:
                    java.lang.Boolean r11 = java.lang.Boolean.valueOf(r11)
                    r13[r10] = r11
                    java.lang.Long r5 = java.lang.Long.valueOf(r5)
                    r13[r0] = r5
                    r5 = 2
                    java.lang.Long r3 = java.lang.Long.valueOf(r3)
                    r13[r5] = r3
                    r3 = 3
                    java.lang.Long r4 = java.lang.Long.valueOf(r7)
                    r13[r3] = r4
                    java.lang.String r3 = "Need Update: %b, Last Update Time: %d, Update Interval: %d, Current Time: %d"
                    com.tencent.mm.sdk.platformtools.m2.j(r1, r3, r13)
                    if (r9 <= 0) goto Lae
                Lad:
                    r10 = r0
                Lae:
                    if (r10 != 0) goto Lb1
                    goto Lbe
                Lb1:
                    boolean r13 = com.tencent.mm.model.newabtest.d.f66293a
                    if (r13 == 0) goto Lbb
                    java.lang.String r13 = "Updating"
                    com.tencent.mm.sdk.platformtools.m2.j(r1, r13, r2)
                    goto Lbe
                Lbb:
                    com.tencent.mm.model.newabtest.d.d()
                Lbe:
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.model.newabtest.SubCoreNewABTest$2.callback(com.tencent.mm.sdk.event.IEvent):boolean");
            }
        };
        f66284h = new w();
        f66285i = new x();
    }

    public static com.tencent.mm.storage.b aa() {
        j1.b().c();
        if (fa().f66287e == null) {
            fa().f66287e = new com.tencent.mm.storage.b(j1.u().f345459f);
        }
        return fa().f66287e;
    }

    public static com.tencent.mm.storage.e da() {
        j1.b().c();
        if (fa().f66286d == null) {
            fa().f66286d = new com.tencent.mm.storage.e(j1.u().f345459f);
        }
        return fa().f66286d;
    }

    public static synchronized a0 fa() {
        return (a0) n0.c(a0.class);
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
    }
}
