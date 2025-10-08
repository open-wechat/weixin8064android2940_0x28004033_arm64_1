package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class s7 extends ht4.f0 {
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
    public static final ht4.e0 f252433J;
    public static final kt4.e K;

    /* renamed from: t */
    public static final lt4.i0 f252434t;

    /* renamed from: u */
    public static final String[] f252435u;

    /* renamed from: v */
    public static final int f252436v;

    /* renamed from: w */
    public static final int f252437w;

    /* renamed from: x */
    public static final int f252438x;

    /* renamed from: y */
    public static final int f252439y;

    /* renamed from: z */
    public static final int f252440z;
    public byte[] field_attrBuf;
    public int field_commentListCount;
    public byte[] field_content;
    public int field_createTime;
    public int field_favoriteTime;
    public int field_itemStoryFlag;
    public int field_localFlag;
    public byte[] field_postBuf;
    public int field_readCount;
    public int field_sourceType;
    public long field_storyID;
    public int field_type;
    public String field_userName;

    /* renamed from: d */
    public boolean f252441d = true;

    /* renamed from: e */
    public boolean f252442e = true;

    /* renamed from: f */
    public boolean f252443f = true;

    /* renamed from: g */
    public boolean f252444g = true;

    /* renamed from: h */
    public boolean f252445h = true;

    /* renamed from: i */
    public boolean f252446i = true;

    /* renamed from: m */
    public boolean f252447m = true;

    /* renamed from: n */
    public boolean f252448n = true;

    /* renamed from: o */
    public boolean f252449o = true;

    /* renamed from: p */
    public boolean f252450p = true;

    /* renamed from: q */
    public boolean f252451q = true;

    /* renamed from: r */
    public boolean f252452r = true;

    /* renamed from: s */
    public boolean f252453s = true;

    static {
        lt4.i0 i0Var = new lt4.i0("MMStoryInfo");
        f252434t = i0Var;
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
        f252435u = new String[]{"CREATE INDEX IF NOT EXISTS MMStoryInfo_id_Index ON MMStoryInfo(storyID)"};
        f252436v = -1884251952;
        f252437w = -266666762;
        f252438x = -1205623433;
        f252439y = 1369213417;
        f252440z = -866758798;
        A = 951530617;
        B = -674882878;
        C = -391239245;
        D = -1111431691;
        E = 3575610;
        F = -283421650;
        G = -1139436263;
        H = 525558409;
        I = 108705909;
        f252433J = initAutoDBInfo(s7.class);
        K = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[13];
        String[] strArr = new String[14];
        e0Var.f264827c = strArr;
        strArr[0] = "storyID";
        e0Var.f264828d.put("storyID", "LONG");
        e0Var.f264827c[1] = "userName";
        e0Var.f264828d.put("userName", "TEXT");
        e0Var.f264827c[2] = "localFlag";
        e0Var.f264828d.put("localFlag", "INTEGER");
        e0Var.f264827c[3] = "createTime";
        e0Var.f264828d.put("createTime", "INTEGER");
        e0Var.f264827c[4] = "commentListCount";
        e0Var.f264828d.put("commentListCount", "INTEGER");
        e0Var.f264827c[5] = "content";
        e0Var.f264828d.put("content", "BLOB");
        e0Var.f264827c[6] = "attrBuf";
        e0Var.f264828d.put("attrBuf", "BLOB");
        e0Var.f264827c[7] = "postBuf";
        e0Var.f264828d.put("postBuf", "BLOB");
        e0Var.f264827c[8] = "sourceType";
        e0Var.f264828d.put("sourceType", "INTEGER");
        e0Var.f264827c[9] = "type";
        e0Var.f264828d.put("type", "INTEGER");
        e0Var.f264827c[10] = "itemStoryFlag";
        e0Var.f264828d.put("itemStoryFlag", "INTEGER");
        e0Var.f264827c[11] = "readCount";
        e0Var.f264828d.put("readCount", "INTEGER");
        e0Var.f264827c[12] = "favoriteTime";
        e0Var.f264828d.put("favoriteTime", "INTEGER");
        e0Var.f264827c[13] = "rowid";
        e0Var.f264829e = " storyID LONG,  userName TEXT,  localFlag INTEGER,  createTime INTEGER,  commentListCount INTEGER,  content BLOB,  attrBuf BLOB,  postBuf BLOB,  sourceType INTEGER,  type INTEGER,  itemStoryFlag INTEGER,  readCount INTEGER,  favoriteTime INTEGER";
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
            if (f252436v == iHashCode) {
                try {
                    this.field_storyID = cursor.getLong(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMMStoryInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252437w == iHashCode) {
                try {
                    this.field_userName = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMMStoryInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252438x == iHashCode) {
                try {
                    this.field_localFlag = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMMStoryInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252439y == iHashCode) {
                try {
                    this.field_createTime = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMMStoryInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252440z == iHashCode) {
                try {
                    this.field_commentListCount = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMMStoryInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_content = cursor.getBlob(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMMStoryInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_attrBuf = cursor.getBlob(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMMStoryInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    this.field_postBuf = cursor.getBlob(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMMStoryInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_sourceType = cursor.getInt(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMMStoryInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    this.field_type = cursor.getInt(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMMStoryInfo", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_itemStoryFlag = cursor.getInt(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMMStoryInfo", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    this.field_readCount = cursor.getInt(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMMStoryInfo", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_favoriteTime = cursor.getInt(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMMStoryInfo", th18, "convertFrom %s", columnNames[i16]);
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
        if (this.f252441d) {
            contentValues.put("storyID", Long.valueOf(this.field_storyID));
        }
        if (this.f252442e) {
            contentValues.put("userName", this.field_userName);
        }
        if (this.f252443f) {
            contentValues.put("localFlag", Integer.valueOf(this.field_localFlag));
        }
        if (this.f252444g) {
            contentValues.put("createTime", Integer.valueOf(this.field_createTime));
        }
        if (this.f252445h) {
            contentValues.put("commentListCount", Integer.valueOf(this.field_commentListCount));
        }
        if (this.f252446i) {
            contentValues.put("content", this.field_content);
        }
        if (this.f252447m) {
            contentValues.put("attrBuf", this.field_attrBuf);
        }
        if (this.f252448n) {
            contentValues.put("postBuf", this.field_postBuf);
        }
        if (this.f252449o) {
            contentValues.put("sourceType", Integer.valueOf(this.field_sourceType));
        }
        if (this.f252450p) {
            contentValues.put("type", Integer.valueOf(this.field_type));
        }
        if (this.f252451q) {
            contentValues.put("itemStoryFlag", Integer.valueOf(this.field_itemStoryFlag));
        }
        if (this.f252452r) {
            contentValues.put("readCount", Integer.valueOf(this.field_readCount));
        }
        if (this.f252453s) {
            contentValues.put("favoriteTime", Integer.valueOf(this.field_favoriteTime));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseMMStoryInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS MMStoryInfo ( ");
        ht4.e0 e0Var = f252433J;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f252435u) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseMMStoryInfo", "createTableSql %s", str2);
            i0Var.i("MMStoryInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "MMStoryInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseMMStoryInfo", "updateTableSql %s", str3);
            i0Var.i("MMStoryInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseMMStoryInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f252433J;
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
        return f252434t;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f252434t.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("storyID")) {
            this.field_storyID = contentValues.getAsLong("storyID").longValue();
            if (z16) {
                this.f252441d = true;
            }
        }
        if (contentValues.containsKey("userName")) {
            this.field_userName = contentValues.getAsString("userName");
            if (z16) {
                this.f252442e = true;
            }
        }
        if (contentValues.containsKey("localFlag")) {
            this.field_localFlag = contentValues.getAsInteger("localFlag").intValue();
            if (z16) {
                this.f252443f = true;
            }
        }
        if (contentValues.containsKey("createTime")) {
            this.field_createTime = contentValues.getAsInteger("createTime").intValue();
            if (z16) {
                this.f252444g = true;
            }
        }
        if (contentValues.containsKey("commentListCount")) {
            this.field_commentListCount = contentValues.getAsInteger("commentListCount").intValue();
            if (z16) {
                this.f252445h = true;
            }
        }
        if (contentValues.containsKey("content")) {
            this.field_content = contentValues.getAsByteArray("content");
            if (z16) {
                this.f252446i = true;
            }
        }
        if (contentValues.containsKey("attrBuf")) {
            this.field_attrBuf = contentValues.getAsByteArray("attrBuf");
            if (z16) {
                this.f252447m = true;
            }
        }
        if (contentValues.containsKey("postBuf")) {
            this.field_postBuf = contentValues.getAsByteArray("postBuf");
            if (z16) {
                this.f252448n = true;
            }
        }
        if (contentValues.containsKey("sourceType")) {
            this.field_sourceType = contentValues.getAsInteger("sourceType").intValue();
            if (z16) {
                this.f252449o = true;
            }
        }
        if (contentValues.containsKey("type")) {
            this.field_type = contentValues.getAsInteger("type").intValue();
            if (z16) {
                this.f252450p = true;
            }
        }
        if (contentValues.containsKey("itemStoryFlag")) {
            this.field_itemStoryFlag = contentValues.getAsInteger("itemStoryFlag").intValue();
            if (z16) {
                this.f252451q = true;
            }
        }
        if (contentValues.containsKey("readCount")) {
            this.field_readCount = contentValues.getAsInteger("readCount").intValue();
            if (z16) {
                this.f252452r = true;
            }
        }
        if (contentValues.containsKey("favoriteTime")) {
            this.field_favoriteTime = contentValues.getAsInteger("favoriteTime").intValue();
            if (z16) {
                this.f252453s = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
