package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.protocal.protobuf.FinderTipsShowEntranceExtInfo;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.LinkedList;
import wq4.lk2;
import wq4.lr2;

/* loaded from: classes9.dex */
public class u4 extends ht4.f0 {
    public static final int A;
    public static final int B;
    public static final int C;
    public static final int D;
    public static final int E;
    public static final int F;
    public static final int G;
    public static final int H;
    public static final ht4.e0 I;

    /* renamed from: J */
    public static final kt4.e f252854J;

    /* renamed from: s */
    public static final lt4.i0 f252855s;

    /* renamed from: t */
    public static final lt4.a f252856t;

    /* renamed from: u */
    public static final String[] f252857u;

    /* renamed from: v */
    public static final int f252858v;

    /* renamed from: w */
    public static final int f252859w;

    /* renamed from: x */
    public static final int f252860x;

    /* renamed from: y */
    public static final int f252861y;

    /* renamed from: z */
    public static final int f252862z;
    public long field_aiScene;
    public int field_businessType;
    public lk2 field_ctrInfo;
    public int field_ctrType;
    public long field_expiredTime;
    public lr2 field_exposeInfo;
    public String field_revokeId;
    public long field_time;
    public String field_tipsId;
    public FinderTipsShowEntranceExtInfo field_tipsShowEntranceExtInfo;
    public String field_tips_uuid;
    public String field_username;

    /* renamed from: d */
    public boolean f252863d = true;

    /* renamed from: e */
    public boolean f252864e = true;

    /* renamed from: f */
    public boolean f252865f = true;

    /* renamed from: g */
    public boolean f252866g = true;

    /* renamed from: h */
    public boolean f252867h = true;

    /* renamed from: i */
    public boolean f252868i = true;

    /* renamed from: m */
    public boolean f252869m = true;

    /* renamed from: n */
    public boolean f252870n = true;

    /* renamed from: o */
    public boolean f252871o = true;

    /* renamed from: p */
    public boolean f252872p = true;

    /* renamed from: q */
    public boolean f252873q = true;

    /* renamed from: r */
    public boolean f252874r = true;

    static {
        lt4.i0 i0Var = new lt4.i0("FinderRedDotInfo2");
        f252855s = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f252856t = new lt4.a("tips_uuid", "string", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f252857u = new String[]{"CREATE INDEX IF NOT EXISTS Finder_RedDot_tips_uuid ON FinderRedDotInfo2(tips_uuid)", "CREATE INDEX IF NOT EXISTS Finder_RedDot_tips_id ON FinderRedDotInfo2(tipsId)", "CREATE INDEX IF NOT EXISTS Finder_RedDot_revoke_id ON FinderRedDotInfo2(revokeId)", "CREATE INDEX IF NOT EXISTS Finder_RedDot_ctrType ON FinderRedDotInfo2(ctrType)", "CREATE INDEX IF NOT EXISTS Finder_RedDot_expiredTime ON FinderRedDotInfo2(expiredTime)", "CREATE INDEX IF NOT EXISTS Finder_RedDot_ai_scene ON FinderRedDotInfo2(aiScene)"};
        f252858v = -1194943390;
        f252859w = -873566605;
        f252860x = 1097097839;
        f252861y = 3560141;
        f252862z = -255488447;
        A = 1236302788;
        B = 1097436411;
        C = -92515438;
        D = -1020693180;
        E = -265713450;
        F = -672734438;
        G = 223636114;
        H = 108705909;
        I = initAutoDBInfo(u4.class);
        f252854J = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[12];
        String[] strArr = new String[13];
        e0Var.f264827c = strArr;
        strArr[0] = "tips_uuid";
        e0Var.f264828d.put("tips_uuid", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "tips_uuid";
        e0Var.f264827c[1] = "tipsId";
        e0Var.f264828d.put("tipsId", "TEXT");
        e0Var.f264827c[2] = "ctrInfo";
        e0Var.f264828d.put("ctrInfo", "BLOB");
        e0Var.f264827c[3] = "time";
        e0Var.f264828d.put("time", "LONG");
        e0Var.f264827c[4] = "revokeId";
        e0Var.f264828d.put("revokeId", "TEXT");
        e0Var.f264827c[5] = "tipsShowEntranceExtInfo";
        e0Var.f264828d.put("tipsShowEntranceExtInfo", "BLOB");
        e0Var.f264827c[6] = "ctrType";
        e0Var.f264828d.put("ctrType", "INTEGER");
        e0Var.f264827c[7] = "expiredTime";
        e0Var.f264828d.put("expiredTime", "LONG");
        e0Var.f264827c[8] = "aiScene";
        e0Var.f264828d.put("aiScene", "LONG");
        e0Var.f264827c[9] = d4.COL_USERNAME;
        e0Var.f264828d.put(d4.COL_USERNAME, "TEXT default '' ");
        e0Var.f264827c[10] = "businessType";
        e0Var.f264828d.put("businessType", "INTEGER default '0' ");
        e0Var.f264827c[11] = "exposeInfo";
        e0Var.f264828d.put("exposeInfo", "BLOB");
        e0Var.f264827c[12] = "rowid";
        e0Var.f264829e = " tips_uuid TEXT PRIMARY KEY ,  tipsId TEXT,  ctrInfo BLOB,  time LONG,  revokeId TEXT,  tipsShowEntranceExtInfo BLOB,  ctrType INTEGER,  expiredTime LONG,  aiScene LONG,  username TEXT default '' ,  businessType INTEGER default '0' ,  exposeInfo BLOB";
        if (e0Var.f264826b == null) {
            e0Var.f264826b = "rowid";
        }
        return e0Var;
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
            if (f252858v == iHashCode) {
                try {
                    this.field_tips_uuid = cursor.getString(i16);
                    this.f252863d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderRedDotInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252859w == iHashCode) {
                try {
                    this.field_tipsId = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderRedDotInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252860x == iHashCode) {
                try {
                    byte[] blob = cursor.getBlob(i16);
                    if (blob != null && blob.length > 0) {
                        this.field_ctrInfo = (lk2) new lk2().parseFrom(blob);
                    }
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderRedDotInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252861y == iHashCode) {
                try {
                    this.field_time = cursor.getLong(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderRedDotInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252862z == iHashCode) {
                try {
                    this.field_revokeId = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderRedDotInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    byte[] blob2 = cursor.getBlob(i16);
                    if (blob2 != null && blob2.length > 0) {
                        this.field_tipsShowEntranceExtInfo = (FinderTipsShowEntranceExtInfo) new FinderTipsShowEntranceExtInfo().parseFrom(blob2);
                    }
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderRedDotInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_ctrType = cursor.getInt(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderRedDotInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    this.field_expiredTime = cursor.getLong(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderRedDotInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_aiScene = cursor.getLong(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderRedDotInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    this.field_username = cursor.getString(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderRedDotInfo", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_businessType = cursor.getInt(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderRedDotInfo", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    byte[] blob3 = cursor.getBlob(i16);
                    if (blob3 != null && blob3.length > 0) {
                        this.field_exposeInfo = (lr2) new lr2().parseFrom(blob3);
                    }
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderRedDotInfo", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f252863d) {
            contentValues.put("tips_uuid", this.field_tips_uuid);
        }
        if (this.f252864e) {
            contentValues.put("tipsId", this.field_tipsId);
        }
        if (this.f252865f) {
            lk2 lk2Var = this.field_ctrInfo;
            if (lk2Var != null) {
                try {
                    contentValues.put("ctrInfo", lk2Var.toByteArray());
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderRedDotInfo", e16.getMessage(), null);
                }
            } else {
                contentValues.put("ctrInfo", (byte[]) null);
            }
        }
        if (this.f252866g) {
            contentValues.put("time", Long.valueOf(this.field_time));
        }
        if (this.f252867h) {
            contentValues.put("revokeId", this.field_revokeId);
        }
        if (this.f252868i) {
            FinderTipsShowEntranceExtInfo finderTipsShowEntranceExtInfo = this.field_tipsShowEntranceExtInfo;
            if (finderTipsShowEntranceExtInfo != null) {
                try {
                    contentValues.put("tipsShowEntranceExtInfo", finderTipsShowEntranceExtInfo.toByteArray());
                } catch (IOException e17) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderRedDotInfo", e17.getMessage(), null);
                }
            } else {
                contentValues.put("tipsShowEntranceExtInfo", (byte[]) null);
            }
        }
        if (this.f252869m) {
            contentValues.put("ctrType", Integer.valueOf(this.field_ctrType));
        }
        if (this.f252870n) {
            contentValues.put("expiredTime", Long.valueOf(this.field_expiredTime));
        }
        if (this.f252871o) {
            contentValues.put("aiScene", Long.valueOf(this.field_aiScene));
        }
        if (this.field_username == null) {
            this.field_username = "";
        }
        if (this.f252872p) {
            contentValues.put(d4.COL_USERNAME, this.field_username);
        }
        if (this.f252873q) {
            contentValues.put("businessType", Integer.valueOf(this.field_businessType));
        }
        if (this.f252874r) {
            lr2 lr2Var = this.field_exposeInfo;
            if (lr2Var != null) {
                try {
                    contentValues.put("exposeInfo", lr2Var.toByteArray());
                } catch (IOException e18) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderRedDotInfo", e18.getMessage(), null);
                }
            } else {
                contentValues.put("exposeInfo", (byte[]) null);
            }
        }
        long j16 = this.systemRowid;
        if (j16 > 0) {
            contentValues.put("rowid", Long.valueOf(j16));
        }
        return contentValues;
    }

    @Override // ht4.f0
    public void createMyTable(ht4.i0 i0Var) {
        if (i0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderRedDotInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS FinderRedDotInfo2 ( ");
        ht4.e0 e0Var = I;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f252857u) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderRedDotInfo", "createTableSql %s", str2);
            i0Var.i("FinderRedDotInfo2", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "FinderRedDotInfo2", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderRedDotInfo", "updateTableSql %s", str3);
            i0Var.i("FinderRedDotInfo2", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderRedDotInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return I;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f252854J;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_tips_uuid;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f252855s;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f252855s.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("tips_uuid")) {
            this.field_tips_uuid = contentValues.getAsString("tips_uuid");
            if (z16) {
                this.f252863d = true;
            }
        }
        if (contentValues.containsKey("tipsId")) {
            this.field_tipsId = contentValues.getAsString("tipsId");
            if (z16) {
                this.f252864e = true;
            }
        }
        if (contentValues.containsKey("ctrInfo")) {
            try {
                byte[] asByteArray = contentValues.getAsByteArray("ctrInfo");
                if (asByteArray != null && asByteArray.length > 0) {
                    this.field_ctrInfo = (lk2) new lk2().parseFrom(asByteArray);
                    if (z16) {
                        this.f252865f = true;
                    }
                }
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderRedDotInfo", e16.getMessage(), null);
            }
        }
        if (contentValues.containsKey("time")) {
            this.field_time = contentValues.getAsLong("time").longValue();
            if (z16) {
                this.f252866g = true;
            }
        }
        if (contentValues.containsKey("revokeId")) {
            this.field_revokeId = contentValues.getAsString("revokeId");
            if (z16) {
                this.f252867h = true;
            }
        }
        if (contentValues.containsKey("tipsShowEntranceExtInfo")) {
            try {
                byte[] asByteArray2 = contentValues.getAsByteArray("tipsShowEntranceExtInfo");
                if (asByteArray2 != null && asByteArray2.length > 0) {
                    this.field_tipsShowEntranceExtInfo = (FinderTipsShowEntranceExtInfo) new FinderTipsShowEntranceExtInfo().parseFrom(asByteArray2);
                    if (z16) {
                        this.f252868i = true;
                    }
                }
            } catch (IOException e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderRedDotInfo", e17.getMessage(), null);
            }
        }
        if (contentValues.containsKey("ctrType")) {
            this.field_ctrType = contentValues.getAsInteger("ctrType").intValue();
            if (z16) {
                this.f252869m = true;
            }
        }
        if (contentValues.containsKey("expiredTime")) {
            this.field_expiredTime = contentValues.getAsLong("expiredTime").longValue();
            if (z16) {
                this.f252870n = true;
            }
        }
        if (contentValues.containsKey("aiScene")) {
            this.field_aiScene = contentValues.getAsLong("aiScene").longValue();
            if (z16) {
                this.f252871o = true;
            }
        }
        if (contentValues.containsKey(d4.COL_USERNAME)) {
            this.field_username = contentValues.getAsString(d4.COL_USERNAME);
            if (z16) {
                this.f252872p = true;
            }
        }
        if (contentValues.containsKey("businessType")) {
            this.field_businessType = contentValues.getAsInteger("businessType").intValue();
            if (z16) {
                this.f252873q = true;
            }
        }
        if (contentValues.containsKey("exposeInfo")) {
            try {
                byte[] asByteArray3 = contentValues.getAsByteArray("exposeInfo");
                if (asByteArray3 != null && asByteArray3.length > 0) {
                    this.field_exposeInfo = (lr2) new lr2().parseFrom(asByteArray3);
                    if (z16) {
                        this.f252874r = true;
                    }
                }
            } catch (IOException e18) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderRedDotInfo", e18.getMessage(), null);
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
