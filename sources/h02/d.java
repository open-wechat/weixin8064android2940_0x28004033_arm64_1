package h02;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gl.d4;
import gl.j3;
import ht4.i0;
import ht4.l0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import lt4.d0;
import lt4.h0;
import vz1.d2;
import vz1.l2;
import vz1.o1;
import vz1.p3;
import vz1.q3;
import vz1.r3;
import wq4.bm0;
import wq4.tl0;
import wq4.zk0;
import xu4.a0;
import zz1.p;

/* loaded from: classes10.dex */
public class d extends l0 implements r3 {

    /* renamed from: d, reason: collision with root package name */
    public final i0 f257223d;

    public d(i0 i0Var) {
        super(i0Var, d2.f387297y1, "FavItemInfo", null);
        this.f257223d = i0Var;
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: B4, reason: merged with bridge method [inline-methods] */
    public boolean insert(d2 d2Var) {
        if (m2.k()) {
            boolean z16 = x8.f182599a;
            c4.b(true);
            long j16 = d2Var.field_localId;
        }
        nh5.a.g(null, d2Var.field_localId > 0);
        bm0 bm0Var = d2Var.field_favProto.f410836d;
        if (bm0Var != null) {
            int i16 = bm0Var.f395703d;
            if (i16 <= 0) {
                m2.s("MicroMsg.Fav.FavItemInfoStorage", "insert::favid %d favlocalid %d type %d, sourceTypeError %d", Integer.valueOf(d2Var.field_id), Long.valueOf(d2Var.field_localId), Integer.valueOf(d2Var.field_type), Integer.valueOf(bm0Var.f395703d));
                bm0Var.g(1);
            } else {
                bm0Var.g(i16);
            }
        }
        o1.c(d2Var);
        boolean zInsertNotify = insertNotify(d2Var, false);
        if (zInsertNotify) {
            doNotify(d2Var.field_localId + "", 2, Long.valueOf(d2Var.field_localId));
        }
        return zInsertNotify;
    }

    @Override // vz1.r3
    public void F2(int i16, long j16) {
        m2.j("MicroMsg.Fav.FavItemInfoStorage", "setStatus status:%d localId:%d", Integer.valueOf(i16), Long.valueOf(j16));
        this.f257223d.i("FavItemInfo", "update FavItemInfo set itemStatus = " + i16 + " where localId = " + j16);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(j16);
        sb6.append("");
        doNotify(sb6.toString());
    }

    @Override // vz1.r3
    public long G(long j16, int i16, int i17) {
        String str;
        i0 i0Var = this.f257223d;
        if (i0Var == null) {
            m2.e("MicroMsg.Fav.FavItemInfoStorage", "getNextUpdateTime, but db is null, return", null);
            return 0L;
        }
        if (j16 == 0) {
            if (i17 != -1) {
                str = "select updateTime from FavItemInfo where itemStatus > 0 and type = " + i17;
            } else {
                str = "select updateTime from FavItemInfo where itemStatus > 0";
            }
            Cursor cursorJ = i0Var.j(str + " order by updateTime desc limit " + i16, null);
            if (cursorJ == null) {
                return 0L;
            }
            if (cursorJ.getCount() == 0) {
                cursorJ.close();
                return 0L;
            }
            cursorJ.moveToLast();
            long j17 = cursorJ.getLong(0);
            cursorJ.close();
            return j17;
        }
        String str2 = "select updateTime from FavItemInfo where updateTime < " + j16;
        if (i17 != -1) {
            str2 = str2 + " and type = " + i17;
        }
        Cursor cursorJ2 = i0Var.j((str2 + " and itemStatus > 0") + " order by updateTime desc limit " + i16, null);
        if (cursorJ2 != null && cursorJ2.getCount() > 0) {
            cursorJ2.moveToLast();
            j16 = cursorJ2.getLong(0);
        }
        if (cursorJ2 != null) {
            cursorJ2.close();
        }
        return j16;
    }

    @Override // vz1.r3
    public boolean G2(q3 q3Var) {
        i0 i0Var = this.f257223d;
        ((a0) i0Var).r().beginTransaction();
        try {
            m2.j("MicroMsg.Fav.FavItemInfoStorage", "begin transaction, thread id:" + Thread.currentThread().getId(), null);
            boolean zA = ((p) q3Var).a();
            if (zA) {
                m2.j("MicroMsg.Fav.FavItemInfoStorage", "run transaction successfully, thread id:" + Thread.currentThread().getId(), null);
                ((a0) i0Var).r().setTransactionSuccessful();
            } else {
                m2.e("MicroMsg.Fav.FavItemInfoStorage", "run transaction failed, thread id:" + Thread.currentThread().getId(), null);
            }
            return zA;
        } finally {
            ((a0) i0Var).r().endTransaction();
        }
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: H, reason: merged with bridge method [inline-methods] */
    public boolean update(d2 d2Var, String... strArr) {
        bm0 bm0Var = d2Var.field_favProto.f410836d;
        if (bm0Var != null) {
            int i16 = bm0Var.f395703d;
            if (i16 <= 0) {
                m2.s("MicroMsg.Fav.FavItemInfoStorage", "update::favid %d favlocalid %d type %d, sourceTypeError %d", Integer.valueOf(d2Var.field_id), Long.valueOf(d2Var.field_localId), Integer.valueOf(d2Var.field_type), Integer.valueOf(bm0Var.f395703d));
                bm0Var.g(1);
            } else {
                bm0Var.g(i16);
            }
        }
        o1.c(d2Var);
        boolean zUpdateNotify = super.updateNotify(d2Var, false, strArr);
        if (zUpdateNotify) {
            doNotify(d2Var.field_localId + "", 3, Long.valueOf(d2Var.field_localId));
        }
        c4.b(true);
        m2.j("MicroMsg.Fav.FavItemInfoStorage", "update favItem localId:%s favId:%s update time:%s xml:%s ret:%s", Long.valueOf(d2Var.field_localId), Integer.valueOf(d2Var.field_id), Long.valueOf(d2Var.field_updateTime), d2Var.field_xml, Boolean.valueOf(zUpdateNotify));
        return zUpdateNotify;
    }

    @Override // vz1.r3
    public List I6(int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorA = this.f257223d.a(("SELECT xml,edittime,ext,favProto,flag,fromUser,id,itemStatus,localId,localSeq,realChatName,sourceCreateTime,sourceId,sourceType,toUser,type,updateSeq,updateTime,tagProto,sessionId,datatotalsize,transferCtx,targetID,subType,rowid FROM FavItemInfo WHERE itemStatus > 0 AND (type = 8 OR type = 14 OR type = 18)") + " ORDER BY updateTime DESC LIMIT " + i16 + " , " + i17, null, 2);
        if (cursorA == null) {
            return arrayList;
        }
        while (cursorA.moveToNext()) {
            d2 d2Var = new d2();
            d2Var.convertFrom(cursorA);
            arrayList.add(d2Var);
        }
        cursorA.close();
        return arrayList;
    }

    @Override // vz1.r3
    public List L() {
        ArrayList arrayList = new ArrayList();
        Cursor cursorA = this.f257223d.a("select localId from FavItemInfo order by updateTime desc", null, 2);
        if (cursorA == null) {
            return arrayList;
        }
        if (cursorA.getCount() == 0) {
            cursorA.close();
            return arrayList;
        }
        while (cursorA.moveToNext()) {
            arrayList.add(Long.valueOf(cursorA.getLong(0)));
        }
        cursorA.close();
        return arrayList;
    }

    @Override // vz1.r3
    public List N() {
        ArrayList arrayList = null;
        Cursor cursorA = this.f257223d.a("select xml,edittime,ext,favProto,flag,fromUser,id,itemStatus,localId,localSeq,realChatName,sourceCreateTime,sourceId,sourceType,toUser,type,updateSeq,updateTime,tagProto,sessionId,datatotalsize,transferCtx,targetID,subType,rowid from FavItemInfo where flag =  -1 and itemStatus = 0 ", null, 2);
        if (cursorA == null) {
            return null;
        }
        if (cursorA.moveToFirst()) {
            ArrayList arrayList2 = new ArrayList();
            do {
                d2 d2Var = new d2();
                d2Var.convertFrom(cursorA);
                arrayList2.add(d2Var);
            } while (cursorA.moveToNext());
            arrayList = arrayList2;
        }
        cursorA.close();
        return arrayList;
    }

    @Override // vz1.r3
    public List N4(int i16, int i17, List list, Set set, p3 p3Var) {
        String str;
        if (i17 == 0) {
            return null;
        }
        if (set != null && set.contains(Integer.valueOf(i16))) {
            m2.s("MicroMsg.Fav.FavItemInfoStorage", "getFirstPageList::block set contains target type, error, do return null", null);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (i16 != -1) {
            str = "select xml,edittime,ext,favProto,flag,fromUser,id,itemStatus,localId,localSeq,realChatName,sourceCreateTime,sourceId,sourceType,toUser,type,updateSeq,updateTime,tagProto,sessionId,datatotalsize,transferCtx,targetID,subType,rowid from FavItemInfo where itemStatus > 0 and type = " + i16;
        } else {
            str = "select xml,edittime,ext,favProto,flag,fromUser,id,itemStatus,localId,localSeq,realChatName,sourceCreateTime,sourceId,sourceType,toUser,type,updateSeq,updateTime,tagProto,sessionId,datatotalsize,transferCtx,targetID,subType,rowid from FavItemInfo where itemStatus > 0";
            if (set != null) {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    str = str + " and type != " + ((Integer) it.next()).intValue();
                }
            }
        }
        String str2 = str + " order by updateTime desc limit " + i17;
        m2.j("MicroMsg.Fav.FavItemInfoStorage", "[getFirstPageList] sql = " + str2, null);
        Cursor cursorA = this.f257223d.a(str2, null, 2);
        if (cursorA == null) {
            return arrayList;
        }
        while (cursorA.moveToNext()) {
            d2 d2Var = new d2();
            d2Var.convertFrom(cursorA);
            if (p3Var == null || !((l2) p3Var).c(d2Var)) {
                m2.s("MicroMsg.Fav.FavItemInfoStorage", "[getFirstPageList] id[%d] type[%d] match filter", Integer.valueOf(d2Var.field_id), Integer.valueOf(d2Var.field_type));
                arrayList.add(d2Var);
            } else {
                m2.s("MicroMsg.Fav.FavItemInfoStorage", "id[%d] type[%d] match filter", Integer.valueOf(d2Var.field_id), Integer.valueOf(d2Var.field_type));
            }
        }
        cursorA.close();
        return arrayList;
    }

    @Override // vz1.r3
    public void N9() {
        int i16;
        boolean z16;
        long j16;
        m2.j("MicroMsg.Fav.FavItemInfoStorage", "calDataBaseDataTotalLength", null);
        int[] iArr = vz1.a.f387280b;
        String strSubstring = "";
        int i17 = 0;
        String strSubstring2 = "";
        int i18 = 0;
        while (true) {
            i16 = 3;
            if (i18 >= 3) {
                break;
            }
            strSubstring2 = strSubstring2 + iArr[i18] + ",";
            i18++;
        }
        if (strSubstring2.endsWith(",")) {
            strSubstring2 = strSubstring2.substring(0, strSubstring2.length() - 1);
        }
        String str = "select xml,edittime,ext,favProto,flag,fromUser,id,itemStatus,localId,localSeq,realChatName,sourceCreateTime,sourceId,sourceType,toUser,type,updateSeq,updateTime,tagProto,sessionId,datatotalsize,transferCtx,targetID,subType,rowid from FavItemInfo where itemStatus in (" + strSubstring2 + ")";
        int[] iArr2 = vz1.a.f387279a;
        for (int i19 = 0; i19 < 7; i19++) {
            strSubstring = strSubstring + iArr2[i19] + ",";
        }
        if (strSubstring.endsWith(",")) {
            strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
        }
        String str2 = str + " and type in (" + strSubstring + ")";
        i0 i0Var = this.f257223d;
        Cursor cursorJ = i0Var.j(str2, null);
        if (cursorJ == null) {
            m2.e("MicroMsg.Fav.FavItemInfoStorage", "calDataBaseDataTotalLength cu = null", null);
            return;
        }
        if (cursorJ.getCount() == 0) {
            cursorJ.close();
            m2.j("MicroMsg.Fav.FavItemInfoStorage", "calDataBaseDataTotalLength cu.getCount() = 0", null);
            return;
        }
        m2.j("MicroMsg.Fav.FavItemInfoStorage", "calDataBaseDataTotalLength cu.getCount() = " + cursorJ.getCount(), null);
        long jB = i0Var instanceof a0 ? ((a0) i0Var).b(Thread.currentThread().getId()) : 0L;
        while (cursorJ.moveToNext()) {
            d2 d2Var = new d2();
            d2Var.convertFrom(cursorJ);
            int i26 = d2Var.field_itemStatus;
            int i27 = i17;
            while (true) {
                if (i27 >= i16) {
                    z16 = false;
                    break;
                } else {
                    if (iArr[i27] == i26) {
                        z16 = true;
                        break;
                    }
                    i27++;
                }
            }
            if (z16) {
                tl0 tl0Var = d2Var.field_favProto;
                if (tl0Var != null) {
                    Iterator it = tl0Var.f410838f.iterator();
                    long j17 = 0;
                    while (it.hasNext()) {
                        j17 += ((zk0) it.next()).R;
                    }
                    j16 = j17;
                } else {
                    j16 = 0;
                }
                d2Var.field_datatotalsize = j16;
                update(d2Var, d4.COL_LOCALID);
            }
            i17 = 0;
            i16 = 3;
        }
        if (i0Var instanceof a0) {
            ((a0) i0Var).h(jB);
        }
        cursorJ.close();
        m2.j("MicroMsg.Fav.FavItemInfoStorage", "calDataBaseDataTotalLength end", null);
    }

    @Override // vz1.r3
    public List O(int i16) {
        lt4.i0 i0Var = j3.E;
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        LinkedList linkedList3 = new LinkedList();
        h0 h0VarI = j3.F.i(1);
        d0 d0VarG = j3.E.g(linkedList);
        d0VarG.f300465d = h0VarI;
        d0VarG.d(linkedList2);
        d0VarG.b(linkedList3);
        d0VarG.c(i16, 0);
        return d0VarG.a().k(this.f257223d, d2.class);
    }

    @Override // vz1.r3
    public boolean V5(d2 d2Var, String... strArr) {
        bm0 bm0Var = d2Var.field_favProto.f410836d;
        if (bm0Var != null) {
            int i16 = bm0Var.f395703d;
            if (i16 <= 0) {
                m2.s("MicroMsg.Fav.FavItemInfoStorage", "update::favid %d favlocalid %d type %d, sourceTypeError %d", Integer.valueOf(d2Var.field_id), Long.valueOf(d2Var.field_localId), Integer.valueOf(d2Var.field_type), Integer.valueOf(bm0Var.f395703d));
                bm0Var.g(1);
            } else {
                bm0Var.g(i16);
            }
        }
        return super.updateNotify(d2Var, false, strArr);
    }

    @Override // vz1.r3
    public i0 Y0() {
        return this.f257223d;
    }

    @Override // vz1.r3
    public List Y2() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        int[] iArr = vz1.a.f387280b;
        String strSubstring = "";
        String strSubstring2 = "";
        for (int i16 = 0; i16 < 3; i16++) {
            strSubstring2 = strSubstring2 + iArr[i16] + ",";
        }
        if (strSubstring2.endsWith(",")) {
            strSubstring2 = strSubstring2.substring(0, strSubstring2.length() - 1);
        }
        String str = ("select localId from FavItemInfo where  itemStatus in (" + strSubstring2 + ")") + " and datatotalsize > 0 ";
        int[] iArr2 = vz1.a.f387279a;
        for (int i17 = 0; i17 < 7; i17++) {
            strSubstring = strSubstring + iArr2[i17] + ",";
        }
        if (strSubstring.endsWith(",")) {
            strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
        }
        Cursor cursorJ = this.f257223d.j((str + " and type in (" + strSubstring + ")") + " order by datatotalsize desc", null);
        if (cursorJ == null) {
            return arrayList;
        }
        if (cursorJ.getCount() == 0) {
            cursorJ.close();
            return arrayList;
        }
        while (cursorJ.moveToNext()) {
            arrayList.add(Long.valueOf(cursorJ.getLong(0)));
        }
        cursorJ.close();
        m2.j("MicroMsg.Fav.FavItemInfoStorage", "getCleanList cu.getCount() = %d,used %dms", Integer.valueOf(arrayList.size()), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        return arrayList;
    }

    @Override // vz1.r3
    public boolean Z0(long j16, int i16, List list, Set set, p3 p3Var) {
        if (set != null && set.contains(Integer.valueOf(i16))) {
            m2.s("MicroMsg.Fav.FavItemInfoStorage", "hasShowAllValidItem::block set contains target type, error, do return true", null);
            return true;
        }
        String str = "select count(updateTime) from FavItemInfo where updateTime < " + j16;
        if (i16 != -1) {
            str = str + " and type = " + i16;
        } else if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                str = str + " and type != " + ((Integer) it.next()).intValue();
            }
        }
        Cursor cursorA = this.f257223d.a(str + " and itemStatus > 0", null, 2);
        if (cursorA == null) {
            return true;
        }
        cursorA.moveToFirst();
        if (cursorA.getInt(0) == 0) {
            cursorA.close();
            return true;
        }
        cursorA.close();
        return false;
    }

    @Override // vz1.r3
    public ArrayList Z7(List list, List list2, Set set, p3 p3Var, boolean z16) {
        ArrayList arrayList = null;
        if (list != null && list.size() != 0 && list.size() <= 20) {
            StringBuffer stringBuffer = new StringBuffer("select xml,edittime,ext,favProto,flag,fromUser,id,itemStatus,localId,localSeq,realChatName,sourceCreateTime,sourceId,sourceType,toUser,type,updateSeq,updateTime,tagProto,sessionId,datatotalsize,transferCtx,targetID,subType,rowid from FavItemInfo where ");
            if (set != null && set.size() > 0) {
                stringBuffer.append("( 1=1");
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    stringBuffer.append(" and type != ");
                    stringBuffer.append(num);
                }
                stringBuffer.append(") and ");
            }
            int size = list.size();
            for (int i16 = 0; i16 < size; i16++) {
                if (i16 == 0) {
                    stringBuffer.append("( ");
                }
                if (i16 == size - 1) {
                    stringBuffer.append("localId = ");
                    stringBuffer.append(list.get(i16));
                    stringBuffer.append(" )");
                } else {
                    stringBuffer.append("localId = ");
                    stringBuffer.append(list.get(i16));
                    stringBuffer.append(" or ");
                }
            }
            if (z16) {
                stringBuffer.append("order by case FavItemInfo.localId ");
                for (int i17 = 0; i17 < list.size(); i17++) {
                    stringBuffer.append(" when '");
                    stringBuffer.append(list.get(i17));
                    stringBuffer.append("' then ");
                    stringBuffer.append(i17);
                }
                stringBuffer.append(" end");
            } else {
                stringBuffer.append(" order by updateTime desc");
            }
            Cursor cursorA = this.f257223d.a(stringBuffer.toString(), null, 2);
            if (cursorA == null) {
                return null;
            }
            if (cursorA.moveToFirst()) {
                ArrayList arrayList2 = new ArrayList();
                do {
                    d2 d2Var = (list2 == null || list2.isEmpty()) ? new d2() : (d2) list2.remove(0);
                    try {
                        d2Var.convertFrom(cursorA);
                        if (p3Var == null || !((l2) p3Var).c(d2Var)) {
                            arrayList2.add(d2Var);
                        } else {
                            m2.s("MicroMsg.Fav.FavItemInfoStorage", "id[%d] type[%d] match filter", Integer.valueOf(d2Var.field_id), Integer.valueOf(d2Var.field_type));
                        }
                    } catch (Throwable th6) {
                        m2.n("MicroMsg.Fav.FavItemInfoStorage", th6, "convertfrom err", new Object[0]);
                    }
                } while (cursorA.moveToNext());
                arrayList = arrayList2;
            }
            cursorA.close();
        }
        return arrayList;
    }

    @Override // vz1.r3
    public void c1(j3 j3Var) {
        m2.j("MicroMsg.Fav.FavItemInfoStorage", "deleteItem itemLocalId:%s itemFavId:%s", Long.valueOf(j3Var.field_localId), Integer.valueOf(j3Var.field_id));
        this.f257223d.i("FavItemInfo", "delete from FavItemInfo where localId = " + j3Var.field_localId);
        doNotify(j3Var.field_localId + "", 5, Long.valueOf(j3Var.field_localId));
    }

    @Override // vz1.r3
    public long f0(long j16, int i16, int i17) {
        String str;
        i0 i0Var = this.f257223d;
        if (i0Var == null) {
            m2.e("MicroMsg.Fav.FavItemInfoStorage", "getMinBatchGetUpdateTime, but db is null, return", null);
            return 0L;
        }
        if (j16 == 0) {
            if (i17 != -1) {
                str = "select updateTime from (select * from FavItemInfo where type = " + i17;
            } else {
                str = "select updateTime from (select * from FavItemInfo";
            }
            Cursor cursorJ = i0Var.j((str + " order by updateTime desc limit " + i16) + ") where updateSeq > localSeq", null);
            if (cursorJ == null) {
                return 0L;
            }
            if (cursorJ.getCount() == 0) {
                cursorJ.close();
                return 0L;
            }
            cursorJ.moveToLast();
            long j17 = cursorJ.getLong(0);
            cursorJ.close();
            return j17;
        }
        String str2 = "select updateTime from (select * from FavItemInfo where updateTime < " + j16;
        if (i17 != -1) {
            str2 = str2 + " and type = " + i17;
        }
        Cursor cursorJ2 = i0Var.j((str2 + " order by updateTime desc ") + ") where updateSeq > localSeq", null);
        if (cursorJ2 == null) {
            return 0L;
        }
        if (cursorJ2.getCount() == 0) {
            cursorJ2.close();
            return 0L;
        }
        cursorJ2.moveToLast();
        long j18 = cursorJ2.getLong(0);
        cursorJ2.close();
        return j18;
    }

    @Override // vz1.r3
    public List j9() {
        ArrayList arrayList = null;
        Cursor cursorA = this.f257223d.a("select xml,edittime,ext,favProto,flag,fromUser,id,itemStatus,localId,localSeq,realChatName,sourceCreateTime,sourceId,sourceType,toUser,type,updateSeq,updateTime,tagProto,sessionId,datatotalsize,transferCtx,targetID,subType,rowid from FavItemInfo where itemStatus=17", null, 2);
        if (cursorA == null) {
            return null;
        }
        if (cursorA.moveToFirst()) {
            ArrayList arrayList2 = new ArrayList();
            do {
                d2 d2Var = new d2();
                d2Var.convertFrom(cursorA);
                arrayList2.add(d2Var);
            } while (cursorA.moveToNext());
            arrayList = arrayList2;
        }
        cursorA.close();
        return arrayList;
    }

    @Override // vz1.r3
    public boolean l1(long j16, int i16) {
        String str = "select count(updateTime) from FavItemInfo where updateTime < " + j16;
        if (i16 != -1) {
            str = str + " and type = " + i16;
        }
        Cursor cursorA = this.f257223d.a(str, null, 2);
        if (cursorA == null) {
            return true;
        }
        cursorA.moveToFirst();
        if (cursorA.getInt(0) == 0) {
            cursorA.close();
            return true;
        }
        cursorA.close();
        return false;
    }

    @Override // vz1.r3
    public List l5(long j16, int i16, List list, Set set, p3 p3Var) {
        if (set != null && set.contains(Integer.valueOf(i16))) {
            m2.s("MicroMsg.Fav.FavItemInfoStorage", "getList::block set contains target type, error, do return null", null);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        String str = "select xml,edittime,ext,favProto,flag,fromUser,id,itemStatus,localId,localSeq,realChatName,sourceCreateTime,sourceId,sourceType,toUser,type,updateSeq,updateTime,tagProto,sessionId,datatotalsize,transferCtx,targetID,subType,rowid from FavItemInfo where updateTime >= " + j16;
        if (i16 != -1) {
            str = str + " and type = " + i16;
        } else if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                str = str + " and type != " + ((Integer) it.next()).intValue();
            }
        }
        String str2 = (str + " and itemStatus > 0") + " order by updateTime desc";
        m2.j("MicroMsg.Fav.FavItemInfoStorage", "[getList] sql = " + str2 + ", updateTime = " + j16, null);
        Cursor cursorA = this.f257223d.a(str2, null, 2);
        if (cursorA == null) {
            return arrayList;
        }
        while (cursorA.moveToNext()) {
            d2 d2Var = new d2();
            try {
                d2Var.convertFrom(cursorA);
            } catch (Exception unused) {
                m2.e("MicroMsg.Fav.FavItemInfoStorage", "fav getlist convertfrom (cu) error,continue", null);
            }
            if (p3Var == null || !((l2) p3Var).c(d2Var)) {
                arrayList.add(d2Var);
            }
        }
        cursorA.close();
        return arrayList;
    }

    @Override // vz1.r3
    public LinkedList m9(long j16, int i16) {
        LinkedList linkedList = new LinkedList();
        String str = "select id from FavItemInfo where updateTime >= " + j16;
        if (i16 != -1) {
            str = str + " and type = " + i16;
        }
        Cursor cursorA = this.f257223d.a((str + " and updateSeq > localSeq") + " order by updateTime desc", null, 2);
        if (cursorA == null) {
            return linkedList;
        }
        while (cursorA.moveToNext()) {
            linkedList.add(Integer.valueOf(cursorA.getInt(0)));
        }
        cursorA.close();
        return linkedList;
    }

    @Override // vz1.r3
    public List n2() {
        ArrayList arrayList = null;
        Cursor cursorA = this.f257223d.a("select xml,edittime,ext,favProto,flag,fromUser,id,itemStatus,localId,localSeq,realChatName,sourceCreateTime,sourceId,sourceType,toUser,type,updateSeq,updateTime,tagProto,sessionId,datatotalsize,transferCtx,targetID,subType,rowid from FavItemInfo where itemStatus=3 or itemStatus=6 or itemStatus=11 or itemStatus=14 or itemStatus=16 or itemStatus=18", null, 2);
        if (cursorA == null) {
            return null;
        }
        if (cursorA.moveToFirst()) {
            ArrayList arrayList2 = new ArrayList();
            do {
                d2 d2Var = new d2();
                d2Var.convertFrom(cursorA);
                arrayList2.add(d2Var);
            } while (cursorA.moveToNext());
            arrayList = arrayList2;
        }
        cursorA.close();
        return arrayList;
    }

    @Override // vz1.r3
    public int t9(int i16) {
        try {
            Cursor cursorA = this.f257223d.a("select count(*) from FavItemInfo where id>" + i16, null, 2);
            if (cursorA == null) {
                return -1;
            }
            if (cursorA.getCount() == 0) {
                cursorA.close();
                return -1;
            }
            cursorA.moveToNext();
            int i17 = cursorA.getInt(0);
            cursorA.close();
            return i17;
        } catch (Throwable th6) {
            m2.s("MicroMsg.Fav.FavItemInfoStorage", "getFavHomePosition failed with throwable: " + th6.getMessage(), null);
            return -1;
        }
    }

    @Override // vz1.r3
    public List u7() {
        ArrayList arrayList = null;
        Cursor cursorA = this.f257223d.a("select xml,edittime,ext,favProto,flag,fromUser,id,itemStatus,localId,localSeq,realChatName,sourceCreateTime,sourceId,sourceType,toUser,type,updateSeq,updateTime,tagProto,sessionId,datatotalsize,transferCtx,targetID,subType,rowid from FavItemInfo where (itemStatus=9 or itemStatus=12)", null, 2);
        if (cursorA == null) {
            return null;
        }
        if (cursorA.moveToFirst()) {
            ArrayList arrayList2 = new ArrayList();
            do {
                d2 d2Var = new d2();
                d2Var.convertFrom(cursorA);
                arrayList2.add(d2Var);
            } while (cursorA.moveToNext());
            arrayList = arrayList2;
        }
        cursorA.close();
        return arrayList;
    }

    @Override // vz1.r3
    public d2 v(long j16) {
        i0 i0Var = this.f257223d;
        if (i0Var == null) {
            m2.e("MicroMsg.Fav.FavItemInfoStorage", "getBtLocalId, but db is null, return", null);
            return null;
        }
        Cursor cursorK = i0Var.k("FavItemInfo", null, "localId=?", new String[]{"" + j16}, null, null, null, 2);
        if (!cursorK.moveToFirst()) {
            m2.s("MicroMsg.Fav.FavItemInfoStorage", "klem getByLocalId:%d, no data", Long.valueOf(j16));
            cursorK.close();
            return null;
        }
        d2 d2Var = new d2();
        try {
            d2Var.convertFrom(cursorK);
            cursorK.close();
            return d2Var;
        } catch (Exception unused) {
            m2.e("MicroMsg.Fav.FavItemInfoStorage", "getByLocalId convertFrom(cu) cause IlleagalStateException, return null", null);
            cursorK.close();
            return null;
        }
    }

    @Override // vz1.r3
    public d2 w6(String str) {
        Cursor cursorK = this.f257223d.k("FavItemInfo", null, "sourceId=?", new String[]{"" + str}, null, null, null, 2);
        if (!cursorK.moveToFirst()) {
            m2.s("MicroMsg.Fav.FavItemInfoStorage", "klem getBySourceId:%s, no data", str);
            cursorK.close();
            return null;
        }
        d2 d2Var = new d2();
        d2Var.convertFrom(cursorK);
        cursorK.close();
        return d2Var;
    }

    @Override // vz1.r3
    public Long x3() {
        new ArrayList();
        Cursor cursorA = this.f257223d.a("select localId from FavItemInfo order by localId desc limit 1", null, 2);
        if (cursorA == null || cursorA.getCount() == 0) {
            return Long.valueOf(System.currentTimeMillis());
        }
        cursorA.moveToNext();
        Long lValueOf = Long.valueOf(cursorA.getLong(0));
        cursorA.close();
        return lValueOf;
    }

    @Override // vz1.r3
    public d2 z7(long j16) {
        Cursor cursorJ = this.f257223d.j("Select * from FavItemInfo where id = " + j16, null);
        if (cursorJ.getCount() == 0) {
            m2.s("MicroMsg.Fav.FavItemInfoStorage", "klem getByFavId:%d, no data", Long.valueOf(j16));
            cursorJ.close();
            return null;
        }
        d2 d2Var = new d2();
        cursorJ.moveToFirst();
        try {
            d2Var.convertFrom(cursorJ);
            cursorJ.close();
            return d2Var;
        } catch (Exception e16) {
            m2.n("MicroMsg.Fav.FavItemInfoStorage", e16, "", new Object[0]);
            m2.e("MicroMsg.Fav.FavItemInfoStorage", "getByFavId(%d),info.convertFrom error", Long.valueOf(j16));
            cursorJ.close();
            return null;
        }
    }
}
