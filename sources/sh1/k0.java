package sh1;

import com.tencent.mm.autogen.mmdata.rpt.RoamBackupRecoverReport28098Struct;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.CheckPackageContentUI;
import java.util.LinkedHashMap;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f356279d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CheckPackageContentUI f356280e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(long j16, CheckPackageContentUI checkPackageContentUI) {
        super(1);
        this.f356279d = j16;
        this.f356280e = checkPackageContentUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        LinkedList linkedList;
        com.tencent.wechat.aff.affroam.f fVar = (com.tencent.wechat.aff.affroam.f) obj;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f356279d;
        CheckPackageContentUI checkPackageContentUI = this.f356280e;
        com.tencent.wechat.aff.affroam.g gVar = checkPackageContentUI.f87390r;
        if (gVar == null) {
            kotlin.jvm.internal.o.o("pkgInfo");
            throw null;
        }
        int i16 = gVar.f202443g.f202603d;
        int size = (fVar == null || (linkedList = fVar.f202433d) == null) ? 0 : linkedList.size();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("duration", Long.valueOf(jCurrentTimeMillis));
        linkedHashMap.put("deviceType", Long.valueOf(i16));
        linkedHashMap.put("conversationSize", Long.valueOf(size));
        com.tencent.mm.sdk.platformtools.m2.j(checkPackageContentUI.f87381f, "reportLoadData, extraInfoMap = " + linkedHashMap, null);
        com.tencent.mm.plugin.backup.roambackup.x1 x1Var = com.tencent.mm.plugin.backup.roambackup.x1.X;
        q0 q0Var = new q0(jCurrentTimeMillis, linkedHashMap);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RoamReport28098", "start simple report for pageAction=" + x1Var, null);
        RoamBackupRecoverReport28098Struct roamBackupRecoverReport28098Struct = new RoamBackupRecoverReport28098Struct();
        roamBackupRecoverReport28098Struct.f57142d = 9L;
        roamBackupRecoverReport28098Struct.f57143e = 6L;
        q0Var.invoke(roamBackupRecoverReport28098Struct);
        roamBackupRecoverReport28098Struct.k();
        ue.e.e(new j0(checkPackageContentUI, fVar));
        return oh5.f0.f319900a;
    }
}
