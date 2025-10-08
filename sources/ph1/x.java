package ph1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class x implements yg1.p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.wechat.aff.affroam.g f327298a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f327299b;

    public x(com.tencent.wechat.aff.affroam.g gVar, boolean z16) {
        this.f327298a = gVar;
        this.f327299b = z16;
    }

    @Override // yg1.p
    public final void a(yg1.o it) {
        kotlin.jvm.internal.o.g(it, "it");
        m2.j("MicroMsg.BaseTaskStatusView", "[checkPermissionAndStartTask] errorCode=" + it, null);
        if (w.f327291a[it.ordinal()] == 1) {
            com.tencent.mm.plugin.backup.roambackup.b bVar = com.tencent.mm.plugin.backup.roambackup.b.f87146a;
            com.tencent.wechat.aff.affroam.g gVar = this.f327298a;
            bVar.c(gVar.f202440d, com.tencent.mm.plugin.backup.roambackup.a.f87138d, Boolean.valueOf(this.f327299b));
            com.tencent.mm.plugin.backup.roambackup.q0.f87256a.q(gVar.f202440d);
        }
    }
}
