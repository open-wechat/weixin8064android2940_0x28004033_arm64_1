package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class x4 extends ht4.f0 {

    /* renamed from: n, reason: collision with root package name */
    public static final lt4.i0 f253546n;

    /* renamed from: o, reason: collision with root package name */
    public static final String[] f253547o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f253548p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f253549q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f253550r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f253551s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f253552t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f253553u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f253554v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f253555w;

    /* renamed from: x, reason: collision with root package name */
    public static final ht4.e0 f253556x;

    /* renamed from: y, reason: collision with root package name */
    public static final kt4.e f253557y;
    public int field_endTime;
    public int field_jumpDest;
    public int field_jumpScene;
    public String field_keyWord;
    public long field_localId;
    public String field_passByInfo;
    public int field_startTime;

    /* renamed from: d, reason: collision with root package name */
    public boolean f253558d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f253559e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f253560f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f253561g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f253562h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f253563i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f253564m = true;

    static {
        lt4.i0 i0Var = new lt4.i0("FinderSnsKeyWordsJumpConfig");
        f253546n = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f253547o = new String[]{"CREATE INDEX IF NOT EXISTS FinderSnsKeyWordsJumpInfo_local_index ON FinderSnsKeyWordsJumpConfig(localId)"};
        f253548p = 338409958;
        f253549q = 673554686;
        f253550r = -255811600;
        f253551s = -2129294769;
        f253552t = -1607243192;
        f253553u = -815361527;
        f253554v = -217112298;
        f253555w = 108705909;
        f253556x = initAutoDBInfo(x4.class);
        f253557y = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[7];
        String[] strArr = new String[8];
        e0Var.f264827c = strArr;
        strArr[0] = d4.COL_LOCALID;
        e0Var.f264828d.put(d4.COL_LOCALID, "LONG PRIMARY KEY ");
        e0Var.f264826b = d4.COL_LOCALID;
        e0Var.f264827c[1] = "jumpScene";
        e0Var.f264828d.put("jumpScene", "INTEGER default '-1' ");
        e0Var.f264827c[2] = "jumpDest";
        e0Var.f264828d.put("jumpDest", "INTEGER default '-1' ");
        e0Var.f264827c[3] = "startTime";
        e0Var.f264828d.put("startTime", "INTEGER default '0' ");
        e0Var.f264827c[4] = "endTime";
        e0Var.f264828d.put("endTime", "INTEGER default '0' ");
        e0Var.f264827c[5] = "keyWord";
        e0Var.f264828d.put("keyWord", "TEXT");
        e0Var.f264827c[6] = "passByInfo";
        e0Var.f264828d.put("passByInfo", "TEXT");
        e0Var.f264827c[7] = "rowid";
        e0Var.f264829e = " localId LONG PRIMARY KEY ,  jumpScene INTEGER default '-1' ,  jumpDest INTEGER default '-1' ,  startTime INTEGER default '0' ,  endTime INTEGER default '0' ,  keyWord TEXT,  passByInfo TEXT";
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
            if (f253548p == iHashCode) {
                try {
                    this.field_localId = cursor.getLong(i16);
                    this.f253558d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderSnsKeyWordsJumpConfig", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253549q == iHashCode) {
                try {
                    this.field_jumpScene = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderSnsKeyWordsJumpConfig", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253550r == iHashCode) {
                try {
                    this.field_jumpDest = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderSnsKeyWordsJumpConfig", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253551s == iHashCode) {
                try {
                    this.field_startTime = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderSnsKeyWordsJumpConfig", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253552t == iHashCode) {
                try {
                    this.field_endTime = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderSnsKeyWordsJumpConfig", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253553u == iHashCode) {
                try {
                    this.field_keyWord = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderSnsKeyWordsJumpConfig", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253554v == iHashCode) {
                try {
                    this.field_passByInfo = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderSnsKeyWordsJumpConfig", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253555w == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f253558d) {
            contentValues.put(d4.COL_LOCALID, Long.valueOf(this.field_localId));
        }
        if (this.f253559e) {
            contentValues.put("jumpScene", Integer.valueOf(this.field_jumpScene));
        }
        if (this.f253560f) {
            contentValues.put("jumpDest", Integer.valueOf(this.field_jumpDest));
        }
        if (this.f253561g) {
            contentValues.put("startTime", Integer.valueOf(this.field_startTime));
        }
        if (this.f253562h) {
            contentValues.put("endTime", Integer.valueOf(this.field_endTime));
        }
        if (this.f253563i) {
            contentValues.put("keyWord", this.field_keyWord);
        }
        if (this.f253564m) {
            contentValues.put("passByInfo", this.field_passByInfo);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderSnsKeyWordsJumpConfig", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS FinderSnsKeyWordsJumpConfig ( ");
        ht4.e0 e0Var = f253556x;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f253547o) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderSnsKeyWordsJumpConfig", "createTableSql %s", str2);
            i0Var.i("FinderSnsKeyWordsJumpConfig", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "FinderSnsKeyWordsJumpConfig", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderSnsKeyWordsJumpConfig", "updateTableSql %s", str3);
            i0Var.i("FinderSnsKeyWordsJumpConfig", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderSnsKeyWordsJumpConfig", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f253556x;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f253557y;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.field_localId);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f253546n;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f253546n.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey(d4.COL_LOCALID)) {
            this.field_localId = contentValues.getAsLong(d4.COL_LOCALID).longValue();
            if (z16) {
                this.f253558d = true;
            }
        }
        if (contentValues.containsKey("jumpScene")) {
            this.field_jumpScene = contentValues.getAsInteger("jumpScene").intValue();
            if (z16) {
                this.f253559e = true;
            }
        }
        if (contentValues.containsKey("jumpDest")) {
            this.field_jumpDest = contentValues.getAsInteger("jumpDest").intValue();
            if (z16) {
                this.f253560f = true;
            }
        }
        if (contentValues.containsKey("startTime")) {
            this.field_startTime = contentValues.getAsInteger("startTime").intValue();
            if (z16) {
                this.f253561g = true;
            }
        }
        if (contentValues.containsKey("endTime")) {
            this.field_endTime = contentValues.getAsInteger("endTime").intValue();
            if (z16) {
                this.f253562h = true;
            }
        }
        if (contentValues.containsKey("keyWord")) {
            this.field_keyWord = contentValues.getAsString("keyWord");
            if (z16) {
                this.f253563i = true;
            }
        }
        if (contentValues.containsKey("passByInfo")) {
            this.field_passByInfo = contentValues.getAsString("passByInfo");
            if (z16) {
                this.f253564m = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
