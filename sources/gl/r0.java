package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class r0 extends ht4.f0 {

    /* renamed from: f, reason: collision with root package name */
    public static final lt4.i0 f252129f;

    /* renamed from: g, reason: collision with root package name */
    public static final String[] f252130g;

    /* renamed from: h, reason: collision with root package name */
    public static final int f252131h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f252132i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f252133m;

    /* renamed from: n, reason: collision with root package name */
    public static final ht4.e0 f252134n;

    /* renamed from: o, reason: collision with root package name */
    public static final kt4.e f252135o;

    /* renamed from: d, reason: collision with root package name */
    public boolean f252136d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f252137e = true;
    public String field_msgListDataId;
    public String field_sessionName;

    static {
        lt4.i0 i0Var = new lt4.i0("BackupRecoverMsgListDataId");
        f252129f = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f252130g = new String[0];
        f252131h = 1552595716;
        f252132i = -22661567;
        f252133m = 108705909;
        f252134n = initAutoDBInfo(r0.class);
        f252135o = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[2];
        String[] strArr = new String[3];
        e0Var.f264827c = strArr;
        strArr[0] = "msgListDataId";
        e0Var.f264828d.put("msgListDataId", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "msgListDataId";
        e0Var.f264827c[1] = "sessionName";
        e0Var.f264828d.put("sessionName", "TEXT default '' ");
        e0Var.f264827c[2] = "rowid";
        e0Var.f264829e = " msgListDataId TEXT PRIMARY KEY ,  sessionName TEXT default '' ";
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
            if (f252131h == iHashCode) {
                try {
                    this.field_msgListDataId = cursor.getString(i16);
                    this.f252136d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBackupRecoverMsgListDataId", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252132i == iHashCode) {
                try {
                    this.field_sessionName = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBackupRecoverMsgListDataId", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252133m == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f252136d) {
            contentValues.put("msgListDataId", this.field_msgListDataId);
        }
        if (this.field_sessionName == null) {
            this.field_sessionName = "";
        }
        if (this.f252137e) {
            contentValues.put("sessionName", this.field_sessionName);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseBackupRecoverMsgListDataId", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS BackupRecoverMsgListDataId ( ");
        ht4.e0 e0Var = f252134n;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f252130g) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBackupRecoverMsgListDataId", "createTableSql %s", str2);
            i0Var.i("BackupRecoverMsgListDataId", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "BackupRecoverMsgListDataId", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBackupRecoverMsgListDataId", "updateTableSql %s", str3);
            i0Var.i("BackupRecoverMsgListDataId", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBackupRecoverMsgListDataId", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f252134n;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f252135o;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_msgListDataId;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f252129f;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f252129f.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("msgListDataId")) {
            this.field_msgListDataId = contentValues.getAsString("msgListDataId");
            if (z16) {
                this.f252136d = true;
            }
        }
        if (contentValues.containsKey("sessionName")) {
            this.field_sessionName = contentValues.getAsString("sessionName");
            if (z16) {
                this.f252137e = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
