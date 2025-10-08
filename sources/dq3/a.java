package dq3;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import ht4.e0;
import ht4.f0;
import ht4.l0;
import java.lang.reflect.Field;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import kt4.e;
import lt4.i0;

/* loaded from: classes9.dex */
public class a extends f0 {
    public static final int A;
    public static final int B;
    public static final int C;
    public static final int D;
    public static final int E;
    public static final int F;
    public static final int G;
    public static final int H;
    public static final int I;

    /* renamed from: J, reason: collision with root package name */
    public static final e0 f215503J;
    public static final e K;

    /* renamed from: t, reason: collision with root package name */
    public static final i0 f215504t;

    /* renamed from: u, reason: collision with root package name */
    public static final String[] f215505u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f215506v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f215507w;

    /* renamed from: x, reason: collision with root package name */
    public static final int f215508x;

    /* renamed from: y, reason: collision with root package name */
    public static final int f215509y;

    /* renamed from: z, reason: collision with root package name */
    public static final int f215510z;
    public long field_createtime;
    public String field_desc;
    public String field_reserved1;
    public String field_reserved2;
    public int field_reserved3;
    public byte[] field_reservedBuf;
    public int field_status;
    public int field_subtype;
    public long field_svrid;
    public String field_tag;
    public String field_thumburl;
    public String field_title;
    public int field_type;

    /* renamed from: d, reason: collision with root package name */
    public boolean f215511d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f215512e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f215513f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f215514g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f215515h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f215516i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f215517m = true;

    /* renamed from: n, reason: collision with root package name */
    public boolean f215518n = true;

    /* renamed from: o, reason: collision with root package name */
    public boolean f215519o = true;

    /* renamed from: p, reason: collision with root package name */
    public boolean f215520p = true;

    /* renamed from: q, reason: collision with root package name */
    public boolean f215521q = true;

    /* renamed from: r, reason: collision with root package name */
    public boolean f215522r = true;

    /* renamed from: s, reason: collision with root package name */
    public boolean f215523s = true;

    static {
        i0 i0Var = new i0("ShakeMessage");
        f215504t = i0Var;
        String tableName = i0Var.f300486a;
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        f215505u = new String[0];
        f215506v = 109833162;
        f215507w = 3575610;
        f215508x = -1867567750;
        f215509y = 1370166729;
        f215510z = 114586;
        A = -892481550;
        B = 110371416;
        C = 3079825;
        D = 1566948313;
        E = 2022955529;
        F = 2022955530;
        G = 2022955531;
        H = -1559901653;
        I = 108705909;
        f215503J = initAutoDBInfo(a.class);
        K = new e();
    }

    public static e0 initAutoDBInfo(Class cls) {
        e0 e0Var = new e0();
        e0Var.f264825a = new Field[13];
        String[] strArr = new String[14];
        e0Var.f264827c = strArr;
        strArr[0] = "svrid";
        e0Var.f264828d.put("svrid", "LONG default '0'  PRIMARY KEY ");
        e0Var.f264826b = "svrid";
        e0Var.f264827c[1] = "type";
        e0Var.f264828d.put("type", "INTEGER");
        e0Var.f264827c[2] = "subtype";
        e0Var.f264828d.put("subtype", "INTEGER default '0' ");
        e0Var.f264827c[3] = "createtime";
        e0Var.f264828d.put("createtime", "LONG");
        e0Var.f264827c[4] = "tag";
        e0Var.f264828d.put("tag", "TEXT");
        e0Var.f264827c[5] = "status";
        e0Var.f264828d.put("status", "INTEGER");
        e0Var.f264827c[6] = FFmpegMetadataRetriever.METADATA_KEY_TITLE;
        e0Var.f264828d.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "TEXT");
        e0Var.f264827c[7] = "desc";
        e0Var.f264828d.put("desc", "TEXT");
        e0Var.f264827c[8] = "thumburl";
        e0Var.f264828d.put("thumburl", "TEXT");
        e0Var.f264827c[9] = "reserved1";
        e0Var.f264828d.put("reserved1", "TEXT");
        e0Var.f264827c[10] = "reserved2";
        e0Var.f264828d.put("reserved2", "TEXT");
        e0Var.f264827c[11] = "reserved3";
        e0Var.f264828d.put("reserved3", "INTEGER");
        e0Var.f264827c[12] = "reservedBuf";
        e0Var.f264828d.put("reservedBuf", "BLOB");
        e0Var.f264827c[13] = "rowid";
        e0Var.f264829e = " svrid LONG default '0'  PRIMARY KEY ,  type INTEGER,  subtype INTEGER default '0' ,  createtime LONG,  tag TEXT,  status INTEGER,  title TEXT,  desc TEXT,  thumburl TEXT,  reserved1 TEXT,  reserved2 TEXT,  reserved3 INTEGER,  reservedBuf BLOB";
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
            if (f215506v == iHashCode) {
                try {
                    this.field_svrid = cursor.getLong(i16);
                    this.f215511d = true;
                } catch (Throwable th6) {
                    m2.n("MicroMsg.SDK.BaseShakeMessage", th6, "convertFrom %s", columnNames[i16]);
                    String str = z.f182616a;
                }
            } else if (f215507w == iHashCode) {
                try {
                    this.field_type = cursor.getInt(i16);
                } catch (Throwable th7) {
                    m2.n("MicroMsg.SDK.BaseShakeMessage", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = z.f182616a;
                }
            } else if (f215508x == iHashCode) {
                try {
                    this.field_subtype = cursor.getInt(i16);
                } catch (Throwable th8) {
                    m2.n("MicroMsg.SDK.BaseShakeMessage", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = z.f182616a;
                }
            } else if (f215509y == iHashCode) {
                try {
                    this.field_createtime = cursor.getLong(i16);
                } catch (Throwable th9) {
                    m2.n("MicroMsg.SDK.BaseShakeMessage", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = z.f182616a;
                }
            } else if (f215510z == iHashCode) {
                try {
                    this.field_tag = cursor.getString(i16);
                } catch (Throwable th10) {
                    m2.n("MicroMsg.SDK.BaseShakeMessage", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_status = cursor.getInt(i16);
                } catch (Throwable th11) {
                    m2.n("MicroMsg.SDK.BaseShakeMessage", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_title = cursor.getString(i16);
                } catch (Throwable th12) {
                    m2.n("MicroMsg.SDK.BaseShakeMessage", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    this.field_desc = cursor.getString(i16);
                } catch (Throwable th13) {
                    m2.n("MicroMsg.SDK.BaseShakeMessage", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_thumburl = cursor.getString(i16);
                } catch (Throwable th14) {
                    m2.n("MicroMsg.SDK.BaseShakeMessage", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    this.field_reserved1 = cursor.getString(i16);
                } catch (Throwable th15) {
                    m2.n("MicroMsg.SDK.BaseShakeMessage", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_reserved2 = cursor.getString(i16);
                } catch (Throwable th16) {
                    m2.n("MicroMsg.SDK.BaseShakeMessage", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    this.field_reserved3 = cursor.getInt(i16);
                } catch (Throwable th17) {
                    m2.n("MicroMsg.SDK.BaseShakeMessage", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_reservedBuf = cursor.getBlob(i16);
                } catch (Throwable th18) {
                    m2.n("MicroMsg.SDK.BaseShakeMessage", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = z.f182616a;
                }
            } else if (I == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f215511d) {
            contentValues.put("svrid", Long.valueOf(this.field_svrid));
        }
        if (this.f215512e) {
            contentValues.put("type", Integer.valueOf(this.field_type));
        }
        if (this.f215513f) {
            contentValues.put("subtype", Integer.valueOf(this.field_subtype));
        }
        if (this.f215514g) {
            contentValues.put("createtime", Long.valueOf(this.field_createtime));
        }
        if (this.f215515h) {
            contentValues.put("tag", this.field_tag);
        }
        if (this.f215516i) {
            contentValues.put("status", Integer.valueOf(this.field_status));
        }
        if (this.f215517m) {
            contentValues.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, this.field_title);
        }
        if (this.f215518n) {
            contentValues.put("desc", this.field_desc);
        }
        if (this.f215519o) {
            contentValues.put("thumburl", this.field_thumburl);
        }
        if (this.f215520p) {
            contentValues.put("reserved1", this.field_reserved1);
        }
        if (this.f215521q) {
            contentValues.put("reserved2", this.field_reserved2);
        }
        if (this.f215522r) {
            contentValues.put("reserved3", Integer.valueOf(this.field_reserved3));
        }
        if (this.f215523s) {
            contentValues.put("reservedBuf", this.field_reservedBuf);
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
            m2.e("MicroMsg.SDK.BaseShakeMessage", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS ShakeMessage ( ");
        e0 e0Var = f215503J;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f215505u) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            m2.j("MicroMsg.SDK.BaseShakeMessage", "createTableSql %s", str2);
            i0Var.i("ShakeMessage", str2);
        }
        for (String str3 : l0.getUpdateSQLs(e0Var, "ShakeMessage", i0Var)) {
            m2.j("MicroMsg.SDK.BaseShakeMessage", "updateTableSql %s", str3);
            i0Var.i("ShakeMessage", str3);
        }
        m2.j("MicroMsg.SDK.BaseShakeMessage", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public e0 getDBInfo() {
        return f215503J;
    }

    @Override // ht4.f0
    public e getObserverOwner() {
        return K;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.field_svrid);
    }

    @Override // ht4.f0
    public i0 getTable() {
        return f215504t;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f215504t.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("svrid")) {
            this.field_svrid = contentValues.getAsLong("svrid").longValue();
            if (z16) {
                this.f215511d = true;
            }
        }
        if (contentValues.containsKey("type")) {
            this.field_type = contentValues.getAsInteger("type").intValue();
            if (z16) {
                this.f215512e = true;
            }
        }
        if (contentValues.containsKey("subtype")) {
            this.field_subtype = contentValues.getAsInteger("subtype").intValue();
            if (z16) {
                this.f215513f = true;
            }
        }
        if (contentValues.containsKey("createtime")) {
            this.field_createtime = contentValues.getAsLong("createtime").longValue();
            if (z16) {
                this.f215514g = true;
            }
        }
        if (contentValues.containsKey("tag")) {
            this.field_tag = contentValues.getAsString("tag");
            if (z16) {
                this.f215515h = true;
            }
        }
        if (contentValues.containsKey("status")) {
            this.field_status = contentValues.getAsInteger("status").intValue();
            if (z16) {
                this.f215516i = true;
            }
        }
        if (contentValues.containsKey(FFmpegMetadataRetriever.METADATA_KEY_TITLE)) {
            this.field_title = contentValues.getAsString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            if (z16) {
                this.f215517m = true;
            }
        }
        if (contentValues.containsKey("desc")) {
            this.field_desc = contentValues.getAsString("desc");
            if (z16) {
                this.f215518n = true;
            }
        }
        if (contentValues.containsKey("thumburl")) {
            this.field_thumburl = contentValues.getAsString("thumburl");
            if (z16) {
                this.f215519o = true;
            }
        }
        if (contentValues.containsKey("reserved1")) {
            this.field_reserved1 = contentValues.getAsString("reserved1");
            if (z16) {
                this.f215520p = true;
            }
        }
        if (contentValues.containsKey("reserved2")) {
            this.field_reserved2 = contentValues.getAsString("reserved2");
            if (z16) {
                this.f215521q = true;
            }
        }
        if (contentValues.containsKey("reserved3")) {
            this.field_reserved3 = contentValues.getAsInteger("reserved3").intValue();
            if (z16) {
                this.f215522r = true;
            }
        }
        if (contentValues.containsKey("reservedBuf")) {
            this.field_reservedBuf = contentValues.getAsByteArray("reservedBuf");
            if (z16) {
                this.f215523s = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
