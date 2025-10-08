package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import wq4.g04;
import wq4.k14;
import wq4.nv0;
import wq4.oh2;
import wq4.v04;

/* loaded from: classes4.dex */
public class d4 extends ht4.f0 {
    public static final lt4.a CLIPLIST;
    public static final String COL_CLIPLIST = "clipList";
    public static final String COL_CREATETIME = "createTime";
    public static final String COL_CUSTOMDATA = "customData";
    public static final String COL_FINDEROBJECT = "finderObject";
    public static final String COL_HALFMEDIAEXTLIST = "halfMediaExtList";
    public static final String COL_ID = "id";
    public static final String COL_LOCALFLAG = "localFlag";
    public static final String COL_LOCALID = "localId";
    public static final String COL_LONGVIDEOMEDIAEXTLIST = "longVideoMediaExtList";
    public static final String COL_MEDIAEXTLIST = "mediaExtList";
    public static final String COL_POSTEXTRADATA = "postExtraData";
    public static final String COL_POSTINFO = "postinfo";
    public static final String COL_REPORTOBJECT = "reportObject";
    public static final String COL_SOURCEFLAG = "sourceFlag";
    public static final String COL_UPDATETIME = "updateTime";
    public static final String COL_USERNAME = "username";
    public static final String COL_WATERMARKFLAG = "watermarkFlag";
    public static final lt4.a CREATETIME;
    public static final lt4.a CUSTOMDATA;
    public static final ht4.e0 DB_INFO;
    public static final lt4.a FINDEROBJECT;
    public static final lt4.a HALFMEDIAEXTLIST;
    public static final lt4.a ID;
    public static final String[] INDEX_CREATE;
    public static final lt4.a LOCALFLAG;
    public static final lt4.a LOCALID;
    public static final lt4.a LONGVIDEOMEDIAEXTLIST;
    public static final lt4.a MEDIAEXTLIST;
    public static final kt4.e OBSERVER_OWNER;
    public static final lt4.a POSTEXTRADATA;
    public static final lt4.a POSTINFO;
    public static final lt4.a REPORTOBJECT;
    public static final lt4.a ROWID;
    public static final lt4.a SOURCEFLAG;
    public static final lt4.i0 TABLE;
    public static final String TABLE_NAME = "FinderFeedItem";
    private static final String TAG_ = "MicroMsg.SDK.BaseFinderFeedItem";
    public static final lt4.a UPDATETIME;
    public static final lt4.a USERNAME;
    public static final lt4.a WATERMARKFLAG;
    private static final int clipList_HASHCODE;
    private static final int createTime_HASHCODE;
    private static final int customData_HASHCODE;
    private static final int finderObject_HASHCODE;
    private static final int halfMediaExtList_HASHCODE;
    private static final int id_HASHCODE;
    private static final int localFlag_HASHCODE;
    private static final int localId_HASHCODE;
    private static final int longVideoMediaExtList_HASHCODE;
    private static final int mediaExtList_HASHCODE;
    private static final int postExtraData_HASHCODE;
    private static final int postinfo_HASHCODE;
    private static final int reportObject_HASHCODE;
    private static final int rowid_HASHCODE;
    private static final int sourceFlag_HASHCODE;
    private static final int updateTime_HASHCODE;
    private static final int username_HASHCODE;
    private static final int watermarkFlag_HASHCODE;
    public g04 field_clipList;
    public long field_createTime;
    public nv0 field_customData;
    public FinderObject field_finderObject;
    public k14 field_halfMediaExtList;
    public long field_id;
    public int field_localFlag;
    public long field_localId;
    public k14 field_longVideoMediaExtList;
    public k14 field_mediaExtList;
    public oh2 field_postExtraData;
    public v04 field_postinfo;
    public FinderFeedReportObject field_reportObject;
    public int field_sourceFlag;
    public long field_updateTime;
    public String field_username;
    public int field_watermarkFlag;
    private boolean __hadSetlocalId = true;
    private boolean __hadSetid = true;
    private boolean __hadSetcreateTime = true;
    private boolean __hadSetusername = true;
    private boolean __hadSetsourceFlag = true;
    private boolean __hadSetupdateTime = true;
    private boolean __hadSetfinderObject = true;
    private boolean __hadSetlocalFlag = true;
    private boolean __hadSetpostinfo = true;
    private boolean __hadSetmediaExtList = true;
    private boolean __hadSetreportObject = true;
    private boolean __hadSetpostExtraData = true;
    private boolean __hadSetcustomData = true;
    private boolean __hadSetlongVideoMediaExtList = true;
    private boolean __hadSethalfMediaExtList = true;
    private boolean __hadSetclipList = true;
    private boolean __hadSetwatermarkFlag = true;

    static {
        lt4.i0 i0Var = new lt4.i0(TABLE_NAME);
        TABLE = i0Var;
        String str = i0Var.f300486a;
        ROWID = new lt4.a("rowid", "long", str, "");
        LOCALID = new lt4.a(COL_LOCALID, "long", str, "");
        ID = new lt4.a(COL_ID, "long", str, "");
        CREATETIME = new lt4.a("createTime", "long", str, "");
        USERNAME = new lt4.a(COL_USERNAME, "string", str, "");
        SOURCEFLAG = new lt4.a(COL_SOURCEFLAG, "int", str, "");
        UPDATETIME = new lt4.a(COL_UPDATETIME, "long", str, "");
        FINDEROBJECT = new lt4.a(COL_FINDEROBJECT, TPReportKeys.Common.COMMON_PROTO, str, "com.tencent.mm.protocal.protobuf.FinderObject");
        LOCALFLAG = new lt4.a("localFlag", "int", str, "");
        POSTINFO = new lt4.a(COL_POSTINFO, TPReportKeys.Common.COMMON_PROTO, str, "com.tencent.mm.protocal.protobuf.LocalFinderPostInfo");
        MEDIAEXTLIST = new lt4.a(COL_MEDIAEXTLIST, TPReportKeys.Common.COMMON_PROTO, str, "com.tencent.mm.protocal.protobuf.LocalMediaListExt");
        REPORTOBJECT = new lt4.a(COL_REPORTOBJECT, TPReportKeys.Common.COMMON_PROTO, str, "com.tencent.mm.protocal.protobuf.FinderFeedReportObject");
        POSTEXTRADATA = new lt4.a(COL_POSTEXTRADATA, TPReportKeys.Common.COMMON_PROTO, str, "com.tencent.mm.protocal.protobuf.FinderPostExtra");
        CUSTOMDATA = new lt4.a(COL_CUSTOMDATA, TPReportKeys.Common.COMMON_PROTO, str, "com.tencent.mm.protocal.protobuf.FinderCustomFeedData");
        LONGVIDEOMEDIAEXTLIST = new lt4.a(COL_LONGVIDEOMEDIAEXTLIST, TPReportKeys.Common.COMMON_PROTO, str, "com.tencent.mm.protocal.protobuf.LocalMediaListExt");
        HALFMEDIAEXTLIST = new lt4.a(COL_HALFMEDIAEXTLIST, TPReportKeys.Common.COMMON_PROTO, str, "com.tencent.mm.protocal.protobuf.LocalMediaListExt");
        CLIPLIST = new lt4.a(COL_CLIPLIST, TPReportKeys.Common.COMMON_PROTO, str, "com.tencent.mm.protocal.protobuf.LocalClipListExt");
        WATERMARKFLAG = new lt4.a(COL_WATERMARKFLAG, "int", str, "");
        INDEX_CREATE = new String[]{"CREATE INDEX IF NOT EXISTS FinderFeedItem_local_index ON FinderFeedItem(localId)", "CREATE INDEX IF NOT EXISTS FinderFeedItem_Id ON FinderFeedItem(id)", "CREATE INDEX IF NOT EXISTS FinderFeedItem_create_time ON FinderFeedItem(createTime)", "CREATE INDEX IF NOT EXISTS FinderFeedItem__Local_Flag ON FinderFeedItem(localFlag)"};
        localId_HASHCODE = 338409958;
        id_HASHCODE = 3355;
        createTime_HASHCODE = 1369213417;
        username_HASHCODE = -265713450;
        sourceFlag_HASHCODE = -1111861721;
        updateTime_HASHCODE = -295931082;
        finderObject_HASHCODE = 463590149;
        localFlag_HASHCODE = -1205623433;
        postinfo_HASHCODE = 757640526;
        mediaExtList_HASHCODE = -1286867493;
        reportObject_HASHCODE = 472001939;
        postExtraData_HASHCODE = -1414616294;
        customData_HASHCODE = -1582182725;
        longVideoMediaExtList_HASHCODE = 832388826;
        halfMediaExtList_HASHCODE = -1102948946;
        clipList_HASHCODE = 917544974;
        watermarkFlag_HASHCODE = -1225389584;
        rowid_HASHCODE = 108705909;
        DB_INFO = initAutoDBInfo(d4.class);
        OBSERVER_OWNER = new kt4.e();
    }

    public static final it4.a batchInsert(List<d4> list, boolean z16) {
        ArrayList arrayList = new ArrayList();
        for (d4 d4Var : list) {
            if (z16) {
                arrayList.add(new it4.c(d4Var, true, d4Var.createInsertEvent(), OBSERVER_OWNER, TAG_));
            } else {
                arrayList.add(new it4.c(d4Var, true, null, null, TAG_));
            }
        }
        return new it4.a(arrayList);
    }

    public static void createTable(ht4.i0 i0Var) {
        if (i0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e(TAG_, "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        linkedList.add("CREATE TABLE IF NOT EXISTS FinderFeedItem ( " + DB_INFO.f264829e + ");");
        for (String str : INDEX_CREATE) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j(TAG_, "createTableSql %s", str2);
            i0Var.i(TABLE_NAME, str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(DB_INFO, TABLE_NAME, i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j(TAG_, "updateTableSql %s", str3);
            i0Var.i(TABLE_NAME, str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j(TAG_, "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    public static final z3 cvBuilder() {
        return new z3();
    }

    public static final a4 delete() {
        return new a4();
    }

    public static ht4.e0 initAutoDBInfo(Class<?> cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[17];
        String[] strArr = new String[18];
        e0Var.f264827c = strArr;
        strArr[0] = COL_LOCALID;
        e0Var.f264828d.put(COL_LOCALID, "LONG PRIMARY KEY ");
        e0Var.f264826b = COL_LOCALID;
        e0Var.f264827c[1] = COL_ID;
        e0Var.f264828d.put(COL_ID, "LONG");
        e0Var.f264827c[2] = "createTime";
        e0Var.f264828d.put("createTime", "LONG");
        e0Var.f264827c[3] = COL_USERNAME;
        e0Var.f264828d.put(COL_USERNAME, "TEXT");
        e0Var.f264827c[4] = COL_SOURCEFLAG;
        e0Var.f264828d.put(COL_SOURCEFLAG, "INTEGER");
        e0Var.f264827c[5] = COL_UPDATETIME;
        e0Var.f264828d.put(COL_UPDATETIME, "LONG");
        e0Var.f264827c[6] = COL_FINDEROBJECT;
        e0Var.f264828d.put(COL_FINDEROBJECT, "BLOB");
        e0Var.f264827c[7] = "localFlag";
        e0Var.f264828d.put("localFlag", "INTEGER");
        e0Var.f264827c[8] = COL_POSTINFO;
        e0Var.f264828d.put(COL_POSTINFO, "BLOB");
        e0Var.f264827c[9] = COL_MEDIAEXTLIST;
        e0Var.f264828d.put(COL_MEDIAEXTLIST, "BLOB");
        e0Var.f264827c[10] = COL_REPORTOBJECT;
        e0Var.f264828d.put(COL_REPORTOBJECT, "BLOB");
        e0Var.f264827c[11] = COL_POSTEXTRADATA;
        e0Var.f264828d.put(COL_POSTEXTRADATA, "BLOB");
        e0Var.f264827c[12] = COL_CUSTOMDATA;
        e0Var.f264828d.put(COL_CUSTOMDATA, "BLOB");
        e0Var.f264827c[13] = COL_LONGVIDEOMEDIAEXTLIST;
        e0Var.f264828d.put(COL_LONGVIDEOMEDIAEXTLIST, "BLOB");
        e0Var.f264827c[14] = COL_HALFMEDIAEXTLIST;
        e0Var.f264828d.put(COL_HALFMEDIAEXTLIST, "BLOB");
        e0Var.f264827c[15] = COL_CLIPLIST;
        e0Var.f264828d.put(COL_CLIPLIST, "BLOB");
        e0Var.f264827c[16] = COL_WATERMARKFLAG;
        e0Var.f264828d.put(COL_WATERMARKFLAG, "INTEGER");
        e0Var.f264827c[17] = "rowid";
        e0Var.f264829e = " localId LONG PRIMARY KEY ,  id LONG,  createTime LONG,  username TEXT,  sourceFlag INTEGER,  updateTime LONG,  finderObject BLOB,  localFlag INTEGER,  postinfo BLOB,  mediaExtList BLOB,  reportObject BLOB,  postExtraData BLOB,  customData BLOB,  longVideoMediaExtList BLOB,  halfMediaExtList BLOB,  clipList BLOB,  watermarkFlag INTEGER";
        if (e0Var.f264826b == null) {
            e0Var.f264826b = "rowid";
        }
        return e0Var;
    }

    public static final it4.c insert(d4 d4Var, boolean z16) {
        return z16 ? new it4.c(d4Var, true, d4Var.createInsertEvent(), OBSERVER_OWNER, TAG_) : new it4.c(d4Var, true, null, null, TAG_);
    }

    public static final it4.c insertOrThrow(d4 d4Var, boolean z16) {
        return z16 ? new it4.c(d4Var, false, d4Var.createInsertEvent(), OBSERVER_OWNER, TAG_) : new it4.c(d4Var, false, null, null, TAG_);
    }

    public static final lt4.g0 isExistByLocalId(long j16) {
        lt4.i0 i0Var = TABLE;
        lt4.a aVar = LOCALID;
        lt4.d0 d0VarH = i0Var.h(aVar);
        d0VarH.f300465d = aVar.i(Long.valueOf(j16));
        d0VarH.f300464c = TAG_;
        d0VarH.c(1, 0);
        return d0VarH.a();
    }

    public static final void observe(androidx.lifecycle.y yVar, kt4.a aVar) {
        OBSERVER_OWNER.observe(yVar, aVar);
    }

    public static final void removeObserve(kt4.a aVar) {
        OBSERVER_OWNER.removeObserver(aVar);
    }

    public static final it4.d replace(d4 d4Var, boolean z16) {
        return z16 ? new it4.d(d4Var, d4Var.createReplaceEvent(), OBSERVER_OWNER, TAG_) : new it4.d(d4Var, null, null, TAG_);
    }

    public static final b4 select() {
        return new b4();
    }

    public static final lt4.g0 selectByCreateTime(long j16) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = CREATETIME.i(Long.valueOf(j16));
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final lt4.g0 selectByCreateTimeList(List<Long> list) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = CREATETIME.k(list);
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final lt4.g0 selectById(long j16) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = ID.i(Long.valueOf(j16));
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final lt4.g0 selectByIdList(List<Long> list) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = ID.k(list);
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final lt4.g0 selectByLocalFlag(int i16) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = LOCALFLAG.i(Integer.valueOf(i16));
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final lt4.g0 selectByLocalFlagList(List<Integer> list) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = LOCALFLAG.k(list);
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final lt4.g0 selectByLocalId(long j16) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = LOCALID.i(Long.valueOf(j16));
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final lt4.g0 selectByLocalIdList(List<Long> list) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = LOCALID.k(list);
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final lt4.g0 selectBySourceFlag(int i16) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = SOURCEFLAG.i(Integer.valueOf(i16));
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final lt4.g0 selectBySourceFlagList(List<Integer> list) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = SOURCEFLAG.k(list);
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final lt4.g0 selectByUpdateTime(long j16) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = UPDATETIME.i(Long.valueOf(j16));
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final lt4.g0 selectByUpdateTimeList(List<Long> list) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = UPDATETIME.k(list);
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final lt4.g0 selectByUsername(String str) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = USERNAME.j(str);
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final lt4.g0 selectByUsernameList(List<String> list) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = USERNAME.l(list);
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final lt4.g0 selectByWatermarkFlag(int i16) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = WATERMARKFLAG.i(Integer.valueOf(i16));
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final lt4.g0 selectByWatermarkFlagList(List<Integer> list) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = WATERMARKFLAG.k(list);
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final long selectCreateTimeByLocalId(ht4.i0 i0Var, long j16) {
        b4 b4VarSelect = select();
        ((LinkedList) b4VarSelect.f248449a).add(CREATETIME);
        b4VarSelect.f248450b = LOCALID.i(Long.valueOf(j16));
        d4 d4Var = (d4) b4VarSelect.a().o(i0Var, d4.class);
        if (d4Var != null) {
            return d4Var.field_createTime;
        }
        return 0L;
    }

    public static final lt4.g0 selectExistListByLocalId(List<Long> list) {
        lt4.i0 i0Var = TABLE;
        lt4.a aVar = LOCALID;
        lt4.d0 d0VarH = i0Var.h(aVar);
        d0VarH.f300465d = aVar.k(list);
        d0VarH.f300464c = TAG_;
        return d0VarH.a();
    }

    public static final long selectIdByLocalId(ht4.i0 i0Var, long j16) {
        b4 b4VarSelect = select();
        ((LinkedList) b4VarSelect.f248449a).add(ID);
        b4VarSelect.f248450b = LOCALID.i(Long.valueOf(j16));
        d4 d4Var = (d4) b4VarSelect.a().o(i0Var, d4.class);
        if (d4Var != null) {
            return d4Var.field_id;
        }
        return 0L;
    }

    public static final int selectLocalFlagByLocalId(ht4.i0 i0Var, long j16) {
        b4 b4VarSelect = select();
        ((LinkedList) b4VarSelect.f248449a).add(LOCALFLAG);
        b4VarSelect.f248450b = LOCALID.i(Long.valueOf(j16));
        d4 d4Var = (d4) b4VarSelect.a().o(i0Var, d4.class);
        if (d4Var != null) {
            return d4Var.field_localFlag;
        }
        return 0;
    }

    public static final int selectSourceFlagByLocalId(ht4.i0 i0Var, long j16) {
        b4 b4VarSelect = select();
        ((LinkedList) b4VarSelect.f248449a).add(SOURCEFLAG);
        b4VarSelect.f248450b = LOCALID.i(Long.valueOf(j16));
        d4 d4Var = (d4) b4VarSelect.a().o(i0Var, d4.class);
        if (d4Var != null) {
            return d4Var.field_sourceFlag;
        }
        return 0;
    }

    public static final long selectUpdateTimeByLocalId(ht4.i0 i0Var, long j16) {
        b4 b4VarSelect = select();
        ((LinkedList) b4VarSelect.f248449a).add(UPDATETIME);
        b4VarSelect.f248450b = LOCALID.i(Long.valueOf(j16));
        d4 d4Var = (d4) b4VarSelect.a().o(i0Var, d4.class);
        if (d4Var != null) {
            return d4Var.field_updateTime;
        }
        return 0L;
    }

    public static final String selectUsernameByLocalId(ht4.i0 i0Var, long j16) {
        b4 b4VarSelect = select();
        ((LinkedList) b4VarSelect.f248449a).add(USERNAME);
        b4VarSelect.f248450b = LOCALID.i(Long.valueOf(j16));
        d4 d4Var = (d4) b4VarSelect.a().o(i0Var, d4.class);
        if (d4Var != null) {
            return d4Var.field_username;
        }
        return null;
    }

    public static final int selectWatermarkFlagByLocalId(ht4.i0 i0Var, long j16) {
        b4 b4VarSelect = select();
        ((LinkedList) b4VarSelect.f248449a).add(WATERMARKFLAG);
        b4VarSelect.f248450b = LOCALID.i(Long.valueOf(j16));
        d4 d4Var = (d4) b4VarSelect.a().o(i0Var, d4.class);
        if (d4Var != null) {
            return d4Var.field_watermarkFlag;
        }
        return 0;
    }

    public static final c4 update() {
        return new c4();
    }

    public boolean compareContent(ht4.f0 f0Var) {
        if (f0Var == null || !(f0Var instanceof d4)) {
            return false;
        }
        d4 d4Var = (d4) f0Var;
        return oy0.f.a(Long.valueOf(this.field_localId), Long.valueOf(d4Var.field_localId)) && oy0.f.a(Long.valueOf(this.field_id), Long.valueOf(d4Var.field_id)) && oy0.f.a(Long.valueOf(this.field_createTime), Long.valueOf(d4Var.field_createTime)) && oy0.f.a(this.field_username, d4Var.field_username) && oy0.f.a(Integer.valueOf(this.field_sourceFlag), Integer.valueOf(d4Var.field_sourceFlag)) && oy0.f.a(Long.valueOf(this.field_updateTime), Long.valueOf(d4Var.field_updateTime)) && oy0.f.a(this.field_finderObject, d4Var.field_finderObject) && oy0.f.a(Integer.valueOf(this.field_localFlag), Integer.valueOf(d4Var.field_localFlag)) && oy0.f.a(this.field_postinfo, d4Var.field_postinfo) && oy0.f.a(this.field_mediaExtList, d4Var.field_mediaExtList) && oy0.f.a(this.field_reportObject, d4Var.field_reportObject) && oy0.f.a(this.field_postExtraData, d4Var.field_postExtraData) && oy0.f.a(this.field_customData, d4Var.field_customData) && oy0.f.a(this.field_longVideoMediaExtList, d4Var.field_longVideoMediaExtList) && oy0.f.a(this.field_halfMediaExtList, d4Var.field_halfMediaExtList) && oy0.f.a(this.field_clipList, d4Var.field_clipList) && oy0.f.a(Integer.valueOf(this.field_watermarkFlag), Integer.valueOf(d4Var.field_watermarkFlag));
    }

    @Override // ht4.f0
    public void convertFrom(Cursor cursor) {
        String[] columnNames = cursor.getColumnNames();
        if (columnNames == null) {
            return;
        }
        int length = columnNames.length;
        for (int i16 = 0; i16 < length; i16++) {
            int iHashCode = columnNames[i16].hashCode();
            if (localId_HASHCODE == iHashCode) {
                try {
                    this.field_localId = cursor.getLong(i16);
                    this.__hadSetlocalId = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n(TAG_, th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (id_HASHCODE == iHashCode) {
                try {
                    this.field_id = cursor.getLong(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n(TAG_, th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (createTime_HASHCODE == iHashCode) {
                try {
                    this.field_createTime = cursor.getLong(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n(TAG_, th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (username_HASHCODE == iHashCode) {
                try {
                    this.field_username = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n(TAG_, th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (sourceFlag_HASHCODE == iHashCode) {
                try {
                    this.field_sourceFlag = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n(TAG_, th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (updateTime_HASHCODE == iHashCode) {
                try {
                    this.field_updateTime = cursor.getLong(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n(TAG_, th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (finderObject_HASHCODE == iHashCode) {
                try {
                    byte[] blob = cursor.getBlob(i16);
                    if (blob != null && blob.length > 0) {
                        this.field_finderObject = (FinderObject) new FinderObject().parseFrom(blob);
                    }
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n(TAG_, th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (localFlag_HASHCODE == iHashCode) {
                try {
                    this.field_localFlag = cursor.getInt(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n(TAG_, th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (postinfo_HASHCODE == iHashCode) {
                try {
                    byte[] blob2 = cursor.getBlob(i16);
                    if (blob2 != null && blob2.length > 0) {
                        this.field_postinfo = (v04) new v04().parseFrom(blob2);
                    }
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n(TAG_, th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (mediaExtList_HASHCODE == iHashCode) {
                try {
                    byte[] blob3 = cursor.getBlob(i16);
                    if (blob3 != null && blob3.length > 0) {
                        this.field_mediaExtList = (k14) new k14().parseFrom(blob3);
                    }
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n(TAG_, th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (reportObject_HASHCODE == iHashCode) {
                try {
                    byte[] blob4 = cursor.getBlob(i16);
                    if (blob4 != null && blob4.length > 0) {
                        this.field_reportObject = (FinderFeedReportObject) new FinderFeedReportObject().parseFrom(blob4);
                    }
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n(TAG_, th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (postExtraData_HASHCODE == iHashCode) {
                try {
                    byte[] blob5 = cursor.getBlob(i16);
                    if (blob5 != null && blob5.length > 0) {
                        this.field_postExtraData = (oh2) new oh2().parseFrom(blob5);
                    }
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n(TAG_, th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (customData_HASHCODE == iHashCode) {
                try {
                    byte[] blob6 = cursor.getBlob(i16);
                    if (blob6 != null && blob6.length > 0) {
                        this.field_customData = (nv0) new nv0().parseFrom(blob6);
                    }
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n(TAG_, th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (longVideoMediaExtList_HASHCODE == iHashCode) {
                try {
                    byte[] blob7 = cursor.getBlob(i16);
                    if (blob7 != null && blob7.length > 0) {
                        this.field_longVideoMediaExtList = (k14) new k14().parseFrom(blob7);
                    }
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n(TAG_, th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (halfMediaExtList_HASHCODE == iHashCode) {
                try {
                    byte[] blob8 = cursor.getBlob(i16);
                    if (blob8 != null && blob8.length > 0) {
                        this.field_halfMediaExtList = (k14) new k14().parseFrom(blob8);
                    }
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n(TAG_, th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (clipList_HASHCODE == iHashCode) {
                try {
                    byte[] blob9 = cursor.getBlob(i16);
                    if (blob9 != null && blob9.length > 0) {
                        this.field_clipList = (g04) new g04().parseFrom(blob9);
                    }
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n(TAG_, th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (watermarkFlag_HASHCODE == iHashCode) {
                try {
                    this.field_watermarkFlag = cursor.getInt(i16);
                } catch (Throwable th22) {
                    com.tencent.mm.sdk.platformtools.m2.n(TAG_, th22, "convertFrom %s", columnNames[i16]);
                    String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (rowid_HASHCODE == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.__hadSetlocalId) {
            contentValues.put(COL_LOCALID, Long.valueOf(this.field_localId));
        }
        if (this.__hadSetid) {
            contentValues.put(COL_ID, Long.valueOf(this.field_id));
        }
        if (this.__hadSetcreateTime) {
            contentValues.put("createTime", Long.valueOf(this.field_createTime));
        }
        if (this.__hadSetusername) {
            contentValues.put(COL_USERNAME, this.field_username);
        }
        if (this.__hadSetsourceFlag) {
            contentValues.put(COL_SOURCEFLAG, Integer.valueOf(this.field_sourceFlag));
        }
        if (this.__hadSetupdateTime) {
            contentValues.put(COL_UPDATETIME, Long.valueOf(this.field_updateTime));
        }
        if (this.__hadSetfinderObject) {
            FinderObject finderObject = this.field_finderObject;
            if (finderObject != null) {
                try {
                    contentValues.put(COL_FINDEROBJECT, finderObject.toByteArray());
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.e(TAG_, e16.getMessage(), null);
                }
            } else {
                contentValues.put(COL_FINDEROBJECT, (byte[]) null);
            }
        }
        if (this.__hadSetlocalFlag) {
            contentValues.put("localFlag", Integer.valueOf(this.field_localFlag));
        }
        if (this.__hadSetpostinfo) {
            v04 v04Var = this.field_postinfo;
            if (v04Var != null) {
                try {
                    contentValues.put(COL_POSTINFO, v04Var.toByteArray());
                } catch (IOException e17) {
                    com.tencent.mm.sdk.platformtools.m2.e(TAG_, e17.getMessage(), null);
                }
            } else {
                contentValues.put(COL_POSTINFO, (byte[]) null);
            }
        }
        if (this.__hadSetmediaExtList) {
            k14 k14Var = this.field_mediaExtList;
            if (k14Var != null) {
                try {
                    contentValues.put(COL_MEDIAEXTLIST, k14Var.toByteArray());
                } catch (IOException e18) {
                    com.tencent.mm.sdk.platformtools.m2.e(TAG_, e18.getMessage(), null);
                }
            } else {
                contentValues.put(COL_MEDIAEXTLIST, (byte[]) null);
            }
        }
        if (this.__hadSetreportObject) {
            FinderFeedReportObject finderFeedReportObject = this.field_reportObject;
            if (finderFeedReportObject != null) {
                try {
                    contentValues.put(COL_REPORTOBJECT, finderFeedReportObject.toByteArray());
                } catch (IOException e19) {
                    com.tencent.mm.sdk.platformtools.m2.e(TAG_, e19.getMessage(), null);
                }
            } else {
                contentValues.put(COL_REPORTOBJECT, (byte[]) null);
            }
        }
        if (this.__hadSetpostExtraData) {
            oh2 oh2Var = this.field_postExtraData;
            if (oh2Var != null) {
                try {
                    contentValues.put(COL_POSTEXTRADATA, oh2Var.toByteArray());
                } catch (IOException e26) {
                    com.tencent.mm.sdk.platformtools.m2.e(TAG_, e26.getMessage(), null);
                }
            } else {
                contentValues.put(COL_POSTEXTRADATA, (byte[]) null);
            }
        }
        if (this.__hadSetcustomData) {
            nv0 nv0Var = this.field_customData;
            if (nv0Var != null) {
                try {
                    contentValues.put(COL_CUSTOMDATA, nv0Var.toByteArray());
                } catch (IOException e27) {
                    com.tencent.mm.sdk.platformtools.m2.e(TAG_, e27.getMessage(), null);
                }
            } else {
                contentValues.put(COL_CUSTOMDATA, (byte[]) null);
            }
        }
        if (this.__hadSetlongVideoMediaExtList) {
            k14 k14Var2 = this.field_longVideoMediaExtList;
            if (k14Var2 != null) {
                try {
                    contentValues.put(COL_LONGVIDEOMEDIAEXTLIST, k14Var2.toByteArray());
                } catch (IOException e28) {
                    com.tencent.mm.sdk.platformtools.m2.e(TAG_, e28.getMessage(), null);
                }
            } else {
                contentValues.put(COL_LONGVIDEOMEDIAEXTLIST, (byte[]) null);
            }
        }
        if (this.__hadSethalfMediaExtList) {
            k14 k14Var3 = this.field_halfMediaExtList;
            if (k14Var3 != null) {
                try {
                    contentValues.put(COL_HALFMEDIAEXTLIST, k14Var3.toByteArray());
                } catch (IOException e29) {
                    com.tencent.mm.sdk.platformtools.m2.e(TAG_, e29.getMessage(), null);
                }
            } else {
                contentValues.put(COL_HALFMEDIAEXTLIST, (byte[]) null);
            }
        }
        if (this.__hadSetclipList) {
            g04 g04Var = this.field_clipList;
            if (g04Var != null) {
                try {
                    contentValues.put(COL_CLIPLIST, g04Var.toByteArray());
                } catch (IOException e36) {
                    com.tencent.mm.sdk.platformtools.m2.e(TAG_, e36.getMessage(), null);
                }
            } else {
                contentValues.put(COL_CLIPLIST, (byte[]) null);
            }
        }
        if (this.__hadSetwatermarkFlag) {
            contentValues.put(COL_WATERMARKFLAG, Integer.valueOf(this.field_watermarkFlag));
        }
        long j16 = this.systemRowid;
        if (j16 > 0) {
            contentValues.put("rowid", Long.valueOf(j16));
        }
        return contentValues;
    }

    public kt4.c createDeleteEvent() {
        kt4.c cVar = new kt4.c(kt4.b.f294022e, String.valueOf(getPrimaryKeyValue()), TAG_);
        cVar.f294028d = this;
        return cVar;
    }

    public kt4.c createInsertEvent() {
        kt4.c cVar = new kt4.c(kt4.b.f294020c, String.valueOf(getPrimaryKeyValue()), TAG_);
        cVar.f294028d = this;
        return cVar;
    }

    @Override // ht4.f0
    public void createMyTable(ht4.i0 i0Var) {
        createTable(i0Var);
    }

    public kt4.c createReplaceEvent() {
        kt4.c cVar = new kt4.c(kt4.b.f294021d, String.valueOf(getPrimaryKeyValue()), TAG_);
        cVar.f294028d = this;
        return cVar;
    }

    public kt4.c createUpdateEvent() {
        kt4.c cVar = new kt4.c(kt4.b.f294021d, String.valueOf(getPrimaryKeyValue()), TAG_);
        cVar.f294028d = this;
        return cVar;
    }

    public int deleteFromDB(ht4.i0 i0Var, boolean z16) {
        return delete(this, z16).a(i0Var);
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return DB_INFO;
    }

    public String[] getIndexCreateSQL() {
        return INDEX_CREATE;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return OBSERVER_OWNER;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.field_localId);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return TABLE;
    }

    @Override // ht4.f0
    public String getTableName() {
        return TABLE.f300486a;
    }

    public long insertOrThrowToDB(ht4.i0 i0Var, boolean z16) {
        return insertOrThrow(this, z16).a(i0Var);
    }

    public long insertToDB(ht4.i0 i0Var, boolean z16) {
        return insert(this, z16).a(i0Var);
    }

    public boolean isExistByLocalIdInDB(ht4.i0 i0Var) {
        return isExistByLocalId(this.field_localId).h(i0Var);
    }

    public long replaceToDB(ht4.i0 i0Var, boolean z16) {
        return replace(this, z16).a(i0Var);
    }

    public void reset() {
    }

    public int updateToDB(ht4.i0 i0Var, boolean z16) {
        return update(this, z16).a(i0Var);
    }

    public static final it4.b delete(d4 d4Var, boolean z16) {
        return z16 ? new it4.b(d4Var, d4Var.createDeleteEvent(), OBSERVER_OWNER, TAG_) : new it4.b(d4Var, null, null, TAG_);
    }

    public static final it4.e update(d4 d4Var, boolean z16) {
        return z16 ? new it4.e(d4Var, d4Var.createUpdateEvent(), OBSERVER_OWNER, TAG_) : new it4.e(d4Var, null, null, TAG_);
    }

    public lt4.g0 selectByCreateTime() {
        return selectByCreateTime(this.field_createTime);
    }

    public lt4.g0 selectById() {
        return selectById(this.field_id);
    }

    public lt4.g0 selectByLocalFlag() {
        return selectByLocalFlag(this.field_localFlag);
    }

    public lt4.g0 selectByLocalId() {
        return selectByLocalId(this.field_localId);
    }

    public lt4.g0 selectBySourceFlag() {
        return selectBySourceFlag(this.field_sourceFlag);
    }

    public lt4.g0 selectByUpdateTime() {
        return selectByUpdateTime(this.field_updateTime);
    }

    public lt4.g0 selectByUsername() {
        return selectByUsername(this.field_username);
    }

    public lt4.g0 selectByWatermarkFlag() {
        return selectByWatermarkFlag(this.field_watermarkFlag);
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey(COL_LOCALID)) {
            this.field_localId = contentValues.getAsLong(COL_LOCALID).longValue();
            if (z16) {
                this.__hadSetlocalId = true;
            }
        }
        if (contentValues.containsKey(COL_ID)) {
            this.field_id = contentValues.getAsLong(COL_ID).longValue();
            if (z16) {
                this.__hadSetid = true;
            }
        }
        if (contentValues.containsKey("createTime")) {
            this.field_createTime = contentValues.getAsLong("createTime").longValue();
            if (z16) {
                this.__hadSetcreateTime = true;
            }
        }
        if (contentValues.containsKey(COL_USERNAME)) {
            this.field_username = contentValues.getAsString(COL_USERNAME);
            if (z16) {
                this.__hadSetusername = true;
            }
        }
        if (contentValues.containsKey(COL_SOURCEFLAG)) {
            this.field_sourceFlag = contentValues.getAsInteger(COL_SOURCEFLAG).intValue();
            if (z16) {
                this.__hadSetsourceFlag = true;
            }
        }
        if (contentValues.containsKey(COL_UPDATETIME)) {
            this.field_updateTime = contentValues.getAsLong(COL_UPDATETIME).longValue();
            if (z16) {
                this.__hadSetupdateTime = true;
            }
        }
        if (contentValues.containsKey(COL_FINDEROBJECT)) {
            try {
                byte[] asByteArray = contentValues.getAsByteArray(COL_FINDEROBJECT);
                if (asByteArray != null && asByteArray.length > 0) {
                    this.field_finderObject = (FinderObject) new FinderObject().parseFrom(asByteArray);
                    if (z16) {
                        this.__hadSetfinderObject = true;
                    }
                }
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e(TAG_, e16.getMessage(), null);
            }
        }
        if (contentValues.containsKey("localFlag")) {
            this.field_localFlag = contentValues.getAsInteger("localFlag").intValue();
            if (z16) {
                this.__hadSetlocalFlag = true;
            }
        }
        if (contentValues.containsKey(COL_POSTINFO)) {
            try {
                byte[] asByteArray2 = contentValues.getAsByteArray(COL_POSTINFO);
                if (asByteArray2 != null && asByteArray2.length > 0) {
                    this.field_postinfo = (v04) new v04().parseFrom(asByteArray2);
                    if (z16) {
                        this.__hadSetpostinfo = true;
                    }
                }
            } catch (IOException e17) {
                com.tencent.mm.sdk.platformtools.m2.e(TAG_, e17.getMessage(), null);
            }
        }
        if (contentValues.containsKey(COL_MEDIAEXTLIST)) {
            try {
                byte[] asByteArray3 = contentValues.getAsByteArray(COL_MEDIAEXTLIST);
                if (asByteArray3 != null && asByteArray3.length > 0) {
                    this.field_mediaExtList = (k14) new k14().parseFrom(asByteArray3);
                    if (z16) {
                        this.__hadSetmediaExtList = true;
                    }
                }
            } catch (IOException e18) {
                com.tencent.mm.sdk.platformtools.m2.e(TAG_, e18.getMessage(), null);
            }
        }
        if (contentValues.containsKey(COL_REPORTOBJECT)) {
            try {
                byte[] asByteArray4 = contentValues.getAsByteArray(COL_REPORTOBJECT);
                if (asByteArray4 != null && asByteArray4.length > 0) {
                    this.field_reportObject = (FinderFeedReportObject) new FinderFeedReportObject().parseFrom(asByteArray4);
                    if (z16) {
                        this.__hadSetreportObject = true;
                    }
                }
            } catch (IOException e19) {
                com.tencent.mm.sdk.platformtools.m2.e(TAG_, e19.getMessage(), null);
            }
        }
        if (contentValues.containsKey(COL_POSTEXTRADATA)) {
            try {
                byte[] asByteArray5 = contentValues.getAsByteArray(COL_POSTEXTRADATA);
                if (asByteArray5 != null && asByteArray5.length > 0) {
                    this.field_postExtraData = (oh2) new oh2().parseFrom(asByteArray5);
                    if (z16) {
                        this.__hadSetpostExtraData = true;
                    }
                }
            } catch (IOException e26) {
                com.tencent.mm.sdk.platformtools.m2.e(TAG_, e26.getMessage(), null);
            }
        }
        if (contentValues.containsKey(COL_CUSTOMDATA)) {
            try {
                byte[] asByteArray6 = contentValues.getAsByteArray(COL_CUSTOMDATA);
                if (asByteArray6 != null && asByteArray6.length > 0) {
                    this.field_customData = (nv0) new nv0().parseFrom(asByteArray6);
                    if (z16) {
                        this.__hadSetcustomData = true;
                    }
                }
            } catch (IOException e27) {
                com.tencent.mm.sdk.platformtools.m2.e(TAG_, e27.getMessage(), null);
            }
        }
        if (contentValues.containsKey(COL_LONGVIDEOMEDIAEXTLIST)) {
            try {
                byte[] asByteArray7 = contentValues.getAsByteArray(COL_LONGVIDEOMEDIAEXTLIST);
                if (asByteArray7 != null && asByteArray7.length > 0) {
                    this.field_longVideoMediaExtList = (k14) new k14().parseFrom(asByteArray7);
                    if (z16) {
                        this.__hadSetlongVideoMediaExtList = true;
                    }
                }
            } catch (IOException e28) {
                com.tencent.mm.sdk.platformtools.m2.e(TAG_, e28.getMessage(), null);
            }
        }
        if (contentValues.containsKey(COL_HALFMEDIAEXTLIST)) {
            try {
                byte[] asByteArray8 = contentValues.getAsByteArray(COL_HALFMEDIAEXTLIST);
                if (asByteArray8 != null && asByteArray8.length > 0) {
                    this.field_halfMediaExtList = (k14) new k14().parseFrom(asByteArray8);
                    if (z16) {
                        this.__hadSethalfMediaExtList = true;
                    }
                }
            } catch (IOException e29) {
                com.tencent.mm.sdk.platformtools.m2.e(TAG_, e29.getMessage(), null);
            }
        }
        if (contentValues.containsKey(COL_CLIPLIST)) {
            try {
                byte[] asByteArray9 = contentValues.getAsByteArray(COL_CLIPLIST);
                if (asByteArray9 != null && asByteArray9.length > 0) {
                    this.field_clipList = (g04) new g04().parseFrom(asByteArray9);
                    if (z16) {
                        this.__hadSetclipList = true;
                    }
                }
            } catch (IOException e36) {
                com.tencent.mm.sdk.platformtools.m2.e(TAG_, e36.getMessage(), null);
            }
        }
        if (contentValues.containsKey(COL_WATERMARKFLAG)) {
            this.field_watermarkFlag = contentValues.getAsInteger(COL_WATERMARKFLAG).intValue();
            if (z16) {
                this.__hadSetwatermarkFlag = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
