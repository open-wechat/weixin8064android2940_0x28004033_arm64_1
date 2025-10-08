package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.google.android.gms.dynamite.ProviderConstants;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public class p7 extends ht4.f0 {
    public static final int A;
    public static final ht4.e0 B;
    public static final kt4.e C;

    /* renamed from: p, reason: collision with root package name */
    public static final lt4.i0 f251799p;

    /* renamed from: q, reason: collision with root package name */
    public static final String[] f251800q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f251801r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f251802s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f251803t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f251804u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f251805v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f251806w;

    /* renamed from: x, reason: collision with root package name */
    public static final int f251807x;

    /* renamed from: y, reason: collision with root package name */
    public static final int f251808y;

    /* renamed from: z, reason: collision with root package name */
    public static final int f251809z;
    public String field_bubbleMd5;
    public String field_bubbledynamicMd5;
    public String field_bubblewidgetMd5;
    public String field_coverMd5;
    public String field_coverwidgetMd5;
    public String field_detailMd5;
    public String field_minilogoMd5;
    public int field_subtype;
    public int field_version;

    /* renamed from: d, reason: collision with root package name */
    public boolean f251810d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f251811e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f251812f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f251813g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f251814h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f251815i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f251816m = true;

    /* renamed from: n, reason: collision with root package name */
    public boolean f251817n = true;

    /* renamed from: o, reason: collision with root package name */
    public boolean f251818o = true;

    static {
        lt4.i0 i0Var = new lt4.i0("LuckyMoneyEnvelopeResource");
        f251799p = i0Var;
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
        f251800q = new String[0];
        f251801r = -1867567750;
        f251802s = 697998674;
        f251803t = 475457099;
        f251804u = -351786425;
        f251805v = -55795812;
        f251806w = -1973098643;
        f251807x = 351608024;
        f251808y = -123918962;
        f251809z = -1123522877;
        A = 108705909;
        B = initAutoDBInfo(p7.class);
        C = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[9];
        String[] strArr = new String[10];
        e0Var.f264827c = strArr;
        strArr[0] = "subtype";
        e0Var.f264828d.put("subtype", "INTEGER PRIMARY KEY ");
        e0Var.f264826b = "subtype";
        e0Var.f264827c[1] = "bubbleMd5";
        e0Var.f264828d.put("bubbleMd5", "TEXT");
        e0Var.f264827c[2] = "bubbledynamicMd5";
        e0Var.f264828d.put("bubbledynamicMd5", "TEXT");
        e0Var.f264827c[3] = "coverMd5";
        e0Var.f264828d.put("coverMd5", "TEXT");
        e0Var.f264827c[4] = "minilogoMd5";
        e0Var.f264828d.put("minilogoMd5", "TEXT");
        e0Var.f264827c[5] = "detailMd5";
        e0Var.f264828d.put("detailMd5", "TEXT");
        e0Var.f264827c[6] = ProviderConstants.API_COLNAME_FEATURE_VERSION;
        e0Var.f264828d.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, "INTEGER");
        e0Var.f264827c[7] = "bubblewidgetMd5";
        e0Var.f264828d.put("bubblewidgetMd5", "TEXT");
        e0Var.f264827c[8] = "coverwidgetMd5";
        e0Var.f264828d.put("coverwidgetMd5", "TEXT");
        e0Var.f264827c[9] = "rowid";
        e0Var.f264829e = " subtype INTEGER PRIMARY KEY ,  bubbleMd5 TEXT,  bubbledynamicMd5 TEXT,  coverMd5 TEXT,  minilogoMd5 TEXT,  detailMd5 TEXT,  version INTEGER,  bubblewidgetMd5 TEXT,  coverwidgetMd5 TEXT";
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
            if (f251801r == iHashCode) {
                try {
                    this.field_subtype = cursor.getInt(i16);
                    this.f251810d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLuckyMoneyEnvelopeResource", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251802s == iHashCode) {
                try {
                    this.field_bubbleMd5 = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLuckyMoneyEnvelopeResource", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251803t == iHashCode) {
                try {
                    this.field_bubbledynamicMd5 = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLuckyMoneyEnvelopeResource", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251804u == iHashCode) {
                try {
                    this.field_coverMd5 = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLuckyMoneyEnvelopeResource", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251805v == iHashCode) {
                try {
                    this.field_minilogoMd5 = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLuckyMoneyEnvelopeResource", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251806w == iHashCode) {
                try {
                    this.field_detailMd5 = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLuckyMoneyEnvelopeResource", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251807x == iHashCode) {
                try {
                    this.field_version = cursor.getInt(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLuckyMoneyEnvelopeResource", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251808y == iHashCode) {
                try {
                    this.field_bubblewidgetMd5 = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLuckyMoneyEnvelopeResource", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251809z == iHashCode) {
                try {
                    this.field_coverwidgetMd5 = cursor.getString(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLuckyMoneyEnvelopeResource", th14, "convertFrom %s", columnNames[i16]);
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
        if (this.f251810d) {
            contentValues.put("subtype", Integer.valueOf(this.field_subtype));
        }
        if (this.f251811e) {
            contentValues.put("bubbleMd5", this.field_bubbleMd5);
        }
        if (this.f251812f) {
            contentValues.put("bubbledynamicMd5", this.field_bubbledynamicMd5);
        }
        if (this.f251813g) {
            contentValues.put("coverMd5", this.field_coverMd5);
        }
        if (this.f251814h) {
            contentValues.put("minilogoMd5", this.field_minilogoMd5);
        }
        if (this.f251815i) {
            contentValues.put("detailMd5", this.field_detailMd5);
        }
        if (this.f251816m) {
            contentValues.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, Integer.valueOf(this.field_version));
        }
        if (this.f251817n) {
            contentValues.put("bubblewidgetMd5", this.field_bubblewidgetMd5);
        }
        if (this.f251818o) {
            contentValues.put("coverwidgetMd5", this.field_coverwidgetMd5);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseLuckyMoneyEnvelopeResource", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS LuckyMoneyEnvelopeResource ( ");
        ht4.e0 e0Var = B;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f251800q) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseLuckyMoneyEnvelopeResource", "createTableSql %s", str2);
            i0Var.i("LuckyMoneyEnvelopeResource", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "LuckyMoneyEnvelopeResource", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseLuckyMoneyEnvelopeResource", "updateTableSql %s", str3);
            i0Var.i("LuckyMoneyEnvelopeResource", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseLuckyMoneyEnvelopeResource", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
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
        return Integer.valueOf(this.field_subtype);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f251799p;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f251799p.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("subtype")) {
            this.field_subtype = contentValues.getAsInteger("subtype").intValue();
            if (z16) {
                this.f251810d = true;
            }
        }
        if (contentValues.containsKey("bubbleMd5")) {
            this.field_bubbleMd5 = contentValues.getAsString("bubbleMd5");
            if (z16) {
                this.f251811e = true;
            }
        }
        if (contentValues.containsKey("bubbledynamicMd5")) {
            this.field_bubbledynamicMd5 = contentValues.getAsString("bubbledynamicMd5");
            if (z16) {
                this.f251812f = true;
            }
        }
        if (contentValues.containsKey("coverMd5")) {
            this.field_coverMd5 = contentValues.getAsString("coverMd5");
            if (z16) {
                this.f251813g = true;
            }
        }
        if (contentValues.containsKey("minilogoMd5")) {
            this.field_minilogoMd5 = contentValues.getAsString("minilogoMd5");
            if (z16) {
                this.f251814h = true;
            }
        }
        if (contentValues.containsKey("detailMd5")) {
            this.field_detailMd5 = contentValues.getAsString("detailMd5");
            if (z16) {
                this.f251815i = true;
            }
        }
        if (contentValues.containsKey(ProviderConstants.API_COLNAME_FEATURE_VERSION)) {
            this.field_version = contentValues.getAsInteger(ProviderConstants.API_COLNAME_FEATURE_VERSION).intValue();
            if (z16) {
                this.f251816m = true;
            }
        }
        if (contentValues.containsKey("bubblewidgetMd5")) {
            this.field_bubblewidgetMd5 = contentValues.getAsString("bubblewidgetMd5");
            if (z16) {
                this.f251817n = true;
            }
        }
        if (contentValues.containsKey("coverwidgetMd5")) {
            this.field_coverwidgetMd5 = contentValues.getAsString("coverwidgetMd5");
            if (z16) {
                this.f251818o = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
