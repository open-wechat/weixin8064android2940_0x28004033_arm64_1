package mg1;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.vfs.w6;
import java.util.LinkedList;
import qg1.x;
import qt1.s;
import wq4.gc;
import wq4.nh5;
import wq4.oh5;
import wq4.ph5;

/* loaded from: classes7.dex */
public abstract class o {
    public static int a(n nVar) throws Throwable {
        gc gcVar;
        if (nVar == null || (gcVar = nVar.f304870b) == null) {
            Object[] objArr = new Object[1];
            objArr[0] = nVar == null ? "backupItemInfo" : "backupItemInfo.backupitem";
            m2.e("MicroMsg.BakOldPackUtil", "packBackupItem %s is null!", objArr);
            return 0;
        }
        String str = nVar.f304869a;
        int iL = (int) w6.l(str);
        byte[] bArrO = null;
        if (iL <= 0) {
            m2.e("MicroMsg.BakOldPackUtil", "packBackupItem filePath error:" + str, null);
            return 0;
        }
        if (nVar.f304873e) {
            return iL;
        }
        int i16 = nVar.f304872d;
        if (iL < 8192 && gcVar.f399779s.f405658d == 0) {
            if (i16 == 5) {
                EmojiInfo emojiInfo = nVar.f304877i;
                if (emojiInfo == null) {
                    m2.e("MicroMsg.BakOldPackUtil", "packBackupItem BACKUPITEM_EMOJI type but emojiInfo is null!", null);
                } else {
                    bArrO = ((cu1.h) ((gz.g) ((s) n0.c(s.class))).aa()).z(emojiInfo);
                }
            } else {
                bArrO = w6.O(str, 0, -1);
            }
            nh5 nh5Var = new nh5();
            nh5Var.d(bArrO);
            gcVar.f399780t = iL;
            gcVar.f399781u = i16;
            gcVar.f399779s = nh5Var;
            return iL;
        }
        LinkedList linkedList = nVar.f304871c;
        if (linkedList == null) {
            m2.e("MicroMsg.BakOldPackUtil", "packBackupItem error mediaInfoList null", null);
            return 0;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(gcVar.f399769f.f406577d);
        sb6.append("_");
        sb6.append(gcVar.f399770g.f406577d);
        sb6.append("_");
        sb6.append(gcVar.f399782v);
        sb6.append("_backup_");
        String str2 = nVar.f304874f;
        if (str2 == null) {
            str2 = "";
        }
        sb6.append(str2);
        String string = sb6.toString();
        LinkedList linkedList2 = gcVar.f399777q;
        oh5 oh5Var = new oh5();
        oh5Var.f406577d = string;
        oh5Var.f406578e = true;
        linkedList2.add(oh5Var);
        LinkedList linkedList3 = gcVar.f399778r;
        ph5 ph5Var = new ph5();
        ph5Var.f407379d = i16;
        ph5Var.f407380e = true;
        linkedList3.add(ph5Var);
        gcVar.f399776p = gcVar.f399777q.size();
        if (nVar.f304876h == null) {
            nVar.f304876h = new x();
        }
        x xVar = nVar.f304876h;
        xVar.f336874m = gcVar.f399782v;
        xVar.f336870f = string;
        xVar.f336871g = str;
        xVar.f336872h = i16;
        if (!nVar.f304875g) {
            linkedList.add(xVar);
        }
        return 0;
    }
}
