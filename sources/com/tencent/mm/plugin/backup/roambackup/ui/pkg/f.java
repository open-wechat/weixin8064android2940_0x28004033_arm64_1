package com.tencent.mm.plugin.backup.roambackup.ui.pkg;

import com.tencent.mm.plugin.backup.roambackup.q0;
import com.tencent.mm.sdk.platformtools.m2;
import yg1.o;
import yg1.p;

/* loaded from: classes7.dex */
public final class f implements p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.wechat.aff.affroam.g f87481a;

    public f(com.tencent.wechat.aff.affroam.g gVar) {
        this.f87481a = gVar;
    }

    @Override // yg1.p
    public final void a(o it) {
        kotlin.jvm.internal.o.g(it, "it");
        m2.j("MicroMsg.StartRestoringUI", "[checkPermissionAndStartTask] errorCode=" + it, null);
        if (e.f87480a[it.ordinal()] == 1) {
            com.tencent.mm.plugin.backup.roambackup.b bVar = com.tencent.mm.plugin.backup.roambackup.b.f87146a;
            com.tencent.wechat.aff.affroam.g gVar = this.f87481a;
            bVar.c(gVar.f202440d, com.tencent.mm.plugin.backup.roambackup.a.f87138d, Boolean.FALSE);
            q0.f87256a.q(gVar.f202440d);
        }
    }
}
