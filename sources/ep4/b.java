package ep4;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import hu0.c3;
import kotlin.jvm.internal.o;
import r53.i3;
import rg0.j1;
import sn0.g0;
import wq4.jm5;
import wq4.kd;
import wq4.km5;
import wq4.lm5;
import wq4.oh5;

/* loaded from: classes7.dex */
public final class b extends com.tencent.mm.modelbase.i {
    static {
        new a(null);
    }

    public b(com.tencent.mm.pluginsdk.model.app.d attachInfo) {
        o.g(attachInfo, "attachInfo");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        km5 km5Var = new km5();
        i8 i8VarN = g0.U0.n(attachInfo.field_msgInfoTalker, attachInfo.field_msgInfoId);
        km5Var.f403258d = i8VarN != null ? i8VarN.V0() : null;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(i8VarN != null ? Long.valueOf(i8VarN.getMsgId()) : null);
        sb6.append('_');
        sb6.append(i8VarN != null ? Long.valueOf(i8VarN.getCreateTime()) : null);
        km5Var.f403259e = sb6.toString();
        km5Var.f403260f = 1;
        String strJ = i8VarN != null ? i8VarN.j() : null;
        bn4.b bVar = new bn4.b();
        bVar.fromXml(strJ == null ? "" : strJ);
        int i16 = bVar.f17155e;
        int i17 = i16 + 24;
        if (x8.K0(bVar.getString(i17))) {
            String strD = c3.Ka().d(attachInfo.field_fileFullPath);
            o.f(strD, "nativeGetFileMD5(...)");
            bVar.set(i17, strD);
            if (i8VarN != null) {
                qn4.c cVar = new qn4.c();
                cVar.r(bVar);
                i8VarN.g1(cVar.toXml());
            }
            ((u1) ((i3) j1.s(i3.class))).Ka().sb(i8VarN != null ? i8VarN.getMsgId() : 0L, i8VarN);
            m2.s("MicroMsg.CgiSendFileUploadMsg", "set filemd5! msgId:" + Long.valueOf(i8VarN.getMsgId()) + " path:" + attachInfo.field_fileFullPath, null);
        }
        jm5 jm5Var = new jm5();
        jm5Var.f402539d = bVar.getString(bVar.f437858d + 2);
        bn4.a aVar = (bn4.a) bVar.getCustom(i16 + 8);
        jm5Var.f402540e = aVar != null ? aVar.t() : null;
        jm5Var.f402541f = bVar.getString(i17);
        jm5Var.f402542g = w6.l(attachInfo.field_fileFullPath);
        km5Var.f403261g = jm5Var;
        String strA = i.f223020a.a(i8VarN, attachInfo);
        if (strA != null) {
            km5Var.f403264m = strA;
        }
        lm5 lm5Var = new lm5();
        lm5Var.setBaseResponse(new kd());
        lm5Var.getBaseResponse().f403045e = new oh5();
        lVar.f66574a = km5Var;
        lVar.f66575b = lm5Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/sendfileuploadmsg";
        lVar.f66577d = 6691;
        k(lVar.a());
        m2.j("MicroMsg.CgiSendFileUploadMsg", "request msgId:" + attachInfo.field_msgInfoId + " md5:" + jm5Var.f402541f + " fileExt:" + jm5Var.f402540e + " path:" + attachInfo.field_fileFullPath + " lanInfo:" + km5Var.f403264m, null);
    }
}
