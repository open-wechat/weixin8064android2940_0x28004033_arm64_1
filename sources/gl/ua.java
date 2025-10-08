package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ua extends ht4.f0 {

    /* renamed from: m, reason: collision with root package name */
    public static final lt4.i0 f252937m;

    /* renamed from: n, reason: collision with root package name */
    public static final String[] f252938n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f252939o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f252940p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f252941q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f252942r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f252943s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f252944t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f252945u;

    /* renamed from: v, reason: collision with root package name */
    public static final ht4.e0 f252946v;

    /* renamed from: w, reason: collision with root package name */
    public static final kt4.e f252947w;
    public int field_available;
    public byte[] field_baseItemData;
    public int field_mixFlag;
    public int field_mixRetryTime;
    public int field_storyLocalId;
    public long field_timeStamp;

    /* renamed from: d, reason: collision with root package name */
    public boolean f252948d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f252949e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f252950f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f252951g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f252952h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f252953i = true;

    static {
        lt4.i0 i0Var = new lt4.i0("StoryEditorInfo");
        f252937m = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f252938n = new String[0];
        f252939o = -492230834;
        f252940p = 25573622;
        f252941q = 1871858481;
        f252942r = 1072729064;
        f252943s = 374093465;
        f252944t = -733902135;
        f252945u = 108705909;
        f252946v = initAutoDBInfo(ua.class);
        f252947w = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[6];
        String[] strArr = new String[7];
        e0Var.f264827c = strArr;
        strArr[0] = "baseItemData";
        e0Var.f264828d.put("baseItemData", "BLOB");
        e0Var.f264827c[1] = "timeStamp";
        e0Var.f264828d.put("timeStamp", "LONG");
        e0Var.f264827c[2] = "storyLocalId";
        e0Var.f264828d.put("storyLocalId", "INTEGER");
        e0Var.f264827c[3] = "mixFlag";
        e0Var.f264828d.put("mixFlag", "INTEGER");
        e0Var.f264827c[4] = "mixRetryTime";
        e0Var.f264828d.put("mixRetryTime", "INTEGER");
        e0Var.f264827c[5] = "available";
        e0Var.f264828d.put("available", "INTEGER");
        e0Var.f264827c[6] = "rowid";
        e0Var.f264829e = " baseItemData BLOB,  timeStamp LONG,  storyLocalId INTEGER,  mixFlag INTEGER,  mixRetryTime INTEGER,  available INTEGER";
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
            if (f252939o == iHashCode) {
                try {
                    this.field_baseItemData = cursor.getBlob(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStoryEditorInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252940p == iHashCode) {
                try {
                    this.field_timeStamp = cursor.getLong(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStoryEditorInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252941q == iHashCode) {
                try {
                    this.field_storyLocalId = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStoryEditorInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252942r == iHashCode) {
                try {
                    this.field_mixFlag = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStoryEditorInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252943s == iHashCode) {
                try {
                    this.field_mixRetryTime = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStoryEditorInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252944t == iHashCode) {
                try {
                    this.field_available = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStoryEditorInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252945u == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f252948d) {
            contentValues.put("baseItemData", this.field_baseItemData);
        }
        if (this.f252949e) {
            contentValues.put("timeStamp", Long.valueOf(this.field_timeStamp));
        }
        if (this.f252950f) {
            contentValues.put("storyLocalId", Integer.valueOf(this.field_storyLocalId));
        }
        if (this.f252951g) {
            contentValues.put("mixFlag", Integer.valueOf(this.field_mixFlag));
        }
        if (this.f252952h) {
            contentValues.put("mixRetryTime", Integer.valueOf(this.field_mixRetryTime));
        }
        if (this.f252953i) {
            contentValues.put("available", Integer.valueOf(this.field_available));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseStoryEditorInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS StoryEditorInfo ( ");
        ht4.e0 e0Var = f252946v;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f252938n) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseStoryEditorInfo", "createTableSql %s", str2);
            i0Var.i("StoryEditorInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "StoryEditorInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseStoryEditorInfo", "updateTableSql %s", str3);
            i0Var.i("StoryEditorInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseStoryEditorInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f252946v;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f252947w;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f252937m;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f252937m.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("baseItemData")) {
            this.field_baseItemData = contentValues.getAsByteArray("baseItemData");
            if (z16) {
                this.f252948d = true;
            }
        }
        if (contentValues.containsKey("timeStamp")) {
            this.field_timeStamp = contentValues.getAsLong("timeStamp").longValue();
            if (z16) {
                this.f252949e = true;
            }
        }
        if (contentValues.containsKey("storyLocalId")) {
            this.field_storyLocalId = contentValues.getAsInteger("storyLocalId").intValue();
            if (z16) {
                this.f252950f = true;
            }
        }
        if (contentValues.containsKey("mixFlag")) {
            this.field_mixFlag = contentValues.getAsInteger("mixFlag").intValue();
            if (z16) {
                this.f252951g = true;
            }
        }
        if (contentValues.containsKey("mixRetryTime")) {
            this.field_mixRetryTime = contentValues.getAsInteger("mixRetryTime").intValue();
            if (z16) {
                this.f252952h = true;
            }
        }
        if (contentValues.containsKey("available")) {
            this.field_available = contentValues.getAsInteger("available").intValue();
            if (z16) {
                this.f252953i = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
