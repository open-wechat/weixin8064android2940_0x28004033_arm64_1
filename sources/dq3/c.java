package dq3;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import gl.d4;
import ht4.e0;
import ht4.f0;
import ht4.l0;
import java.lang.reflect.Field;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import kt4.e;
import lt4.i0;

/* loaded from: classes8.dex */
public class c extends f0 {

    /* renamed from: i, reason: collision with root package name */
    public static final i0 f215535i;

    /* renamed from: m, reason: collision with root package name */
    public static final String[] f215536m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f215537n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f215538o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f215539p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f215540q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f215541r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f215542s;

    /* renamed from: t, reason: collision with root package name */
    public static final e0 f215543t;

    /* renamed from: u, reason: collision with root package name */
    public static final e f215544u;
    public long field_createtime;
    public String field_deeplink;
    public String field_iconurl;
    public String field_title;
    public String field_username;

    /* renamed from: d, reason: collision with root package name */
    public boolean f215545d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f215546e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f215547f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f215548g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f215549h = true;

    static {
        i0 i0Var = new i0("ShakeTvHistory");
        f215535i = i0Var;
        String tableName = i0Var.f300486a;
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        f215536m = new String[0];
        f215537n = -265713450;
        f215538o = 629233382;
        f215539p = 110371416;
        f215540q = 1638795862;
        f215541r = 1370166729;
        f215542s = 108705909;
        f215543t = initAutoDBInfo(c.class);
        f215544u = new e();
    }

    public static e0 initAutoDBInfo(Class cls) {
        e0 e0Var = new e0();
        e0Var.f264825a = new Field[5];
        String[] strArr = new String[6];
        e0Var.f264827c = strArr;
        strArr[0] = d4.COL_USERNAME;
        e0Var.f264828d.put(d4.COL_USERNAME, "TEXT default ''  PRIMARY KEY ");
        e0Var.f264826b = d4.COL_USERNAME;
        e0Var.f264827c[1] = "deeplink";
        e0Var.f264828d.put("deeplink", "TEXT default '' ");
        e0Var.f264827c[2] = FFmpegMetadataRetriever.METADATA_KEY_TITLE;
        e0Var.f264828d.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "TEXT default '' ");
        e0Var.f264827c[3] = "iconurl";
        e0Var.f264828d.put("iconurl", "TEXT default '' ");
        e0Var.f264827c[4] = "createtime";
        e0Var.f264828d.put("createtime", "LONG default '' ");
        e0Var.f264827c[5] = "rowid";
        e0Var.f264829e = " username TEXT default ''  PRIMARY KEY ,  deeplink TEXT default '' ,  title TEXT default '' ,  iconurl TEXT default '' ,  createtime LONG default '' ";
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
            if (f215537n == iHashCode) {
                try {
                    this.field_username = cursor.getString(i16);
                    this.f215545d = true;
                } catch (Throwable th6) {
                    m2.n("MicroMsg.SDK.BaseShakeTvHistory", th6, "convertFrom %s", columnNames[i16]);
                    String str = z.f182616a;
                }
            } else if (f215538o == iHashCode) {
                try {
                    this.field_deeplink = cursor.getString(i16);
                } catch (Throwable th7) {
                    m2.n("MicroMsg.SDK.BaseShakeTvHistory", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = z.f182616a;
                }
            } else if (f215539p == iHashCode) {
                try {
                    this.field_title = cursor.getString(i16);
                } catch (Throwable th8) {
                    m2.n("MicroMsg.SDK.BaseShakeTvHistory", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = z.f182616a;
                }
            } else if (f215540q == iHashCode) {
                try {
                    this.field_iconurl = cursor.getString(i16);
                } catch (Throwable th9) {
                    m2.n("MicroMsg.SDK.BaseShakeTvHistory", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = z.f182616a;
                }
            } else if (f215541r == iHashCode) {
                try {
                    this.field_createtime = cursor.getLong(i16);
                } catch (Throwable th10) {
                    m2.n("MicroMsg.SDK.BaseShakeTvHistory", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = z.f182616a;
                }
            } else if (f215542s == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.field_username == null) {
            this.field_username = "";
        }
        if (this.f215545d) {
            contentValues.put(d4.COL_USERNAME, this.field_username);
        }
        if (this.field_deeplink == null) {
            this.field_deeplink = "";
        }
        if (this.f215546e) {
            contentValues.put("deeplink", this.field_deeplink);
        }
        if (this.field_title == null) {
            this.field_title = "";
        }
        if (this.f215547f) {
            contentValues.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, this.field_title);
        }
        if (this.field_iconurl == null) {
            this.field_iconurl = "";
        }
        if (this.f215548g) {
            contentValues.put("iconurl", this.field_iconurl);
        }
        if (this.f215549h) {
            contentValues.put("createtime", Long.valueOf(this.field_createtime));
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
            m2.e("MicroMsg.SDK.BaseShakeTvHistory", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS ShakeTvHistory ( ");
        e0 e0Var = f215543t;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f215536m) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            m2.j("MicroMsg.SDK.BaseShakeTvHistory", "createTableSql %s", str2);
            i0Var.i("ShakeTvHistory", str2);
        }
        for (String str3 : l0.getUpdateSQLs(e0Var, "ShakeTvHistory", i0Var)) {
            m2.j("MicroMsg.SDK.BaseShakeTvHistory", "updateTableSql %s", str3);
            i0Var.i("ShakeTvHistory", str3);
        }
        m2.j("MicroMsg.SDK.BaseShakeTvHistory", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public e0 getDBInfo() {
        return f215543t;
    }

    @Override // ht4.f0
    public e getObserverOwner() {
        return f215544u;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_username;
    }

    @Override // ht4.f0
    public i0 getTable() {
        return f215535i;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f215535i.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey(d4.COL_USERNAME)) {
            this.field_username = contentValues.getAsString(d4.COL_USERNAME);
            if (z16) {
                this.f215545d = true;
            }
        }
        if (contentValues.containsKey("deeplink")) {
            this.field_deeplink = contentValues.getAsString("deeplink");
            if (z16) {
                this.f215546e = true;
            }
        }
        if (contentValues.containsKey(FFmpegMetadataRetriever.METADATA_KEY_TITLE)) {
            this.field_title = contentValues.getAsString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            if (z16) {
                this.f215547f = true;
            }
        }
        if (contentValues.containsKey("iconurl")) {
            this.field_iconurl = contentValues.getAsString("iconurl");
            if (z16) {
                this.f215548g = true;
            }
        }
        if (contentValues.containsKey("createtime")) {
            this.field_createtime = contentValues.getAsLong("createtime").longValue();
            if (z16) {
                this.f215549h = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
