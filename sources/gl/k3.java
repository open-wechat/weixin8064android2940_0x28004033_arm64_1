package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class k3 extends ht4.f0 {
    public static final int A;
    public static final int B;
    public static final int C;
    public static final ht4.e0 D;
    public static final kt4.e E;

    /* renamed from: q */
    public static final lt4.i0 f250521q;

    /* renamed from: r */
    public static final String[] f250522r;

    /* renamed from: s */
    public static final int f250523s;

    /* renamed from: t */
    public static final int f250524t;

    /* renamed from: u */
    public static final int f250525u;

    /* renamed from: v */
    public static final int f250526v;

    /* renamed from: w */
    public static final int f250527w;

    /* renamed from: x */
    public static final int f250528x;

    /* renamed from: y */
    public static final int f250529y;

    /* renamed from: z */
    public static final int f250530z;
    public int field_failNum;
    public long field_favTime;
    public String field_imgDirPath;
    public String field_imgPaths;
    public int field_isReport;
    public String field_path;
    public long field_size;
    public int field_status;
    public long field_updateTime;
    public String field_url;

    /* renamed from: d */
    public boolean f250531d = true;

    /* renamed from: e */
    public boolean f250532e = true;

    /* renamed from: f */
    public boolean f250533f = true;

    /* renamed from: g */
    public boolean f250534g = true;

    /* renamed from: h */
    public boolean f250535h = true;

    /* renamed from: i */
    public boolean f250536i = true;

    /* renamed from: m */
    public boolean f250537m = true;

    /* renamed from: n */
    public boolean f250538n = true;

    /* renamed from: o */
    public boolean f250539o = true;

    /* renamed from: p */
    public boolean f250540p = true;

    static {
        lt4.i0 i0Var = new lt4.i0("FavOffline");
        f250521q = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f250522r = new String[0];
        f250523s = 116079;
        f250524t = 3530753;
        f250525u = 3433509;
        f250526v = -442721009;
        f250527w = -709166357;
        f250528x = -1075295096;
        f250529y = -295931082;
        f250530z = -892481550;
        A = -1086611576;
        B = -260487426;
        C = 108705909;
        D = initAutoDBInfo(k3.class);
        E = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[10];
        String[] strArr = new String[11];
        e0Var.f264827c = strArr;
        strArr[0] = "url";
        e0Var.f264828d.put("url", "TEXT");
        e0Var.f264827c[1] = "size";
        e0Var.f264828d.put("size", "LONG");
        e0Var.f264827c[2] = ConstantsKinda.INTENT_LITEAPP_PATH;
        e0Var.f264828d.put(ConstantsKinda.INTENT_LITEAPP_PATH, "TEXT");
        e0Var.f264827c[3] = "imgDirPath";
        e0Var.f264828d.put("imgDirPath", "TEXT");
        e0Var.f264827c[4] = "imgPaths";
        e0Var.f264828d.put("imgPaths", "TEXT");
        e0Var.f264827c[5] = "favTime";
        e0Var.f264828d.put("favTime", "LONG");
        e0Var.f264827c[6] = d4.COL_UPDATETIME;
        e0Var.f264828d.put(d4.COL_UPDATETIME, "LONG");
        e0Var.f264827c[7] = "status";
        e0Var.f264828d.put("status", "INTEGER");
        e0Var.f264827c[8] = "failNum";
        e0Var.f264828d.put("failNum", "INTEGER");
        e0Var.f264827c[9] = "isReport";
        e0Var.f264828d.put("isReport", "INTEGER");
        e0Var.f264827c[10] = "rowid";
        e0Var.f264829e = " url TEXT,  size LONG,  path TEXT,  imgDirPath TEXT,  imgPaths TEXT,  favTime LONG,  updateTime LONG,  status INTEGER,  failNum INTEGER,  isReport INTEGER";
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
            if (f250523s == iHashCode) {
                try {
                    this.field_url = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavOffline", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250524t == iHashCode) {
                try {
                    this.field_size = cursor.getLong(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavOffline", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250525u == iHashCode) {
                try {
                    this.field_path = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavOffline", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250526v == iHashCode) {
                try {
                    this.field_imgDirPath = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavOffline", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250527w == iHashCode) {
                try {
                    this.field_imgPaths = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavOffline", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250528x == iHashCode) {
                try {
                    this.field_favTime = cursor.getLong(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavOffline", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250529y == iHashCode) {
                try {
                    this.field_updateTime = cursor.getLong(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavOffline", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250530z == iHashCode) {
                try {
                    this.field_status = cursor.getInt(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavOffline", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_failNum = cursor.getInt(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavOffline", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_isReport = cursor.getInt(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavOffline", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f250531d) {
            contentValues.put("url", this.field_url);
        }
        if (this.f250532e) {
            contentValues.put("size", Long.valueOf(this.field_size));
        }
        if (this.f250533f) {
            contentValues.put(ConstantsKinda.INTENT_LITEAPP_PATH, this.field_path);
        }
        if (this.f250534g) {
            contentValues.put("imgDirPath", this.field_imgDirPath);
        }
        if (this.f250535h) {
            contentValues.put("imgPaths", this.field_imgPaths);
        }
        if (this.f250536i) {
            contentValues.put("favTime", Long.valueOf(this.field_favTime));
        }
        if (this.f250537m) {
            contentValues.put(d4.COL_UPDATETIME, Long.valueOf(this.field_updateTime));
        }
        if (this.f250538n) {
            contentValues.put("status", Integer.valueOf(this.field_status));
        }
        if (this.f250539o) {
            contentValues.put("failNum", Integer.valueOf(this.field_failNum));
        }
        if (this.f250540p) {
            contentValues.put("isReport", Integer.valueOf(this.field_isReport));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFavOffline", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS FavOffline ( ");
        ht4.e0 e0Var = D;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f250522r) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFavOffline", "createTableSql %s", str2);
            i0Var.i("FavOffline", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "FavOffline", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFavOffline", "updateTableSql %s", str3);
            i0Var.i("FavOffline", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFavOffline", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return D;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return E;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f250521q;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f250521q.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("url")) {
            this.field_url = contentValues.getAsString("url");
            if (z16) {
                this.f250531d = true;
            }
        }
        if (contentValues.containsKey("size")) {
            this.field_size = contentValues.getAsLong("size").longValue();
            if (z16) {
                this.f250532e = true;
            }
        }
        if (contentValues.containsKey(ConstantsKinda.INTENT_LITEAPP_PATH)) {
            this.field_path = contentValues.getAsString(ConstantsKinda.INTENT_LITEAPP_PATH);
            if (z16) {
                this.f250533f = true;
            }
        }
        if (contentValues.containsKey("imgDirPath")) {
            this.field_imgDirPath = contentValues.getAsString("imgDirPath");
            if (z16) {
                this.f250534g = true;
            }
        }
        if (contentValues.containsKey("imgPaths")) {
            this.field_imgPaths = contentValues.getAsString("imgPaths");
            if (z16) {
                this.f250535h = true;
            }
        }
        if (contentValues.containsKey("favTime")) {
            this.field_favTime = contentValues.getAsLong("favTime").longValue();
            if (z16) {
                this.f250536i = true;
            }
        }
        if (contentValues.containsKey(d4.COL_UPDATETIME)) {
            this.field_updateTime = contentValues.getAsLong(d4.COL_UPDATETIME).longValue();
            if (z16) {
                this.f250537m = true;
            }
        }
        if (contentValues.containsKey("status")) {
            this.field_status = contentValues.getAsInteger("status").intValue();
            if (z16) {
                this.f250538n = true;
            }
        }
        if (contentValues.containsKey("failNum")) {
            this.field_failNum = contentValues.getAsInteger("failNum").intValue();
            if (z16) {
                this.f250539o = true;
            }
        }
        if (contentValues.containsKey("isReport")) {
            this.field_isReport = contentValues.getAsInteger("isReport").intValue();
            if (z16) {
                this.f250540p = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
