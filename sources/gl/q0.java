package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class q0 extends ht4.f0 {

    /* renamed from: g, reason: collision with root package name */
    public static final lt4.i0 f251909g;

    /* renamed from: h, reason: collision with root package name */
    public static final String[] f251910h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f251911i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f251912m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f251913n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f251914o;

    /* renamed from: p, reason: collision with root package name */
    public static final ht4.e0 f251915p;

    /* renamed from: q, reason: collision with root package name */
    public static final kt4.e f251916q;

    /* renamed from: d, reason: collision with root package name */
    public boolean f251917d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f251918e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f251919f = true;
    public String field_deviceId;
    public wq4.fc field_moveTime;
    public String field_sessionName;

    static {
        lt4.i0 i0Var = new lt4.i0("BackupMoveTime");
        f251909g = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f251910h = new String[0];
        f251911i = 1109191185;
        f251912m = -22661567;
        f251913n = -104418754;
        f251914o = 108705909;
        f251915p = initAutoDBInfo(q0.class);
        f251916q = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[3];
        String[] strArr = new String[4];
        e0Var.f264827c = strArr;
        strArr[0] = "deviceId";
        e0Var.f264828d.put("deviceId", "TEXT default '' ");
        e0Var.f264827c[1] = "sessionName";
        e0Var.f264828d.put("sessionName", "TEXT default '' ");
        e0Var.f264827c[2] = "moveTime";
        e0Var.f264828d.put("moveTime", "BLOB default '' ");
        e0Var.f264827c[3] = "rowid";
        e0Var.f264829e = " deviceId TEXT default '' ,  sessionName TEXT default '' ,  moveTime BLOB default '' ";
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
            if (f251911i == iHashCode) {
                try {
                    this.field_deviceId = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBackupMoveTime", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251912m == iHashCode) {
                try {
                    this.field_sessionName = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBackupMoveTime", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251913n == iHashCode) {
                try {
                    byte[] blob = cursor.getBlob(i16);
                    if (blob != null && blob.length > 0) {
                        this.field_moveTime = (wq4.fc) new wq4.fc().parseFrom(blob);
                    }
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBackupMoveTime", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251914o == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.field_deviceId == null) {
            this.field_deviceId = "";
        }
        if (this.f251917d) {
            contentValues.put("deviceId", this.field_deviceId);
        }
        if (this.field_sessionName == null) {
            this.field_sessionName = "";
        }
        if (this.f251918e) {
            contentValues.put("sessionName", this.field_sessionName);
        }
        if (this.f251919f) {
            wq4.fc fcVar = this.field_moveTime;
            if (fcVar != null) {
                try {
                    contentValues.put("moveTime", fcVar.toByteArray());
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseBackupMoveTime", e16.getMessage(), null);
                }
            } else {
                contentValues.put("moveTime", (byte[]) null);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseBackupMoveTime", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS BackupMoveTime ( ");
        ht4.e0 e0Var = f251915p;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f251910h) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBackupMoveTime", "createTableSql %s", str2);
            i0Var.i("BackupMoveTime", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "BackupMoveTime", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBackupMoveTime", "updateTableSql %s", str3);
            i0Var.i("BackupMoveTime", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBackupMoveTime", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f251915p;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f251916q;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f251909g;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f251909g.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("deviceId")) {
            this.field_deviceId = contentValues.getAsString("deviceId");
            if (z16) {
                this.f251917d = true;
            }
        }
        if (contentValues.containsKey("sessionName")) {
            this.field_sessionName = contentValues.getAsString("sessionName");
            if (z16) {
                this.f251918e = true;
            }
        }
        if (contentValues.containsKey("moveTime")) {
            try {
                byte[] asByteArray = contentValues.getAsByteArray("moveTime");
                if (asByteArray != null && asByteArray.length > 0) {
                    this.field_moveTime = (wq4.fc) new wq4.fc().parseFrom(asByteArray);
                    if (z16) {
                        this.f251919f = true;
                    }
                }
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseBackupMoveTime", e16.getMessage(), null);
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
