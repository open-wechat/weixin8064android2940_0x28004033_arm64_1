package mg1;

import android.graphics.Bitmap;
import com.tencent.mm.autogen.events.QueryRecordMsgMediaListEvent;
import com.tencent.mm.pluginsdk.model.app.t0;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import com.tencent.mm.vfs.w6;
import dl.gp;
import dl.hp;
import nt0.kc;
import rn0.q;
import rn0.t;
import wq4.gc;

/* loaded from: classes7.dex */
public class e implements p {
    @Override // mg1.p
    public int a(String str, gc gcVar, i8 i8Var) {
        int iA;
        String str2 = gcVar.f399769f.f406577d;
        String strTrim = gcVar.f399771h.f406577d;
        if (strTrim == null) {
            return 0;
        }
        i8Var.g1(strTrim);
        if (i8Var.J0() != 1 && pg1.o.d(str2) && (iA = pg1.o.a(gcVar.f399771h.f406577d)) != -1) {
            strTrim = (gcVar.f399771h.f406577d + " ").substring(iA + 2).trim();
        }
        boolean z16 = x8.f182599a;
        q qVarU = q.u(strTrim);
        if (qVarU == null) {
            m2.e("MicroMsg.BakOldItemAppMsg", "parse app message failed, insert failed", null);
            return 0;
        }
        int i16 = qVarU.f347435i;
        if (i16 == 2000 || i16 == 2011) {
            i8Var.setType(419430449);
            pg1.o.c(i8Var);
            return 0;
        }
        if (i16 == 19 || i16 == 24) {
            i8Var.setType(t0.p(qVarU));
            pg1.o.c(i8Var);
            QueryRecordMsgMediaListEvent queryRecordMsgMediaListEvent = new QueryRecordMsgMediaListEvent();
            String str3 = qVarU.f347428g0;
            gp gpVar = queryRecordMsgMediaListEvent.f51985g;
            gpVar.f212949a = str3;
            gpVar.f212950b = i8Var.getMsgId();
            gpVar.f212951c = i8Var.V0();
            queryRecordMsgMediaListEvent.e();
            hp hpVar = queryRecordMsgMediaListEvent.f51986h;
            m2.j("MicroMsg.BakOldItemAppMsg", "pathList:%s", hpVar.f213059a);
            String[] strArrSplit = hpVar.f213059a.split(":");
            for (int i17 = 0; i17 < strArrSplit.length; i17++) {
                String strD = kg1.a.d(gcVar, 7, "." + i17);
                if (!x8.K0(strD)) {
                    m2.j("MicroMsg.BakOldItemAppMsg", "record media exit:%s, index:%d", strD, Integer.valueOf(i17));
                    w6.c(kg1.a.f(strD), strArrSplit[i17]);
                }
            }
            return 0;
        }
        com.tencent.mm.pluginsdk.model.app.m mVar = new com.tencent.mm.pluginsdk.model.app.m();
        mVar.field_appId = qVarU.f347415d;
        pg1.n nVarH = pg1.k.g().h();
        if (nVarH.f327022o == 0) {
            throw new nt0.c();
        }
        if (nVarH.f327018k.get(mVar, new String[0]) && mVar.field_appVersion < qVarU.F) {
            pg1.d dVarF = pg1.k.g().f();
            dVarF.f326986b.post(new pg1.a(dVarF, 1, qVarU.f347415d));
        }
        i8Var.setType(t0.p(qVarU));
        byte[] bArrG = kg1.a.g(gcVar, 6);
        if (bArrG != null && i8Var.getMsgId() == 0) {
            String strE6 = pg1.k.g().h().f().e6(i8Var, bArrG, qVarU.f347435i == 2, Bitmap.CompressFormat.PNG);
            eo.k.c();
            if (!x8.K0(strE6)) {
                i8Var.m1(strE6);
            }
        }
        String strD2 = kg1.a.d(gcVar, 8, null);
        int iE = kg1.a.e(gcVar, 8);
        if (x8.K0(strD2)) {
            strD2 = kg1.a.d(gcVar, 7, null);
            iE = kg1.a.e(gcVar, 7);
        }
        String strF = kg1.a.f(strD2);
        pg1.o.c(i8Var);
        t tVar = new t();
        qVarU.j(tVar);
        tVar.field_msgId = i8Var.getMsgId();
        tVar.field_msgSvrId = i8Var.P0();
        tVar.field_msgTalker = i8Var.V0();
        pg1.n nVarH2 = pg1.k.g().h();
        if (nVarH2.f327022o == 0) {
            throw new nt0.c();
        }
        nVarH2.f327017j.insert(tVar);
        if (x8.K0(strD2)) {
            return 0;
        }
        i8 i8VarH2 = ((k8) pg1.k.g().h().g()).H2(str.equals(gcVar.f399769f.f406577d) ? gcVar.f399770g.f406577d : gcVar.f399769f.f406577d, gcVar.f399782v);
        com.tencent.mm.pluginsdk.model.app.d dVarO0 = pg1.k.g().h().c().O0(qVarU.f347459o);
        if (dVarO0 == null) {
            m2.j("MicroMsg.BakOldItemAppMsg", "recover AppAttachInfo is null.", null);
            long msgId = i8VarH2.getMsgId();
            String strV0 = i8VarH2.V0();
            q qVarU2 = q.u(strTrim);
            if (qVarU2 != null) {
                String strE = t0.e(t0.k(), qVarU2.f347423f, qVarU2.f347455n);
                int i18 = qVarU2.f347419e;
                String str4 = qVarU2.f347415d;
                String str5 = qVarU2.f347459o;
                long j16 = qVarU2.f347447l;
                com.tencent.mm.pluginsdk.model.app.d dVar = new com.tencent.mm.pluginsdk.model.app.d();
                dVar.field_fileFullPath = strE;
                dVar.field_appId = str4;
                dVar.field_sdkVer = i18;
                dVar.field_mediaSvrId = str5;
                dVar.field_totalLen = j16;
                m2.j("MicroMsg.FilePreviewUtil", "getFileSendStatus: isSend = false, stack = " + new c4(), null);
                dVar.field_status = (long) 101;
                dVar.field_isUpload = false;
                dVar.field_createTime = kc.a();
                dVar.field_lastModifyTime = kc.e();
                dVar.field_msgInfoId = msgId;
                dVar.field_msgInfoTalker = strV0;
                dVar.field_netTimes = 0L;
                if (!pg1.k.g().h().c().insert(dVar)) {
                    m2.e("MicroMsg.BakOldTempStorageLogic", "initDownloadAttach insert error, msgLocalId[%d]", Long.valueOf(msgId));
                }
            }
            dVarO0 = pg1.k.g().h().c().O0(qVarU.f347459o);
            if (dVarO0 == null) {
                m2.e("MicroMsg.BakOldItemAppMsg", "getAppAttachInfoStg().getByMediaId is null! attachid[%s]", qVarU.f347459o);
                return 0;
            }
            long j17 = qVarU.f347447l;
            if (j17 != 0 && iE != 0) {
                if (iE >= j17) {
                    dVarO0.field_status = 199L;
                } else if (i8Var.J0() == 1) {
                    dVarO0.field_status = 105L;
                } else {
                    dVarO0.field_status = 102L;
                }
            }
        }
        long j18 = iE;
        dVarO0.field_offset = j18;
        dVarO0.field_totalLen = j18;
        w6.b(strF, dVarO0.field_fileFullPath);
        pg1.k.g().h().c().update(dVarO0, new String[0]);
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:154:0x060e  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x062c  */
    @Override // mg1.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int b(wq4.gc r21, boolean r22, com.tencent.mm.storage.i8 r23, java.lang.String r24, java.util.LinkedList r25, java.util.HashMap r26, boolean r27, long r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1758
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: mg1.e.b(wq4.gc, boolean, com.tencent.mm.storage.i8, java.lang.String, java.util.LinkedList, java.util.HashMap, boolean, long):int");
    }
}
