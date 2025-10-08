package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class t3 extends ht4.f0 {

    /* renamed from: m */
    public static final lt4.i0 f252592m;

    /* renamed from: n */
    public static final String[] f252593n;

    /* renamed from: o */
    public static final int f252594o;

    /* renamed from: p */
    public static final int f252595p;

    /* renamed from: q */
    public static final int f252596q;

    /* renamed from: r */
    public static final int f252597r;

    /* renamed from: s */
    public static final int f252598s;

    /* renamed from: t */
    public static final int f252599t;

    /* renamed from: u */
    public static final int f252600u;

    /* renamed from: v */
    public static final ht4.e0 f252601v;

    /* renamed from: w */
    public static final kt4.e f252602w;
    public long field_createTime;
    public String field_localId;
    public int field_pendingReason;
    public String field_subType;
    public int field_type;
    public String field_valuesJSON;

    /* renamed from: d */
    public boolean f252603d = true;

    /* renamed from: e */
    public boolean f252604e = true;

    /* renamed from: f */
    public boolean f252605f = true;

    /* renamed from: g */
    public boolean f252606g = true;

    /* renamed from: h */
    public boolean f252607h = true;

    /* renamed from: i */
    public boolean f252608i = true;

    static {
        lt4.i0 i0Var = new lt4.i0("FinderConsumeNewXmlData");
        f252592m = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f252593n = new String[0];
        f252594o = 338409958;
        f252595p = -1868521062;
        f252596q = 2060525834;
        f252597r = 377305787;
        f252598s = 1369213417;
        f252599t = 3575610;
        f252600u = 108705909;
        f252601v = initAutoDBInfo(t3.class);
        f252602w = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[6];
        String[] strArr = new String[7];
        e0Var.f264827c = strArr;
        strArr[0] = d4.COL_LOCALID;
        e0Var.f264828d.put(d4.COL_LOCALID, "TEXT");
        e0Var.f264827c[1] = "subType";
        e0Var.f264828d.put("subType", "TEXT default '' ");
        e0Var.f264827c[2] = "valuesJSON";
        e0Var.f264828d.put("valuesJSON", "TEXT default '[object Object]' ");
        e0Var.f264827c[3] = "pendingReason";
        e0Var.f264828d.put("pendingReason", "INTEGER");
        e0Var.f264827c[4] = "createTime";
        e0Var.f264828d.put("createTime", "LONG");
        e0Var.f264827c[5] = "type";
        e0Var.f264828d.put("type", "INTEGER");
        e0Var.f264827c[6] = "rowid";
        e0Var.f264829e = " localId TEXT,  subType TEXT default '' ,  valuesJSON TEXT default '[object Object]' ,  pendingReason INTEGER,  createTime LONG,  type INTEGER";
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
            if (f252594o == iHashCode) {
                try {
                    this.field_localId = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderConsumeNewXmlData", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252595p == iHashCode) {
                try {
                    this.field_subType = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderConsumeNewXmlData", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252596q == iHashCode) {
                try {
                    this.field_valuesJSON = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderConsumeNewXmlData", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252597r == iHashCode) {
                try {
                    this.field_pendingReason = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderConsumeNewXmlData", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252598s == iHashCode) {
                try {
                    this.field_createTime = cursor.getLong(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderConsumeNewXmlData", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252599t == iHashCode) {
                try {
                    this.field_type = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderConsumeNewXmlData", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252600u == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f252603d) {
            contentValues.put(d4.COL_LOCALID, this.field_localId);
        }
        if (this.field_subType == null) {
            this.field_subType = "";
        }
        if (this.f252604e) {
            contentValues.put("subType", this.field_subType);
        }
        if (this.field_valuesJSON == null) {
            this.field_valuesJSON = "[object Object]";
        }
        if (this.f252605f) {
            contentValues.put("valuesJSON", this.field_valuesJSON);
        }
        if (this.f252606g) {
            contentValues.put("pendingReason", Integer.valueOf(this.field_pendingReason));
        }
        if (this.f252607h) {
            contentValues.put("createTime", Long.valueOf(this.field_createTime));
        }
        if (this.f252608i) {
            contentValues.put("type", Integer.valueOf(this.field_type));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderConsumeNewXmlData", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS FinderConsumeNewXmlData ( ");
        ht4.e0 e0Var = f252601v;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f252593n) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderConsumeNewXmlData", "createTableSql %s", str2);
            i0Var.i("FinderConsumeNewXmlData", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "FinderConsumeNewXmlData", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderConsumeNewXmlData", "updateTableSql %s", str3);
            i0Var.i("FinderConsumeNewXmlData", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderConsumeNewXmlData", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f252601v;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f252602w;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f252592m;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f252592m.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey(d4.COL_LOCALID)) {
            this.field_localId = contentValues.getAsString(d4.COL_LOCALID);
            if (z16) {
                this.f252603d = true;
            }
        }
        if (contentValues.containsKey("subType")) {
            this.field_subType = contentValues.getAsString("subType");
            if (z16) {
                this.f252604e = true;
            }
        }
        if (contentValues.containsKey("valuesJSON")) {
            this.field_valuesJSON = contentValues.getAsString("valuesJSON");
            if (z16) {
                this.f252605f = true;
            }
        }
        if (contentValues.containsKey("pendingReason")) {
            this.field_pendingReason = contentValues.getAsInteger("pendingReason").intValue();
            if (z16) {
                this.f252606g = true;
            }
        }
        if (contentValues.containsKey("createTime")) {
            this.field_createTime = contentValues.getAsLong("createTime").longValue();
            if (z16) {
                this.f252607h = true;
            }
        }
        if (contentValues.containsKey("type")) {
            this.field_type = contentValues.getAsInteger("type").intValue();
            if (z16) {
                this.f252608i = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
