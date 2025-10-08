package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class s0 extends ht4.f0 {

    /* renamed from: g, reason: collision with root package name */
    public static final lt4.i0 f252344g;

    /* renamed from: h, reason: collision with root package name */
    public static final String[] f252345h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f252346i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f252347m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f252348n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f252349o;

    /* renamed from: p, reason: collision with root package name */
    public static final ht4.e0 f252350p;

    /* renamed from: q, reason: collision with root package name */
    public static final kt4.e f252351q;

    /* renamed from: d, reason: collision with root package name */
    public boolean f252352d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f252353e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f252354f = true;
    public long field_endTime;
    public String field_sessionName;
    public long field_startTime;

    static {
        lt4.i0 i0Var = new lt4.i0("BackupTempMoveTime");
        f252344g = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f252345h = new String[0];
        f252346i = -22661567;
        f252347m = -2129294769;
        f252348n = -1607243192;
        f252349o = 108705909;
        f252350p = initAutoDBInfo(s0.class);
        f252351q = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[3];
        String[] strArr = new String[4];
        e0Var.f264827c = strArr;
        strArr[0] = "sessionName";
        e0Var.f264828d.put("sessionName", "TEXT default '' ");
        e0Var.f264827c[1] = "startTime";
        e0Var.f264828d.put("startTime", "LONG default '0' ");
        e0Var.f264827c[2] = "endTime";
        e0Var.f264828d.put("endTime", "LONG default '0' ");
        e0Var.f264827c[3] = "rowid";
        e0Var.f264829e = " sessionName TEXT default '' ,  startTime LONG default '0' ,  endTime LONG default '0' ";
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
            if (f252346i == iHashCode) {
                try {
                    this.field_sessionName = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBackupTempMoveTime", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252347m == iHashCode) {
                try {
                    this.field_startTime = cursor.getLong(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBackupTempMoveTime", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252348n == iHashCode) {
                try {
                    this.field_endTime = cursor.getLong(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBackupTempMoveTime", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252349o == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.field_sessionName == null) {
            this.field_sessionName = "";
        }
        if (this.f252352d) {
            contentValues.put("sessionName", this.field_sessionName);
        }
        if (this.f252353e) {
            contentValues.put("startTime", Long.valueOf(this.field_startTime));
        }
        if (this.f252354f) {
            contentValues.put("endTime", Long.valueOf(this.field_endTime));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseBackupTempMoveTime", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS BackupTempMoveTime ( ");
        ht4.e0 e0Var = f252350p;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f252345h) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBackupTempMoveTime", "createTableSql %s", str2);
            i0Var.i("BackupTempMoveTime", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "BackupTempMoveTime", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBackupTempMoveTime", "updateTableSql %s", str3);
            i0Var.i("BackupTempMoveTime", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBackupTempMoveTime", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f252350p;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f252351q;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f252344g;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f252344g.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("sessionName")) {
            this.field_sessionName = contentValues.getAsString("sessionName");
            if (z16) {
                this.f252352d = true;
            }
        }
        if (contentValues.containsKey("startTime")) {
            this.field_startTime = contentValues.getAsLong("startTime").longValue();
            if (z16) {
                this.f252353e = true;
            }
        }
        if (contentValues.containsKey("endTime")) {
            this.field_endTime = contentValues.getAsLong("endTime").longValue();
            if (z16) {
                this.f252354f = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
