package sh1;

import com.tencent.mm.autogen.mmdata.rpt.RoamBackupRecoverReport28098Struct;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.SelectPackageUI;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* loaded from: classes7.dex */
public final class o4 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f356338d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SelectPackageUI f356339e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f356340f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f356341g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o4(long j16, SelectPackageUI selectPackageUI, boolean z16, di5.l lVar) {
        super(2);
        this.f356338d = j16;
        this.f356339e = selectPackageUI;
        this.f356340f = z16;
        this.f356341g = lVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        ArrayList<com.tencent.wechat.aff.affroam.g> packages = (ArrayList) obj2;
        kotlin.jvm.internal.o.g(packages, "packages");
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f356338d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectPackageUI", "getAllBackupPackage complete, error=" + iIntValue + ", packages.size=" + packages.size() + ", duration=" + jCurrentTimeMillis, null);
        for (com.tencent.wechat.aff.affroam.g gVar : packages) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectPackageUI", "Package(" + gVar.f202440d + "): displayName=" + zg1.c.f444641a.a(gVar) + ", option=" + gVar.f202446m, null);
        }
        int size = packages.size();
        x3 x3Var = SelectPackageUI.f87446r;
        SelectPackageUI selectPackageUI = this.f356339e;
        selectPackageUI.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("duration", Long.valueOf(jCurrentTimeMillis));
        linkedHashMap.put("fromServer", Long.valueOf(this.f356340f ? 1L : 0L));
        linkedHashMap.put("pkgListSize", Long.valueOf(size));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectPackageUI", "reportLoadData, extraInfoMap = " + linkedHashMap, null);
        com.tencent.mm.plugin.backup.roambackup.x1 x1Var = com.tencent.mm.plugin.backup.roambackup.x1.f87502J;
        c5 c5Var = new c5(jCurrentTimeMillis, linkedHashMap);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RoamReport28098", "start simple report for pageAction=" + x1Var, null);
        RoamBackupRecoverReport28098Struct roamBackupRecoverReport28098Struct = new RoamBackupRecoverReport28098Struct();
        roamBackupRecoverReport28098Struct.f57142d = 7L;
        roamBackupRecoverReport28098Struct.f57143e = 7L;
        c5Var.invoke(roamBackupRecoverReport28098Struct);
        roamBackupRecoverReport28098Struct.k();
        ah0.v.V(new n4(selectPackageUI, packages, this.f356341g));
        return oh5.f0.f319900a;
    }
}
