package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class g8 extends ht4.f0 {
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
    public static final ht4.e0 f249682J;
    public static final kt4.e K;

    /* renamed from: t */
    public static final lt4.i0 f249683t;

    /* renamed from: u */
    public static final String[] f249684u;

    /* renamed from: v */
    public static final int f249685v;

    /* renamed from: w */
    public static final int f249686w;

    /* renamed from: x */
    public static final int f249687x;

    /* renamed from: y */
    public static final int f249688y;

    /* renamed from: z */
    public static final int f249689z;
    public float field_autoDisappearTime;
    public long field_bindFeedId;
    public int field_conditions;
    public float field_delayAppearTime;
    public int field_deliverScenes;
    public int field_excludeDays;
    public long field_expireTime;
    public long field_feedMediaTypes;
    public String field_feedPos;
    public boolean field_isFromJumper;
    public boolean field_isPreview;
    public long field_startTime;
    public long field_taskId;

    /* renamed from: d */
    public boolean f249690d = true;

    /* renamed from: e */
    public boolean f249691e = true;

    /* renamed from: f */
    public boolean f249692f = true;

    /* renamed from: g */
    public boolean f249693g = true;

    /* renamed from: h */
    public boolean f249694h = true;

    /* renamed from: i */
    public boolean f249695i = true;

    /* renamed from: m */
    public boolean f249696m = true;

    /* renamed from: n */
    public boolean f249697n = true;

    /* renamed from: o */
    public boolean f249698o = true;

    /* renamed from: p */
    public boolean f249699p = true;

    /* renamed from: q */
    public boolean f249700q = true;

    /* renamed from: r */
    public boolean f249701r = true;

    /* renamed from: s */
    public boolean f249702s = true;

    static {
        lt4.i0 i0Var = new lt4.i0("NpsSurveyTaskConfig");
        f249683t = i0Var;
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
        f249684u = new String[0];
        f249685v = -880873088;
        f249686w = -930859336;
        f249687x = -976025642;
        f249688y = -1408450836;
        f249689z = -2129294769;
        A = -834724724;
        B = 1202373969;
        C = -897963202;
        D = 29921253;
        E = 521581473;
        F = 877992755;
        G = -222574993;
        H = 504442358;
        I = 108705909;
        f249682J = initAutoDBInfo(g8.class);
        K = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[13];
        String[] strArr = new String[14];
        e0Var.f264827c = strArr;
        strArr[0] = "taskId";
        e0Var.f264828d.put("taskId", "LONG PRIMARY KEY ");
        e0Var.f264826b = "taskId";
        e0Var.f264827c[1] = "conditions";
        e0Var.f264828d.put("conditions", "INTEGER");
        e0Var.f264827c[2] = "feedPos";
        e0Var.f264828d.put("feedPos", "TEXT default '' ");
        e0Var.f264827c[3] = "deliverScenes";
        e0Var.f264828d.put("deliverScenes", "INTEGER");
        e0Var.f264827c[4] = "startTime";
        e0Var.f264828d.put("startTime", "LONG");
        e0Var.f264827c[5] = "expireTime";
        e0Var.f264828d.put("expireTime", "LONG");
        e0Var.f264827c[6] = "excludeDays";
        e0Var.f264828d.put("excludeDays", "INTEGER");
        e0Var.f264827c[7] = "isPreview";
        e0Var.f264828d.put("isPreview", "INTEGER default 'false' ");
        e0Var.f264827c[8] = "delayAppearTime";
        e0Var.f264828d.put("delayAppearTime", "FLOAT");
        e0Var.f264827c[9] = "autoDisappearTime";
        e0Var.f264828d.put("autoDisappearTime", "FLOAT");
        e0Var.f264827c[10] = "feedMediaTypes";
        e0Var.f264828d.put("feedMediaTypes", "LONG");
        e0Var.f264827c[11] = "isFromJumper";
        e0Var.f264828d.put("isFromJumper", "INTEGER default 'false' ");
        e0Var.f264827c[12] = "bindFeedId";
        e0Var.f264828d.put("bindFeedId", "LONG");
        e0Var.f264827c[13] = "rowid";
        e0Var.f264829e = " taskId LONG PRIMARY KEY ,  conditions INTEGER,  feedPos TEXT default '' ,  deliverScenes INTEGER,  startTime LONG,  expireTime LONG,  excludeDays INTEGER,  isPreview INTEGER default 'false' ,  delayAppearTime FLOAT,  autoDisappearTime FLOAT,  feedMediaTypes LONG,  isFromJumper INTEGER default 'false' ,  bindFeedId LONG";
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
            if (f249685v == iHashCode) {
                try {
                    this.field_taskId = cursor.getLong(i16);
                    this.f249690d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseNpsSurveyTaskConfig", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249686w == iHashCode) {
                try {
                    this.field_conditions = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseNpsSurveyTaskConfig", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249687x == iHashCode) {
                try {
                    this.field_feedPos = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseNpsSurveyTaskConfig", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249688y == iHashCode) {
                try {
                    this.field_deliverScenes = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseNpsSurveyTaskConfig", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249689z == iHashCode) {
                try {
                    this.field_startTime = cursor.getLong(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseNpsSurveyTaskConfig", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_expireTime = cursor.getLong(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseNpsSurveyTaskConfig", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_excludeDays = cursor.getInt(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseNpsSurveyTaskConfig", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_isPreview = z16;
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseNpsSurveyTaskConfig", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_delayAppearTime = cursor.getFloat(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseNpsSurveyTaskConfig", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    this.field_autoDisappearTime = cursor.getFloat(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseNpsSurveyTaskConfig", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_feedMediaTypes = cursor.getLong(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseNpsSurveyTaskConfig", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_isFromJumper = z16;
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseNpsSurveyTaskConfig", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_bindFeedId = cursor.getLong(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseNpsSurveyTaskConfig", th18, "convertFrom %s", columnNames[i16]);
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
        if (this.f249690d) {
            contentValues.put("taskId", Long.valueOf(this.field_taskId));
        }
        if (this.f249691e) {
            contentValues.put("conditions", Integer.valueOf(this.field_conditions));
        }
        if (this.field_feedPos == null) {
            this.field_feedPos = "";
        }
        if (this.f249692f) {
            contentValues.put("feedPos", this.field_feedPos);
        }
        if (this.f249693g) {
            contentValues.put("deliverScenes", Integer.valueOf(this.field_deliverScenes));
        }
        if (this.f249694h) {
            contentValues.put("startTime", Long.valueOf(this.field_startTime));
        }
        if (this.f249695i) {
            contentValues.put("expireTime", Long.valueOf(this.field_expireTime));
        }
        if (this.f249696m) {
            contentValues.put("excludeDays", Integer.valueOf(this.field_excludeDays));
        }
        if (this.f249697n) {
            if (this.field_isPreview) {
                contentValues.put("isPreview", (Integer) 1);
            } else {
                contentValues.put("isPreview", (Integer) 0);
            }
        }
        if (this.f249698o) {
            contentValues.put("delayAppearTime", Float.valueOf(this.field_delayAppearTime));
        }
        if (this.f249699p) {
            contentValues.put("autoDisappearTime", Float.valueOf(this.field_autoDisappearTime));
        }
        if (this.f249700q) {
            contentValues.put("feedMediaTypes", Long.valueOf(this.field_feedMediaTypes));
        }
        if (this.f249701r) {
            if (this.field_isFromJumper) {
                contentValues.put("isFromJumper", (Integer) 1);
            } else {
                contentValues.put("isFromJumper", (Integer) 0);
            }
        }
        if (this.f249702s) {
            contentValues.put("bindFeedId", Long.valueOf(this.field_bindFeedId));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseNpsSurveyTaskConfig", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS NpsSurveyTaskConfig ( ");
        ht4.e0 e0Var = f249682J;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f249684u) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseNpsSurveyTaskConfig", "createTableSql %s", str2);
            i0Var.i("NpsSurveyTaskConfig", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "NpsSurveyTaskConfig", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseNpsSurveyTaskConfig", "updateTableSql %s", str3);
            i0Var.i("NpsSurveyTaskConfig", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseNpsSurveyTaskConfig", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f249682J;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return K;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.field_taskId);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f249683t;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f249683t.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("taskId")) {
            this.field_taskId = contentValues.getAsLong("taskId").longValue();
            if (z16) {
                this.f249690d = true;
            }
        }
        if (contentValues.containsKey("conditions")) {
            this.field_conditions = contentValues.getAsInteger("conditions").intValue();
            if (z16) {
                this.f249691e = true;
            }
        }
        if (contentValues.containsKey("feedPos")) {
            this.field_feedPos = contentValues.getAsString("feedPos");
            if (z16) {
                this.f249692f = true;
            }
        }
        if (contentValues.containsKey("deliverScenes")) {
            this.field_deliverScenes = contentValues.getAsInteger("deliverScenes").intValue();
            if (z16) {
                this.f249693g = true;
            }
        }
        if (contentValues.containsKey("startTime")) {
            this.field_startTime = contentValues.getAsLong("startTime").longValue();
            if (z16) {
                this.f249694h = true;
            }
        }
        if (contentValues.containsKey("expireTime")) {
            this.field_expireTime = contentValues.getAsLong("expireTime").longValue();
            if (z16) {
                this.f249695i = true;
            }
        }
        if (contentValues.containsKey("excludeDays")) {
            this.field_excludeDays = contentValues.getAsInteger("excludeDays").intValue();
            if (z16) {
                this.f249696m = true;
            }
        }
        if (contentValues.containsKey("isPreview")) {
            this.field_isPreview = contentValues.getAsInteger("isPreview").intValue() != 0;
            if (z16) {
                this.f249697n = true;
            }
        }
        if (contentValues.containsKey("delayAppearTime")) {
            this.field_delayAppearTime = contentValues.getAsFloat("delayAppearTime").floatValue();
            if (z16) {
                this.f249698o = true;
            }
        }
        if (contentValues.containsKey("autoDisappearTime")) {
            this.field_autoDisappearTime = contentValues.getAsFloat("autoDisappearTime").floatValue();
            if (z16) {
                this.f249699p = true;
            }
        }
        if (contentValues.containsKey("feedMediaTypes")) {
            this.field_feedMediaTypes = contentValues.getAsLong("feedMediaTypes").longValue();
            if (z16) {
                this.f249700q = true;
            }
        }
        if (contentValues.containsKey("isFromJumper")) {
            this.field_isFromJumper = contentValues.getAsInteger("isFromJumper").intValue() != 0;
            if (z16) {
                this.f249701r = true;
            }
        }
        if (contentValues.containsKey("bindFeedId")) {
            this.field_bindFeedId = contentValues.getAsLong("bindFeedId").longValue();
            if (z16) {
                this.f249702s = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
