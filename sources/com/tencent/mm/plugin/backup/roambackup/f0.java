package com.tencent.mm.plugin.backup.roambackup;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes5.dex */
public final class f0 implements com.tencent.wechat.aff.affroam.j1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f87171a;

    public f0(di5.l lVar) {
        this.f87171a = lVar;
    }

    @Override // com.tencent.wechat.aff.affroam.j1
    public final void a(int i16, com.tencent.wechat.aff.affroam.f fVar) {
        m2.j("MicroMsg.NewRoamBackupManager", "getRestoreConversationList, errorCode = " + i16 + ", convList = " + fVar.f202433d.size(), null);
        di5.l lVar = this.f87171a;
        if (i16 == 0) {
            lVar.invoke(fVar);
        } else {
            m2.e("MicroMsg.NewRoamBackupManager", "getBackedUpConversationListAsync return errorCode = %s", Integer.valueOf(i16));
            lVar.invoke(null);
        }
        m2.j("MicroMsg.NewRoamBackupManager", "getBackedUpConversationListAsync done", null);
    }
}
