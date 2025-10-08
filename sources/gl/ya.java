package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class ya extends ht4.f0 {

    /* renamed from: i, reason: collision with root package name */
    public static final lt4.i0 f253847i;

    /* renamed from: m, reason: collision with root package name */
    public static final String[] f253848m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f253849n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f253850o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f253851p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f253852q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f253853r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f253854s;

    /* renamed from: t, reason: collision with root package name */
    public static final ht4.e0 f253855t;

    /* renamed from: u, reason: collision with root package name */
    public static final kt4.e f253856u;
    public String field_conDescription;
    public String field_conPhone;
    public String field_conRemark;
    public String field_contactLabels;
    public String field_encryptUsername;

    /* renamed from: d, reason: collision with root package name */
    public boolean f253857d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f253858e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f253859f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f253860g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f253861h = true;

    static {
        lt4.i0 i0Var = new lt4.i0("Stranger");
        f253847i = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f253848m = new String[0];
        f253849n = -1914377637;
        f253850o = -1380546654;
        f253851p = 399038527;
        f253852q = 243860762;
        f253853r = -600478452;
        f253854s = 108705909;
        f253855t = initAutoDBInfo(ya.class);
        f253856u = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[5];
        String[] strArr = new String[6];
        e0Var.f264827c = strArr;
        strArr[0] = "encryptUsername";
        e0Var.f264828d.put("encryptUsername", "TEXT default ''  PRIMARY KEY ");
        e0Var.f264826b = "encryptUsername";
        e0Var.f264827c[1] = "conRemark";
        e0Var.f264828d.put("conRemark", "TEXT default '' ");
        e0Var.f264827c[2] = "contactLabels";
        e0Var.f264828d.put("contactLabels", "TEXT default '' ");
        e0Var.f264827c[3] = "conDescription";
        e0Var.f264828d.put("conDescription", "TEXT default '' ");
        e0Var.f264827c[4] = "conPhone";
        e0Var.f264828d.put("conPhone", "TEXT default '' ");
        e0Var.f264827c[5] = "rowid";
        e0Var.f264829e = " encryptUsername TEXT default ''  PRIMARY KEY ,  conRemark TEXT default '' ,  contactLabels TEXT default '' ,  conDescription TEXT default '' ,  conPhone TEXT default '' ";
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
            if (f253849n == iHashCode) {
                try {
                    this.field_encryptUsername = cursor.getString(i16);
                    this.f253857d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStranger", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253850o == iHashCode) {
                try {
                    this.field_conRemark = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStranger", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253851p == iHashCode) {
                try {
                    this.field_contactLabels = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStranger", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253852q == iHashCode) {
                try {
                    this.field_conDescription = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStranger", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253853r == iHashCode) {
                try {
                    this.field_conPhone = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStranger", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253854s == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.field_encryptUsername == null) {
            this.field_encryptUsername = "";
        }
        if (this.f253857d) {
            contentValues.put("encryptUsername", this.field_encryptUsername);
        }
        if (this.field_conRemark == null) {
            this.field_conRemark = "";
        }
        if (this.f253858e) {
            contentValues.put("conRemark", this.field_conRemark);
        }
        if (this.field_contactLabels == null) {
            this.field_contactLabels = "";
        }
        if (this.f253859f) {
            contentValues.put("contactLabels", this.field_contactLabels);
        }
        if (this.field_conDescription == null) {
            this.field_conDescription = "";
        }
        if (this.f253860g) {
            contentValues.put("conDescription", this.field_conDescription);
        }
        if (this.field_conPhone == null) {
            this.field_conPhone = "";
        }
        if (this.f253861h) {
            contentValues.put("conPhone", this.field_conPhone);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseStranger", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS Stranger ( ");
        ht4.e0 e0Var = f253855t;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f253848m) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseStranger", "createTableSql %s", str2);
            i0Var.i("Stranger", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "Stranger", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseStranger", "updateTableSql %s", str3);
            i0Var.i("Stranger", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseStranger", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f253855t;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f253856u;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_encryptUsername;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f253847i;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f253847i.f300486a;
    }

    @Override // ht4.f0
    /* renamed from: y0, reason: merged with bridge method [inline-methods] */
    public JSONObject toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            oy0.f.b(jSONObject, "encryptUsername", this.field_encryptUsername);
            oy0.f.b(jSONObject, "conRemark", this.field_conRemark);
            oy0.f.b(jSONObject, "contactLabels", this.field_contactLabels);
            oy0.f.b(jSONObject, "conDescription", this.field_conDescription);
            oy0.f.b(jSONObject, "conPhone", this.field_conPhone);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("encryptUsername")) {
            this.field_encryptUsername = contentValues.getAsString("encryptUsername");
            if (z16) {
                this.f253857d = true;
            }
        }
        if (contentValues.containsKey("conRemark")) {
            this.field_conRemark = contentValues.getAsString("conRemark");
            if (z16) {
                this.f253858e = true;
            }
        }
        if (contentValues.containsKey("contactLabels")) {
            this.field_contactLabels = contentValues.getAsString("contactLabels");
            if (z16) {
                this.f253859f = true;
            }
        }
        if (contentValues.containsKey("conDescription")) {
            this.field_conDescription = contentValues.getAsString("conDescription");
            if (z16) {
                this.f253860g = true;
            }
        }
        if (contentValues.containsKey("conPhone")) {
            this.field_conPhone = contentValues.getAsString("conPhone");
            if (z16) {
                this.f253861h = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
