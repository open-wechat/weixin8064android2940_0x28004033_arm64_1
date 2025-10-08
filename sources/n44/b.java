package n44;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import ht4.e0;
import ht4.f0;
import ht4.l0;
import java.lang.reflect.Field;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import lt4.i0;

/* loaded from: classes4.dex */
public class b extends f0 {

    /* renamed from: h, reason: collision with root package name */
    public static final i0 f308706h;

    /* renamed from: i, reason: collision with root package name */
    public static final String[] f308707i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f308708m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f308709n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f308710o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f308711p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f308712q;

    /* renamed from: r, reason: collision with root package name */
    public static final e0 f308713r;

    /* renamed from: s, reason: collision with root package name */
    public static final kt4.e f308714s;
    public String field_guardianUserName;
    public String field_ticket;
    public long field_time;
    public String field_wardUserName;

    /* renamed from: d, reason: collision with root package name */
    public boolean f308715d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f308716e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f308717f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f308718g = true;

    static {
        i0 i0Var = new i0("TeenModeBindGuardian");
        f308706h = i0Var;
        String tableName = i0Var.f300486a;
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        f308707i = new String[0];
        f308708m = -356714073;
        f308709n = -1516193902;
        f308710o = -873960692;
        f308711p = 3560141;
        f308712q = 108705909;
        f308713r = initAutoDBInfo(b.class);
        f308714s = new kt4.e();
    }

    public static e0 initAutoDBInfo(Class cls) {
        e0 e0Var = new e0();
        e0Var.f264825a = new Field[4];
        String[] strArr = new String[5];
        e0Var.f264827c = strArr;
        strArr[0] = "guardianUserName";
        e0Var.f264828d.put("guardianUserName", "TEXT");
        e0Var.f264827c[1] = "wardUserName";
        e0Var.f264828d.put("wardUserName", "TEXT");
        e0Var.f264827c[2] = "ticket";
        e0Var.f264828d.put("ticket", "TEXT");
        e0Var.f264827c[3] = "time";
        e0Var.f264828d.put("time", "LONG");
        e0Var.f264827c[4] = "rowid";
        e0Var.f264829e = " guardianUserName TEXT,  wardUserName TEXT,  ticket TEXT,  time LONG";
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
            if (f308708m == iHashCode) {
                try {
                    this.field_guardianUserName = cursor.getString(i16);
                } catch (Throwable th6) {
                    m2.n("MicroMsg.SDK.BaseTeenModeBindGuardian", th6, "convertFrom %s", columnNames[i16]);
                    String str = z.f182616a;
                }
            } else if (f308709n == iHashCode) {
                try {
                    this.field_wardUserName = cursor.getString(i16);
                } catch (Throwable th7) {
                    m2.n("MicroMsg.SDK.BaseTeenModeBindGuardian", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = z.f182616a;
                }
            } else if (f308710o == iHashCode) {
                try {
                    this.field_ticket = cursor.getString(i16);
                } catch (Throwable th8) {
                    m2.n("MicroMsg.SDK.BaseTeenModeBindGuardian", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = z.f182616a;
                }
            } else if (f308711p == iHashCode) {
                try {
                    this.field_time = cursor.getLong(i16);
                } catch (Throwable th9) {
                    m2.n("MicroMsg.SDK.BaseTeenModeBindGuardian", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = z.f182616a;
                }
            } else if (f308712q == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f308715d) {
            contentValues.put("guardianUserName", this.field_guardianUserName);
        }
        if (this.f308716e) {
            contentValues.put("wardUserName", this.field_wardUserName);
        }
        if (this.f308717f) {
            contentValues.put("ticket", this.field_ticket);
        }
        if (this.f308718g) {
            contentValues.put("time", Long.valueOf(this.field_time));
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
            m2.e("MicroMsg.SDK.BaseTeenModeBindGuardian", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS TeenModeBindGuardian ( ");
        e0 e0Var = f308713r;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f308707i) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            m2.j("MicroMsg.SDK.BaseTeenModeBindGuardian", "createTableSql %s", str2);
            i0Var.i("TeenModeBindGuardian", str2);
        }
        for (String str3 : l0.getUpdateSQLs(e0Var, "TeenModeBindGuardian", i0Var)) {
            m2.j("MicroMsg.SDK.BaseTeenModeBindGuardian", "updateTableSql %s", str3);
            i0Var.i("TeenModeBindGuardian", str3);
        }
        m2.j("MicroMsg.SDK.BaseTeenModeBindGuardian", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public e0 getDBInfo() {
        return f308713r;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f308714s;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public i0 getTable() {
        return f308706h;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f308706h.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("guardianUserName")) {
            this.field_guardianUserName = contentValues.getAsString("guardianUserName");
            if (z16) {
                this.f308715d = true;
            }
        }
        if (contentValues.containsKey("wardUserName")) {
            this.field_wardUserName = contentValues.getAsString("wardUserName");
            if (z16) {
                this.f308716e = true;
            }
        }
        if (contentValues.containsKey("ticket")) {
            this.field_ticket = contentValues.getAsString("ticket");
            if (z16) {
                this.f308717f = true;
            }
        }
        if (contentValues.containsKey("time")) {
            this.field_time = contentValues.getAsLong("time").longValue();
            if (z16) {
                this.f308718g = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
