package com.tencent.mm.plugin.lite.storage;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import gl.d4;
import ht4.e0;
import ht4.f0;
import ht4.l0;
import java.lang.reflect.Field;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import lt4.i0;

/* loaded from: classes6.dex */
public class a extends f0 {

    /* renamed from: i, reason: collision with root package name */
    public static final i0 f135540i;

    /* renamed from: m, reason: collision with root package name */
    public static final String[] f135541m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f135542n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f135543o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f135544p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f135545q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f135546r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f135547s;

    /* renamed from: t, reason: collision with root package name */
    public static final e0 f135548t;

    /* renamed from: u, reason: collision with root package name */
    public static final kt4.e f135549u;
    public String field_headerMap;
    public String field_host;
    public String field_param;
    public String field_paramMap;
    public long field_updateTime;

    /* renamed from: d, reason: collision with root package name */
    public boolean f135550d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f135551e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f135552f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f135553g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f135554h = true;

    static {
        i0 i0Var = new i0("LiteAppAuthInfo");
        f135540i = i0Var;
        String tableName = i0Var.f300486a;
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        f135541m = new String[0];
        f135542n = 3208616;
        f135543o = 106436749;
        f135544p = -213310577;
        f135545q = 1171402127;
        f135546r = -295931082;
        f135547s = 108705909;
        f135548t = initAutoDBInfo(a.class);
        f135549u = new kt4.e();
    }

    public static e0 initAutoDBInfo(Class cls) {
        e0 e0Var = new e0();
        e0Var.f264825a = new Field[5];
        String[] strArr = new String[6];
        e0Var.f264827c = strArr;
        strArr[0] = "host";
        e0Var.f264828d.put("host", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "host";
        e0Var.f264827c[1] = "param";
        e0Var.f264828d.put("param", "TEXT");
        e0Var.f264827c[2] = "headerMap";
        e0Var.f264828d.put("headerMap", "TEXT");
        e0Var.f264827c[3] = "paramMap";
        e0Var.f264828d.put("paramMap", "TEXT");
        e0Var.f264827c[4] = d4.COL_UPDATETIME;
        e0Var.f264828d.put(d4.COL_UPDATETIME, "LONG");
        e0Var.f264827c[5] = "rowid";
        e0Var.f264829e = " host TEXT PRIMARY KEY ,  param TEXT,  headerMap TEXT,  paramMap TEXT,  updateTime LONG";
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
            if (f135542n == iHashCode) {
                try {
                    this.field_host = cursor.getString(i16);
                    this.f135550d = true;
                } catch (Throwable th6) {
                    m2.n("MicroMsg.SDK.BaseLiteAppAuthInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = z.f182616a;
                }
            } else if (f135543o == iHashCode) {
                try {
                    this.field_param = cursor.getString(i16);
                } catch (Throwable th7) {
                    m2.n("MicroMsg.SDK.BaseLiteAppAuthInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = z.f182616a;
                }
            } else if (f135544p == iHashCode) {
                try {
                    this.field_headerMap = cursor.getString(i16);
                } catch (Throwable th8) {
                    m2.n("MicroMsg.SDK.BaseLiteAppAuthInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = z.f182616a;
                }
            } else if (f135545q == iHashCode) {
                try {
                    this.field_paramMap = cursor.getString(i16);
                } catch (Throwable th9) {
                    m2.n("MicroMsg.SDK.BaseLiteAppAuthInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = z.f182616a;
                }
            } else if (f135546r == iHashCode) {
                try {
                    this.field_updateTime = cursor.getLong(i16);
                } catch (Throwable th10) {
                    m2.n("MicroMsg.SDK.BaseLiteAppAuthInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = z.f182616a;
                }
            } else if (f135547s == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f135550d) {
            contentValues.put("host", this.field_host);
        }
        if (this.f135551e) {
            contentValues.put("param", this.field_param);
        }
        if (this.f135552f) {
            contentValues.put("headerMap", this.field_headerMap);
        }
        if (this.f135553g) {
            contentValues.put("paramMap", this.field_paramMap);
        }
        if (this.f135554h) {
            contentValues.put(d4.COL_UPDATETIME, Long.valueOf(this.field_updateTime));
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
            m2.e("MicroMsg.SDK.BaseLiteAppAuthInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS LiteAppAuthInfo ( ");
        e0 e0Var = f135548t;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f135541m) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            m2.j("MicroMsg.SDK.BaseLiteAppAuthInfo", "createTableSql %s", str2);
            i0Var.i("LiteAppAuthInfo", str2);
        }
        for (String str3 : l0.getUpdateSQLs(e0Var, "LiteAppAuthInfo", i0Var)) {
            m2.j("MicroMsg.SDK.BaseLiteAppAuthInfo", "updateTableSql %s", str3);
            i0Var.i("LiteAppAuthInfo", str3);
        }
        m2.j("MicroMsg.SDK.BaseLiteAppAuthInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public e0 getDBInfo() {
        return f135548t;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f135549u;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_host;
    }

    @Override // ht4.f0
    public i0 getTable() {
        return f135540i;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f135540i.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("host")) {
            this.field_host = contentValues.getAsString("host");
            if (z16) {
                this.f135550d = true;
            }
        }
        if (contentValues.containsKey("param")) {
            this.field_param = contentValues.getAsString("param");
            if (z16) {
                this.f135551e = true;
            }
        }
        if (contentValues.containsKey("headerMap")) {
            this.field_headerMap = contentValues.getAsString("headerMap");
            if (z16) {
                this.f135552f = true;
            }
        }
        if (contentValues.containsKey("paramMap")) {
            this.field_paramMap = contentValues.getAsString("paramMap");
            if (z16) {
                this.f135553g = true;
            }
        }
        if (contentValues.containsKey(d4.COL_UPDATETIME)) {
            this.field_updateTime = contentValues.getAsLong(d4.COL_UPDATETIME).longValue();
            if (z16) {
                this.f135554h = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
