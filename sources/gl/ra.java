package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ra extends ht4.f0 {

    /* renamed from: g, reason: collision with root package name */
    public static final lt4.i0 f252290g;

    /* renamed from: h, reason: collision with root package name */
    public static final String[] f252291h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f252292i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f252293m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f252294n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f252295o;

    /* renamed from: p, reason: collision with root package name */
    public static final ht4.e0 f252296p;

    /* renamed from: q, reason: collision with root package name */
    public static final kt4.e f252297q;

    /* renamed from: d, reason: collision with root package name */
    public boolean f252298d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f252299e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f252300f = true;
    public long field_groupId;
    public byte[] field_groupStrcut;
    public int field_groupTime;

    static {
        lt4.i0 i0Var = new lt4.i0("SnsWsFoldGroupDetail");
        f252290g = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f252291h = new String[0];
        f252292i = 293428218;
        f252293m = -1482988052;
        f252294n = 759304656;
        f252295o = 108705909;
        f252296p = initAutoDBInfo(ra.class);
        f252297q = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[3];
        String[] strArr = new String[4];
        e0Var.f264827c = strArr;
        strArr[0] = "groupId";
        e0Var.f264828d.put("groupId", "LONG PRIMARY KEY ");
        e0Var.f264826b = "groupId";
        e0Var.f264827c[1] = "groupTime";
        e0Var.f264828d.put("groupTime", "INTEGER");
        e0Var.f264827c[2] = "groupStrcut";
        e0Var.f264828d.put("groupStrcut", "BLOB");
        e0Var.f264827c[3] = "rowid";
        e0Var.f264829e = " groupId LONG PRIMARY KEY ,  groupTime INTEGER,  groupStrcut BLOB";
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
            if (f252292i == iHashCode) {
                try {
                    this.field_groupId = cursor.getLong(i16);
                    this.f252298d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsWsFoldGroupDetail", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252293m == iHashCode) {
                try {
                    this.field_groupTime = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsWsFoldGroupDetail", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252294n == iHashCode) {
                try {
                    this.field_groupStrcut = cursor.getBlob(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsWsFoldGroupDetail", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252295o == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f252298d) {
            contentValues.put("groupId", Long.valueOf(this.field_groupId));
        }
        if (this.f252299e) {
            contentValues.put("groupTime", Integer.valueOf(this.field_groupTime));
        }
        if (this.f252300f) {
            contentValues.put("groupStrcut", this.field_groupStrcut);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseSnsWsFoldGroupDetail", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS SnsWsFoldGroupDetail ( ");
        ht4.e0 e0Var = f252296p;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f252291h) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseSnsWsFoldGroupDetail", "createTableSql %s", str2);
            i0Var.i("SnsWsFoldGroupDetail", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "SnsWsFoldGroupDetail", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseSnsWsFoldGroupDetail", "updateTableSql %s", str3);
            i0Var.i("SnsWsFoldGroupDetail", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseSnsWsFoldGroupDetail", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f252296p;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f252297q;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.field_groupId);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f252290g;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f252290g.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("groupId")) {
            this.field_groupId = contentValues.getAsLong("groupId").longValue();
            if (z16) {
                this.f252298d = true;
            }
        }
        if (contentValues.containsKey("groupTime")) {
            this.field_groupTime = contentValues.getAsInteger("groupTime").intValue();
            if (z16) {
                this.f252299e = true;
            }
        }
        if (contentValues.containsKey("groupStrcut")) {
            this.field_groupStrcut = contentValues.getAsByteArray("groupStrcut");
            if (z16) {
                this.f252300f = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
