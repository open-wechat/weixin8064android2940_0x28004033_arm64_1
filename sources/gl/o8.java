package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class o8 extends ht4.f0 {

    /* renamed from: f */
    public static final lt4.i0 f251524f;

    /* renamed from: g */
    public static final String[] f251525g;

    /* renamed from: h */
    public static final int f251526h;

    /* renamed from: i */
    public static final int f251527i;

    /* renamed from: m */
    public static final int f251528m;

    /* renamed from: n */
    public static final ht4.e0 f251529n;

    /* renamed from: o */
    public static final kt4.e f251530o;

    /* renamed from: d */
    public boolean f251531d = true;

    /* renamed from: e */
    public boolean f251532e = true;
    public long field_openIMSnsFlag;
    public String field_openIMUsername;

    static {
        lt4.i0 i0Var = new lt4.i0("OpenIMSnsFlag");
        f251524f = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f251525g = new String[0];
        f251526h = -2124225564;
        f251527i = -312491978;
        f251528m = 108705909;
        f251529n = initAutoDBInfo(o8.class);
        f251530o = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[2];
        String[] strArr = new String[3];
        e0Var.f264827c = strArr;
        strArr[0] = "openIMUsername";
        e0Var.f264828d.put("openIMUsername", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "openIMUsername";
        e0Var.f264827c[1] = "openIMSnsFlag";
        e0Var.f264828d.put("openIMSnsFlag", "LONG default '0' ");
        e0Var.f264827c[2] = "rowid";
        e0Var.f264829e = " openIMUsername TEXT PRIMARY KEY ,  openIMSnsFlag LONG default '0' ";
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
            if (f251526h == iHashCode) {
                try {
                    this.field_openIMUsername = cursor.getString(i16);
                    this.f251531d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOpenIMSnsFlag", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251527i == iHashCode) {
                try {
                    this.field_openIMSnsFlag = cursor.getLong(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOpenIMSnsFlag", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251528m == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f251531d) {
            contentValues.put("openIMUsername", this.field_openIMUsername);
        }
        if (this.f251532e) {
            contentValues.put("openIMSnsFlag", Long.valueOf(this.field_openIMSnsFlag));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseOpenIMSnsFlag", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS OpenIMSnsFlag ( ");
        ht4.e0 e0Var = f251529n;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f251525g) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseOpenIMSnsFlag", "createTableSql %s", str2);
            i0Var.i("OpenIMSnsFlag", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "OpenIMSnsFlag", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseOpenIMSnsFlag", "updateTableSql %s", str3);
            i0Var.i("OpenIMSnsFlag", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseOpenIMSnsFlag", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f251529n;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f251530o;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_openIMUsername;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f251524f;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f251524f.f300486a;
    }

    @Override // ht4.f0
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            oy0.f.b(jSONObject, "openIMUsername", this.field_openIMUsername);
            oy0.f.b(jSONObject, "openIMSnsFlag", Long.valueOf(this.field_openIMSnsFlag));
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("openIMUsername")) {
            this.field_openIMUsername = contentValues.getAsString("openIMUsername");
            if (z16) {
                this.f251531d = true;
            }
        }
        if (contentValues.containsKey("openIMSnsFlag")) {
            this.field_openIMSnsFlag = contentValues.getAsLong("openIMSnsFlag").longValue();
            if (z16) {
                this.f251532e = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
