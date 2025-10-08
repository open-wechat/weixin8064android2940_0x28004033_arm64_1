package com.tencent.mm.plugin.ipcall.model;

import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.IPCallSyncAddrBookEventEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;

/* loaded from: classes10.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    public static final IListener f133999a;

    static {
        final b0 b0Var = b0.f50648d;
        f133999a = new IListener<IPCallSyncAddrBookEventEvent>(b0Var) { // from class: com.tencent.mm.plugin.ipcall.model.IPCallAddressUpdater$1
            {
                this.__eventId = -1320342326;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                if (!(((IPCallSyncAddrBookEventEvent) iEvent) instanceof IPCallSyncAddrBookEventEvent)) {
                    return false;
                }
                ot4.d.b(new h(this), "IPCall_SyncAddressBook");
                return false;
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(long r4) {
        /*
            bz2.m r0 = com.tencent.mm.plugin.ipcall.model.r.Ba()
            android.database.Cursor r4 = r0.x0(r4)
            if (r4 == 0) goto L4a
            boolean r5 = r4.moveToFirst()     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L32
            if (r5 == 0) goto L4a
        L10:
            boolean r5 = r4.isAfterLast()     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L32
            if (r5 != 0) goto L4a
            bz2.l r5 = new bz2.l     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L32
            r5.<init>()     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L32
            r5.convertFrom(r4)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L32
            r0 = -1
            r5.field_addressId = r0     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L32
            r0 = -1
            r5.field_phoneType = r0     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L32
            bz2.m r0 = com.tencent.mm.plugin.ipcall.model.r.Ba()     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L32
            r0.G0(r5)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L32
            r4.moveToNext()     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L32
            goto L10
        L30:
            r5 = move-exception
            goto L46
        L32:
            r5 = move-exception
            java.lang.String r0 = "MicroMsg.IPCallAddressUpdater"
            java.lang.String r1 = "updateDeleteAddressRecord error: %s"
            r2 = 1
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L30
            java.lang.String r5 = r5.getMessage()     // Catch: java.lang.Throwable -> L30
            r3 = 0
            r2[r3] = r5     // Catch: java.lang.Throwable -> L30
            com.tencent.mm.sdk.platformtools.m2.e(r0, r1, r2)     // Catch: java.lang.Throwable -> L30
            goto L4c
        L46:
            r4.close()
            throw r5
        L4a:
            if (r4 == 0) goto L4f
        L4c:
            r4.close()
        L4f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.ipcall.model.i.a(long):void");
    }
}
