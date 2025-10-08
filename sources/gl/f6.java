package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class f6 extends ht4.f0 {
    public static final int A;
    public static final ht4.e0 B;
    public static final kt4.e C;

    /* renamed from: p, reason: collision with root package name */
    public static final lt4.i0 f249408p;

    /* renamed from: q, reason: collision with root package name */
    public static final String[] f249409q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f249410r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f249411s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f249412t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f249413u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f249414v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f249415w;

    /* renamed from: x, reason: collision with root package name */
    public static final int f249416x;

    /* renamed from: y, reason: collision with root package name */
    public static final int f249417y;

    /* renamed from: z, reason: collision with root package name */
    public static final int f249418z;
    public String field_aeskey;
    public int field_cdnType;
    public String field_fileThumbUrl;
    public String field_fileUrl;
    public String field_fileid;
    public String field_md5;
    public long field_msgid;
    public int field_size;
    public String field_talker;

    /* renamed from: d, reason: collision with root package name */
    public boolean f249419d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f249420e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f249421f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f249422g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f249423h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f249424i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f249425m = true;

    /* renamed from: n, reason: collision with root package name */
    public boolean f249426n = true;

    /* renamed from: o, reason: collision with root package name */
    public boolean f249427o = true;

    static {
        lt4.i0 i0Var = new lt4.i0("HardIotCdnInfo");
        f249408p = i0Var;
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
        f249409q = new String[0];
        f249410r = 104192092;
        f249411s = -1274506345;
        f249412t = -1421131984;
        f249413u = 107902;
        f249414v = 3530753;
        f249415w = -881080743;
        f249416x = 635675911;
        f249417y = -855009709;
        f249418z = 298869077;
        A = 108705909;
        B = initAutoDBInfo(f6.class);
        C = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[9];
        String[] strArr = new String[10];
        e0Var.f264827c = strArr;
        strArr[0] = "msgid";
        e0Var.f264828d.put("msgid", "LONG PRIMARY KEY ");
        e0Var.f264826b = "msgid";
        e0Var.f264827c[1] = "fileid";
        e0Var.f264828d.put("fileid", "TEXT");
        e0Var.f264827c[2] = "aeskey";
        e0Var.f264828d.put("aeskey", "TEXT");
        e0Var.f264827c[3] = "md5";
        e0Var.f264828d.put("md5", "TEXT");
        e0Var.f264827c[4] = "size";
        e0Var.f264828d.put("size", "INTEGER");
        e0Var.f264827c[5] = "talker";
        e0Var.f264828d.put("talker", "TEXT");
        e0Var.f264827c[6] = "cdnType";
        e0Var.f264828d.put("cdnType", "INTEGER");
        e0Var.f264827c[7] = "fileUrl";
        e0Var.f264828d.put("fileUrl", "TEXT");
        e0Var.f264827c[8] = "fileThumbUrl";
        e0Var.f264828d.put("fileThumbUrl", "TEXT");
        e0Var.f264827c[9] = "rowid";
        e0Var.f264829e = " msgid LONG PRIMARY KEY ,  fileid TEXT,  aeskey TEXT,  md5 TEXT,  size INTEGER,  talker TEXT,  cdnType INTEGER,  fileUrl TEXT,  fileThumbUrl TEXT";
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
            if (f249410r == iHashCode) {
                try {
                    this.field_msgid = cursor.getLong(i16);
                    this.f249419d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseHardIotCdnInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249411s == iHashCode) {
                try {
                    this.field_fileid = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseHardIotCdnInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249412t == iHashCode) {
                try {
                    this.field_aeskey = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseHardIotCdnInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249413u == iHashCode) {
                try {
                    this.field_md5 = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseHardIotCdnInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249414v == iHashCode) {
                try {
                    this.field_size = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseHardIotCdnInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249415w == iHashCode) {
                try {
                    this.field_talker = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseHardIotCdnInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249416x == iHashCode) {
                try {
                    this.field_cdnType = cursor.getInt(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseHardIotCdnInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249417y == iHashCode) {
                try {
                    this.field_fileUrl = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseHardIotCdnInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249418z == iHashCode) {
                try {
                    this.field_fileThumbUrl = cursor.getString(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseHardIotCdnInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f249419d) {
            contentValues.put("msgid", Long.valueOf(this.field_msgid));
        }
        if (this.f249420e) {
            contentValues.put("fileid", this.field_fileid);
        }
        if (this.f249421f) {
            contentValues.put("aeskey", this.field_aeskey);
        }
        if (this.f249422g) {
            contentValues.put("md5", this.field_md5);
        }
        if (this.f249423h) {
            contentValues.put("size", Integer.valueOf(this.field_size));
        }
        if (this.f249424i) {
            contentValues.put("talker", this.field_talker);
        }
        if (this.f249425m) {
            contentValues.put("cdnType", Integer.valueOf(this.field_cdnType));
        }
        if (this.f249426n) {
            contentValues.put("fileUrl", this.field_fileUrl);
        }
        if (this.f249427o) {
            contentValues.put("fileThumbUrl", this.field_fileThumbUrl);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseHardIotCdnInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS HardIotCdnInfo ( ");
        ht4.e0 e0Var = B;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f249409q) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseHardIotCdnInfo", "createTableSql %s", str2);
            i0Var.i("HardIotCdnInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "HardIotCdnInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseHardIotCdnInfo", "updateTableSql %s", str3);
            i0Var.i("HardIotCdnInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseHardIotCdnInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return B;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return C;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.field_msgid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f249408p;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f249408p.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("msgid")) {
            this.field_msgid = contentValues.getAsLong("msgid").longValue();
            if (z16) {
                this.f249419d = true;
            }
        }
        if (contentValues.containsKey("fileid")) {
            this.field_fileid = contentValues.getAsString("fileid");
            if (z16) {
                this.f249420e = true;
            }
        }
        if (contentValues.containsKey("aeskey")) {
            this.field_aeskey = contentValues.getAsString("aeskey");
            if (z16) {
                this.f249421f = true;
            }
        }
        if (contentValues.containsKey("md5")) {
            this.field_md5 = contentValues.getAsString("md5");
            if (z16) {
                this.f249422g = true;
            }
        }
        if (contentValues.containsKey("size")) {
            this.field_size = contentValues.getAsInteger("size").intValue();
            if (z16) {
                this.f249423h = true;
            }
        }
        if (contentValues.containsKey("talker")) {
            this.field_talker = contentValues.getAsString("talker");
            if (z16) {
                this.f249424i = true;
            }
        }
        if (contentValues.containsKey("cdnType")) {
            this.field_cdnType = contentValues.getAsInteger("cdnType").intValue();
            if (z16) {
                this.f249425m = true;
            }
        }
        if (contentValues.containsKey("fileUrl")) {
            this.field_fileUrl = contentValues.getAsString("fileUrl");
            if (z16) {
                this.f249426n = true;
            }
        }
        if (contentValues.containsKey("fileThumbUrl")) {
            this.field_fileThumbUrl = contentValues.getAsString("fileThumbUrl");
            if (z16) {
                this.f249427o = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
