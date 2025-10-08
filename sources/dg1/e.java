package dg1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.r7;
import com.tencent.mm.vfs.w6;
import java.util.LinkedList;
import qg1.x;
import wq4.gc;
import wq4.oh5;
import wq4.ph5;

/* loaded from: classes7.dex */
public abstract class e {
    public static void a() {
        m2.j("MicroMsg.BackupPackUtil", "cleanWxamDir", null);
        r7 r7Var = q7.f199827a;
        r6[] r6VarArrE = vj0.b.i0("MicroMsg.BackupMoveServer").E();
        if (r6VarArrE != null) {
            for (r6 r6Var : r6VarArrE) {
                r6Var.l();
            }
        }
        m2.j("MicroMsg.BackupPackUtil", "cleanWxamDir done", null);
    }

    public static int b(d dVar) {
        gc gcVar;
        String str;
        if (dVar == null || (gcVar = dVar.f211104b) == null) {
            Object[] objArr = new Object[1];
            objArr[0] = dVar == null ? "backupItemInfo" : "backupItemInfo.backupitem";
            m2.e("MicroMsg.BackupPackUtil", "packBackupItem %s is null!", objArr);
            return 0;
        }
        String str2 = dVar.f211103a;
        int iL = (int) w6.l(str2);
        if (iL <= 0) {
            m2.e("MicroMsg.BackupPackUtil", "packBackupItem filePath error:" + str2, null);
            return 0;
        }
        if (dVar.f211107e) {
            return iL;
        }
        LinkedList linkedList = dVar.f211105c;
        if (linkedList == null) {
            m2.e("MicroMsg.BackupPackUtil", "packBackupItem error mediaInfoList null", null);
            return 0;
        }
        StringBuilder sb6 = new StringBuilder(gcVar.f399769f.f406577d);
        sb6.append("_");
        sb6.append(gcVar.f399770g.f406577d);
        sb6.append("_");
        sb6.append(gcVar.f399782v);
        sb6.append("_backup");
        String str3 = dVar.f211108f;
        if (str3 == null) {
            str = "";
        } else {
            str = "_" + str3;
        }
        sb6.append(str);
        String string = sb6.toString();
        LinkedList linkedList2 = gcVar.f399777q;
        oh5 oh5Var = new oh5();
        oh5Var.f406577d = string;
        oh5Var.f406578e = true;
        linkedList2.add(oh5Var);
        LinkedList linkedList3 = gcVar.f399778r;
        ph5 ph5Var = new ph5();
        int i16 = dVar.f211106d;
        ph5Var.f407379d = i16;
        ph5Var.f407380e = true;
        linkedList3.add(ph5Var);
        gcVar.f399776p = gcVar.f399777q.size();
        if (dVar.f211110h == null) {
            dVar.f211110h = new x();
        }
        x xVar = dVar.f211110h;
        xVar.f336874m = gcVar.f399782v;
        xVar.f336870f = string;
        xVar.f336871g = str2;
        xVar.f336872h = i16;
        if (!dVar.f211109g) {
            linkedList.add(xVar);
        }
        return 0;
    }
}
