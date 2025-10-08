package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes4.dex */
public class m extends ht4.f0 {
    public static final lt4.a ADINFO;
    public static final lt4.a ADXML;
    public static final lt4.a ATADINFO;
    public static final lt4.a ATTRBUF;
    public static final String COL_ADINFO = "adinfo";
    public static final String COL_ADXML = "adxml";
    public static final String COL_ATADINFO = "atAdinfo";
    public static final String COL_ATTRBUF = "attrBuf";
    public static final String COL_CONTENT = "content";
    public static final String COL_CREATEADTIME = "createAdTime";
    public static final String COL_CREATETIME = "createTime";
    public static final String COL_EXPOSURECOUNT = "exposureCount";
    public static final String COL_EXPOSURETIME = "exposureTime";
    public static final String COL_FIRSTCONTROLTIME = "firstControlTime";
    public static final String COL_HEAD = "head";
    public static final String COL_LIKEFLAG = "likeFlag";
    public static final String COL_LOCALFLAG = "localFlag";
    public static final String COL_LOCALPRIVATE = "localPrivate";
    public static final String COL_POSTBUF = "postBuf";
    public static final String COL_PRAVITED = "pravited";
    public static final String COL_RECXML = "recxml";
    public static final String COL_REMINDINFOGROUP = "remindInfoGroup";
    public static final String COL_SNSID = "snsId";
    public static final String COL_SOURCETYPE = "sourceType";
    public static final String COL_STRINGSEQ = "stringSeq";
    public static final String COL_SUBTYPE = "subType";
    public static final String COL_TYPE = "type";
    public static final String COL_USERNAME = "userName";
    public static final lt4.a CONTENT;
    public static final lt4.a CREATEADTIME;
    public static final lt4.a CREATETIME;
    public static final ht4.e0 DB_INFO;
    public static final lt4.a EXPOSURECOUNT;
    public static final lt4.a EXPOSURETIME;
    public static final lt4.a FIRSTCONTROLTIME;
    public static final lt4.a HEAD;
    public static final String[] INDEX_CREATE;
    public static final lt4.a LIKEFLAG;
    public static final lt4.a LOCALFLAG;
    public static final lt4.a LOCALPRIVATE;
    public static final kt4.e OBSERVER_OWNER;
    public static final lt4.a POSTBUF;
    public static final lt4.a PRAVITED;
    public static final lt4.a RECXML;
    public static final lt4.a REMINDINFOGROUP;
    public static final lt4.a ROWID;
    public static final lt4.a SNSID;
    public static final lt4.a SOURCETYPE;
    public static final lt4.a STRINGSEQ;
    public static final lt4.a SUBTYPE;
    public static final lt4.i0 TABLE;
    public static final String TABLE_NAME = "AdSnsInfo";
    private static final String TAG_ = "MicroMsg.SDK.BaseAdSnsInfo";
    public static final lt4.a TYPE;
    public static final lt4.a USERNAME;
    private static final int adinfo_HASHCODE;
    private static final int adxml_HASHCODE;
    private static final int atAdinfo_HASHCODE;
    private static final int attrBuf_HASHCODE;
    private static final int content_HASHCODE;
    private static final int createAdTime_HASHCODE;
    private static final int createTime_HASHCODE;
    private static final int exposureCount_HASHCODE;
    private static final int exposureTime_HASHCODE;
    private static final int firstControlTime_HASHCODE;
    private static final int head_HASHCODE;
    private static final int likeFlag_HASHCODE;
    private static final int localFlag_HASHCODE;
    private static final int localPrivate_HASHCODE;
    private static final int postBuf_HASHCODE;
    private static final int pravited_HASHCODE;
    private static final int recxml_HASHCODE;
    private static final int remindInfoGroup_HASHCODE;
    private static final int rowid_HASHCODE;
    private static final int snsId_HASHCODE;
    private static final int sourceType_HASHCODE;
    private static final int stringSeq_HASHCODE;
    private static final int subType_HASHCODE;
    private static final int type_HASHCODE;
    private static final int userName_HASHCODE;
    public String field_adinfo;
    public String field_adxml;
    public String field_atAdinfo;
    public byte[] field_attrBuf;
    public byte[] field_content;
    public int field_createAdTime;
    public int field_createTime;
    public int field_exposureCount;
    public int field_exposureTime;
    public int field_firstControlTime;
    public int field_head;
    public int field_likeFlag;
    public int field_localFlag;
    public int field_localPrivate;
    public byte[] field_postBuf;
    public int field_pravited;
    public String field_recxml;
    public byte[] field_remindInfoGroup;
    public long field_snsId;
    public int field_sourceType;
    public String field_stringSeq;
    public int field_subType;
    public int field_type;
    public String field_userName;
    private boolean __hadSetsnsId = true;
    private boolean __hadSetuserName = true;
    private boolean __hadSetlocalFlag = true;
    private boolean __hadSetcreateTime = true;
    private boolean __hadSethead = true;
    private boolean __hadSetlocalPrivate = true;
    private boolean __hadSettype = true;
    private boolean __hadSetsourceType = true;
    private boolean __hadSetlikeFlag = true;
    private boolean __hadSetpravited = true;
    private boolean __hadSetstringSeq = true;
    private boolean __hadSetcontent = true;
    private boolean __hadSetattrBuf = true;
    private boolean __hadSetpostBuf = true;
    private boolean __hadSetadinfo = true;
    private boolean __hadSetadxml = true;
    private boolean __hadSetcreateAdTime = true;
    private boolean __hadSetexposureTime = true;
    private boolean __hadSetfirstControlTime = true;
    private boolean __hadSetrecxml = true;
    private boolean __hadSetsubType = true;
    private boolean __hadSetexposureCount = true;
    private boolean __hadSetatAdinfo = true;
    private boolean __hadSetremindInfoGroup = true;

    static {
        lt4.i0 i0Var = new lt4.i0(TABLE_NAME);
        TABLE = i0Var;
        String str = i0Var.f300486a;
        ROWID = new lt4.a("rowid", "long", str, "");
        SNSID = new lt4.a("snsId", "long", str, "");
        USERNAME = new lt4.a("userName", "string", str, "");
        LOCALFLAG = new lt4.a("localFlag", "int", str, "");
        CREATETIME = new lt4.a("createTime", "int", str, "");
        HEAD = new lt4.a("head", "int", str, "");
        LOCALPRIVATE = new lt4.a("localPrivate", "int", str, "");
        TYPE = new lt4.a("type", "int", str, "");
        SOURCETYPE = new lt4.a("sourceType", "int", str, "");
        LIKEFLAG = new lt4.a("likeFlag", "int", str, "");
        PRAVITED = new lt4.a("pravited", "int", str, "");
        STRINGSEQ = new lt4.a("stringSeq", "string", str, "");
        CONTENT = new lt4.a("content", "byte[]", str, "");
        ATTRBUF = new lt4.a("attrBuf", "byte[]", str, "");
        POSTBUF = new lt4.a("postBuf", "byte[]", str, "");
        ADINFO = new lt4.a(COL_ADINFO, "string", str, "");
        ADXML = new lt4.a(COL_ADXML, "string", str, "");
        CREATEADTIME = new lt4.a(COL_CREATEADTIME, "int", str, "");
        EXPOSURETIME = new lt4.a(COL_EXPOSURETIME, "int", str, "");
        FIRSTCONTROLTIME = new lt4.a(COL_FIRSTCONTROLTIME, "int", str, "");
        RECXML = new lt4.a(COL_RECXML, "string", str, "");
        SUBTYPE = new lt4.a("subType", "int", str, "");
        EXPOSURECOUNT = new lt4.a(COL_EXPOSURECOUNT, "int", str, "");
        ATADINFO = new lt4.a(COL_ATADINFO, "string", str, "");
        REMINDINFOGROUP = new lt4.a(COL_REMINDINFOGROUP, "byte[]", str, "");
        INDEX_CREATE = new String[0];
        snsId_HASHCODE = 109594803;
        userName_HASHCODE = -266666762;
        localFlag_HASHCODE = -1205623433;
        createTime_HASHCODE = 1369213417;
        head_HASHCODE = 3198432;
        localPrivate_HASHCODE = -1746354280;
        type_HASHCODE = 3575610;
        sourceType_HASHCODE = -1111431691;
        likeFlag_HASHCODE = 1102348195;
        pravited_HASHCODE = -1388287679;
        stringSeq_HASHCODE = -189292914;
        content_HASHCODE = 951530617;
        attrBuf_HASHCODE = -674882878;
        postBuf_HASHCODE = -391239245;
        adinfo_HASHCODE = -1422350511;
        adxml_HASHCODE = 92679444;
        createAdTime_HASHCODE = 1004792236;
        exposureTime_HASHCODE = -1648924556;
        firstControlTime_HASHCODE = -295142150;
        recxml_HASHCODE = -934900345;
        subType_HASHCODE = -1868521062;
        exposureCount_HASHCODE = 407433288;
        atAdinfo_HASHCODE = -918393500;
        remindInfoGroup_HASHCODE = -61213972;
        rowid_HASHCODE = 108705909;
        DB_INFO = initAutoDBInfo(m.class);
        OBSERVER_OWNER = new kt4.e();
    }

    public static final it4.a batchInsert(List<m> list, boolean z16) {
        ArrayList arrayList = new ArrayList();
        for (m mVar : list) {
            if (z16) {
                arrayList.add(new it4.c(mVar, true, mVar.createInsertEvent(), OBSERVER_OWNER, TAG_));
            } else {
                arrayList.add(new it4.c(mVar, true, null, null, TAG_));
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
        linkedList.add("CREATE TABLE IF NOT EXISTS AdSnsInfo ( " + DB_INFO.f264829e + ");");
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

    public static final i cvBuilder() {
        return new i();
    }

    public static final j delete() {
        return new j();
    }

    public static ht4.e0 initAutoDBInfo(Class<?> cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[24];
        String[] strArr = new String[25];
        e0Var.f264827c = strArr;
        strArr[0] = "snsId";
        e0Var.f264828d.put("snsId", "LONG");
        e0Var.f264827c[1] = "userName";
        e0Var.f264828d.put("userName", "TEXT");
        e0Var.f264827c[2] = "localFlag";
        e0Var.f264828d.put("localFlag", "INTEGER");
        e0Var.f264827c[3] = "createTime";
        e0Var.f264828d.put("createTime", "INTEGER");
        e0Var.f264827c[4] = "head";
        e0Var.f264828d.put("head", "INTEGER");
        e0Var.f264827c[5] = "localPrivate";
        e0Var.f264828d.put("localPrivate", "INTEGER");
        e0Var.f264827c[6] = "type";
        e0Var.f264828d.put("type", "INTEGER");
        e0Var.f264827c[7] = "sourceType";
        e0Var.f264828d.put("sourceType", "INTEGER");
        e0Var.f264827c[8] = "likeFlag";
        e0Var.f264828d.put("likeFlag", "INTEGER");
        e0Var.f264827c[9] = "pravited";
        e0Var.f264828d.put("pravited", "INTEGER");
        e0Var.f264827c[10] = "stringSeq";
        e0Var.f264828d.put("stringSeq", "TEXT");
        e0Var.f264827c[11] = "content";
        e0Var.f264828d.put("content", "BLOB");
        e0Var.f264827c[12] = "attrBuf";
        e0Var.f264828d.put("attrBuf", "BLOB");
        e0Var.f264827c[13] = "postBuf";
        e0Var.f264828d.put("postBuf", "BLOB");
        e0Var.f264827c[14] = COL_ADINFO;
        e0Var.f264828d.put(COL_ADINFO, "TEXT");
        e0Var.f264827c[15] = COL_ADXML;
        e0Var.f264828d.put(COL_ADXML, "TEXT");
        e0Var.f264827c[16] = COL_CREATEADTIME;
        e0Var.f264828d.put(COL_CREATEADTIME, "INTEGER");
        e0Var.f264827c[17] = COL_EXPOSURETIME;
        e0Var.f264828d.put(COL_EXPOSURETIME, "INTEGER");
        e0Var.f264827c[18] = COL_FIRSTCONTROLTIME;
        e0Var.f264828d.put(COL_FIRSTCONTROLTIME, "INTEGER");
        e0Var.f264827c[19] = COL_RECXML;
        e0Var.f264828d.put(COL_RECXML, "TEXT");
        e0Var.f264827c[20] = "subType";
        e0Var.f264828d.put("subType", "INTEGER");
        e0Var.f264827c[21] = COL_EXPOSURECOUNT;
        e0Var.f264828d.put(COL_EXPOSURECOUNT, "INTEGER");
        e0Var.f264827c[22] = COL_ATADINFO;
        e0Var.f264828d.put(COL_ATADINFO, "TEXT");
        e0Var.f264827c[23] = COL_REMINDINFOGROUP;
        e0Var.f264828d.put(COL_REMINDINFOGROUP, "BLOB");
        e0Var.f264827c[24] = "rowid";
        e0Var.f264829e = " snsId LONG,  userName TEXT,  localFlag INTEGER,  createTime INTEGER,  head INTEGER,  localPrivate INTEGER,  type INTEGER,  sourceType INTEGER,  likeFlag INTEGER,  pravited INTEGER,  stringSeq TEXT,  content BLOB,  attrBuf BLOB,  postBuf BLOB,  adinfo TEXT,  adxml TEXT,  createAdTime INTEGER,  exposureTime INTEGER,  firstControlTime INTEGER,  recxml TEXT,  subType INTEGER,  exposureCount INTEGER,  atAdinfo TEXT,  remindInfoGroup BLOB";
        if (e0Var.f264826b == null) {
            e0Var.f264826b = "rowid";
        }
        return e0Var;
    }

    public static final it4.c insert(m mVar, boolean z16) {
        return z16 ? new it4.c(mVar, true, mVar.createInsertEvent(), OBSERVER_OWNER, TAG_) : new it4.c(mVar, true, null, null, TAG_);
    }

    public static final it4.c insertOrThrow(m mVar, boolean z16) {
        return z16 ? new it4.c(mVar, false, mVar.createInsertEvent(), OBSERVER_OWNER, TAG_) : new it4.c(mVar, false, null, null, TAG_);
    }

    public static final void observe(androidx.lifecycle.y yVar, kt4.a aVar) {
        OBSERVER_OWNER.observe(yVar, aVar);
    }

    public static final void removeObserve(kt4.a aVar) {
        OBSERVER_OWNER.removeObserver(aVar);
    }

    public static final it4.d replace(m mVar, boolean z16) {
        return z16 ? new it4.d(mVar, mVar.createReplaceEvent(), OBSERVER_OWNER, TAG_) : new it4.d(mVar, null, null, TAG_);
    }

    public static final k select() {
        return new k();
    }

    public static final lt4.g0 selectByAdinfo(String str) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = ADINFO.j(str);
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final lt4.g0 selectByAdinfoList(List<String> list) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = ADINFO.l(list);
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final lt4.g0 selectByAdxml(String str) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = ADXML.j(str);
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final lt4.g0 selectByAdxmlList(List<String> list) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = ADXML.l(list);
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final lt4.g0 selectByAtAdinfo(String str) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = ATADINFO.j(str);
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final lt4.g0 selectByAtAdinfoList(List<String> list) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = ATADINFO.l(list);
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final lt4.g0 selectByCreateAdTime(int i16) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = CREATEADTIME.i(Integer.valueOf(i16));
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final lt4.g0 selectByCreateAdTimeList(List<Integer> list) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = CREATEADTIME.k(list);
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final lt4.g0 selectByCreateTime(int i16) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = CREATETIME.i(Integer.valueOf(i16));
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final lt4.g0 selectByCreateTimeList(List<Integer> list) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = CREATETIME.k(list);
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final lt4.g0 selectByExposureCount(int i16) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = EXPOSURECOUNT.i(Integer.valueOf(i16));
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final lt4.g0 selectByExposureCountList(List<Integer> list) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = EXPOSURECOUNT.k(list);
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final lt4.g0 selectByExposureTime(int i16) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = EXPOSURETIME.i(Integer.valueOf(i16));
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final lt4.g0 selectByExposureTimeList(List<Integer> list) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = EXPOSURETIME.k(list);
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final lt4.g0 selectByFirstControlTime(int i16) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = FIRSTCONTROLTIME.i(Integer.valueOf(i16));
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final lt4.g0 selectByFirstControlTimeList(List<Integer> list) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = FIRSTCONTROLTIME.k(list);
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final lt4.g0 selectByHead(int i16) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = HEAD.i(Integer.valueOf(i16));
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final lt4.g0 selectByHeadList(List<Integer> list) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = HEAD.k(list);
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final lt4.g0 selectByLikeFlag(int i16) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = LIKEFLAG.i(Integer.valueOf(i16));
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final lt4.g0 selectByLikeFlagList(List<Integer> list) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = LIKEFLAG.k(list);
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

    public static final lt4.g0 selectByLocalPrivate(int i16) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = LOCALPRIVATE.i(Integer.valueOf(i16));
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final lt4.g0 selectByLocalPrivateList(List<Integer> list) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = LOCALPRIVATE.k(list);
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final lt4.g0 selectByPravited(int i16) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = PRAVITED.i(Integer.valueOf(i16));
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final lt4.g0 selectByPravitedList(List<Integer> list) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = PRAVITED.k(list);
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final lt4.g0 selectByRecxml(String str) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = RECXML.j(str);
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final lt4.g0 selectByRecxmlList(List<String> list) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = RECXML.l(list);
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final lt4.g0 selectBySnsId(long j16) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = SNSID.i(Long.valueOf(j16));
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final lt4.g0 selectBySnsIdList(List<Long> list) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = SNSID.k(list);
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final lt4.g0 selectBySourceType(int i16) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = SOURCETYPE.i(Integer.valueOf(i16));
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final lt4.g0 selectBySourceTypeList(List<Integer> list) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = SOURCETYPE.k(list);
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final lt4.g0 selectByStringSeq(String str) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = STRINGSEQ.j(str);
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final lt4.g0 selectByStringSeqList(List<String> list) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = STRINGSEQ.l(list);
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final lt4.g0 selectBySubType(int i16) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = SUBTYPE.i(Integer.valueOf(i16));
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final lt4.g0 selectBySubTypeList(List<Integer> list) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = SUBTYPE.k(list);
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final lt4.g0 selectByType(int i16) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = TYPE.i(Integer.valueOf(i16));
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final lt4.g0 selectByTypeList(List<Integer> list) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = TYPE.k(list);
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final lt4.g0 selectByUserName(String str) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = USERNAME.j(str);
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final lt4.g0 selectByUserNameList(List<String> list) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = USERNAME.l(list);
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final l update() {
        return new l();
    }

    public boolean compareContent(ht4.f0 f0Var) {
        if (f0Var == null || !(f0Var instanceof m)) {
            return false;
        }
        m mVar = (m) f0Var;
        return oy0.f.a(Long.valueOf(this.field_snsId), Long.valueOf(mVar.field_snsId)) && oy0.f.a(this.field_userName, mVar.field_userName) && oy0.f.a(Integer.valueOf(this.field_localFlag), Integer.valueOf(mVar.field_localFlag)) && oy0.f.a(Integer.valueOf(this.field_createTime), Integer.valueOf(mVar.field_createTime)) && oy0.f.a(Integer.valueOf(this.field_head), Integer.valueOf(mVar.field_head)) && oy0.f.a(Integer.valueOf(this.field_localPrivate), Integer.valueOf(mVar.field_localPrivate)) && oy0.f.a(Integer.valueOf(this.field_type), Integer.valueOf(mVar.field_type)) && oy0.f.a(Integer.valueOf(this.field_sourceType), Integer.valueOf(mVar.field_sourceType)) && oy0.f.a(Integer.valueOf(this.field_likeFlag), Integer.valueOf(mVar.field_likeFlag)) && oy0.f.a(Integer.valueOf(this.field_pravited), Integer.valueOf(mVar.field_pravited)) && oy0.f.a(this.field_stringSeq, mVar.field_stringSeq) && oy0.f.a(this.field_content, mVar.field_content) && oy0.f.a(this.field_attrBuf, mVar.field_attrBuf) && oy0.f.a(this.field_postBuf, mVar.field_postBuf) && oy0.f.a(this.field_adinfo, mVar.field_adinfo) && oy0.f.a(this.field_adxml, mVar.field_adxml) && oy0.f.a(Integer.valueOf(this.field_createAdTime), Integer.valueOf(mVar.field_createAdTime)) && oy0.f.a(Integer.valueOf(this.field_exposureTime), Integer.valueOf(mVar.field_exposureTime)) && oy0.f.a(Integer.valueOf(this.field_firstControlTime), Integer.valueOf(mVar.field_firstControlTime)) && oy0.f.a(this.field_recxml, mVar.field_recxml) && oy0.f.a(Integer.valueOf(this.field_subType), Integer.valueOf(mVar.field_subType)) && oy0.f.a(Integer.valueOf(this.field_exposureCount), Integer.valueOf(mVar.field_exposureCount)) && oy0.f.a(this.field_atAdinfo, mVar.field_atAdinfo) && oy0.f.a(this.field_remindInfoGroup, mVar.field_remindInfoGroup);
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
            if (snsId_HASHCODE == iHashCode) {
                try {
                    this.field_snsId = cursor.getLong(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n(TAG_, th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (userName_HASHCODE == iHashCode) {
                try {
                    this.field_userName = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n(TAG_, th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (localFlag_HASHCODE == iHashCode) {
                try {
                    this.field_localFlag = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n(TAG_, th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (createTime_HASHCODE == iHashCode) {
                try {
                    this.field_createTime = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n(TAG_, th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (head_HASHCODE == iHashCode) {
                try {
                    this.field_head = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n(TAG_, th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (localPrivate_HASHCODE == iHashCode) {
                try {
                    this.field_localPrivate = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n(TAG_, th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (type_HASHCODE == iHashCode) {
                try {
                    this.field_type = cursor.getInt(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n(TAG_, th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (sourceType_HASHCODE == iHashCode) {
                try {
                    this.field_sourceType = cursor.getInt(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n(TAG_, th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (likeFlag_HASHCODE == iHashCode) {
                try {
                    this.field_likeFlag = cursor.getInt(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n(TAG_, th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (pravited_HASHCODE == iHashCode) {
                try {
                    this.field_pravited = cursor.getInt(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n(TAG_, th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (stringSeq_HASHCODE == iHashCode) {
                try {
                    this.field_stringSeq = cursor.getString(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n(TAG_, th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (content_HASHCODE == iHashCode) {
                try {
                    this.field_content = cursor.getBlob(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n(TAG_, th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (attrBuf_HASHCODE == iHashCode) {
                try {
                    this.field_attrBuf = cursor.getBlob(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n(TAG_, th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (postBuf_HASHCODE == iHashCode) {
                try {
                    this.field_postBuf = cursor.getBlob(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n(TAG_, th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (adinfo_HASHCODE == iHashCode) {
                try {
                    this.field_adinfo = cursor.getString(i16);
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n(TAG_, th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (adxml_HASHCODE == iHashCode) {
                try {
                    this.field_adxml = cursor.getString(i16);
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n(TAG_, th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (createAdTime_HASHCODE == iHashCode) {
                try {
                    this.field_createAdTime = cursor.getInt(i16);
                } catch (Throwable th22) {
                    com.tencent.mm.sdk.platformtools.m2.n(TAG_, th22, "convertFrom %s", columnNames[i16]);
                    String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (exposureTime_HASHCODE == iHashCode) {
                try {
                    this.field_exposureTime = cursor.getInt(i16);
                } catch (Throwable th23) {
                    com.tencent.mm.sdk.platformtools.m2.n(TAG_, th23, "convertFrom %s", columnNames[i16]);
                    String str18 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (firstControlTime_HASHCODE == iHashCode) {
                try {
                    this.field_firstControlTime = cursor.getInt(i16);
                } catch (Throwable th24) {
                    com.tencent.mm.sdk.platformtools.m2.n(TAG_, th24, "convertFrom %s", columnNames[i16]);
                    String str19 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (recxml_HASHCODE == iHashCode) {
                try {
                    this.field_recxml = cursor.getString(i16);
                } catch (Throwable th25) {
                    com.tencent.mm.sdk.platformtools.m2.n(TAG_, th25, "convertFrom %s", columnNames[i16]);
                    String str20 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (subType_HASHCODE == iHashCode) {
                try {
                    this.field_subType = cursor.getInt(i16);
                } catch (Throwable th26) {
                    com.tencent.mm.sdk.platformtools.m2.n(TAG_, th26, "convertFrom %s", columnNames[i16]);
                    String str21 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (exposureCount_HASHCODE == iHashCode) {
                try {
                    this.field_exposureCount = cursor.getInt(i16);
                } catch (Throwable th27) {
                    com.tencent.mm.sdk.platformtools.m2.n(TAG_, th27, "convertFrom %s", columnNames[i16]);
                    String str22 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (atAdinfo_HASHCODE == iHashCode) {
                try {
                    this.field_atAdinfo = cursor.getString(i16);
                } catch (Throwable th28) {
                    com.tencent.mm.sdk.platformtools.m2.n(TAG_, th28, "convertFrom %s", columnNames[i16]);
                    String str23 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (remindInfoGroup_HASHCODE == iHashCode) {
                try {
                    this.field_remindInfoGroup = cursor.getBlob(i16);
                } catch (Throwable th29) {
                    com.tencent.mm.sdk.platformtools.m2.n(TAG_, th29, "convertFrom %s", columnNames[i16]);
                    String str24 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (rowid_HASHCODE == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.__hadSetsnsId) {
            contentValues.put("snsId", Long.valueOf(this.field_snsId));
        }
        if (this.__hadSetuserName) {
            contentValues.put("userName", this.field_userName);
        }
        if (this.__hadSetlocalFlag) {
            contentValues.put("localFlag", Integer.valueOf(this.field_localFlag));
        }
        if (this.__hadSetcreateTime) {
            contentValues.put("createTime", Integer.valueOf(this.field_createTime));
        }
        if (this.__hadSethead) {
            contentValues.put("head", Integer.valueOf(this.field_head));
        }
        if (this.__hadSetlocalPrivate) {
            contentValues.put("localPrivate", Integer.valueOf(this.field_localPrivate));
        }
        if (this.__hadSettype) {
            contentValues.put("type", Integer.valueOf(this.field_type));
        }
        if (this.__hadSetsourceType) {
            contentValues.put("sourceType", Integer.valueOf(this.field_sourceType));
        }
        if (this.__hadSetlikeFlag) {
            contentValues.put("likeFlag", Integer.valueOf(this.field_likeFlag));
        }
        if (this.__hadSetpravited) {
            contentValues.put("pravited", Integer.valueOf(this.field_pravited));
        }
        if (this.__hadSetstringSeq) {
            contentValues.put("stringSeq", this.field_stringSeq);
        }
        if (this.__hadSetcontent) {
            contentValues.put("content", this.field_content);
        }
        if (this.__hadSetattrBuf) {
            contentValues.put("attrBuf", this.field_attrBuf);
        }
        if (this.__hadSetpostBuf) {
            contentValues.put("postBuf", this.field_postBuf);
        }
        if (this.__hadSetadinfo) {
            contentValues.put(COL_ADINFO, this.field_adinfo);
        }
        if (this.__hadSetadxml) {
            contentValues.put(COL_ADXML, this.field_adxml);
        }
        if (this.__hadSetcreateAdTime) {
            contentValues.put(COL_CREATEADTIME, Integer.valueOf(this.field_createAdTime));
        }
        if (this.__hadSetexposureTime) {
            contentValues.put(COL_EXPOSURETIME, Integer.valueOf(this.field_exposureTime));
        }
        if (this.__hadSetfirstControlTime) {
            contentValues.put(COL_FIRSTCONTROLTIME, Integer.valueOf(this.field_firstControlTime));
        }
        if (this.__hadSetrecxml) {
            contentValues.put(COL_RECXML, this.field_recxml);
        }
        if (this.__hadSetsubType) {
            contentValues.put("subType", Integer.valueOf(this.field_subType));
        }
        if (this.__hadSetexposureCount) {
            contentValues.put(COL_EXPOSURECOUNT, Integer.valueOf(this.field_exposureCount));
        }
        if (this.__hadSetatAdinfo) {
            contentValues.put(COL_ATADINFO, this.field_atAdinfo);
        }
        if (this.__hadSetremindInfoGroup) {
            contentValues.put(COL_REMINDINFOGROUP, this.field_remindInfoGroup);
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
        return Long.valueOf(this.systemRowid);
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

    public long replaceToDB(ht4.i0 i0Var, boolean z16) {
        return replace(this, z16).a(i0Var);
    }

    public void reset() {
    }

    public int updateToDB(ht4.i0 i0Var, boolean z16) {
        return update(this, z16).a(i0Var);
    }

    public static final it4.b delete(m mVar, boolean z16) {
        return z16 ? new it4.b(mVar, mVar.createDeleteEvent(), OBSERVER_OWNER, TAG_) : new it4.b(mVar, null, null, TAG_);
    }

    public static final it4.e update(m mVar, boolean z16) {
        return z16 ? new it4.e(mVar, mVar.createUpdateEvent(), OBSERVER_OWNER, TAG_) : new it4.e(mVar, null, null, TAG_);
    }

    public lt4.g0 selectByAdinfo() {
        return selectByAdinfo(this.field_adinfo);
    }

    public lt4.g0 selectByAdxml() {
        return selectByAdxml(this.field_adxml);
    }

    public lt4.g0 selectByAtAdinfo() {
        return selectByAtAdinfo(this.field_atAdinfo);
    }

    public lt4.g0 selectByCreateAdTime() {
        return selectByCreateAdTime(this.field_createAdTime);
    }

    public lt4.g0 selectByCreateTime() {
        return selectByCreateTime(this.field_createTime);
    }

    public lt4.g0 selectByExposureCount() {
        return selectByExposureCount(this.field_exposureCount);
    }

    public lt4.g0 selectByExposureTime() {
        return selectByExposureTime(this.field_exposureTime);
    }

    public lt4.g0 selectByFirstControlTime() {
        return selectByFirstControlTime(this.field_firstControlTime);
    }

    public lt4.g0 selectByHead() {
        return selectByHead(this.field_head);
    }

    public lt4.g0 selectByLikeFlag() {
        return selectByLikeFlag(this.field_likeFlag);
    }

    public lt4.g0 selectByLocalFlag() {
        return selectByLocalFlag(this.field_localFlag);
    }

    public lt4.g0 selectByLocalPrivate() {
        return selectByLocalPrivate(this.field_localPrivate);
    }

    public lt4.g0 selectByPravited() {
        return selectByPravited(this.field_pravited);
    }

    public lt4.g0 selectByRecxml() {
        return selectByRecxml(this.field_recxml);
    }

    public lt4.g0 selectBySnsId() {
        return selectBySnsId(this.field_snsId);
    }

    public lt4.g0 selectBySourceType() {
        return selectBySourceType(this.field_sourceType);
    }

    public lt4.g0 selectByStringSeq() {
        return selectByStringSeq(this.field_stringSeq);
    }

    public lt4.g0 selectBySubType() {
        return selectBySubType(this.field_subType);
    }

    public lt4.g0 selectByType() {
        return selectByType(this.field_type);
    }

    public lt4.g0 selectByUserName() {
        return selectByUserName(this.field_userName);
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("snsId")) {
            this.field_snsId = contentValues.getAsLong("snsId").longValue();
            if (z16) {
                this.__hadSetsnsId = true;
            }
        }
        if (contentValues.containsKey("userName")) {
            this.field_userName = contentValues.getAsString("userName");
            if (z16) {
                this.__hadSetuserName = true;
            }
        }
        if (contentValues.containsKey("localFlag")) {
            this.field_localFlag = contentValues.getAsInteger("localFlag").intValue();
            if (z16) {
                this.__hadSetlocalFlag = true;
            }
        }
        if (contentValues.containsKey("createTime")) {
            this.field_createTime = contentValues.getAsInteger("createTime").intValue();
            if (z16) {
                this.__hadSetcreateTime = true;
            }
        }
        if (contentValues.containsKey("head")) {
            this.field_head = contentValues.getAsInteger("head").intValue();
            if (z16) {
                this.__hadSethead = true;
            }
        }
        if (contentValues.containsKey("localPrivate")) {
            this.field_localPrivate = contentValues.getAsInteger("localPrivate").intValue();
            if (z16) {
                this.__hadSetlocalPrivate = true;
            }
        }
        if (contentValues.containsKey("type")) {
            this.field_type = contentValues.getAsInteger("type").intValue();
            if (z16) {
                this.__hadSettype = true;
            }
        }
        if (contentValues.containsKey("sourceType")) {
            this.field_sourceType = contentValues.getAsInteger("sourceType").intValue();
            if (z16) {
                this.__hadSetsourceType = true;
            }
        }
        if (contentValues.containsKey("likeFlag")) {
            this.field_likeFlag = contentValues.getAsInteger("likeFlag").intValue();
            if (z16) {
                this.__hadSetlikeFlag = true;
            }
        }
        if (contentValues.containsKey("pravited")) {
            this.field_pravited = contentValues.getAsInteger("pravited").intValue();
            if (z16) {
                this.__hadSetpravited = true;
            }
        }
        if (contentValues.containsKey("stringSeq")) {
            this.field_stringSeq = contentValues.getAsString("stringSeq");
            if (z16) {
                this.__hadSetstringSeq = true;
            }
        }
        if (contentValues.containsKey("content")) {
            this.field_content = contentValues.getAsByteArray("content");
            if (z16) {
                this.__hadSetcontent = true;
            }
        }
        if (contentValues.containsKey("attrBuf")) {
            this.field_attrBuf = contentValues.getAsByteArray("attrBuf");
            if (z16) {
                this.__hadSetattrBuf = true;
            }
        }
        if (contentValues.containsKey("postBuf")) {
            this.field_postBuf = contentValues.getAsByteArray("postBuf");
            if (z16) {
                this.__hadSetpostBuf = true;
            }
        }
        if (contentValues.containsKey(COL_ADINFO)) {
            this.field_adinfo = contentValues.getAsString(COL_ADINFO);
            if (z16) {
                this.__hadSetadinfo = true;
            }
        }
        if (contentValues.containsKey(COL_ADXML)) {
            this.field_adxml = contentValues.getAsString(COL_ADXML);
            if (z16) {
                this.__hadSetadxml = true;
            }
        }
        if (contentValues.containsKey(COL_CREATEADTIME)) {
            this.field_createAdTime = contentValues.getAsInteger(COL_CREATEADTIME).intValue();
            if (z16) {
                this.__hadSetcreateAdTime = true;
            }
        }
        if (contentValues.containsKey(COL_EXPOSURETIME)) {
            this.field_exposureTime = contentValues.getAsInteger(COL_EXPOSURETIME).intValue();
            if (z16) {
                this.__hadSetexposureTime = true;
            }
        }
        if (contentValues.containsKey(COL_FIRSTCONTROLTIME)) {
            this.field_firstControlTime = contentValues.getAsInteger(COL_FIRSTCONTROLTIME).intValue();
            if (z16) {
                this.__hadSetfirstControlTime = true;
            }
        }
        if (contentValues.containsKey(COL_RECXML)) {
            this.field_recxml = contentValues.getAsString(COL_RECXML);
            if (z16) {
                this.__hadSetrecxml = true;
            }
        }
        if (contentValues.containsKey("subType")) {
            this.field_subType = contentValues.getAsInteger("subType").intValue();
            if (z16) {
                this.__hadSetsubType = true;
            }
        }
        if (contentValues.containsKey(COL_EXPOSURECOUNT)) {
            this.field_exposureCount = contentValues.getAsInteger(COL_EXPOSURECOUNT).intValue();
            if (z16) {
                this.__hadSetexposureCount = true;
            }
        }
        if (contentValues.containsKey(COL_ATADINFO)) {
            this.field_atAdinfo = contentValues.getAsString(COL_ATADINFO);
            if (z16) {
                this.__hadSetatAdinfo = true;
            }
        }
        if (contentValues.containsKey(COL_REMINDINFOGROUP)) {
            this.field_remindInfoGroup = contentValues.getAsByteArray(COL_REMINDINFOGROUP);
            if (z16) {
                this.__hadSetremindInfoGroup = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
