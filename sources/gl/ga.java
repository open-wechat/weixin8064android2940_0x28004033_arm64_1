package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.google.android.gms.measurement.AppMeasurement;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ga extends ht4.f0 {

    /* renamed from: h, reason: collision with root package name */
    public static final lt4.i0 f249718h;

    /* renamed from: i, reason: collision with root package name */
    public static final String[] f249719i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f249720m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f249721n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f249722o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f249723p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f249724q;

    /* renamed from: r, reason: collision with root package name */
    public static final ht4.e0 f249725r;

    /* renamed from: s, reason: collision with root package name */
    public static final kt4.e f249726s;
    public byte[] field_draft;
    public int field_extFlag;
    public String field_key;
    public long field_timestamp;

    /* renamed from: d, reason: collision with root package name */
    public boolean f249727d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f249728e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f249729f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f249730g = true;

    static {
        lt4.i0 i0Var = new lt4.i0("SnsDraft");
        f249718h = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f249719i = new String[0];
        f249720m = 106079;
        f249721n = 55126294;
        f249722o = -1306589907;
        f249723p = 95844769;
        f249724q = 108705909;
        f249725r = initAutoDBInfo(ga.class);
        f249726s = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[4];
        String[] strArr = new String[5];
        e0Var.f264827c = strArr;
        strArr[0] = "key";
        e0Var.f264828d.put("key", "TEXT default ''  PRIMARY KEY ");
        e0Var.f264826b = "key";
        e0Var.f264827c[1] = AppMeasurement.Param.TIMESTAMP;
        e0Var.f264828d.put(AppMeasurement.Param.TIMESTAMP, "LONG default '0' ");
        e0Var.f264827c[2] = "extFlag";
        e0Var.f264828d.put("extFlag", "INTEGER default '0' ");
        e0Var.f264827c[3] = "draft";
        e0Var.f264828d.put("draft", "BLOB");
        e0Var.f264827c[4] = "rowid";
        e0Var.f264829e = " key TEXT default ''  PRIMARY KEY ,  timestamp LONG default '0' ,  extFlag INTEGER default '0' ,  draft BLOB";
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
            if (f249720m == iHashCode) {
                try {
                    this.field_key = cursor.getString(i16);
                    this.f249727d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsDraft", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249721n == iHashCode) {
                try {
                    this.field_timestamp = cursor.getLong(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsDraft", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249722o == iHashCode) {
                try {
                    this.field_extFlag = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsDraft", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249723p == iHashCode) {
                try {
                    this.field_draft = cursor.getBlob(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsDraft", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249724q == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.field_key == null) {
            this.field_key = "";
        }
        if (this.f249727d) {
            contentValues.put("key", this.field_key);
        }
        if (this.f249728e) {
            contentValues.put(AppMeasurement.Param.TIMESTAMP, Long.valueOf(this.field_timestamp));
        }
        if (this.f249729f) {
            contentValues.put("extFlag", Integer.valueOf(this.field_extFlag));
        }
        if (this.f249730g) {
            contentValues.put("draft", this.field_draft);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseSnsDraft", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS SnsDraft ( ");
        ht4.e0 e0Var = f249725r;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f249719i) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseSnsDraft", "createTableSql %s", str2);
            i0Var.i("SnsDraft", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "SnsDraft", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseSnsDraft", "updateTableSql %s", str3);
            i0Var.i("SnsDraft", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseSnsDraft", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f249725r;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f249726s;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_key;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f249718h;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f249718h.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("key")) {
            this.field_key = contentValues.getAsString("key");
            if (z16) {
                this.f249727d = true;
            }
        }
        if (contentValues.containsKey(AppMeasurement.Param.TIMESTAMP)) {
            this.field_timestamp = contentValues.getAsLong(AppMeasurement.Param.TIMESTAMP).longValue();
            if (z16) {
                this.f249728e = true;
            }
        }
        if (contentValues.containsKey("extFlag")) {
            this.field_extFlag = contentValues.getAsInteger("extFlag").intValue();
            if (z16) {
                this.f249729f = true;
            }
        }
        if (contentValues.containsKey("draft")) {
            this.field_draft = contentValues.getAsByteArray("draft");
            if (z16) {
                this.f249730g = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
