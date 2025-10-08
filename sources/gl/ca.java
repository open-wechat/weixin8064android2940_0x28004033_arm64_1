package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class ca extends ht4.f0 {
    public static final int A;
    public static final int B;
    public static final int C;
    public static final ht4.e0 D;
    public static final kt4.e E;

    /* renamed from: q */
    public static final lt4.i0 f248756q;

    /* renamed from: r */
    public static final String[] f248757r;

    /* renamed from: s */
    public static final int f248758s;

    /* renamed from: t */
    public static final int f248759t;

    /* renamed from: u */
    public static final int f248760u;

    /* renamed from: v */
    public static final int f248761v;

    /* renamed from: w */
    public static final int f248762w;

    /* renamed from: x */
    public static final int f248763x;

    /* renamed from: y */
    public static final int f248764y;

    /* renamed from: z */
    public static final int f248765z;
    public String field_cnValue;
    public int field_eggIndex;
    public String field_enValue;
    public String field_fileName;
    public int field_flag;
    public String field_key;
    public int field_position;
    public String field_qqValue;
    public String field_thValue;
    public String field_twValue;

    /* renamed from: d */
    public boolean f248766d = true;

    /* renamed from: e */
    public boolean f248767e = true;

    /* renamed from: f */
    public boolean f248768f = true;

    /* renamed from: g */
    public boolean f248769g = true;

    /* renamed from: h */
    public boolean f248770h = true;

    /* renamed from: i */
    public boolean f248771i = true;

    /* renamed from: m */
    public boolean f248772m = true;

    /* renamed from: n */
    public boolean f248773n = true;

    /* renamed from: o */
    public boolean f248774o = true;

    /* renamed from: p */
    public boolean f248775p = true;

    static {
        lt4.i0 i0Var = new lt4.i0("SmileyInfo");
        f248756q = i0Var;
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
        f248757r = new String[0];
        f248758s = 106079;
        f248759t = 900177862;
        f248760u = 526214961;
        f248761v = -934466386;
        f248762w = -1619782072;
        f248763x = -1363903651;
        f248764y = -735721945;
        f248765z = -126620723;
        A = 747804969;
        B = 3145580;
        C = 108705909;
        D = initAutoDBInfo(ca.class);
        E = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[10];
        String[] strArr = new String[11];
        e0Var.f264827c = strArr;
        strArr[0] = "key";
        e0Var.f264828d.put("key", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "key";
        e0Var.f264827c[1] = "cnValue";
        e0Var.f264828d.put("cnValue", "TEXT");
        e0Var.f264827c[2] = "qqValue";
        e0Var.f264828d.put("qqValue", "TEXT");
        e0Var.f264827c[3] = "twValue";
        e0Var.f264828d.put("twValue", "TEXT");
        e0Var.f264827c[4] = "enValue";
        e0Var.f264828d.put("enValue", "TEXT");
        e0Var.f264827c[5] = "thValue";
        e0Var.f264828d.put("thValue", "TEXT");
        e0Var.f264827c[6] = DownloadInfo.FILENAME;
        e0Var.f264828d.put(DownloadInfo.FILENAME, "TEXT");
        e0Var.f264827c[7] = "eggIndex";
        e0Var.f264828d.put("eggIndex", "INTEGER default '-1' ");
        e0Var.f264827c[8] = "position";
        e0Var.f264828d.put("position", "INTEGER default '-1' ");
        e0Var.f264827c[9] = "flag";
        e0Var.f264828d.put("flag", "INTEGER");
        e0Var.f264827c[10] = "rowid";
        e0Var.f264829e = " key TEXT PRIMARY KEY ,  cnValue TEXT,  qqValue TEXT,  twValue TEXT,  enValue TEXT,  thValue TEXT,  fileName TEXT,  eggIndex INTEGER default '-1' ,  position INTEGER default '-1' ,  flag INTEGER";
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
            if (f248758s == iHashCode) {
                try {
                    this.field_key = cursor.getString(i16);
                    this.f248766d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSmileyInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248759t == iHashCode) {
                try {
                    this.field_cnValue = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSmileyInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248760u == iHashCode) {
                try {
                    this.field_qqValue = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSmileyInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248761v == iHashCode) {
                try {
                    this.field_twValue = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSmileyInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248762w == iHashCode) {
                try {
                    this.field_enValue = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSmileyInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248763x == iHashCode) {
                try {
                    this.field_thValue = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSmileyInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248764y == iHashCode) {
                try {
                    this.field_fileName = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSmileyInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248765z == iHashCode) {
                try {
                    this.field_eggIndex = cursor.getInt(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSmileyInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_position = cursor.getInt(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSmileyInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_flag = cursor.getInt(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSmileyInfo", th15, "convertFrom %s", columnNames[i16]);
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
        if (this.f248766d) {
            contentValues.put("key", this.field_key);
        }
        if (this.f248767e) {
            contentValues.put("cnValue", this.field_cnValue);
        }
        if (this.f248768f) {
            contentValues.put("qqValue", this.field_qqValue);
        }
        if (this.f248769g) {
            contentValues.put("twValue", this.field_twValue);
        }
        if (this.f248770h) {
            contentValues.put("enValue", this.field_enValue);
        }
        if (this.f248771i) {
            contentValues.put("thValue", this.field_thValue);
        }
        if (this.f248772m) {
            contentValues.put(DownloadInfo.FILENAME, this.field_fileName);
        }
        if (this.f248773n) {
            contentValues.put("eggIndex", Integer.valueOf(this.field_eggIndex));
        }
        if (this.f248774o) {
            contentValues.put("position", Integer.valueOf(this.field_position));
        }
        if (this.f248775p) {
            contentValues.put("flag", Integer.valueOf(this.field_flag));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseSmileyInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS SmileyInfo ( ");
        ht4.e0 e0Var = D;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f248757r) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseSmileyInfo", "createTableSql %s", str2);
            i0Var.i("SmileyInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "SmileyInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseSmileyInfo", "updateTableSql %s", str3);
            i0Var.i("SmileyInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseSmileyInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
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
        return this.field_key;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f248756q;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f248756q.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("key")) {
            this.field_key = contentValues.getAsString("key");
            if (z16) {
                this.f248766d = true;
            }
        }
        if (contentValues.containsKey("cnValue")) {
            this.field_cnValue = contentValues.getAsString("cnValue");
            if (z16) {
                this.f248767e = true;
            }
        }
        if (contentValues.containsKey("qqValue")) {
            this.field_qqValue = contentValues.getAsString("qqValue");
            if (z16) {
                this.f248768f = true;
            }
        }
        if (contentValues.containsKey("twValue")) {
            this.field_twValue = contentValues.getAsString("twValue");
            if (z16) {
                this.f248769g = true;
            }
        }
        if (contentValues.containsKey("enValue")) {
            this.field_enValue = contentValues.getAsString("enValue");
            if (z16) {
                this.f248770h = true;
            }
        }
        if (contentValues.containsKey("thValue")) {
            this.field_thValue = contentValues.getAsString("thValue");
            if (z16) {
                this.f248771i = true;
            }
        }
        if (contentValues.containsKey(DownloadInfo.FILENAME)) {
            this.field_fileName = contentValues.getAsString(DownloadInfo.FILENAME);
            if (z16) {
                this.f248772m = true;
            }
        }
        if (contentValues.containsKey("eggIndex")) {
            this.field_eggIndex = contentValues.getAsInteger("eggIndex").intValue();
            if (z16) {
                this.f248773n = true;
            }
        }
        if (contentValues.containsKey("position")) {
            this.field_position = contentValues.getAsInteger("position").intValue();
            if (z16) {
                this.f248774o = true;
            }
        }
        if (contentValues.containsKey("flag")) {
            this.field_flag = contentValues.getAsInteger("flag").intValue();
            if (z16) {
                this.f248775p = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
