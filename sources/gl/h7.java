package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class h7 extends ht4.f0 {
    public static final int A;
    public static final int B;
    public static final int C;
    public static final ht4.e0 D;
    public static final kt4.e E;

    /* renamed from: q */
    public static final lt4.i0 f249874q;

    /* renamed from: r */
    public static final String[] f249875r;

    /* renamed from: s */
    public static final int f249876s;

    /* renamed from: t */
    public static final int f249877t;

    /* renamed from: u */
    public static final int f249878u;

    /* renamed from: v */
    public static final int f249879v;

    /* renamed from: w */
    public static final int f249880w;

    /* renamed from: x */
    public static final int f249881x;

    /* renamed from: y */
    public static final int f249882y;

    /* renamed from: z */
    public static final int f249883z;
    public int field_action;
    public String field_anchorId;
    public int field_dayOfWeek;
    public int field_hasDisturbance;
    public int field_hourOfDay;
    public int field_isReddotScoreValid;
    public String field_reddotId;
    public float field_reddotScore;
    public long field_timestamp;
    public String field_title;

    /* renamed from: d */
    public boolean f249884d = true;

    /* renamed from: e */
    public boolean f249885e = true;

    /* renamed from: f */
    public boolean f249886f = true;

    /* renamed from: g */
    public boolean f249887g = true;

    /* renamed from: h */
    public boolean f249888h = true;

    /* renamed from: i */
    public boolean f249889i = true;

    /* renamed from: m */
    public boolean f249890m = true;

    /* renamed from: n */
    public boolean f249891n = true;

    /* renamed from: o */
    public boolean f249892o = true;

    /* renamed from: p */
    public boolean f249893p = true;

    static {
        lt4.i0 i0Var = new lt4.i0("LiveHomeRedDotEvent");
        f249874q = i0Var;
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
        f249875r = new String[0];
        f249876s = -780838317;
        f249877t = -1734738164;
        f249878u = -402110886;
        f249879v = -971181392;
        f249880w = 110371416;
        f249881x = -142210860;
        f249882y = -1422950858;
        f249883z = -730552025;
        A = 985252545;
        B = 55126294;
        C = 108705909;
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[10];
        String[] strArr = new String[11];
        e0Var.f264827c = strArr;
        strArr[0] = "reddotId";
        e0Var.f264828d.put("reddotId", "TEXT");
        e0Var.f264827c[1] = "isReddotScoreValid";
        e0Var.f264828d.put("isReddotScoreValid", "INTEGER");
        e0Var.f264827c[2] = "reddotScore";
        e0Var.f264828d.put("reddotScore", "FLOAT");
        e0Var.f264827c[3] = "anchorId";
        e0Var.f264828d.put("anchorId", "TEXT");
        e0Var.f264827c[4] = FFmpegMetadataRetriever.METADATA_KEY_TITLE;
        e0Var.f264828d.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "TEXT");
        e0Var.f264827c[5] = "hasDisturbance";
        e0Var.f264828d.put("hasDisturbance", "INTEGER");
        e0Var.f264827c[6] = "action";
        e0Var.f264828d.put("action", "INTEGER");
        e0Var.f264827c[7] = "dayOfWeek";
        e0Var.f264828d.put("dayOfWeek", "INTEGER");
        e0Var.f264827c[8] = "hourOfDay";
        e0Var.f264828d.put("hourOfDay", "INTEGER");
        e0Var.f264827c[9] = AppMeasurement.Param.TIMESTAMP;
        e0Var.f264828d.put(AppMeasurement.Param.TIMESTAMP, "LONG");
        e0Var.f264827c[10] = "rowid";
        e0Var.f264829e = " reddotId TEXT,  isReddotScoreValid INTEGER,  reddotScore FLOAT,  anchorId TEXT,  title TEXT,  hasDisturbance INTEGER,  action INTEGER,  dayOfWeek INTEGER,  hourOfDay INTEGER,  timestamp LONG";
        if (e0Var.f264826b == null) {
            e0Var.f264826b = "rowid";
        }
        D = e0Var;
        E = new kt4.e();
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
            if (f249876s == iHashCode) {
                try {
                    this.field_reddotId = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLiveHomeRedDotEvent", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249877t == iHashCode) {
                try {
                    this.field_isReddotScoreValid = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLiveHomeRedDotEvent", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249878u == iHashCode) {
                try {
                    this.field_reddotScore = cursor.getFloat(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLiveHomeRedDotEvent", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249879v == iHashCode) {
                try {
                    this.field_anchorId = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLiveHomeRedDotEvent", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249880w == iHashCode) {
                try {
                    this.field_title = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLiveHomeRedDotEvent", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249881x == iHashCode) {
                try {
                    this.field_hasDisturbance = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLiveHomeRedDotEvent", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249882y == iHashCode) {
                try {
                    this.field_action = cursor.getInt(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLiveHomeRedDotEvent", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249883z == iHashCode) {
                try {
                    this.field_dayOfWeek = cursor.getInt(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLiveHomeRedDotEvent", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_hourOfDay = cursor.getInt(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLiveHomeRedDotEvent", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_timestamp = cursor.getLong(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLiveHomeRedDotEvent", th15, "convertFrom %s", columnNames[i16]);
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
        if (this.f249884d) {
            contentValues.put("reddotId", this.field_reddotId);
        }
        if (this.f249885e) {
            contentValues.put("isReddotScoreValid", Integer.valueOf(this.field_isReddotScoreValid));
        }
        if (this.f249886f) {
            contentValues.put("reddotScore", Float.valueOf(this.field_reddotScore));
        }
        if (this.f249887g) {
            contentValues.put("anchorId", this.field_anchorId);
        }
        if (this.f249888h) {
            contentValues.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, this.field_title);
        }
        if (this.f249889i) {
            contentValues.put("hasDisturbance", Integer.valueOf(this.field_hasDisturbance));
        }
        if (this.f249890m) {
            contentValues.put("action", Integer.valueOf(this.field_action));
        }
        if (this.f249891n) {
            contentValues.put("dayOfWeek", Integer.valueOf(this.field_dayOfWeek));
        }
        if (this.f249892o) {
            contentValues.put("hourOfDay", Integer.valueOf(this.field_hourOfDay));
        }
        if (this.f249893p) {
            contentValues.put(AppMeasurement.Param.TIMESTAMP, Long.valueOf(this.field_timestamp));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseLiveHomeRedDotEvent", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS LiveHomeRedDotEvent ( ");
        ht4.e0 e0Var = D;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f249875r) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseLiveHomeRedDotEvent", "createTableSql %s", str2);
            i0Var.i("LiveHomeRedDotEvent", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "LiveHomeRedDotEvent", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseLiveHomeRedDotEvent", "updateTableSql %s", str3);
            i0Var.i("LiveHomeRedDotEvent", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseLiveHomeRedDotEvent", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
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
        return f249874q;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f249874q.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("reddotId")) {
            this.field_reddotId = contentValues.getAsString("reddotId");
            if (z16) {
                this.f249884d = true;
            }
        }
        if (contentValues.containsKey("isReddotScoreValid")) {
            this.field_isReddotScoreValid = contentValues.getAsInteger("isReddotScoreValid").intValue();
            if (z16) {
                this.f249885e = true;
            }
        }
        if (contentValues.containsKey("reddotScore")) {
            this.field_reddotScore = contentValues.getAsFloat("reddotScore").floatValue();
            if (z16) {
                this.f249886f = true;
            }
        }
        if (contentValues.containsKey("anchorId")) {
            this.field_anchorId = contentValues.getAsString("anchorId");
            if (z16) {
                this.f249887g = true;
            }
        }
        if (contentValues.containsKey(FFmpegMetadataRetriever.METADATA_KEY_TITLE)) {
            this.field_title = contentValues.getAsString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            if (z16) {
                this.f249888h = true;
            }
        }
        if (contentValues.containsKey("hasDisturbance")) {
            this.field_hasDisturbance = contentValues.getAsInteger("hasDisturbance").intValue();
            if (z16) {
                this.f249889i = true;
            }
        }
        if (contentValues.containsKey("action")) {
            this.field_action = contentValues.getAsInteger("action").intValue();
            if (z16) {
                this.f249890m = true;
            }
        }
        if (contentValues.containsKey("dayOfWeek")) {
            this.field_dayOfWeek = contentValues.getAsInteger("dayOfWeek").intValue();
            if (z16) {
                this.f249891n = true;
            }
        }
        if (contentValues.containsKey("hourOfDay")) {
            this.field_hourOfDay = contentValues.getAsInteger("hourOfDay").intValue();
            if (z16) {
                this.f249892o = true;
            }
        }
        if (contentValues.containsKey(AppMeasurement.Param.TIMESTAMP)) {
            this.field_timestamp = contentValues.getAsLong(AppMeasurement.Param.TIMESTAMP).longValue();
            if (z16) {
                this.f249893p = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
