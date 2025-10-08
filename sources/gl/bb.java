package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class bb extends ht4.f0 {
    public static final int A;
    public static final ht4.e0 B;
    public static final kt4.e C;

    /* renamed from: p */
    public static final lt4.i0 f248567p;

    /* renamed from: q */
    public static final String[] f248568q;

    /* renamed from: r */
    public static final int f248569r;

    /* renamed from: s */
    public static final int f248570s;

    /* renamed from: t */
    public static final int f248571t;

    /* renamed from: u */
    public static final int f248572u;

    /* renamed from: v */
    public static final int f248573v;

    /* renamed from: w */
    public static final int f248574w;

    /* renamed from: x */
    public static final int f248575x;

    /* renamed from: y */
    public static final int f248576y;

    /* renamed from: z */
    public static final int f248577z;
    public String field_appId;
    public int field_busiType;
    public long field_createTime;
    public String field_dataJson;
    public long field_expireTime;
    public String field_msgId;
    public int field_msgType;
    public int field_opType;
    public long field_receiveTime;

    /* renamed from: d */
    public boolean f248578d = true;

    /* renamed from: e */
    public boolean f248579e = true;

    /* renamed from: f */
    public boolean f248580f = true;

    /* renamed from: g */
    public boolean f248581g = true;

    /* renamed from: h */
    public boolean f248582h = true;

    /* renamed from: i */
    public boolean f248583i = true;

    /* renamed from: m */
    public boolean f248584m = true;

    /* renamed from: n */
    public boolean f248585n = true;

    /* renamed from: o */
    public boolean f248586o = true;

    static {
        lt4.i0 i0Var = new lt4.i0("TipsMsgInfo");
        f248567p = i0Var;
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
        f248568q = new String[0];
        f248569r = 93028124;
        f248570s = 1369213417;
        f248571t = -2103439280;
        f248572u = -834724724;
        f248573v = -1011074885;
        f248574w = 104191100;
        f248575x = -1147586365;
        f248576y = 1343750747;
        f248577z = 1788767154;
        A = 108705909;
        B = initAutoDBInfo(bb.class);
        C = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[9];
        String[] strArr = new String[10];
        e0Var.f264827c = strArr;
        strArr[0] = "appId";
        e0Var.f264828d.put("appId", "TEXT");
        e0Var.f264827c[1] = "createTime";
        e0Var.f264828d.put("createTime", "LONG");
        e0Var.f264827c[2] = "receiveTime";
        e0Var.f264828d.put("receiveTime", "LONG");
        e0Var.f264827c[3] = "expireTime";
        e0Var.f264828d.put("expireTime", "LONG");
        e0Var.f264827c[4] = "opType";
        e0Var.f264828d.put("opType", "INTEGER");
        e0Var.f264827c[5] = "msgId";
        e0Var.f264828d.put("msgId", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "msgId";
        e0Var.f264827c[6] = "busiType";
        e0Var.f264828d.put("busiType", "INTEGER");
        e0Var.f264827c[7] = "msgType";
        e0Var.f264828d.put("msgType", "INTEGER");
        e0Var.f264827c[8] = "dataJson";
        e0Var.f264828d.put("dataJson", "TEXT");
        e0Var.f264827c[9] = "rowid";
        e0Var.f264829e = " appId TEXT,  createTime LONG,  receiveTime LONG,  expireTime LONG,  opType INTEGER,  msgId TEXT PRIMARY KEY ,  busiType INTEGER,  msgType INTEGER,  dataJson TEXT";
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
            if (f248569r == iHashCode) {
                try {
                    this.field_appId = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseTipsMsgInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248570s == iHashCode) {
                try {
                    this.field_createTime = cursor.getLong(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseTipsMsgInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248571t == iHashCode) {
                try {
                    this.field_receiveTime = cursor.getLong(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseTipsMsgInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248572u == iHashCode) {
                try {
                    this.field_expireTime = cursor.getLong(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseTipsMsgInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248573v == iHashCode) {
                try {
                    this.field_opType = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseTipsMsgInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248574w == iHashCode) {
                try {
                    this.field_msgId = cursor.getString(i16);
                    this.f248583i = true;
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseTipsMsgInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248575x == iHashCode) {
                try {
                    this.field_busiType = cursor.getInt(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseTipsMsgInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248576y == iHashCode) {
                try {
                    this.field_msgType = cursor.getInt(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseTipsMsgInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248577z == iHashCode) {
                try {
                    this.field_dataJson = cursor.getString(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseTipsMsgInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f248578d) {
            contentValues.put("appId", this.field_appId);
        }
        if (this.f248579e) {
            contentValues.put("createTime", Long.valueOf(this.field_createTime));
        }
        if (this.f248580f) {
            contentValues.put("receiveTime", Long.valueOf(this.field_receiveTime));
        }
        if (this.f248581g) {
            contentValues.put("expireTime", Long.valueOf(this.field_expireTime));
        }
        if (this.f248582h) {
            contentValues.put("opType", Integer.valueOf(this.field_opType));
        }
        if (this.f248583i) {
            contentValues.put("msgId", this.field_msgId);
        }
        if (this.f248584m) {
            contentValues.put("busiType", Integer.valueOf(this.field_busiType));
        }
        if (this.f248585n) {
            contentValues.put("msgType", Integer.valueOf(this.field_msgType));
        }
        if (this.f248586o) {
            contentValues.put("dataJson", this.field_dataJson);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseTipsMsgInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS TipsMsgInfo ( ");
        ht4.e0 e0Var = B;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f248568q) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseTipsMsgInfo", "createTableSql %s", str2);
            i0Var.i("TipsMsgInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "TipsMsgInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseTipsMsgInfo", "updateTableSql %s", str3);
            i0Var.i("TipsMsgInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseTipsMsgInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return B;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return C;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_msgId;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f248567p;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f248567p.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("appId")) {
            this.field_appId = contentValues.getAsString("appId");
            if (z16) {
                this.f248578d = true;
            }
        }
        if (contentValues.containsKey("createTime")) {
            this.field_createTime = contentValues.getAsLong("createTime").longValue();
            if (z16) {
                this.f248579e = true;
            }
        }
        if (contentValues.containsKey("receiveTime")) {
            this.field_receiveTime = contentValues.getAsLong("receiveTime").longValue();
            if (z16) {
                this.f248580f = true;
            }
        }
        if (contentValues.containsKey("expireTime")) {
            this.field_expireTime = contentValues.getAsLong("expireTime").longValue();
            if (z16) {
                this.f248581g = true;
            }
        }
        if (contentValues.containsKey("opType")) {
            this.field_opType = contentValues.getAsInteger("opType").intValue();
            if (z16) {
                this.f248582h = true;
            }
        }
        if (contentValues.containsKey("msgId")) {
            this.field_msgId = contentValues.getAsString("msgId");
            if (z16) {
                this.f248583i = true;
            }
        }
        if (contentValues.containsKey("busiType")) {
            this.field_busiType = contentValues.getAsInteger("busiType").intValue();
            if (z16) {
                this.f248584m = true;
            }
        }
        if (contentValues.containsKey("msgType")) {
            this.field_msgType = contentValues.getAsInteger("msgType").intValue();
            if (z16) {
                this.f248585n = true;
            }
        }
        if (contentValues.containsKey("dataJson")) {
            this.field_dataJson = contentValues.getAsString("dataJson");
            if (z16) {
                this.f248586o = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
