package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.LinkedList;
import org.json.JSONObject;
import wq4.eg4;

/* loaded from: classes6.dex */
public class a8 extends ht4.f0 {

    /* renamed from: m */
    public static final lt4.i0 f248247m;

    /* renamed from: n */
    public static final lt4.a f248248n;

    /* renamed from: o */
    public static final lt4.a f248249o;

    /* renamed from: p */
    public static final lt4.a f248250p;

    /* renamed from: q */
    public static final String[] f248251q;

    /* renamed from: r */
    public static final int f248252r;

    /* renamed from: s */
    public static final int f248253s;

    /* renamed from: t */
    public static final int f248254t;

    /* renamed from: u */
    public static final int f248255u;

    /* renamed from: v */
    public static final int f248256v;

    /* renamed from: w */
    public static final int f248257w;

    /* renamed from: x */
    public static final int f248258x;

    /* renamed from: y */
    public static final ht4.e0 f248259y;

    /* renamed from: z */
    public static final kt4.e f248260z;
    public long field_createTime;
    public byte[] field_data;
    public String field_id;
    public eg4 field_showData;
    public int field_type;
    public long field_updateTime;

    /* renamed from: d */
    public boolean f248261d = true;

    /* renamed from: e */
    public boolean f248262e = true;

    /* renamed from: f */
    public boolean f248263f = true;

    /* renamed from: g */
    public boolean f248264g = true;

    /* renamed from: h */
    public boolean f248265h = true;

    /* renamed from: i */
    public boolean f248266i = true;

    static {
        lt4.i0 i0Var = new lt4.i0("MultiTaskInfo");
        f248247m = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f248248n = new lt4.a(d4.COL_ID, "string", tableName, "");
        f248249o = new lt4.a("type", "int", tableName, "");
        f248250p = new lt4.a("createTime", "long", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f248251q = new String[0];
        f248252r = 3355;
        f248253s = 3575610;
        f248254t = 1369213417;
        f248255u = -295931082;
        f248256v = -339314617;
        f248257w = 3076010;
        f248258x = 108705909;
        f248259y = initAutoDBInfo(a8.class);
        f248260z = new kt4.e();
    }

    public static void createTable(ht4.i0 i0Var) {
        if (i0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseMultiTaskInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS MultiTaskInfo ( ");
        ht4.e0 e0Var = f248259y;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f248251q) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseMultiTaskInfo", "createTableSql %s", str2);
            i0Var.i("MultiTaskInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "MultiTaskInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseMultiTaskInfo", "updateTableSql %s", str3);
            i0Var.i("MultiTaskInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseMultiTaskInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[6];
        String[] strArr = new String[7];
        e0Var.f264827c = strArr;
        strArr[0] = d4.COL_ID;
        e0Var.f264828d.put(d4.COL_ID, "TEXT PRIMARY KEY ");
        e0Var.f264826b = d4.COL_ID;
        e0Var.f264827c[1] = "type";
        e0Var.f264828d.put("type", "INTEGER default '0' ");
        e0Var.f264827c[2] = "createTime";
        e0Var.f264828d.put("createTime", "LONG default '0' ");
        e0Var.f264827c[3] = d4.COL_UPDATETIME;
        e0Var.f264828d.put(d4.COL_UPDATETIME, "LONG default '0' ");
        e0Var.f264827c[4] = "showData";
        e0Var.f264828d.put("showData", "BLOB");
        e0Var.f264827c[5] = "data";
        e0Var.f264828d.put("data", "BLOB default '' ");
        e0Var.f264827c[6] = "rowid";
        e0Var.f264829e = " id TEXT PRIMARY KEY ,  type INTEGER default '0' ,  createTime LONG default '0' ,  updateTime LONG default '0' ,  showData BLOB,  data BLOB default '' ";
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
            if (f248252r == iHashCode) {
                try {
                    this.field_id = cursor.getString(i16);
                    this.f248261d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMultiTaskInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248253s == iHashCode) {
                try {
                    this.field_type = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMultiTaskInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248254t == iHashCode) {
                try {
                    this.field_createTime = cursor.getLong(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMultiTaskInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248255u == iHashCode) {
                try {
                    this.field_updateTime = cursor.getLong(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMultiTaskInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248256v == iHashCode) {
                try {
                    byte[] blob = cursor.getBlob(i16);
                    if (blob != null && blob.length > 0) {
                        this.field_showData = (eg4) new eg4().parseFrom(blob);
                    }
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMultiTaskInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248257w == iHashCode) {
                try {
                    this.field_data = cursor.getBlob(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMultiTaskInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248258x == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f248261d) {
            contentValues.put(d4.COL_ID, this.field_id);
        }
        if (this.f248262e) {
            contentValues.put("type", Integer.valueOf(this.field_type));
        }
        if (this.f248263f) {
            contentValues.put("createTime", Long.valueOf(this.field_createTime));
        }
        if (this.f248264g) {
            contentValues.put(d4.COL_UPDATETIME, Long.valueOf(this.field_updateTime));
        }
        if (this.f248265h) {
            eg4 eg4Var = this.field_showData;
            if (eg4Var != null) {
                try {
                    contentValues.put("showData", eg4Var.toByteArray());
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseMultiTaskInfo", e16.getMessage(), null);
                }
            } else {
                contentValues.put("showData", (byte[]) null);
            }
        }
        if (this.f248266i) {
            contentValues.put("data", this.field_data);
        }
        long j16 = this.systemRowid;
        if (j16 > 0) {
            contentValues.put("rowid", Long.valueOf(j16));
        }
        return contentValues;
    }

    @Override // ht4.f0
    public void createMyTable(ht4.i0 i0Var) {
        createTable(i0Var);
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f248259y;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f248260z;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_id;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f248247m;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f248247m.f300486a;
    }

    @Override // ht4.f0
    /* renamed from: y0 */
    public JSONObject toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            oy0.f.b(jSONObject, d4.COL_ID, this.field_id);
            oy0.f.b(jSONObject, "type", Integer.valueOf(this.field_type));
            oy0.f.b(jSONObject, "createTime", Long.valueOf(this.field_createTime));
            oy0.f.b(jSONObject, d4.COL_UPDATETIME, Long.valueOf(this.field_updateTime));
            oy0.f.b(jSONObject, "showData", this.field_showData);
            oy0.f.b(jSONObject, "data", this.field_data);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey(d4.COL_ID)) {
            this.field_id = contentValues.getAsString(d4.COL_ID);
            if (z16) {
                this.f248261d = true;
            }
        }
        if (contentValues.containsKey("type")) {
            this.field_type = contentValues.getAsInteger("type").intValue();
            if (z16) {
                this.f248262e = true;
            }
        }
        if (contentValues.containsKey("createTime")) {
            this.field_createTime = contentValues.getAsLong("createTime").longValue();
            if (z16) {
                this.f248263f = true;
            }
        }
        if (contentValues.containsKey(d4.COL_UPDATETIME)) {
            this.field_updateTime = contentValues.getAsLong(d4.COL_UPDATETIME).longValue();
            if (z16) {
                this.f248264g = true;
            }
        }
        if (contentValues.containsKey("showData")) {
            try {
                byte[] asByteArray = contentValues.getAsByteArray("showData");
                if (asByteArray != null && asByteArray.length > 0) {
                    this.field_showData = (eg4) new eg4().parseFrom(asByteArray);
                    if (z16) {
                        this.f248265h = true;
                    }
                }
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseMultiTaskInfo", e16.getMessage(), null);
            }
        }
        if (contentValues.containsKey("data")) {
            this.field_data = contentValues.getAsByteArray("data");
            if (z16) {
                this.f248266i = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
