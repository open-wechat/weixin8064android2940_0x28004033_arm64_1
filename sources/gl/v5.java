package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class v5 extends ht4.f0 {

    /* renamed from: f, reason: collision with root package name */
    public static final lt4.i0 f253119f;

    /* renamed from: g, reason: collision with root package name */
    public static final String[] f253120g;

    /* renamed from: h, reason: collision with root package name */
    public static final int f253121h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f253122i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f253123m;

    /* renamed from: n, reason: collision with root package name */
    public static final ht4.e0 f253124n;

    /* renamed from: o, reason: collision with root package name */
    public static final kt4.e f253125o;

    /* renamed from: d, reason: collision with root package name */
    public boolean f253126d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f253127e = true;
    public byte[] field_BindAppData;
    public String field_chatRoomName;

    static {
        lt4.i0 i0Var = new lt4.i0("GroupBindApp");
        f253119f = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f253120g = new String[0];
        f253121h = 787786110;
        f253122i = 307311182;
        f253123m = 108705909;
        f253124n = initAutoDBInfo(v5.class);
        f253125o = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[2];
        String[] strArr = new String[3];
        e0Var.f264827c = strArr;
        strArr[0] = "chatRoomName";
        e0Var.f264828d.put("chatRoomName", "TEXT default '\u7fa4username'  PRIMARY KEY ");
        e0Var.f264826b = "chatRoomName";
        e0Var.f264827c[1] = "BindAppData";
        e0Var.f264828d.put("BindAppData", "BLOB");
        e0Var.f264827c[2] = "rowid";
        e0Var.f264829e = " chatRoomName TEXT default '\u7fa4username'  PRIMARY KEY ,  BindAppData BLOB";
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
            if (f253121h == iHashCode) {
                try {
                    this.field_chatRoomName = cursor.getString(i16);
                    this.f253126d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGroupBindApp", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253122i == iHashCode) {
                try {
                    this.field_BindAppData = cursor.getBlob(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGroupBindApp", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253123m == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.field_chatRoomName == null) {
            this.field_chatRoomName = "\u7fa4username";
        }
        if (this.f253126d) {
            contentValues.put("chatRoomName", this.field_chatRoomName);
        }
        if (this.f253127e) {
            contentValues.put("BindAppData", this.field_BindAppData);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseGroupBindApp", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS GroupBindApp ( ");
        ht4.e0 e0Var = f253124n;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f253120g) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGroupBindApp", "createTableSql %s", str2);
            i0Var.i("GroupBindApp", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "GroupBindApp", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGroupBindApp", "updateTableSql %s", str3);
            i0Var.i("GroupBindApp", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGroupBindApp", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f253124n;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f253125o;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_chatRoomName;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f253119f;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f253119f.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("chatRoomName")) {
            this.field_chatRoomName = contentValues.getAsString("chatRoomName");
            if (z16) {
                this.f253126d = true;
            }
        }
        if (contentValues.containsKey("BindAppData")) {
            this.field_BindAppData = contentValues.getAsByteArray("BindAppData");
            if (z16) {
                this.f253127e = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
