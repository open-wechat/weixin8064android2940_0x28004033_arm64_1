package com.tencent.mm.plugin.ipcall;

import com.tencent.mm.autogen.events.CheckCanSyncAddrBookEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.g5;
import com.tencent.mm.storage.y2;
import nt0.n8;

/* loaded from: classes10.dex */
public class c implements u0 {

    /* renamed from: e, reason: collision with root package name */
    public static c f133966e;

    /* renamed from: d, reason: collision with root package name */
    public boolean f133967d = false;

    public void a() {
        g5 g5Var = cz2.c.f207027a;
        CheckCanSyncAddrBookEvent checkCanSyncAddrBookEvent = new CheckCanSyncAddrBookEvent();
        checkCanSyncAddrBookEvent.e();
        boolean z16 = checkCanSyncAddrBookEvent.f51393g.f213481a;
        if (!this.f133967d && Math.abs(System.currentTimeMillis() - ((Long) n8.b().q().m(y2.USERINFO_IPCALL_ADDRESS_GETMFRIEND_LASTUPDATE_TIME_LONG, 0L)).longValue()) >= 86400000) {
            this.f133967d = true;
            n8.e().a(32, this);
            ot4.d.b(new a(this), "IPCallAddressBookUpdater_updateUsername");
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (this.f133967d) {
            n8.e().s(32, this);
            System.currentTimeMillis();
            if (i16 == 0 && i17 == 0) {
                ot4.d.b(new b(this), "IPCallAddressBookUsernameUpdater_updateUsernameAfterGetMFriend");
                return;
            }
            this.f133967d = false;
            n8.b().q().x(y2.USERINFO_IPCALL_ADDRESS_GETMFRIEND_LASTUPDATE_TIME_LONG, Long.valueOf(System.currentTimeMillis()));
        }
    }
}
