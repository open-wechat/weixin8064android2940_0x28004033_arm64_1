package jh1;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.wechat.aff.affroam.l1;

/* loaded from: classes7.dex */
public final /* synthetic */ class b1 extends kotlin.jvm.internal.m implements di5.a {
    public b1(Object obj) {
        super(0, obj, c1.class, "buildRestoreTaskInfo", "buildRestoreTaskInfo()I", 0);
    }

    @Override // di5.a
    public Object invoke() {
        int i16;
        c1 c1Var = (c1) this.receiver;
        Object obj = c1Var.f279959r;
        com.tencent.wechat.aff.affroam.g gVar = obj instanceof com.tencent.wechat.aff.affroam.g ? (com.tencent.wechat.aff.affroam.g) obj : null;
        if (gVar == null) {
            i16 = 256;
        } else {
            l1 l1VarB = com.tencent.mm.plugin.backup.roambackup.u.f87310a.b(gVar.f202440d);
            if (l1VarB == null) {
                i16 = CdnLogic.kAppTypeFestivalImage;
            } else {
                kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
                l1VarB.b(0L, System.currentTimeMillis(), new y0(f0Var, c1Var, new a1(f0Var, c1Var, l1VarB)));
                i16 = 0;
            }
        }
        return Integer.valueOf(i16);
    }
}
