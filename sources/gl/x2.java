package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class x2 extends ht4.f0 {

    /* renamed from: f, reason: collision with root package name */
    public static final lt4.i0 f253475f;

    /* renamed from: g, reason: collision with root package name */
    public static final String[] f253476g;

    /* renamed from: h, reason: collision with root package name */
    public static final int f253477h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f253478i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f253479m;

    /* renamed from: n, reason: collision with root package name */
    public static final ht4.e0 f253480n;

    /* renamed from: o, reason: collision with root package name */
    public static final kt4.e f253481o;

    /* renamed from: d, reason: collision with root package name */
    public boolean f253482d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f253483e = true;
    public byte[] field_content;
    public String field_productID;

    static {
        lt4.i0 i0Var = new lt4.i0("EmotionRewardInfo");
        f253475f = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f253476g = new String[0];
        f253477h = -1051830710;
        f253478i = 951530617;
        f253479m = 108705909;
        f253480n = initAutoDBInfo(x2.class);
        f253481o = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[2];
        String[] strArr = new String[3];
        e0Var.f264827c = strArr;
        strArr[0] = "productID";
        e0Var.f264828d.put("productID", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "productID";
        e0Var.f264827c[1] = "content";
        e0Var.f264828d.put("content", "BLOB default '' ");
        e0Var.f264827c[2] = "rowid";
        e0Var.f264829e = " productID TEXT PRIMARY KEY ,  content BLOB default '' ";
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
            if (f253477h == iHashCode) {
                try {
                    this.field_productID = cursor.getString(i16);
                    this.f253482d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmotionRewardInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253478i == iHashCode) {
                try {
                    this.field_content = cursor.getBlob(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmotionRewardInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253479m == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f253482d) {
            contentValues.put("productID", this.field_productID);
        }
        if (this.f253483e) {
            contentValues.put("content", this.field_content);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseEmotionRewardInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS EmotionRewardInfo ( ");
        ht4.e0 e0Var = f253480n;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f253476g) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseEmotionRewardInfo", "createTableSql %s", str2);
            i0Var.i("EmotionRewardInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "EmotionRewardInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseEmotionRewardInfo", "updateTableSql %s", str3);
            i0Var.i("EmotionRewardInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseEmotionRewardInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f253480n;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f253481o;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_productID;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f253475f;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f253475f.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("productID")) {
            this.field_productID = contentValues.getAsString("productID");
            if (z16) {
                this.f253482d = true;
            }
        }
        if (contentValues.containsKey("content")) {
            this.field_content = contentValues.getAsByteArray("content");
            if (z16) {
                this.f253483e = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
