package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.tmassistantsdk.downloadservice.DownloadSetting;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class d2 extends ht4.f0 {
    public static final int A;
    public static final int B;
    public static final ht4.e0 C;
    public static final kt4.e D;

    /* renamed from: n */
    public static final lt4.i0 f248857n;

    /* renamed from: o */
    public static final lt4.a f248858o;

    /* renamed from: p */
    public static final lt4.a f248859p;

    /* renamed from: q */
    public static final lt4.a f248860q;

    /* renamed from: r */
    public static final lt4.a f248861r;

    /* renamed from: s */
    public static final lt4.a f248862s;

    /* renamed from: t */
    public static final String[] f248863t;

    /* renamed from: u */
    public static final int f248864u;

    /* renamed from: v */
    public static final int f248865v;

    /* renamed from: w */
    public static final int f248866w;

    /* renamed from: x */
    public static final int f248867x;

    /* renamed from: y */
    public static final int f248868y;

    /* renamed from: z */
    public static final int f248869z;
    public long field_createTime;
    public boolean field_isTemporary;
    public int field_labelID;
    public String field_labelName;
    public String field_labelPYFull;
    public String field_labelPYShort;
    public long field_lastUseTime;

    /* renamed from: d */
    public boolean f248870d = true;

    /* renamed from: e */
    public boolean f248871e = true;

    /* renamed from: f */
    public boolean f248872f = true;

    /* renamed from: g */
    public boolean f248873g = true;

    /* renamed from: h */
    public boolean f248874h = true;

    /* renamed from: i */
    public boolean f248875i = true;

    /* renamed from: m */
    public boolean f248876m = true;

    static {
        lt4.i0 i0Var = new lt4.i0("ContactLabel");
        f248857n = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f248858o = new lt4.a("labelID", "int", tableName, "");
        f248859p = new lt4.a("labelName", "string", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f248860q = new lt4.a("createTime", "long", tableName, "");
        f248861r = new lt4.a("isTemporary", DownloadSetting.TYPE_BOOLEAN, tableName, "");
        f248862s = new lt4.a("lastUseTime", "long", tableName, "");
        f248863t = new String[0];
        f248864u = -63202545;
        f248865v = -607923297;
        f248866w = -50009044;
        f248867x = -1538658689;
        f248868y = 1369213417;
        f248869z = -1131560889;
        A = 1736147326;
        B = 108705909;
        C = initAutoDBInfo(d2.class);
        D = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[7];
        String[] strArr = new String[8];
        e0Var.f264827c = strArr;
        strArr[0] = "labelID";
        e0Var.f264828d.put("labelID", "INTEGER PRIMARY KEY ");
        e0Var.f264826b = "labelID";
        e0Var.f264827c[1] = "labelName";
        e0Var.f264828d.put("labelName", "TEXT");
        e0Var.f264827c[2] = "labelPYFull";
        e0Var.f264828d.put("labelPYFull", "TEXT");
        e0Var.f264827c[3] = "labelPYShort";
        e0Var.f264828d.put("labelPYShort", "TEXT");
        e0Var.f264827c[4] = "createTime";
        e0Var.f264828d.put("createTime", "LONG");
        e0Var.f264827c[5] = "isTemporary";
        e0Var.f264828d.put("isTemporary", "INTEGER");
        e0Var.f264827c[6] = "lastUseTime";
        e0Var.f264828d.put("lastUseTime", "LONG");
        e0Var.f264827c[7] = "rowid";
        e0Var.f264829e = " labelID INTEGER PRIMARY KEY ,  labelName TEXT,  labelPYFull TEXT,  labelPYShort TEXT,  createTime LONG,  isTemporary INTEGER,  lastUseTime LONG";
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
            boolean z16 = true;
            if (f248864u == iHashCode) {
                try {
                    this.field_labelID = cursor.getInt(i16);
                    this.f248870d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseContactLabel", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248865v == iHashCode) {
                try {
                    this.field_labelName = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseContactLabel", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248866w == iHashCode) {
                try {
                    this.field_labelPYFull = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseContactLabel", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248867x == iHashCode) {
                try {
                    this.field_labelPYShort = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseContactLabel", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248868y == iHashCode) {
                try {
                    this.field_createTime = cursor.getLong(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseContactLabel", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248869z == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_isTemporary = z16;
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseContactLabel", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_lastUseTime = cursor.getLong(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseContactLabel", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f248870d) {
            contentValues.put("labelID", Integer.valueOf(this.field_labelID));
        }
        if (this.f248871e) {
            contentValues.put("labelName", this.field_labelName);
        }
        if (this.f248872f) {
            contentValues.put("labelPYFull", this.field_labelPYFull);
        }
        if (this.f248873g) {
            contentValues.put("labelPYShort", this.field_labelPYShort);
        }
        if (this.f248874h) {
            contentValues.put("createTime", Long.valueOf(this.field_createTime));
        }
        if (this.f248875i) {
            if (this.field_isTemporary) {
                contentValues.put("isTemporary", (Integer) 1);
            } else {
                contentValues.put("isTemporary", (Integer) 0);
            }
        }
        if (this.f248876m) {
            contentValues.put("lastUseTime", Long.valueOf(this.field_lastUseTime));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseContactLabel", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS ContactLabel ( ");
        ht4.e0 e0Var = C;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f248863t) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseContactLabel", "createTableSql %s", str2);
            i0Var.i("ContactLabel", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "ContactLabel", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseContactLabel", "updateTableSql %s", str3);
            i0Var.i("ContactLabel", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseContactLabel", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return C;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return D;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Integer.valueOf(this.field_labelID);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f248857n;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f248857n.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("labelID")) {
            this.field_labelID = contentValues.getAsInteger("labelID").intValue();
            if (z16) {
                this.f248870d = true;
            }
        }
        if (contentValues.containsKey("labelName")) {
            this.field_labelName = contentValues.getAsString("labelName");
            if (z16) {
                this.f248871e = true;
            }
        }
        if (contentValues.containsKey("labelPYFull")) {
            this.field_labelPYFull = contentValues.getAsString("labelPYFull");
            if (z16) {
                this.f248872f = true;
            }
        }
        if (contentValues.containsKey("labelPYShort")) {
            this.field_labelPYShort = contentValues.getAsString("labelPYShort");
            if (z16) {
                this.f248873g = true;
            }
        }
        if (contentValues.containsKey("createTime")) {
            this.field_createTime = contentValues.getAsLong("createTime").longValue();
            if (z16) {
                this.f248874h = true;
            }
        }
        if (contentValues.containsKey("isTemporary")) {
            this.field_isTemporary = contentValues.getAsInteger("isTemporary").intValue() != 0;
            if (z16) {
                this.f248875i = true;
            }
        }
        if (contentValues.containsKey("lastUseTime")) {
            this.field_lastUseTime = contentValues.getAsLong("lastUseTime").longValue();
            if (z16) {
                this.f248876m = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
