package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.LinkedList;
import wq4.h96;

/* loaded from: classes9.dex */
public class d8 extends ht4.f0 {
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
    public static final ht4.e0 f248953J;
    public static final kt4.e K;

    /* renamed from: t */
    public static final lt4.i0 f248954t;

    /* renamed from: u */
    public static final String[] f248955u;

    /* renamed from: v */
    public static final int f248956v;

    /* renamed from: w */
    public static final int f248957w;

    /* renamed from: x */
    public static final int f248958x;

    /* renamed from: y */
    public static final int f248959y;

    /* renamed from: z */
    public static final int f248960z;
    public long field_beginShowTime;
    public long field_disappearTime;
    public String field_extInfo;
    public boolean field_hadRead;
    public boolean field_isExit;
    public boolean field_isReject;
    public long field_overdueTime;
    public long field_pagestaytime;
    public int field_tipId;
    public int field_tipType;
    public int field_tipVersion;
    public String field_tipkey;
    public h96 field_tipsShowInfo;

    /* renamed from: d */
    public boolean f248961d = true;

    /* renamed from: e */
    public boolean f248962e = true;

    /* renamed from: f */
    public boolean f248963f = true;

    /* renamed from: g */
    public boolean f248964g = true;

    /* renamed from: h */
    public boolean f248965h = true;

    /* renamed from: i */
    public boolean f248966i = true;

    /* renamed from: m */
    public boolean f248967m = true;

    /* renamed from: n */
    public boolean f248968n = true;

    /* renamed from: o */
    public boolean f248969o = true;

    /* renamed from: p */
    public boolean f248970p = true;

    /* renamed from: q */
    public boolean f248971q = true;

    /* renamed from: r */
    public boolean f248972r = true;

    /* renamed from: s */
    public boolean f248973s = true;

    static {
        lt4.i0 i0Var = new lt4.i0("NewTipsInfo");
        f248954t = i0Var;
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
        f248955u = new String[0];
        f248956v = 110366486;
        f248957w = 1812602813;
        f248958x = -873573404;
        f248959y = -1311637899;
        f248960z = -1180527256;
        A = 683025089;
        B = -260676247;
        C = 376569651;
        D = -1596363504;
        E = 1637261197;
        F = -120656733;
        G = -1306498449;
        H = -540284875;
        I = 108705909;
        f248953J = initAutoDBInfo(d8.class);
        K = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[13];
        String[] strArr = new String[14];
        e0Var.f264827c = strArr;
        strArr[0] = "tipId";
        e0Var.f264828d.put("tipId", "INTEGER default '0'  PRIMARY KEY ");
        e0Var.f264826b = "tipId";
        e0Var.f264827c[1] = "tipVersion";
        e0Var.f264828d.put("tipVersion", "INTEGER");
        e0Var.f264827c[2] = "tipkey";
        e0Var.f264828d.put("tipkey", "TEXT");
        e0Var.f264827c[3] = "tipType";
        e0Var.f264828d.put("tipType", "INTEGER");
        e0Var.f264827c[4] = "isExit";
        e0Var.f264828d.put("isExit", "INTEGER");
        e0Var.f264827c[5] = "hadRead";
        e0Var.f264828d.put("hadRead", "INTEGER");
        e0Var.f264827c[6] = "isReject";
        e0Var.f264828d.put("isReject", "INTEGER");
        e0Var.f264827c[7] = "beginShowTime";
        e0Var.f264828d.put("beginShowTime", "LONG");
        e0Var.f264827c[8] = "disappearTime";
        e0Var.f264828d.put("disappearTime", "LONG");
        e0Var.f264827c[9] = "overdueTime";
        e0Var.f264828d.put("overdueTime", "LONG");
        e0Var.f264827c[10] = "tipsShowInfo";
        e0Var.f264828d.put("tipsShowInfo", "BLOB");
        e0Var.f264827c[11] = "extInfo";
        e0Var.f264828d.put("extInfo", "TEXT");
        e0Var.f264827c[12] = "pagestaytime";
        e0Var.f264828d.put("pagestaytime", "LONG");
        e0Var.f264827c[13] = "rowid";
        e0Var.f264829e = " tipId INTEGER default '0'  PRIMARY KEY ,  tipVersion INTEGER,  tipkey TEXT,  tipType INTEGER,  isExit INTEGER,  hadRead INTEGER,  isReject INTEGER,  beginShowTime LONG,  disappearTime LONG,  overdueTime LONG,  tipsShowInfo BLOB,  extInfo TEXT,  pagestaytime LONG";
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
            if (f248956v == iHashCode) {
                try {
                    this.field_tipId = cursor.getInt(i16);
                    this.f248961d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseNewTipsInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248957w == iHashCode) {
                try {
                    this.field_tipVersion = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseNewTipsInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248958x == iHashCode) {
                try {
                    this.field_tipkey = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseNewTipsInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248959y == iHashCode) {
                try {
                    this.field_tipType = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseNewTipsInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248960z == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_isExit = z16;
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseNewTipsInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_hadRead = z16;
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseNewTipsInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_isReject = z16;
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseNewTipsInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    this.field_beginShowTime = cursor.getLong(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseNewTipsInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_disappearTime = cursor.getLong(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseNewTipsInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    this.field_overdueTime = cursor.getLong(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseNewTipsInfo", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    byte[] blob = cursor.getBlob(i16);
                    if (blob != null && blob.length > 0) {
                        this.field_tipsShowInfo = (h96) new h96().parseFrom(blob);
                    }
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseNewTipsInfo", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    this.field_extInfo = cursor.getString(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseNewTipsInfo", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_pagestaytime = cursor.getLong(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseNewTipsInfo", th18, "convertFrom %s", columnNames[i16]);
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
        if (this.f248961d) {
            contentValues.put("tipId", Integer.valueOf(this.field_tipId));
        }
        if (this.f248962e) {
            contentValues.put("tipVersion", Integer.valueOf(this.field_tipVersion));
        }
        if (this.f248963f) {
            contentValues.put("tipkey", this.field_tipkey);
        }
        if (this.f248964g) {
            contentValues.put("tipType", Integer.valueOf(this.field_tipType));
        }
        if (this.f248965h) {
            if (this.field_isExit) {
                contentValues.put("isExit", (Integer) 1);
            } else {
                contentValues.put("isExit", (Integer) 0);
            }
        }
        if (this.f248966i) {
            if (this.field_hadRead) {
                contentValues.put("hadRead", (Integer) 1);
            } else {
                contentValues.put("hadRead", (Integer) 0);
            }
        }
        if (this.f248967m) {
            if (this.field_isReject) {
                contentValues.put("isReject", (Integer) 1);
            } else {
                contentValues.put("isReject", (Integer) 0);
            }
        }
        if (this.f248968n) {
            contentValues.put("beginShowTime", Long.valueOf(this.field_beginShowTime));
        }
        if (this.f248969o) {
            contentValues.put("disappearTime", Long.valueOf(this.field_disappearTime));
        }
        if (this.f248970p) {
            contentValues.put("overdueTime", Long.valueOf(this.field_overdueTime));
        }
        if (this.f248971q) {
            h96 h96Var = this.field_tipsShowInfo;
            if (h96Var != null) {
                try {
                    contentValues.put("tipsShowInfo", h96Var.toByteArray());
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseNewTipsInfo", e16.getMessage(), null);
                }
            } else {
                contentValues.put("tipsShowInfo", (byte[]) null);
            }
        }
        if (this.f248972r) {
            contentValues.put("extInfo", this.field_extInfo);
        }
        if (this.f248973s) {
            contentValues.put("pagestaytime", Long.valueOf(this.field_pagestaytime));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseNewTipsInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS NewTipsInfo ( ");
        ht4.e0 e0Var = f248953J;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f248955u) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseNewTipsInfo", "createTableSql %s", str2);
            i0Var.i("NewTipsInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "NewTipsInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseNewTipsInfo", "updateTableSql %s", str3);
            i0Var.i("NewTipsInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseNewTipsInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f248953J;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return K;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Integer.valueOf(this.field_tipId);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f248954t;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f248954t.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("tipId")) {
            this.field_tipId = contentValues.getAsInteger("tipId").intValue();
            if (z16) {
                this.f248961d = true;
            }
        }
        if (contentValues.containsKey("tipVersion")) {
            this.field_tipVersion = contentValues.getAsInteger("tipVersion").intValue();
            if (z16) {
                this.f248962e = true;
            }
        }
        if (contentValues.containsKey("tipkey")) {
            this.field_tipkey = contentValues.getAsString("tipkey");
            if (z16) {
                this.f248963f = true;
            }
        }
        if (contentValues.containsKey("tipType")) {
            this.field_tipType = contentValues.getAsInteger("tipType").intValue();
            if (z16) {
                this.f248964g = true;
            }
        }
        if (contentValues.containsKey("isExit")) {
            this.field_isExit = contentValues.getAsInteger("isExit").intValue() != 0;
            if (z16) {
                this.f248965h = true;
            }
        }
        if (contentValues.containsKey("hadRead")) {
            this.field_hadRead = contentValues.getAsInteger("hadRead").intValue() != 0;
            if (z16) {
                this.f248966i = true;
            }
        }
        if (contentValues.containsKey("isReject")) {
            this.field_isReject = contentValues.getAsInteger("isReject").intValue() != 0;
            if (z16) {
                this.f248967m = true;
            }
        }
        if (contentValues.containsKey("beginShowTime")) {
            this.field_beginShowTime = contentValues.getAsLong("beginShowTime").longValue();
            if (z16) {
                this.f248968n = true;
            }
        }
        if (contentValues.containsKey("disappearTime")) {
            this.field_disappearTime = contentValues.getAsLong("disappearTime").longValue();
            if (z16) {
                this.f248969o = true;
            }
        }
        if (contentValues.containsKey("overdueTime")) {
            this.field_overdueTime = contentValues.getAsLong("overdueTime").longValue();
            if (z16) {
                this.f248970p = true;
            }
        }
        if (contentValues.containsKey("tipsShowInfo")) {
            try {
                byte[] asByteArray = contentValues.getAsByteArray("tipsShowInfo");
                if (asByteArray != null && asByteArray.length > 0) {
                    this.field_tipsShowInfo = (h96) new h96().parseFrom(asByteArray);
                    if (z16) {
                        this.f248971q = true;
                    }
                }
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseNewTipsInfo", e16.getMessage(), null);
            }
        }
        if (contentValues.containsKey("extInfo")) {
            this.field_extInfo = contentValues.getAsString("extInfo");
            if (z16) {
                this.f248972r = true;
            }
        }
        if (contentValues.containsKey("pagestaytime")) {
            this.field_pagestaytime = contentValues.getAsLong("pagestaytime").longValue();
            if (z16) {
                this.f248973s = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
