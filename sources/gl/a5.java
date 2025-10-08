package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class a5 extends ht4.f0 {

    /* renamed from: g, reason: collision with root package name */
    public static final lt4.i0 f248163g;

    /* renamed from: h, reason: collision with root package name */
    public static final String[] f248164h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f248165i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f248166m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f248167n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f248168o;

    /* renamed from: p, reason: collision with root package name */
    public static final ht4.e0 f248169p;

    /* renamed from: q, reason: collision with root package name */
    public static final kt4.e f248170q;

    /* renamed from: d, reason: collision with root package name */
    public boolean f248171d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f248172e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f248173f = true;
    public String field_encryptUsername;
    public long field_modifyTime;
    public String field_username;

    static {
        lt4.i0 i0Var = new lt4.i0("FriendUser");
        f248163g = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f248164h = new String[0];
        f248165i = -1914377637;
        f248166m = -265713450;
        f248167n = 1211388583;
        f248168o = 108705909;
        f248169p = initAutoDBInfo(a5.class);
        f248170q = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[3];
        String[] strArr = new String[4];
        e0Var.f264827c = strArr;
        strArr[0] = "encryptUsername";
        e0Var.f264828d.put("encryptUsername", "TEXT default ''  PRIMARY KEY ");
        e0Var.f264826b = "encryptUsername";
        e0Var.f264827c[1] = d4.COL_USERNAME;
        e0Var.f264828d.put(d4.COL_USERNAME, "TEXT default '' ");
        e0Var.f264827c[2] = "modifyTime";
        e0Var.f264828d.put("modifyTime", "LONG default '0' ");
        e0Var.f264827c[3] = "rowid";
        e0Var.f264829e = " encryptUsername TEXT default ''  PRIMARY KEY ,  username TEXT default '' ,  modifyTime LONG default '0' ";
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
            if (f248165i == iHashCode) {
                try {
                    this.field_encryptUsername = cursor.getString(i16);
                    this.f248171d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFriendUser", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248166m == iHashCode) {
                try {
                    this.field_username = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFriendUser", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248167n == iHashCode) {
                try {
                    this.field_modifyTime = cursor.getLong(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFriendUser", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248168o == iHashCode) {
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
        if (this.f248171d) {
            contentValues.put("encryptUsername", this.field_encryptUsername);
        }
        if (this.field_username == null) {
            this.field_username = "";
        }
        if (this.f248172e) {
            contentValues.put(d4.COL_USERNAME, this.field_username);
        }
        if (this.f248173f) {
            contentValues.put("modifyTime", Long.valueOf(this.field_modifyTime));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFriendUser", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS FriendUser ( ");
        ht4.e0 e0Var = f248169p;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f248164h) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFriendUser", "createTableSql %s", str2);
            i0Var.i("FriendUser", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "FriendUser", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFriendUser", "updateTableSql %s", str3);
            i0Var.i("FriendUser", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFriendUser", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f248169p;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f248170q;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_encryptUsername;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f248163g;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f248163g.f300486a;
    }

    @Override // ht4.f0
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            oy0.f.b(jSONObject, "encryptUsername", this.field_encryptUsername);
            oy0.f.b(jSONObject, d4.COL_USERNAME, this.field_username);
            oy0.f.b(jSONObject, "modifyTime", Long.valueOf(this.field_modifyTime));
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("encryptUsername")) {
            this.field_encryptUsername = contentValues.getAsString("encryptUsername");
            if (z16) {
                this.f248171d = true;
            }
        }
        if (contentValues.containsKey(d4.COL_USERNAME)) {
            this.field_username = contentValues.getAsString(d4.COL_USERNAME);
            if (z16) {
                this.f248172e = true;
            }
        }
        if (contentValues.containsKey("modifyTime")) {
            this.field_modifyTime = contentValues.getAsLong("modifyTime").longValue();
            if (z16) {
                this.f248173f = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
