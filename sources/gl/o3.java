package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public class o3 extends ht4.f0 {

    /* renamed from: m */
    public static final lt4.i0 f251434m;

    /* renamed from: n */
    public static final String[] f251435n;

    /* renamed from: o */
    public static final int f251436o;

    /* renamed from: p */
    public static final int f251437p;

    /* renamed from: q */
    public static final int f251438q;

    /* renamed from: r */
    public static final int f251439r;

    /* renamed from: s */
    public static final int f251440s;

    /* renamed from: t */
    public static final int f251441t;

    /* renamed from: u */
    public static final int f251442u;

    /* renamed from: v */
    public static final ht4.e0 f251443v;

    /* renamed from: w */
    public static final kt4.e f251444w;
    public String field_feature_str;
    public int field_label;
    public String field_model;
    public String field_sample_uid;
    public int field_tag;
    public long field_time;

    /* renamed from: d */
    public boolean f251445d = true;

    /* renamed from: e */
    public boolean f251446e = true;

    /* renamed from: f */
    public boolean f251447f = true;

    /* renamed from: g */
    public boolean f251448g = true;

    /* renamed from: h */
    public boolean f251449h = true;

    /* renamed from: i */
    public boolean f251450i = true;

    static {
        lt4.i0 i0Var = new lt4.i0("FewShotLearning");
        f251434m = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f251435n = new String[0];
        f251436o = 3560141;
        f251437p = 104069929;
        f251438q = 143492155;
        f251439r = -376636056;
        f251440s = 102727412;
        f251441t = 114586;
        f251442u = 108705909;
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[6];
        String[] strArr = new String[7];
        e0Var.f264827c = strArr;
        strArr[0] = "time";
        e0Var.f264828d.put("time", "LONG");
        e0Var.f264827c[1] = "model";
        e0Var.f264828d.put("model", "TEXT");
        e0Var.f264827c[2] = "sample_uid";
        e0Var.f264828d.put("sample_uid", "TEXT");
        e0Var.f264827c[3] = "feature_str";
        e0Var.f264828d.put("feature_str", "TEXT");
        e0Var.f264827c[4] = "label";
        e0Var.f264828d.put("label", "INTEGER");
        e0Var.f264827c[5] = "tag";
        e0Var.f264828d.put("tag", "INTEGER");
        e0Var.f264827c[6] = "rowid";
        e0Var.f264829e = " time LONG,  model TEXT,  sample_uid TEXT,  feature_str TEXT,  label INTEGER,  tag INTEGER";
        if (e0Var.f264826b == null) {
            e0Var.f264826b = "rowid";
        }
        f251443v = e0Var;
        f251444w = new kt4.e();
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
            if (f251436o == iHashCode) {
                try {
                    this.field_time = cursor.getLong(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFewShotLearning", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251437p == iHashCode) {
                try {
                    this.field_model = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFewShotLearning", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251438q == iHashCode) {
                try {
                    this.field_sample_uid = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFewShotLearning", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251439r == iHashCode) {
                try {
                    this.field_feature_str = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFewShotLearning", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251440s == iHashCode) {
                try {
                    this.field_label = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFewShotLearning", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251441t == iHashCode) {
                try {
                    this.field_tag = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFewShotLearning", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251442u == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f251445d) {
            contentValues.put("time", Long.valueOf(this.field_time));
        }
        if (this.f251446e) {
            contentValues.put("model", this.field_model);
        }
        if (this.f251447f) {
            contentValues.put("sample_uid", this.field_sample_uid);
        }
        if (this.f251448g) {
            contentValues.put("feature_str", this.field_feature_str);
        }
        if (this.f251449h) {
            contentValues.put("label", Integer.valueOf(this.field_label));
        }
        if (this.f251450i) {
            contentValues.put("tag", Integer.valueOf(this.field_tag));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFewShotLearning", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS FewShotLearning ( ");
        ht4.e0 e0Var = f251443v;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f251435n) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFewShotLearning", "createTableSql %s", str2);
            i0Var.i("FewShotLearning", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "FewShotLearning", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFewShotLearning", "updateTableSql %s", str3);
            i0Var.i("FewShotLearning", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFewShotLearning", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f251443v;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f251444w;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f251434m;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f251434m.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("time")) {
            this.field_time = contentValues.getAsLong("time").longValue();
            if (z16) {
                this.f251445d = true;
            }
        }
        if (contentValues.containsKey("model")) {
            this.field_model = contentValues.getAsString("model");
            if (z16) {
                this.f251446e = true;
            }
        }
        if (contentValues.containsKey("sample_uid")) {
            this.field_sample_uid = contentValues.getAsString("sample_uid");
            if (z16) {
                this.f251447f = true;
            }
        }
        if (contentValues.containsKey("feature_str")) {
            this.field_feature_str = contentValues.getAsString("feature_str");
            if (z16) {
                this.f251448g = true;
            }
        }
        if (contentValues.containsKey("label")) {
            this.field_label = contentValues.getAsInteger("label").intValue();
            if (z16) {
                this.f251449h = true;
            }
        }
        if (contentValues.containsKey("tag")) {
            this.field_tag = contentValues.getAsInteger("tag").intValue();
            if (z16) {
                this.f251450i = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
