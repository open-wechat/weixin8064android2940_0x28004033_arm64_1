package th1;

import com.tencent.mm.autogen.mmdata.rpt.RoamBackupRecoverReport28098Struct;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class d1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ e1 f364438d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(e1 e1Var) {
        super(1);
        this.f364438d = e1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        b2 state = (b2) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof d)) {
            d dVar2 = (d) dVar;
            e1 e1Var = this.f364438d;
            e1Var.getClass();
            StringBuilder sb6 = new StringBuilder("report, pageId=");
            long j16 = state.f364424h;
            sb6.append(j16);
            sb6.append(", action.event=");
            e eVar = dVar2.f364435a;
            sb6.append(eVar);
            String string = sb6.toString();
            String str = e1Var.f364451d;
            m2.j(str, string, null);
            com.tencent.mm.plugin.backup.roambackup.x1 x1Var = com.tencent.mm.plugin.backup.roambackup.x1.S;
            if (j16 == 9) {
                int iOrdinal = eVar.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 1) {
                        x1Var = com.tencent.mm.plugin.backup.roambackup.x1.X;
                    } else if (iOrdinal == 2) {
                        x1Var = com.tencent.mm.plugin.backup.roambackup.x1.V;
                    } else if (iOrdinal == 3) {
                        x1Var = com.tencent.mm.plugin.backup.roambackup.x1.W;
                    } else if (iOrdinal == 4) {
                        x1Var = com.tencent.mm.plugin.backup.roambackup.x1.T;
                    } else {
                        if (iOrdinal != 5) {
                            throw new oh5.j();
                        }
                        x1Var = com.tencent.mm.plugin.backup.roambackup.x1.U;
                    }
                }
            } else {
                x1Var = com.tencent.mm.plugin.backup.roambackup.x1.f87520t;
                if (j16 == 4) {
                    int iOrdinal2 = eVar.ordinal();
                    if (iOrdinal2 != 0) {
                        if (iOrdinal2 != 1) {
                            if (iOrdinal2 == 2) {
                                x1Var = com.tencent.mm.plugin.backup.roambackup.x1.f87526w;
                            } else if (iOrdinal2 == 3) {
                                x1Var = com.tencent.mm.plugin.backup.roambackup.x1.f87528x;
                            } else if (iOrdinal2 == 4) {
                                x1Var = com.tencent.mm.plugin.backup.roambackup.x1.f87522u;
                            } else {
                                if (iOrdinal2 != 5) {
                                    throw new oh5.j();
                                }
                                x1Var = com.tencent.mm.plugin.backup.roambackup.x1.f87524v;
                            }
                        }
                    }
                } else {
                    x1Var = com.tencent.mm.plugin.backup.roambackup.x1.f87532y0;
                    if (j16 == 11) {
                        int iOrdinal3 = eVar.ordinal();
                        if (iOrdinal3 != 0) {
                            if (iOrdinal3 == 1) {
                                x1Var = com.tencent.mm.plugin.backup.roambackup.x1.f87519s1;
                            } else if (iOrdinal3 == 2) {
                                x1Var = com.tencent.mm.plugin.backup.roambackup.x1.f87515q1;
                            } else if (iOrdinal3 == 3) {
                                x1Var = com.tencent.mm.plugin.backup.roambackup.x1.f87517r1;
                            } else if (iOrdinal3 == 4) {
                                x1Var = com.tencent.mm.plugin.backup.roambackup.x1.f87507l1;
                            } else {
                                if (iOrdinal3 != 5) {
                                    throw new oh5.j();
                                }
                                x1Var = com.tencent.mm.plugin.backup.roambackup.x1.f87513p1;
                            }
                        }
                    } else {
                        m2.s(str, "Skip report for pageId=" + j16, null);
                    }
                }
            }
            m2.j("MicroMsg.RoamReport28098", "start simple report for pageAction=" + x1Var, null);
            RoamBackupRecoverReport28098Struct roamBackupRecoverReport28098Struct = new RoamBackupRecoverReport28098Struct();
            roamBackupRecoverReport28098Struct.f57142d = x1Var.f87536d;
            roamBackupRecoverReport28098Struct.f57143e = x1Var.f87537e;
            di5.l lVar = dVar2.f364436b;
            if (lVar != null) {
                lVar.invoke(roamBackupRecoverReport28098Struct);
            }
            roamBackupRecoverReport28098Struct.k();
        }
        return oh5.f0.f319900a;
    }
}
