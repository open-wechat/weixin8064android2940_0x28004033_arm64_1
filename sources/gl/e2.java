package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class e2 extends ht4.f0 {

    /* renamed from: f, reason: collision with root package name */
    public static final lt4.i0 f249091f;

    /* renamed from: g, reason: collision with root package name */
    public static final String[] f249092g;

    /* renamed from: h, reason: collision with root package name */
    public static final int f249093h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f249094i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f249095m;

    /* renamed from: n, reason: collision with root package name */
    public static final ht4.e0 f249096n;

    /* renamed from: o, reason: collision with root package name */
    public static final kt4.e f249097o;

    /* renamed from: d, reason: collision with root package name */
    public boolean f249098d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f249099e = true;
    public String field_contactName;
    public String field_labelId;

    static {
        lt4.i0 i0Var = new lt4.i0("ContactLabelCache");
        f249091f = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f249092g = new String[0];
        f249093h = -63202513;
        f249094i = 40698571;
        f249095m = 108705909;
        f249096n = initAutoDBInfo(e2.class);
        f249097o = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[2];
        String[] strArr = new String[3];
        e0Var.f264827c = strArr;
        strArr[0] = "labelId";
        e0Var.f264828d.put("labelId", "TEXT");
        e0Var.f264827c[1] = "contactName";
        e0Var.f264828d.put("contactName", "TEXT");
        e0Var.f264827c[2] = "rowid";
        e0Var.f264829e = " labelId TEXT,  contactName TEXT";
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
            if (f249093h == iHashCode) {
                try {
                    this.field_labelId = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseContactLabelCache", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249094i == iHashCode) {
                try {
                    this.field_contactName = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseContactLabelCache", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249095m == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f249098d) {
            contentValues.put("labelId", this.field_labelId);
        }
        if (this.f249099e) {
            contentValues.put("contactName", this.field_contactName);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseContactLabelCache", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS ContactLabelCache ( ");
        ht4.e0 e0Var = f249096n;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f249092g) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseContactLabelCache", "createTableSql %s", str2);
            i0Var.i("ContactLabelCache", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "ContactLabelCache", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseContactLabelCache", "updateTableSql %s", str3);
            i0Var.i("ContactLabelCache", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseContactLabelCache", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f249096n;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f249097o;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f249091f;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f249091f.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("labelId")) {
            this.field_labelId = contentValues.getAsString("labelId");
            if (z16) {
                this.f249098d = true;
            }
        }
        if (contentValues.containsKey("contactName")) {
            this.field_contactName = contentValues.getAsString("contactName");
            if (z16) {
                this.f249099e = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
