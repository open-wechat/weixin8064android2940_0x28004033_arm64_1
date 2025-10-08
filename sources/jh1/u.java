package jh1;

import com.tencent.mm.autogen.mmdata.rpt.RoamBackupRecoverReport28098Struct;
import com.tencent.mm.plugin.backup.roambackup.x1;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f280016d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f280017e;

    public u(boolean z16, boolean z17) {
        this.f280016d = z16;
        this.f280017e = z17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f280016d) {
            m2.j("MicroMsg.RoamReport28098", "start simple report for pageAction=" + x1.C1, null);
            RoamBackupRecoverReport28098Struct roamBackupRecoverReport28098Struct = new RoamBackupRecoverReport28098Struct();
            roamBackupRecoverReport28098Struct.f57142d = 23L;
            roamBackupRecoverReport28098Struct.f57143e = 10L;
            roamBackupRecoverReport28098Struct.k();
        }
        if (this.f280017e) {
            m2.j("MicroMsg.RoamReport28098", "start simple report for pageAction=" + x1.A1, null);
            RoamBackupRecoverReport28098Struct roamBackupRecoverReport28098Struct2 = new RoamBackupRecoverReport28098Struct();
            roamBackupRecoverReport28098Struct2.f57142d = 23L;
            roamBackupRecoverReport28098Struct2.f57143e = 8L;
            roamBackupRecoverReport28098Struct2.k();
            return;
        }
        m2.j("MicroMsg.RoamReport28098", "start simple report for pageAction=" + x1.B1, null);
        RoamBackupRecoverReport28098Struct roamBackupRecoverReport28098Struct3 = new RoamBackupRecoverReport28098Struct();
        roamBackupRecoverReport28098Struct3.f57142d = 23L;
        roamBackupRecoverReport28098Struct3.f57143e = 9L;
        roamBackupRecoverReport28098Struct3.k();
    }
}
