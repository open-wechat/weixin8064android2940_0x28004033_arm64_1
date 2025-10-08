package com.tencent.mm.plugin.account.model;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import bv4.n0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import h70.j;
import pp4.u;
import rg0.j1;
import rz0.g1;
import rz0.s1;
import vz0.f;

/* loaded from: classes7.dex */
public class ContactsSyncService extends Service implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public f f68957d = null;

    public ContactsSyncService() {
        m2.j("MicroMsg.ContactsSyncService", "ContactsSyncService construction", null);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        IBinder syncAdapterBinder;
        ((g70.f) ((j) n0.c(j.class))).getClass();
        if (u.d(this, "android.permission.READ_CONTACTS", true)) {
            if (this.f68957d == null) {
                this.f68957d = new f(this, getApplicationContext());
            }
            syncAdapterBinder = this.f68957d.getSyncAdapterBinder();
        } else {
            m2.j("MicroMsg.ContactsSyncService", "ContactsSyncService onBind no permission", null);
            syncAdapterBinder = null;
        }
        m2.j("MicroMsg.ContactsSyncService", "ContactsSyncService onBind ret[%s]", syncAdapterBinder);
        return syncAdapterBinder;
    }

    @Override // android.app.Service
    public void onDestroy() {
        m2.j("MicroMsg.ContactsSyncService", "contacts sync service destroy", null);
        super.onDestroy();
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.ContactsSyncService", "onSceneEnd: errType = " + i16 + " errCode = " + i17 + " errMsg = " + str + " type = " + n1Var.getType(), null);
        if (n1Var.getType() == 133) {
            j1.d().s(133, this);
            m2.j("MicroMsg.ContactsSyncService", "uploadcontact onSceneEnd: errType = " + i16 + ", errCode = " + i17, null);
            long jLongValue = ((Long) j1.u().d().l(327728, 0L)).longValue();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (i17 != 0 && jCurrentTimeMillis - jLongValue < 86400000) {
                m2.e("MicroMsg.ContactsSyncService", "uploadmcontact list null, do not do getmfriend.", null);
                return;
            }
            j1.u().d().w(327728, Long.valueOf(jCurrentTimeMillis));
            j1.d().a(32, this);
            s1 s1Var = (s1) n1Var;
            j1.d().g(new g1(s1Var.f351008e, s1Var.f351009f));
        }
        if (n1Var.getType() == 32) {
            j1.d().s(32, this);
            m2.j("MicroMsg.ContactsSyncService", "getmfriend onSceneEnd: errType = " + i16 + ", errCode = " + i17, null);
        }
    }
}
