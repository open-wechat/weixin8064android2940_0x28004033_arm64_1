package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class da extends ht4.f0 {

    /* renamed from: f */
    public static final lt4.i0 f248989f;

    /* renamed from: g */
    public static final String[] f248990g;

    /* renamed from: h */
    public static final int f248991h;

    /* renamed from: i */
    public static final int f248992i;

    /* renamed from: m */
    public static final int f248993m;

    /* renamed from: n */
    public static final ht4.e0 f248994n;

    /* renamed from: o */
    public static final kt4.e f248995o;

    /* renamed from: d */
    public boolean f248996d = true;

    /* renamed from: e */
    public boolean f248997e = true;
    public String field_key;
    public int field_position;

    static {
        lt4.i0 i0Var = new lt4.i0("SmileyPanelConfigInfo");
        f248989f = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f248990g = new String[0];
        f248991h = 106079;
        f248992i = 747804969;
        f248993m = 108705909;
        f248994n = initAutoDBInfo(da.class);
        f248995o = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[2];
        String[] strArr = new String[3];
        e0Var.f264827c = strArr;
        strArr[0] = "key";
        e0Var.f264828d.put("key", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "key";
        e0Var.f264827c[1] = "position";
        e0Var.f264828d.put("position", "INTEGER");
        e0Var.f264827c[2] = "rowid";
        e0Var.f264829e = " key TEXT PRIMARY KEY ,  position INTEGER";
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
            if (f248991h == iHashCode) {
                try {
                    this.field_key = cursor.getString(i16);
                    this.f248996d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSmileyPanelConfigInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248992i == iHashCode) {
                try {
                    this.field_position = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSmileyPanelConfigInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248993m == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f248996d) {
            contentValues.put("key", this.field_key);
        }
        if (this.f248997e) {
            contentValues.put("position", Integer.valueOf(this.field_position));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseSmileyPanelConfigInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS SmileyPanelConfigInfo ( ");
        ht4.e0 e0Var = f248994n;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f248990g) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseSmileyPanelConfigInfo", "createTableSql %s", str2);
            i0Var.i("SmileyPanelConfigInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "SmileyPanelConfigInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseSmileyPanelConfigInfo", "updateTableSql %s", str3);
            i0Var.i("SmileyPanelConfigInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseSmileyPanelConfigInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f248994n;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f248995o;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_key;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f248989f;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f248989f.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("key")) {
            this.field_key = contentValues.getAsString("key");
            if (z16) {
                this.f248996d = true;
            }
        }
        if (contentValues.containsKey("position")) {
            this.field_position = contentValues.getAsInteger("position").intValue();
            if (z16) {
                this.f248997e = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
