package sh1;

import com.tencent.mm.plugin.backup.roambackup.ui.pkg.SelectPackageUI;
import java.util.ArrayList;
import java.util.Comparator;

/* loaded from: classes7.dex */
public final class m4 implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelectPackageUI f356310d;

    public m4(SelectPackageUI selectPackageUI) {
        this.f356310d = selectPackageUI;
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        com.tencent.wechat.aff.affroam.g gVar = (com.tencent.wechat.aff.affroam.g) obj;
        com.tencent.wechat.aff.affroam.g gVar2 = (com.tencent.wechat.aff.affroam.g) obj2;
        jh1.i1 i1Var = jh1.i1.f279987a;
        jh1.j0 j0VarD = i1Var.d(gVar.f202440d);
        jh1.j0 j0VarD2 = i1Var.d(gVar2.f202440d);
        long startTime = j0VarD.getStartTime();
        long startTime2 = j0VarD2.getStartTime();
        if (startTime > 0 && startTime2 > 0) {
            boolean z16 = j0VarD instanceof jh1.f0;
            com.tencent.wechat.aff.affroam.r0 r0Var = com.tencent.wechat.aff.affroam.r0.AFFROAM_TASK_TYPE_AUTO_BACKUP;
            boolean z17 = false;
            boolean z18 = z16 && ((jh1.f0) j0VarD).f279943b == r0Var;
            if ((j0VarD2 instanceof jh1.f0) && ((jh1.f0) j0VarD2).f279943b == r0Var) {
                z17 = true;
            }
            if (!z18 || z17) {
                if (z18 || !z17) {
                    return Long.signum(startTime2 - startTime);
                }
                return -1;
            }
        } else {
            if (startTime > 0) {
                return -1;
            }
            if (startTime2 <= 0) {
                SelectPackageUI selectPackageUI = this.f356310d;
                boolean zContains = ((ArrayList) selectPackageUI.f87450h).contains(Long.valueOf(gVar.f202440d));
                boolean zContains2 = ((ArrayList) selectPackageUI.f87450h).contains(Long.valueOf(gVar2.f202440d));
                if (zContains && zContains2) {
                    return Long.signum(gVar2.f202440d - gVar.f202440d);
                }
                if (zContains) {
                    return -1;
                }
                if (!zContains2) {
                    int i16 = gVar.f202448o.f202452e;
                    int i17 = gVar2.f202448o.f202452e;
                    return i16 != i17 ? i17 - i16 : Long.signum(gVar2.f202440d - gVar.f202440d);
                }
            }
        }
        return 1;
    }
}
