package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class y2 extends ht4.f0 {
    public static final int A;
    public static final int B;
    public static final int C;
    public static final int D;
    public static final int E;
    public static final ht4.e0 F;
    public static final kt4.e G;

    /* renamed from: r, reason: collision with root package name */
    public static final lt4.i0 f253719r;

    /* renamed from: s, reason: collision with root package name */
    public static final String[] f253720s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f253721t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f253722u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f253723v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f253724w;

    /* renamed from: x, reason: collision with root package name */
    public static final int f253725x;

    /* renamed from: y, reason: collision with root package name */
    public static final int f253726y;

    /* renamed from: z, reason: collision with root package name */
    public static final int f253727z;
    public long field_bucketSrc;
    public long field_endTime;
    public String field_exptCheckSum;
    public String field_exptContent;
    public int field_exptId;
    public int field_exptSeq;
    public int field_exptType;
    public int field_groupId;
    public String field_paramHashVal;
    public long field_startTime;
    public int field_subType;

    /* renamed from: d, reason: collision with root package name */
    public boolean f253728d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f253729e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f253730f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f253731g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f253732h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f253733i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f253734m = true;

    /* renamed from: n, reason: collision with root package name */
    public boolean f253735n = true;

    /* renamed from: o, reason: collision with root package name */
    public boolean f253736o = true;

    /* renamed from: p, reason: collision with root package name */
    public boolean f253737p = true;

    /* renamed from: q, reason: collision with root package name */
    public boolean f253738q = true;

    static {
        lt4.i0 i0Var = new lt4.i0("ExptItem");
        f253719r = i0Var;
        String tableName = i0Var.f300486a;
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
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f253720s = new String[0];
        f253721t = -1289150094;
        f253722u = 293428218;
        f253723v = -1308937496;
        f253724w = -862962046;
        f253725x = -2129294769;
        f253726y = -1607243192;
        f253727z = -1922307631;
        A = -1868521062;
        B = 1122179898;
        C = 1837153178;
        D = -2035383834;
        E = 108705909;
        F = initAutoDBInfo(y2.class);
        G = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[11];
        String[] strArr = new String[12];
        e0Var.f264827c = strArr;
        strArr[0] = "exptId";
        e0Var.f264828d.put("exptId", "INTEGER PRIMARY KEY ");
        e0Var.f264826b = "exptId";
        e0Var.f264827c[1] = "groupId";
        e0Var.f264828d.put("groupId", "INTEGER");
        e0Var.f264827c[2] = "exptSeq";
        e0Var.f264828d.put("exptSeq", "INTEGER");
        e0Var.f264827c[3] = "exptContent";
        e0Var.f264828d.put("exptContent", "TEXT");
        e0Var.f264827c[4] = "startTime";
        e0Var.f264828d.put("startTime", "LONG");
        e0Var.f264827c[5] = "endTime";
        e0Var.f264828d.put("endTime", "LONG");
        e0Var.f264827c[6] = "exptType";
        e0Var.f264828d.put("exptType", "INTEGER");
        e0Var.f264827c[7] = "subType";
        e0Var.f264828d.put("subType", "INTEGER");
        e0Var.f264827c[8] = "exptCheckSum";
        e0Var.f264828d.put("exptCheckSum", "TEXT");
        e0Var.f264827c[9] = "bucketSrc";
        e0Var.f264828d.put("bucketSrc", "LONG");
        e0Var.f264827c[10] = "paramHashVal";
        e0Var.f264828d.put("paramHashVal", "TEXT");
        e0Var.f264827c[11] = "rowid";
        e0Var.f264829e = " exptId INTEGER PRIMARY KEY ,  groupId INTEGER,  exptSeq INTEGER,  exptContent TEXT,  startTime LONG,  endTime LONG,  exptType INTEGER,  subType INTEGER,  exptCheckSum TEXT,  bucketSrc LONG,  paramHashVal TEXT";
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
            if (f253721t == iHashCode) {
                try {
                    this.field_exptId = cursor.getInt(i16);
                    this.f253728d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseExptItem", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253722u == iHashCode) {
                try {
                    this.field_groupId = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseExptItem", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253723v == iHashCode) {
                try {
                    this.field_exptSeq = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseExptItem", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253724w == iHashCode) {
                try {
                    this.field_exptContent = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseExptItem", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253725x == iHashCode) {
                try {
                    this.field_startTime = cursor.getLong(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseExptItem", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253726y == iHashCode) {
                try {
                    this.field_endTime = cursor.getLong(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseExptItem", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253727z == iHashCode) {
                try {
                    this.field_exptType = cursor.getInt(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseExptItem", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_subType = cursor.getInt(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseExptItem", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_exptCheckSum = cursor.getString(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseExptItem", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    this.field_bucketSrc = cursor.getLong(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseExptItem", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_paramHashVal = cursor.getString(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseExptItem", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f253728d) {
            contentValues.put("exptId", Integer.valueOf(this.field_exptId));
        }
        if (this.f253729e) {
            contentValues.put("groupId", Integer.valueOf(this.field_groupId));
        }
        if (this.f253730f) {
            contentValues.put("exptSeq", Integer.valueOf(this.field_exptSeq));
        }
        if (this.f253731g) {
            contentValues.put("exptContent", this.field_exptContent);
        }
        if (this.f253732h) {
            contentValues.put("startTime", Long.valueOf(this.field_startTime));
        }
        if (this.f253733i) {
            contentValues.put("endTime", Long.valueOf(this.field_endTime));
        }
        if (this.f253734m) {
            contentValues.put("exptType", Integer.valueOf(this.field_exptType));
        }
        if (this.f253735n) {
            contentValues.put("subType", Integer.valueOf(this.field_subType));
        }
        if (this.f253736o) {
            contentValues.put("exptCheckSum", this.field_exptCheckSum);
        }
        if (this.f253737p) {
            contentValues.put("bucketSrc", Long.valueOf(this.field_bucketSrc));
        }
        if (this.f253738q) {
            contentValues.put("paramHashVal", this.field_paramHashVal);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseExptItem", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS ExptItem ( ");
        ht4.e0 e0Var = F;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f253720s) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseExptItem", "createTableSql %s", str2);
            i0Var.i("ExptItem", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "ExptItem", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseExptItem", "updateTableSql %s", str3);
            i0Var.i("ExptItem", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseExptItem", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return F;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return G;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Integer.valueOf(this.field_exptId);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f253719r;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f253719r.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("exptId")) {
            this.field_exptId = contentValues.getAsInteger("exptId").intValue();
            if (z16) {
                this.f253728d = true;
            }
        }
        if (contentValues.containsKey("groupId")) {
            this.field_groupId = contentValues.getAsInteger("groupId").intValue();
            if (z16) {
                this.f253729e = true;
            }
        }
        if (contentValues.containsKey("exptSeq")) {
            this.field_exptSeq = contentValues.getAsInteger("exptSeq").intValue();
            if (z16) {
                this.f253730f = true;
            }
        }
        if (contentValues.containsKey("exptContent")) {
            this.field_exptContent = contentValues.getAsString("exptContent");
            if (z16) {
                this.f253731g = true;
            }
        }
        if (contentValues.containsKey("startTime")) {
            this.field_startTime = contentValues.getAsLong("startTime").longValue();
            if (z16) {
                this.f253732h = true;
            }
        }
        if (contentValues.containsKey("endTime")) {
            this.field_endTime = contentValues.getAsLong("endTime").longValue();
            if (z16) {
                this.f253733i = true;
            }
        }
        if (contentValues.containsKey("exptType")) {
            this.field_exptType = contentValues.getAsInteger("exptType").intValue();
            if (z16) {
                this.f253734m = true;
            }
        }
        if (contentValues.containsKey("subType")) {
            this.field_subType = contentValues.getAsInteger("subType").intValue();
            if (z16) {
                this.f253735n = true;
            }
        }
        if (contentValues.containsKey("exptCheckSum")) {
            this.field_exptCheckSum = contentValues.getAsString("exptCheckSum");
            if (z16) {
                this.f253736o = true;
            }
        }
        if (contentValues.containsKey("bucketSrc")) {
            this.field_bucketSrc = contentValues.getAsLong("bucketSrc").longValue();
            if (z16) {
                this.f253737p = true;
            }
        }
        if (contentValues.containsKey("paramHashVal")) {
            this.field_paramHashVal = contentValues.getAsString("paramHashVal");
            if (z16) {
                this.f253738q = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
