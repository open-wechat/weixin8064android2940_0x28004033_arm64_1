package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class o2 extends ht4.f0 {

    /* renamed from: g */
    public static final lt4.i0 f251423g;

    /* renamed from: h */
    public static final String[] f251424h;

    /* renamed from: i */
    public static final int f251425i;

    /* renamed from: m */
    public static final int f251426m;

    /* renamed from: n */
    public static final int f251427n;

    /* renamed from: o */
    public static final int f251428o;

    /* renamed from: p */
    public static final ht4.e0 f251429p;

    /* renamed from: q */
    public static final kt4.e f251430q;

    /* renamed from: d */
    public boolean f251431d = true;

    /* renamed from: e */
    public boolean f251432e = true;

    /* renamed from: f */
    public boolean f251433f = true;
    public int field_designerUin;
    public String field_productId;
    public int field_syncTime;

    static {
        lt4.i0 i0Var = new lt4.i0("EmojiDesignerProduct");
        f251423g = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f251424h = new String[0];
        f251425i = -897316497;
        f251426m = -1051830678;
        f251427n = 1816730632;
        f251428o = 108705909;
        f251429p = initAutoDBInfo(o2.class);
        f251430q = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[3];
        String[] strArr = new String[4];
        e0Var.f264827c = strArr;
        strArr[0] = "designerUin";
        e0Var.f264828d.put("designerUin", "INTEGER");
        e0Var.f264827c[1] = "productId";
        e0Var.f264828d.put("productId", "TEXT");
        e0Var.f264827c[2] = "syncTime";
        e0Var.f264828d.put("syncTime", "INTEGER");
        e0Var.f264827c[3] = "rowid";
        e0Var.f264829e = " designerUin INTEGER,  productId TEXT,  syncTime INTEGER";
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
            if (f251425i == iHashCode) {
                try {
                    this.field_designerUin = cursor.getInt(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiDesignerProduct", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251426m == iHashCode) {
                try {
                    this.field_productId = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiDesignerProduct", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251427n == iHashCode) {
                try {
                    this.field_syncTime = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiDesignerProduct", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251428o == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f251431d) {
            contentValues.put("designerUin", Integer.valueOf(this.field_designerUin));
        }
        if (this.f251432e) {
            contentValues.put("productId", this.field_productId);
        }
        if (this.f251433f) {
            contentValues.put("syncTime", Integer.valueOf(this.field_syncTime));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseEmojiDesignerProduct", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS EmojiDesignerProduct ( ");
        ht4.e0 e0Var = f251429p;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f251424h) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseEmojiDesignerProduct", "createTableSql %s", str2);
            i0Var.i("EmojiDesignerProduct", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "EmojiDesignerProduct", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseEmojiDesignerProduct", "updateTableSql %s", str3);
            i0Var.i("EmojiDesignerProduct", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseEmojiDesignerProduct", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f251429p;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f251430q;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f251423g;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f251423g.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("designerUin")) {
            this.field_designerUin = contentValues.getAsInteger("designerUin").intValue();
            if (z16) {
                this.f251431d = true;
            }
        }
        if (contentValues.containsKey("productId")) {
            this.field_productId = contentValues.getAsString("productId");
            if (z16) {
                this.f251432e = true;
            }
        }
        if (contentValues.containsKey("syncTime")) {
            this.field_syncTime = contentValues.getAsInteger("syncTime").intValue();
            if (z16) {
                this.f251433f = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
