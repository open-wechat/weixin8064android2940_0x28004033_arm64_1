package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class z2 extends ht4.f0 {

    /* renamed from: f, reason: collision with root package name */
    public static final lt4.i0 f253941f;

    /* renamed from: g, reason: collision with root package name */
    public static final String[] f253942g;

    /* renamed from: h, reason: collision with root package name */
    public static final int f253943h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f253944i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f253945m;

    /* renamed from: n, reason: collision with root package name */
    public static final ht4.e0 f253946n;

    /* renamed from: o, reason: collision with root package name */
    public static final kt4.e f253947o;

    /* renamed from: d, reason: collision with root package name */
    public boolean f253948d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f253949e = true;
    public int field_exptId;
    public String field_exptKey;

    static {
        lt4.i0 i0Var = new lt4.i0("ExptKeyMapId");
        f253941f = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f253942g = new String[0];
        f253943h = -1308945176;
        f253944i = -1289150094;
        f253945m = 108705909;
        f253946n = initAutoDBInfo(z2.class);
        f253947o = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[2];
        String[] strArr = new String[3];
        e0Var.f264827c = strArr;
        strArr[0] = "exptKey";
        e0Var.f264828d.put("exptKey", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "exptKey";
        e0Var.f264827c[1] = "exptId";
        e0Var.f264828d.put("exptId", "INTEGER");
        e0Var.f264827c[2] = "rowid";
        e0Var.f264829e = " exptKey TEXT PRIMARY KEY ,  exptId INTEGER";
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
            if (f253943h == iHashCode) {
                try {
                    this.field_exptKey = cursor.getString(i16);
                    this.f253948d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseExptKeyMapId", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253944i == iHashCode) {
                try {
                    this.field_exptId = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseExptKeyMapId", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253945m == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f253948d) {
            contentValues.put("exptKey", this.field_exptKey);
        }
        if (this.f253949e) {
            contentValues.put("exptId", Integer.valueOf(this.field_exptId));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseExptKeyMapId", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS ExptKeyMapId ( ");
        ht4.e0 e0Var = f253946n;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f253942g) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseExptKeyMapId", "createTableSql %s", str2);
            i0Var.i("ExptKeyMapId", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "ExptKeyMapId", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseExptKeyMapId", "updateTableSql %s", str3);
            i0Var.i("ExptKeyMapId", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseExptKeyMapId", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f253946n;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f253947o;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_exptKey;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f253941f;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f253941f.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("exptKey")) {
            this.field_exptKey = contentValues.getAsString("exptKey");
            if (z16) {
                this.f253948d = true;
            }
        }
        if (contentValues.containsKey("exptId")) {
            this.field_exptId = contentValues.getAsInteger("exptId").intValue();
            if (z16) {
                this.f253949e = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
