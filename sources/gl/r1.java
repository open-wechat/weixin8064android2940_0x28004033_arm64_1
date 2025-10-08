package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class r1 extends ht4.f0 {

    /* renamed from: h, reason: collision with root package name */
    public static final lt4.i0 f252138h;

    /* renamed from: i, reason: collision with root package name */
    public static final String[] f252139i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f252140m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f252141n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f252142o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f252143p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f252144q;

    /* renamed from: r, reason: collision with root package name */
    public static final ht4.e0 f252145r;

    /* renamed from: s, reason: collision with root package name */
    public static final kt4.e f252146s;
    public String field_card_id;
    public String field_code;
    public String field_code_id;
    public int field_status;

    /* renamed from: d, reason: collision with root package name */
    public boolean f252147d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f252148e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f252149f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f252150g = true;

    static {
        lt4.i0 i0Var = new lt4.i0("CardQrCodeDataInfo");
        f252138h = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f252139i = new String[]{"CREATE INDEX IF NOT EXISTS CardQrCodeDataInfo_card_id_index ON CardQrCodeDataInfo(card_id)"};
        f252140m = 941842605;
        f252141n = 553933994;
        f252142o = 3059181;
        f252143p = -892481550;
        f252144q = 108705909;
        f252145r = initAutoDBInfo(r1.class);
        f252146s = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[4];
        String[] strArr = new String[5];
        e0Var.f264827c = strArr;
        strArr[0] = "code_id";
        e0Var.f264828d.put("code_id", "TEXT");
        e0Var.f264827c[1] = "card_id";
        e0Var.f264828d.put("card_id", "TEXT");
        e0Var.f264827c[2] = "code";
        e0Var.f264828d.put("code", "TEXT");
        e0Var.f264827c[3] = "status";
        e0Var.f264828d.put("status", "INTEGER");
        e0Var.f264827c[4] = "rowid";
        e0Var.f264829e = " code_id TEXT,  card_id TEXT,  code TEXT,  status INTEGER";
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
            if (f252140m == iHashCode) {
                try {
                    this.field_code_id = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCardQrCodeDataInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252141n == iHashCode) {
                try {
                    this.field_card_id = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCardQrCodeDataInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252142o == iHashCode) {
                try {
                    this.field_code = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCardQrCodeDataInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252143p == iHashCode) {
                try {
                    this.field_status = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCardQrCodeDataInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252144q == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f252147d) {
            contentValues.put("code_id", this.field_code_id);
        }
        if (this.f252148e) {
            contentValues.put("card_id", this.field_card_id);
        }
        if (this.f252149f) {
            contentValues.put("code", this.field_code);
        }
        if (this.f252150g) {
            contentValues.put("status", Integer.valueOf(this.field_status));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseCardQrCodeDataInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS CardQrCodeDataInfo ( ");
        ht4.e0 e0Var = f252145r;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f252139i) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseCardQrCodeDataInfo", "createTableSql %s", str2);
            i0Var.i("CardQrCodeDataInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "CardQrCodeDataInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseCardQrCodeDataInfo", "updateTableSql %s", str3);
            i0Var.i("CardQrCodeDataInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseCardQrCodeDataInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f252145r;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f252146s;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f252138h;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f252138h.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("code_id")) {
            this.field_code_id = contentValues.getAsString("code_id");
            if (z16) {
                this.f252147d = true;
            }
        }
        if (contentValues.containsKey("card_id")) {
            this.field_card_id = contentValues.getAsString("card_id");
            if (z16) {
                this.f252148e = true;
            }
        }
        if (contentValues.containsKey("code")) {
            this.field_code = contentValues.getAsString("code");
            if (z16) {
                this.f252149f = true;
            }
        }
        if (contentValues.containsKey("status")) {
            this.field_status = contentValues.getAsInteger("status").intValue();
            if (z16) {
                this.f252150g = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
