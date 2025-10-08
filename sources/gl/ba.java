package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ba extends ht4.f0 {

    /* renamed from: h */
    public static final lt4.i0 f248553h;

    /* renamed from: i */
    public static final lt4.a f248554i;

    /* renamed from: m */
    public static final String[] f248555m;

    /* renamed from: n */
    public static final int f248556n;

    /* renamed from: o */
    public static final int f248557o;

    /* renamed from: p */
    public static final int f248558p;

    /* renamed from: q */
    public static final int f248559q;

    /* renamed from: r */
    public static final int f248560r;

    /* renamed from: s */
    public static final ht4.e0 f248561s;

    /* renamed from: t */
    public static final kt4.e f248562t;
    public int field_id;
    public String field_key;
    public String field_selfUsername;
    public int field_signedVersion;

    /* renamed from: d */
    public boolean f248563d = true;

    /* renamed from: e */
    public boolean f248564e = true;

    /* renamed from: f */
    public boolean f248565f = true;

    /* renamed from: g */
    public boolean f248566g = true;

    static {
        lt4.i0 i0Var = new lt4.i0("SignedAgreementInfo");
        f248553h = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f248554i = new lt4.a("selfUsername", "string", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f248555m = new String[]{"CREATE INDEX IF NOT EXISTS SignedAgreementInfo_selfUsername ON SignedAgreementInfo(selfUsername)"};
        f248556n = 106079;
        f248557o = 1229697090;
        f248558p = 3355;
        f248559q = -1217507812;
        f248560r = 108705909;
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[4];
        String[] strArr = new String[5];
        e0Var.f264827c = strArr;
        strArr[0] = "key";
        e0Var.f264828d.put("key", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "key";
        e0Var.f264827c[1] = "selfUsername";
        e0Var.f264828d.put("selfUsername", "TEXT");
        e0Var.f264827c[2] = d4.COL_ID;
        e0Var.f264828d.put(d4.COL_ID, "INTEGER");
        e0Var.f264827c[3] = "signedVersion";
        e0Var.f264828d.put("signedVersion", "INTEGER default '0' ");
        e0Var.f264827c[4] = "rowid";
        e0Var.f264829e = " key TEXT PRIMARY KEY ,  selfUsername TEXT,  id INTEGER,  signedVersion INTEGER default '0' ";
        if (e0Var.f264826b == null) {
            e0Var.f264826b = "rowid";
        }
        f248561s = e0Var;
        f248562t = new kt4.e();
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
            if (f248556n == iHashCode) {
                try {
                    this.field_key = cursor.getString(i16);
                    this.f248563d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSignedAgreementInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248557o == iHashCode) {
                try {
                    this.field_selfUsername = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSignedAgreementInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248558p == iHashCode) {
                try {
                    this.field_id = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSignedAgreementInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248559q == iHashCode) {
                try {
                    this.field_signedVersion = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSignedAgreementInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248560r == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f248563d) {
            contentValues.put("key", this.field_key);
        }
        if (this.f248564e) {
            contentValues.put("selfUsername", this.field_selfUsername);
        }
        if (this.f248565f) {
            contentValues.put(d4.COL_ID, Integer.valueOf(this.field_id));
        }
        if (this.f248566g) {
            contentValues.put("signedVersion", Integer.valueOf(this.field_signedVersion));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseSignedAgreementInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS SignedAgreementInfo ( ");
        ht4.e0 e0Var = f248561s;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f248555m) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseSignedAgreementInfo", "createTableSql %s", str2);
            i0Var.i("SignedAgreementInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "SignedAgreementInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseSignedAgreementInfo", "updateTableSql %s", str3);
            i0Var.i("SignedAgreementInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseSignedAgreementInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f248561s;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f248562t;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_key;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f248553h;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f248553h.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("key")) {
            this.field_key = contentValues.getAsString("key");
            if (z16) {
                this.f248563d = true;
            }
        }
        if (contentValues.containsKey("selfUsername")) {
            this.field_selfUsername = contentValues.getAsString("selfUsername");
            if (z16) {
                this.f248564e = true;
            }
        }
        if (contentValues.containsKey(d4.COL_ID)) {
            this.field_id = contentValues.getAsInteger(d4.COL_ID).intValue();
            if (z16) {
                this.f248565f = true;
            }
        }
        if (contentValues.containsKey("signedVersion")) {
            this.field_signedVersion = contentValues.getAsInteger("signedVersion").intValue();
            if (z16) {
                this.f248566g = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
