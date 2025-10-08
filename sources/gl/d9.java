package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public class d9 extends ht4.f0 {

    /* renamed from: i */
    public static final lt4.i0 f248974i;

    /* renamed from: m */
    public static final String[] f248975m;

    /* renamed from: n */
    public static final int f248976n;

    /* renamed from: o */
    public static final int f248977o;

    /* renamed from: p */
    public static final int f248978p;

    /* renamed from: q */
    public static final int f248979q;

    /* renamed from: r */
    public static final int f248980r;

    /* renamed from: s */
    public static final int f248981s;

    /* renamed from: t */
    public static final ht4.e0 f248982t;

    /* renamed from: u */
    public static final kt4.e f248983u;
    public String field_biz;
    public String field_ret;
    public long field_save_time;
    public float field_score;
    public String field_uid;

    /* renamed from: d */
    public boolean f248984d = true;

    /* renamed from: e */
    public boolean f248985e = true;

    /* renamed from: f */
    public boolean f248986f = true;

    /* renamed from: g */
    public boolean f248987g = true;

    /* renamed from: h */
    public boolean f248988h = true;

    static {
        lt4.i0 i0Var = new lt4.i0("PredictResultCache");
        f248974i = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f248975m = new String[0];
        f248976n = 97555;
        f248977o = 115792;
        f248978p = 112801;
        f248979q = 184135759;
        f248980r = 109264530;
        f248981s = 108705909;
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[5];
        String[] strArr = new String[6];
        e0Var.f264827c = strArr;
        strArr[0] = "biz";
        e0Var.f264828d.put("biz", "TEXT");
        e0Var.f264827c[1] = "uid";
        e0Var.f264828d.put("uid", "TEXT");
        e0Var.f264827c[2] = "ret";
        e0Var.f264828d.put("ret", "TEXT");
        e0Var.f264827c[3] = "save_time";
        e0Var.f264828d.put("save_time", "LONG");
        e0Var.f264827c[4] = oa.b.SCORE;
        e0Var.f264828d.put(oa.b.SCORE, "FLOAT");
        e0Var.f264827c[5] = "rowid";
        e0Var.f264829e = " biz TEXT,  uid TEXT,  ret TEXT,  save_time LONG,  score FLOAT";
        if (e0Var.f264826b == null) {
            e0Var.f264826b = "rowid";
        }
        f248982t = e0Var;
        f248983u = new kt4.e();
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
            if (f248976n == iHashCode) {
                try {
                    this.field_biz = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BasePredictResultCache", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248977o == iHashCode) {
                try {
                    this.field_uid = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BasePredictResultCache", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248978p == iHashCode) {
                try {
                    this.field_ret = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BasePredictResultCache", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248979q == iHashCode) {
                try {
                    this.field_save_time = cursor.getLong(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BasePredictResultCache", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248980r == iHashCode) {
                try {
                    this.field_score = cursor.getFloat(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BasePredictResultCache", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248981s == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f248984d) {
            contentValues.put("biz", this.field_biz);
        }
        if (this.f248985e) {
            contentValues.put("uid", this.field_uid);
        }
        if (this.f248986f) {
            contentValues.put("ret", this.field_ret);
        }
        if (this.f248987g) {
            contentValues.put("save_time", Long.valueOf(this.field_save_time));
        }
        if (this.f248988h) {
            contentValues.put(oa.b.SCORE, Float.valueOf(this.field_score));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BasePredictResultCache", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS PredictResultCache ( ");
        ht4.e0 e0Var = f248982t;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f248975m) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BasePredictResultCache", "createTableSql %s", str2);
            i0Var.i("PredictResultCache", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "PredictResultCache", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BasePredictResultCache", "updateTableSql %s", str3);
            i0Var.i("PredictResultCache", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BasePredictResultCache", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f248982t;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f248983u;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f248974i;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f248974i.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("biz")) {
            this.field_biz = contentValues.getAsString("biz");
            if (z16) {
                this.f248984d = true;
            }
        }
        if (contentValues.containsKey("uid")) {
            this.field_uid = contentValues.getAsString("uid");
            if (z16) {
                this.f248985e = true;
            }
        }
        if (contentValues.containsKey("ret")) {
            this.field_ret = contentValues.getAsString("ret");
            if (z16) {
                this.f248986f = true;
            }
        }
        if (contentValues.containsKey("save_time")) {
            this.field_save_time = contentValues.getAsLong("save_time").longValue();
            if (z16) {
                this.f248987g = true;
            }
        }
        if (contentValues.containsKey(oa.b.SCORE)) {
            this.field_score = contentValues.getAsFloat(oa.b.SCORE).floatValue();
            if (z16) {
                this.f248988h = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
