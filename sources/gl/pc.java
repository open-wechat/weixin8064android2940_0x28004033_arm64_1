package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class pc extends ht4.f0 {

    /* renamed from: f */
    public static final lt4.i0 f251877f;

    /* renamed from: g */
    public static final String[] f251878g;

    /* renamed from: h */
    public static final int f251879h;

    /* renamed from: i */
    public static final int f251880i;

    /* renamed from: m */
    public static final int f251881m;

    /* renamed from: n */
    public static final ht4.e0 f251882n;

    /* renamed from: o */
    public static final kt4.e f251883o;

    /* renamed from: d */
    public boolean f251884d = true;

    /* renamed from: e */
    public boolean f251885e = true;
    public String field_appId;
    public String field_securityKeySalt;

    static {
        lt4.i0 i0Var = new lt4.i0("WxaSecurityStorageInfo");
        f251877f = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f251878g = new String[0];
        f251879h = 93028124;
        f251880i = 905053173;
        f251881m = 108705909;
        f251882n = initAutoDBInfo(pc.class);
        f251883o = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[2];
        String[] strArr = new String[3];
        e0Var.f264827c = strArr;
        strArr[0] = "appId";
        e0Var.f264828d.put("appId", "TEXT");
        e0Var.f264827c[1] = "securityKeySalt";
        e0Var.f264828d.put("securityKeySalt", "TEXT");
        e0Var.f264827c[2] = "rowid";
        e0Var.f264829e = " appId TEXT,  securityKeySalt TEXT";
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
            if (f251879h == iHashCode) {
                try {
                    this.field_appId = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaSecurityStorageInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251880i == iHashCode) {
                try {
                    this.field_securityKeySalt = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaSecurityStorageInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251881m == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f251884d) {
            contentValues.put("appId", this.field_appId);
        }
        if (this.f251885e) {
            contentValues.put("securityKeySalt", this.field_securityKeySalt);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseWxaSecurityStorageInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS WxaSecurityStorageInfo ( ");
        ht4.e0 e0Var = f251882n;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f251878g) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWxaSecurityStorageInfo", "createTableSql %s", str2);
            i0Var.i("WxaSecurityStorageInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "WxaSecurityStorageInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWxaSecurityStorageInfo", "updateTableSql %s", str3);
            i0Var.i("WxaSecurityStorageInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWxaSecurityStorageInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f251882n;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f251883o;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f251877f;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f251877f.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("appId")) {
            this.field_appId = contentValues.getAsString("appId");
            if (z16) {
                this.f251884d = true;
            }
        }
        if (contentValues.containsKey("securityKeySalt")) {
            this.field_securityKeySalt = contentValues.getAsString("securityKeySalt");
            if (z16) {
                this.f251885e = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
