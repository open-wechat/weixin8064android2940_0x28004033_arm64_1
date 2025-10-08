package cy3;

import android.content.ContentValues;
import androidx.lifecycle.c1;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.autogen.events.SnsStarFeedOperateEvent;
import com.tencent.mm.autogen.events.SnsUserUINotifyEvent;
import com.tencent.mm.plugin.sns.config.RCSnsCmtEmoticonAutoLoad;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.model.s5;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.n2;
import com.tencent.mm.plugin.sns.storage.r2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.r4;
import dl.ex;
import dl.vw;
import gl.sa;
import ht4.i0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;
import lt4.d0;
import lt4.d1;
import lt4.h0;
import lt4.i;
import lt4.u;
import lt4.v;
import ph5.b0;
import pw3.x0;
import rg0.j1;
import ug0.h;
import ug0.k;
import wq4.mv5;
import wq4.nh5;
import wq4.sy5;
import wq4.tv5;

/* loaded from: classes4.dex */
public final class e {

    /* renamed from: a */
    public static final e f206849a = new e();

    /* renamed from: b */
    public static int f206850b;

    public static void b(e eVar, String userName, long j16, boolean z16, int i16, Object obj) {
        SnsMethodCalculate.markStartTimeMs("deleteStarSnsInfo$default", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage");
        if ((i16 & 4) != 0) {
            z16 = true;
        }
        eVar.getClass();
        SnsMethodCalculate.markStartTimeMs("deleteStarSnsInfo", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage");
        o.g(userName, "userName");
        if (qy3.b.f340926a.c()) {
            i0 i0VarF = eVar.f();
            lt4.i0 i0Var = sa.f252494y;
            i0Var.getClass();
            i iVarD = sa.B.j(userName).d(sa.A.i(Long.valueOf(j16)));
            if (i0Var instanceof v) {
                throw new IllegalArgumentException("Not support multi table delete");
            }
            String table = i0Var.c();
            u uVar = (u) iVarD;
            String strC = uVar.c();
            String[] strArrE = uVar.e();
            o.g(table, "table");
            int iDelete = i0VarF.delete(table, strC, strArrE);
            m2.j("MicroMsg.SnsStarSnsInfoStorage", "deleteStarSnsInfo >> " + userName + ' ' + j16 + " result: " + iDelete, null);
            if (z16 && iDelete > 0) {
                SnsStarFeedOperateEvent snsStarFeedOperateEvent = new SnsStarFeedOperateEvent();
                String strJ = r2.j("sns_table_", j16);
                vw vwVar = snsStarFeedOperateEvent.f52181g;
                vwVar.f214412b = strJ;
                vwVar.f214411a = 3;
                vwVar.f214413c = userName;
                snsStarFeedOperateEvent.e();
                SnsUserUINotifyEvent snsUserUINotifyEvent = new SnsUserUINotifyEvent();
                String strJ2 = r2.j("sns_table_", j16);
                ex exVar = snsUserUINotifyEvent.f52190g;
                exVar.f212754b = strJ2;
                exVar.f212753a = 2;
                snsUserUINotifyEvent.e();
            }
        }
        SnsMethodCalculate.markEndTimeMs("deleteStarSnsInfo", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage");
        SnsMethodCalculate.markEndTimeMs("deleteStarSnsInfo$default", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage");
    }

    public static void i(e eVar, SnsInfo snsInfo, boolean z16, int i16, Object obj) {
        SnsMethodCalculate.markStartTimeMs("insertStarSnsInfo$default", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage");
        if ((i16 & 2) != 0) {
            z16 = true;
        }
        eVar.getClass();
        SnsMethodCalculate.markStartTimeMs("insertStarSnsInfo", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage");
        o.g(snsInfo, "snsInfo");
        if (qy3.b.f340926a.c()) {
            long jA = sa.y0(eVar.l(snsInfo), false).a(eVar.f());
            m2.j("MicroMsg.SnsStarSnsInfoStorage", "insertStarSnsInfo >> " + snsInfo.getSnsId() + ' ' + jA, null);
            if (z16 && jA > 0) {
                SnsStarFeedOperateEvent snsStarFeedOperateEvent = new SnsStarFeedOperateEvent();
                String snsId = snsInfo.getSnsId();
                vw vwVar = snsStarFeedOperateEvent.f52181g;
                vwVar.f214412b = snsId;
                vwVar.f214411a = 1;
                vwVar.f214413c = snsInfo.getUserName();
                snsStarFeedOperateEvent.e();
            }
        }
        SnsMethodCalculate.markEndTimeMs("insertStarSnsInfo", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage");
        SnsMethodCalculate.markEndTimeMs("insertStarSnsInfo$default", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage");
    }

    public final void a(String userName) {
        SnsMethodCalculate.markStartTimeMs("deleteAllStarSnsInfo", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage");
        o.g(userName, "userName");
        i0 i0VarF = f();
        lt4.i0 i0Var = sa.f252494y;
        h0 h0VarJ = sa.B.j(userName);
        lt4.i0 i0Var2 = sa.f252494y;
        i0Var2.getClass();
        if (i0Var2 instanceof v) {
            throw new IllegalArgumentException("Not support multi table delete");
        }
        String table = i0Var2.c();
        String strC = h0VarJ.c();
        String[] strArrE = h0VarJ.e();
        o.g(table, "table");
        m2.j("MicroMsg.SnsStarSnsInfoStorage", "deleteAllStarSnsInfo >> " + userName + ", result: " + i0VarF.delete(table, strC, strArrE), null);
        SnsMethodCalculate.markEndTimeMs("deleteAllStarSnsInfo", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage");
    }

    public final void c(String userName, int i16) {
        SnsMethodCalculate.markStartTimeMs("deleteStarSnsInfoAfterTime", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage");
        o.g(userName, "userName");
        i0 i0VarF = f();
        lt4.i0 i0Var = sa.f252494y;
        i0Var.getClass();
        i iVarD = sa.B.j(userName).d(sa.C.n(Integer.valueOf(i16)));
        if (i0Var instanceof v) {
            throw new IllegalArgumentException("Not support multi table delete");
        }
        m2.j("MicroMsg.SnsStarSnsInfoStorage", "deleteStarSnsInfoAfterTime >> " + userName + ", " + i16 + " result: " + new lt4.f(i0Var.c(), iVarD.c(), iVarD.e()).f(i0VarF), null);
        SnsMethodCalculate.markEndTimeMs("deleteStarSnsInfoAfterTime", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage");
    }

    public final void d(String userName, int i16) {
        SnsMethodCalculate.markStartTimeMs("deleteStarSnsInfoBeforeTime", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage");
        o.g(userName, "userName");
        i0 i0VarF = f();
        lt4.i0 i0Var = sa.f252494y;
        i0Var.getClass();
        i iVarD = sa.B.j(userName).d(sa.C.w(Integer.valueOf(i16)));
        if (i0Var instanceof v) {
            throw new IllegalArgumentException("Not support multi table delete");
        }
        m2.j("MicroMsg.SnsStarSnsInfoStorage", "deleteStarSnsInfoBeforeTime >> " + userName + ", " + i16 + ' ' + new lt4.f(i0Var.c(), iVarD.c(), iVarD.e()).f(i0VarF), null);
        SnsMethodCalculate.markEndTimeMs("deleteStarSnsInfoBeforeTime", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage");
    }

    public final void e(String userName, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("deleteStartInfoInRange", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage");
        o.g(userName, "userName");
        i0 i0VarF = f();
        lt4.i0 i0Var = sa.f252494y;
        i0Var.getClass();
        h0 h0VarJ = sa.B.j(userName);
        lt4.a aVar = sa.C;
        u uVar = (u) h0VarJ.d(aVar.x(Integer.valueOf(i16)));
        uVar.f(aVar.n(Integer.valueOf(i17)));
        if (i0Var instanceof v) {
            throw new IllegalArgumentException("Not support multi table delete");
        }
        m2.j("MicroMsg.SnsStarSnsInfoStorage", "deleteStartInfoInRange >> " + userName + ", " + i16 + ", " + i17 + ", " + new lt4.f(i0Var.c(), uVar.c(), uVar.e()).f(i0VarF), null);
        SnsMethodCalculate.markEndTimeMs("deleteStartInfoInRange", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage");
    }

    public final i0 f() {
        c1 c1VarA;
        SnsMethodCalculate.markStartTimeMs("getInitDB", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage");
        ug0.i iVar = k.f372754h;
        i0 i0VarL2 = ((a) iVar.a(a.class)).L2();
        if (i0VarL2 != null) {
            SnsMethodCalculate.markEndTimeMs("getInitDB", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage");
            return i0VarL2;
        }
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage");
        String str = j1.u().h() + "sns_star_info.db";
        synchronized (k.f372755i) {
            j1.b().c();
            if (!k.class.isAssignableFrom(a.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(j1.b().f345549g, new h()).a(a.class);
        }
        m2.j("MicroMsg.SnsStarSnsInfoStorage", "init >> " + str + ' ' + ((a) c1VarA).B3(str), null);
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage");
        i0 i0VarL22 = ((a) iVar.a(a.class)).L2();
        o.d(i0VarL22);
        SnsMethodCalculate.markEndTimeMs("getInitDB", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage");
        return i0VarL22;
    }

    public final SnsInfo g(long j16) {
        SnsMethodCalculate.markStartTimeMs("getSnsInfoBySnsId", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage");
        i0 i0VarF = f();
        d0 d0VarI = sa.f252494y.i();
        d0VarI.f300465d = sa.A.i(Long.valueOf(j16));
        sa saVar = (sa) d0VarI.a().o(i0VarF, sa.class);
        StringBuilder sb6 = new StringBuilder("getSnsInfoBySnsId >> snsId: ");
        sb6.append(j16);
        sb6.append(", ");
        sb6.append(saVar != null);
        m2.j("MicroMsg.SnsStarSnsInfoStorage", sb6.toString(), null);
        SnsInfo snsInfoN = n(saVar);
        SnsMethodCalculate.markEndTimeMs("getSnsInfoBySnsId", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage");
        return snsInfoN;
    }

    public final ArrayList h(String userName, int i16) {
        SnsMethodCalculate.markStartTimeMs("getStarSnsInfoByLimit", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage");
        o.g(userName, "userName");
        i0 i0VarF = f();
        d0 d0VarI = sa.f252494y.i();
        d0VarI.f300465d = sa.B.j(userName);
        d0VarI.f300467f = b0.c(sa.C.u());
        d0VarI.c(i16, 0);
        List listK = d0VarI.a().k(i0VarF, sa.class);
        m2.j("MicroMsg.SnsStarSnsInfoStorage", "getStarSnsInfoByLimit >> " + userName + ", " + i16 + ", " + ((ArrayList) listK).size(), null);
        ArrayList arrayList = new ArrayList();
        Iterator it = listK.iterator();
        while (it.hasNext()) {
            SnsInfo snsInfoN = f206849a.n((sa) it.next());
            o.d(snsInfoN);
            arrayList.add(snsInfoN);
        }
        SnsMethodCalculate.markEndTimeMs("getStarSnsInfoByLimit", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage");
        return arrayList;
    }

    public final int j(SnsInfo info) {
        SnsMethodCalculate.markStartTimeMs("insetInfoToSnsInfoStorageReturnLocalId", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage");
        o.g(info, "info");
        if (!l4.ic().e4(info.field_snsId)) {
            int iF4 = l4.ic().F4(info);
            m2.j("MicroMsg.SnsStarSnsInfoStorage", "insetInfoToSnsInfoStorageReturnLocalId >> isNotExist " + x0.t0(info.field_snsId) + ' ' + iF4, null);
            SnsMethodCalculate.markEndTimeMs("insetInfoToSnsInfoStorageReturnLocalId", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage");
            return iF4;
        }
        m2.j("MicroMsg.SnsStarSnsInfoStorage", "insetInfoToSnsInfoStorageReturnLocalId >> isExist " + x0.t0(info.field_snsId), null);
        SnsInfo snsInfoE1 = l4.ic().e1(info.field_snsId);
        info.localid = snsInfoE1.localid;
        l4.ic().G4(info.field_snsId, info);
        int i16 = snsInfoE1.localid;
        SnsMethodCalculate.markEndTimeMs("insetInfoToSnsInfoStorageReturnLocalId", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage");
        return i16;
    }

    public final void k(SnsInfo snsInfo, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("replaceInfo", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage");
        o.g(snsInfo, "snsInfo");
        if (qy3.b.f340926a.c()) {
            sa saVarL = l(snsInfo);
            i0 i0VarF = f();
            lt4.i0 i0Var = sa.f252494y;
            i0Var.getClass();
            ContentValues contentValuesConvertTo = saVarL.convertTo();
            h0 h0VarI = sa.A.i(Long.valueOf(saVarL.field_snsId));
            if (i0Var instanceof v) {
                throw new IllegalArgumentException("Not support multi table delete");
            }
            int iF = new d1(i0Var.c(), contentValuesConvertTo, h0VarI.c(), h0VarI.e()).f(i0VarF);
            m2.j("MicroMsg.SnsStarSnsInfoStorage", "replaceInfo >> " + snsInfo.getSnsId() + ", " + iF, null);
            if (z16 && iF > 0) {
                SnsStarFeedOperateEvent snsStarFeedOperateEvent = new SnsStarFeedOperateEvent();
                String snsId = snsInfo.getSnsId();
                vw vwVar = snsStarFeedOperateEvent.f52181g;
                vwVar.f214412b = snsId;
                vwVar.f214411a = 2;
                vwVar.f214413c = snsInfo.getUserName();
                snsStarFeedOperateEvent.e();
            }
        }
        SnsMethodCalculate.markEndTimeMs("replaceInfo", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage");
    }

    public final sa l(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("snsInfoToSnsStarInfo", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage");
        o.g(snsInfo, "snsInfo");
        sa saVar = new sa();
        saVar.field_snsId = snsInfo.field_snsId;
        saVar.field_content = snsInfo.field_content;
        saVar.field_head = snsInfo.field_head;
        saVar.field_attrBuf = snsInfo.field_attrBuf;
        saVar.field_createTime = snsInfo.field_createTime;
        saVar.field_likeFlag = snsInfo.field_likeFlag;
        saVar.field_localFlag = snsInfo.field_localFlag;
        saVar.field_localPrivate = snsInfo.field_localPrivate;
        saVar.field_postBuf = snsInfo.field_postBuf;
        saVar.field_serverExtFlag = snsInfo.field_serverExtFlag;
        saVar.field_withTa = snsInfo.field_withTa;
        saVar.field_withTaHasOther = snsInfo.field_withTaHasOther;
        saVar.field_sourceType = snsInfo.field_sourceType;
        saVar.field_stringSeq = snsInfo.field_stringSeq;
        saVar.field_type = snsInfo.field_type;
        saVar.field_subType = snsInfo.field_subType;
        saVar.field_pravited = snsInfo.field_pravited;
        saVar.field_userName = snsInfo.field_userName;
        SnsMethodCalculate.markEndTimeMs("snsInfoToSnsStarInfo", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage");
        return saVar;
    }

    public final SnsInfo m(SnsObject snsObj, String userName, int i16) {
        com.tencent.mm.protobuf.g gVar;
        SnsMethodCalculate.markStartTimeMs("snsObjectToSnsInfo", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage");
        o.g(snsObj, "snsObj");
        o.g(userName, "userName");
        m2.j("MicroMsg.SnsStarSnsInfoStorage", "snsObjectToSnsInfo >> " + snsObj.Id + ", " + userName, null);
        SnsInfo snsInfoE1 = l4.ic().e1(snsObj.Id);
        if (snsInfoE1 == null) {
            snsInfoE1 = new SnsInfo();
        }
        nh5 nh5Var = snsObj.ObjectDesc;
        if (nh5Var == null || (gVar = nh5Var.f405660f) == null) {
            m2.e("MicroMsg.SnsStarSnsInfoStorage", "object desc is null", null);
            SnsMethodCalculate.markEndTimeMs("snsObjectToSnsInfo", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage");
            return null;
        }
        String str = new String(gVar.g(), wk5.c.f393260a);
        if (x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("snsObjectToSnsInfo", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage");
            return null;
        }
        if (!snsInfoE1.setContent(str)) {
            SnsMethodCalculate.markEndTimeMs("snsObjectToSnsInfo", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage");
            return null;
        }
        snsObj.ObjectOperations = s5.l(snsObj.ObjectOperations, snsInfoE1.field_attrBuf);
        boolean z16 = false;
        snsObj.ObjectDesc.d(new byte[0]);
        snsInfoE1.setUserName(snsObj.Username);
        snsInfoE1.setCreateTime(snsObj.CreateTime);
        snsInfoE1.setLikeFlag(snsObj.LikeFlag);
        snsInfoE1.setSnsId(snsObj.Id);
        snsInfoE1.setStringSeq(snsObj.Id);
        snsInfoE1.field_serverExtFlag = snsObj.ExtFlag;
        snsInfoE1.addSourceFlag(i16);
        try {
            if (!snsInfoE1.isAd()) {
                s5.a(snsInfoE1, snsObj);
            }
            snsInfoE1.setAttrBuf(snsObj.toByteArray());
            s5.m(snsInfoE1, snsObj);
        } catch (Exception e16) {
            m2.n("MicroMsg.SnsStarSnsInfoStorage", e16, "", new Object[0]);
        }
        TimeLineObject timeLine = snsInfoE1.getTimeLine();
        o.f(timeLine, "getTimeLine(...)");
        timeLine.UserName = snsObj.Username;
        int i17 = timeLine.Privated;
        snsInfoE1.setPravited(i17);
        m2.j("MicroMsg.SnsStarSnsInfoStorage", "ext flag %s  extflag %s", Long.valueOf(snsObj.Id), Integer.valueOf(snsObj.ExtFlag));
        int i18 = snsObj.ExtFlag;
        SnsMethodCalculate.markStartTimeMs("isBIDIRFRIEND", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
        boolean z17 = (i18 & 1) > 0;
        SnsMethodCalculate.markEndTimeMs("isBIDIRFRIEND", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
        if (z17) {
            snsInfoE1.setExtFlag();
        } else {
            snsInfoE1.unSetExtFlag();
        }
        if (snsObj.WeiShangFeedType != 0) {
            snsInfoE1.setWsFeedTypeFlag();
        } else {
            snsInfoE1.clearWsFeedTypeFlag();
        }
        if (s5.j(snsObj.ExtFlag)) {
            snsInfoE1.addSourceFlag(128);
            n2 n2VarX0 = l4.jd().x0(snsObj.Id);
            if (n2VarX0 != null && !x8.M0(n2VarX0.field_groupStrcut)) {
                sy5 sy5Var = new sy5();
                try {
                    sy5Var.parseFrom(n2VarX0.field_groupStrcut);
                    if (!x8.L0(sy5Var.f410291d)) {
                        z16 = true;
                    }
                } catch (Exception e17) {
                    m2.s("MicroMsg.SnsStarSnsInfoStorage", "parse SnsWsGroupStruct fail:%s", e17.getMessage());
                }
            }
            if (n2VarX0 == null || !z16) {
                snsInfoE1.cleanWsFoldFlag();
            } else {
                snsInfoE1.setWsFoldFlag();
            }
        } else {
            snsInfoE1.cleanWsFoldFlag();
        }
        if (i17 == 1 && i16 != 4 && i16 != 16) {
            m2.e("MicroMsg.SnsStarSnsInfoStorage", "svr error push me the private pic in timelnie or others", null);
            SnsMethodCalculate.markEndTimeMs("snsObjectToSnsInfo", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage");
            return null;
        }
        if (i17 == 1 || (!o.b(userName, snsObj.Username) && i16 == 4)) {
            snsInfoE1.setLocalPrivate();
        }
        snsInfoE1.setTimeLine(timeLine);
        snsInfoE1.setTypeFlag(timeLine.ContentObj.f408747e);
        snsInfoE1.setSubTypeFlag(timeLine.ContentObj.f408751i);
        if (qy1.d.g().c(new RCSnsCmtEmoticonAutoLoad()) == 1) {
            Iterator<mv5> it = snsObj.CommentUserList.iterator();
            while (it.hasNext()) {
                Iterator it5 = it.next().f405218u.iterator();
                while (it5.hasNext()) {
                    EmojiInfo emojiInfoB = s5.b((tv5) it5.next());
                    if (r4.f().c().X1(emojiInfoB.field_md5) == null) {
                        r4.f().c().insert(emojiInfoB);
                        up.h.f374649a.e(emojiInfoB, null);
                    }
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("snsObjectToSnsInfo", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage");
        return snsInfoE1;
    }

    public final SnsInfo n(sa saVar) {
        SnsMethodCalculate.markStartTimeMs("snsStarInfoToSnsInfo", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage");
        if (saVar == null) {
            SnsMethodCalculate.markEndTimeMs("snsStarInfoToSnsInfo", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage");
            return null;
        }
        SnsInfo snsInfo = new SnsInfo();
        snsInfo.field_snsId = saVar.field_snsId;
        snsInfo.field_content = saVar.field_content;
        snsInfo.field_head = saVar.field_head;
        snsInfo.field_attrBuf = saVar.field_attrBuf;
        snsInfo.field_createTime = saVar.field_createTime;
        snsInfo.field_likeFlag = saVar.field_likeFlag;
        snsInfo.field_localFlag = saVar.field_localFlag;
        snsInfo.field_localPrivate = saVar.field_localPrivate;
        snsInfo.field_postBuf = saVar.field_postBuf;
        snsInfo.field_serverExtFlag = saVar.field_serverExtFlag;
        snsInfo.field_withTa = saVar.field_withTa;
        snsInfo.field_withTaHasOther = saVar.field_withTaHasOther;
        snsInfo.field_sourceType = saVar.field_sourceType;
        snsInfo.field_stringSeq = saVar.field_stringSeq;
        snsInfo.field_type = saVar.field_type;
        snsInfo.field_subType = saVar.field_subType;
        snsInfo.field_pravited = saVar.field_pravited;
        snsInfo.field_userName = saVar.field_userName;
        snsInfo.localid = (int) saVar.systemRowid;
        SnsMethodCalculate.markEndTimeMs("snsStarInfoToSnsInfo", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage");
        return snsInfo;
    }

    public final void o(sa snsStarInfo, String userName) {
        SnsMethodCalculate.markStartTimeMs("updateOrInsetSnsStarInfo", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage");
        o.g(snsStarInfo, "snsStarInfo");
        o.g(userName, "userName");
        i0 i0VarF = f();
        lt4.i0 i0Var = sa.f252494y;
        i0Var.getClass();
        ContentValues contentValuesConvertTo = snsStarInfo.convertTo();
        i iVarD = sa.A.i(Long.valueOf(snsStarInfo.field_snsId)).d(sa.B.j(userName));
        if (i0Var instanceof v) {
            throw new IllegalArgumentException("Not support multi table delete");
        }
        int iF = new d1(i0Var.c(), contentValuesConvertTo, iVarD.c(), iVarD.e()).f(i0VarF);
        m2.j("MicroMsg.SnsStarSnsInfoStorage", "updateOrInsetSnsStarInfo >> " + iF + ' ' + snsStarInfo.field_snsId, null);
        if (iF <= 0) {
            m2.j("MicroMsg.SnsStarSnsInfoStorage", "data is no in db go to inset", null);
            m2.j("MicroMsg.SnsStarSnsInfoStorage", "insetSnsStarInfo >> " + sa.y0(snsStarInfo, false).a(i0VarF) + ' ' + snsStarInfo.field_snsId, null);
        }
        SnsMethodCalculate.markEndTimeMs("updateOrInsetSnsStarInfo", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage");
    }
}
