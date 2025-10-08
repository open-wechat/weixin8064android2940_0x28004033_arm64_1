package com.tencent.mm.plugin.backup.roambackup;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class w implements com.tencent.wechat.aff.affroam.b1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.p f87496a;

    public w(di5.p pVar) {
        this.f87496a = pVar;
    }

    @Override // com.tencent.wechat.aff.affroam.b1
    public final void a(int i16, ArrayList arrayList) {
        m2.j("MicroMsg.NewRoamBackupManager", "[+] Create backup package complete, error = " + i16 + ", packageId = " + arrayList, null);
        long j16 = arrayList.isEmpty() ? -1L : (Long) arrayList.get(0);
        Integer numValueOf = Integer.valueOf(i16);
        kotlin.jvm.internal.o.d(j16);
        this.f87496a.invoke(numValueOf, j16);
    }
}
