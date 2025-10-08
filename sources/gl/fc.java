package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class fc extends ht4.f0 {
    public static final int A;
    public static final int B;
    public static final int C;
    public static final int D;
    public static final int E;
    public static final int F;
    public static final int G;
    public static final int H;
    public static final int I;

    /* renamed from: J */
    public static final ht4.e0 f249526J;
    public static final kt4.e K;

    /* renamed from: t */
    public static final lt4.i0 f249527t;

    /* renamed from: u */
    public static final String[] f249528u;

    /* renamed from: v */
    public static final int f249529v;

    /* renamed from: w */
    public static final int f249530w;

    /* renamed from: x */
    public static final int f249531x;

    /* renamed from: y */
    public static final int f249532y;

    /* renamed from: z */
    public static final int f249533z;
    public String field_detail;
    public long field_diskSpace;
    public long field_flags;
    public byte[] field_hash;
    public byte[] field_linkUUID;
    public long field_msgId;
    public int field_msgSubType;
    public int field_msgType;
    public long field_msgtime;
    public String field_path;
    public long field_size;
    public int field_subIdx;
    public String field_username;

    /* renamed from: d */
    public boolean f249534d = true;

    /* renamed from: e */
    public boolean f249535e = true;

    /* renamed from: f */
    public boolean f249536f = true;

    /* renamed from: g */
    public boolean f249537g = true;

    /* renamed from: h */
    public boolean f249538h = true;

    /* renamed from: i */
    public boolean f249539i = true;

    /* renamed from: m */
    public boolean f249540m = true;

    /* renamed from: n */
    public boolean f249541n = true;

    /* renamed from: o */
    public boolean f249542o = true;

    /* renamed from: p */
    public boolean f249543p = true;

    /* renamed from: q */
    public boolean f249544q = true;

    /* renamed from: r */
    public boolean f249545r = true;

    /* renamed from: s */
    public boolean f249546s = true;

    static {
        lt4.i0 i0Var = new lt4.i0("WxFileIndex3");
        f249527t = i0Var;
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
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f249528u = new String[0];
        f249529v = 104191100;
        f249530w = -265713450;
        f249531x = 1343750747;
        f249532y = 1567968985;
        f249533z = 3433509;
        A = 3530753;
        B = 1344688590;
        C = 3195150;
        D = 81784169;
        E = 1194200757;
        F = -891570083;
        G = -1335224239;
        H = 97513095;
        I = 108705909;
        f249526J = initAutoDBInfo(fc.class);
        K = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[13];
        String[] strArr = new String[14];
        e0Var.f264827c = strArr;
        strArr[0] = "msgId";
        e0Var.f264828d.put("msgId", "LONG");
        e0Var.f264827c[1] = d4.COL_USERNAME;
        e0Var.f264828d.put(d4.COL_USERNAME, "TEXT");
        e0Var.f264827c[2] = "msgType";
        e0Var.f264828d.put("msgType", "INTEGER");
        e0Var.f264827c[3] = "msgSubType";
        e0Var.f264828d.put("msgSubType", "INTEGER");
        e0Var.f264827c[4] = ConstantsKinda.INTENT_LITEAPP_PATH;
        e0Var.f264828d.put(ConstantsKinda.INTENT_LITEAPP_PATH, "TEXT");
        e0Var.f264827c[5] = "size";
        e0Var.f264828d.put("size", "LONG");
        e0Var.f264827c[6] = "msgtime";
        e0Var.f264828d.put("msgtime", "LONG");
        e0Var.f264827c[7] = "hash";
        e0Var.f264828d.put("hash", "BLOB");
        e0Var.f264827c[8] = "diskSpace";
        e0Var.f264828d.put("diskSpace", "LONG");
        e0Var.f264827c[9] = "linkUUID";
        e0Var.f264828d.put("linkUUID", "BLOB");
        e0Var.f264827c[10] = "subIdx";
        e0Var.f264828d.put("subIdx", "INTEGER");
        e0Var.f264827c[11] = "detail";
        e0Var.f264828d.put("detail", "TEXT");
        e0Var.f264827c[12] = "flags";
        e0Var.f264828d.put("flags", "LONG");
        e0Var.f264827c[13] = "rowid";
        e0Var.f264829e = " msgId LONG,  username TEXT,  msgType INTEGER,  msgSubType INTEGER,  path TEXT,  size LONG,  msgtime LONG,  hash BLOB,  diskSpace LONG,  linkUUID BLOB,  subIdx INTEGER,  detail TEXT,  flags LONG";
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
            if (f249529v == iHashCode) {
                try {
                    this.field_msgId = cursor.getLong(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxFileIndex3", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249530w == iHashCode) {
                try {
                    this.field_username = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxFileIndex3", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249531x == iHashCode) {
                try {
                    this.field_msgType = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxFileIndex3", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249532y == iHashCode) {
                try {
                    this.field_msgSubType = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxFileIndex3", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249533z == iHashCode) {
                try {
                    this.field_path = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxFileIndex3", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_size = cursor.getLong(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxFileIndex3", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_msgtime = cursor.getLong(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxFileIndex3", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    this.field_hash = cursor.getBlob(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxFileIndex3", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_diskSpace = cursor.getLong(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxFileIndex3", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    this.field_linkUUID = cursor.getBlob(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxFileIndex3", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_subIdx = cursor.getInt(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxFileIndex3", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    this.field_detail = cursor.getString(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxFileIndex3", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_flags = cursor.getLong(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxFileIndex3", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f249534d) {
            contentValues.put("msgId", Long.valueOf(this.field_msgId));
        }
        if (this.f249535e) {
            contentValues.put(d4.COL_USERNAME, this.field_username);
        }
        if (this.f249536f) {
            contentValues.put("msgType", Integer.valueOf(this.field_msgType));
        }
        if (this.f249537g) {
            contentValues.put("msgSubType", Integer.valueOf(this.field_msgSubType));
        }
        if (this.f249538h) {
            contentValues.put(ConstantsKinda.INTENT_LITEAPP_PATH, this.field_path);
        }
        if (this.f249539i) {
            contentValues.put("size", Long.valueOf(this.field_size));
        }
        if (this.f249540m) {
            contentValues.put("msgtime", Long.valueOf(this.field_msgtime));
        }
        if (this.f249541n) {
            contentValues.put("hash", this.field_hash);
        }
        if (this.f249542o) {
            contentValues.put("diskSpace", Long.valueOf(this.field_diskSpace));
        }
        if (this.f249543p) {
            contentValues.put("linkUUID", this.field_linkUUID);
        }
        if (this.f249544q) {
            contentValues.put("subIdx", Integer.valueOf(this.field_subIdx));
        }
        if (this.f249545r) {
            contentValues.put("detail", this.field_detail);
        }
        if (this.f249546s) {
            contentValues.put("flags", Long.valueOf(this.field_flags));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseWxFileIndex3", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS WxFileIndex3 ( ");
        ht4.e0 e0Var = f249526J;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f249528u) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWxFileIndex3", "createTableSql %s", str2);
            i0Var.i("WxFileIndex3", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "WxFileIndex3", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWxFileIndex3", "updateTableSql %s", str3);
            i0Var.i("WxFileIndex3", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWxFileIndex3", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f249526J;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return K;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f249527t;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f249527t.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("msgId")) {
            this.field_msgId = contentValues.getAsLong("msgId").longValue();
            if (z16) {
                this.f249534d = true;
            }
        }
        if (contentValues.containsKey(d4.COL_USERNAME)) {
            this.field_username = contentValues.getAsString(d4.COL_USERNAME);
            if (z16) {
                this.f249535e = true;
            }
        }
        if (contentValues.containsKey("msgType")) {
            this.field_msgType = contentValues.getAsInteger("msgType").intValue();
            if (z16) {
                this.f249536f = true;
            }
        }
        if (contentValues.containsKey("msgSubType")) {
            this.field_msgSubType = contentValues.getAsInteger("msgSubType").intValue();
            if (z16) {
                this.f249537g = true;
            }
        }
        if (contentValues.containsKey(ConstantsKinda.INTENT_LITEAPP_PATH)) {
            this.field_path = contentValues.getAsString(ConstantsKinda.INTENT_LITEAPP_PATH);
            if (z16) {
                this.f249538h = true;
            }
        }
        if (contentValues.containsKey("size")) {
            this.field_size = contentValues.getAsLong("size").longValue();
            if (z16) {
                this.f249539i = true;
            }
        }
        if (contentValues.containsKey("msgtime")) {
            this.field_msgtime = contentValues.getAsLong("msgtime").longValue();
            if (z16) {
                this.f249540m = true;
            }
        }
        if (contentValues.containsKey("hash")) {
            this.field_hash = contentValues.getAsByteArray("hash");
            if (z16) {
                this.f249541n = true;
            }
        }
        if (contentValues.containsKey("diskSpace")) {
            this.field_diskSpace = contentValues.getAsLong("diskSpace").longValue();
            if (z16) {
                this.f249542o = true;
            }
        }
        if (contentValues.containsKey("linkUUID")) {
            this.field_linkUUID = contentValues.getAsByteArray("linkUUID");
            if (z16) {
                this.f249543p = true;
            }
        }
        if (contentValues.containsKey("subIdx")) {
            this.field_subIdx = contentValues.getAsInteger("subIdx").intValue();
            if (z16) {
                this.f249544q = true;
            }
        }
        if (contentValues.containsKey("detail")) {
            this.field_detail = contentValues.getAsString("detail");
            if (z16) {
                this.f249545r = true;
            }
        }
        if (contentValues.containsKey("flags")) {
            this.field_flags = contentValues.getAsLong("flags").longValue();
            if (z16) {
                this.f249546s = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
