package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class p9 extends ht4.f0 {

    /* renamed from: f, reason: collision with root package name */
    public static final lt4.i0 f251838f;

    /* renamed from: g, reason: collision with root package name */
    public static final String[] f251839g;

    /* renamed from: h, reason: collision with root package name */
    public static final int f251840h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f251841i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f251842m;

    /* renamed from: n, reason: collision with root package name */
    public static final ht4.e0 f251843n;

    /* renamed from: o, reason: collision with root package name */
    public static final kt4.e f251844o;

    /* renamed from: d, reason: collision with root package name */
    public boolean f251845d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f251846e = true;
    public int field_orderIndex;
    public String field_quickMsg;

    static {
        lt4.i0 i0Var = new lt4.i0("RtosQuickReplyInfo");
        f251838f = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f251839g = new String[0];
        f251840h = 735908388;
        f251841i = -1066424748;
        f251842m = 108705909;
        f251843n = initAutoDBInfo(p9.class);
        f251844o = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[2];
        String[] strArr = new String[3];
        e0Var.f264827c = strArr;
        strArr[0] = "orderIndex";
        e0Var.f264828d.put("orderIndex", "INTEGER");
        e0Var.f264827c[1] = "quickMsg";
        e0Var.f264828d.put("quickMsg", "TEXT");
        e0Var.f264827c[2] = "rowid";
        e0Var.f264829e = " orderIndex INTEGER,  quickMsg TEXT";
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
            if (f251840h == iHashCode) {
                try {
                    this.field_orderIndex = cursor.getInt(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseRtosQuickReplyInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251841i == iHashCode) {
                try {
                    this.field_quickMsg = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseRtosQuickReplyInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251842m == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f251845d) {
            contentValues.put("orderIndex", Integer.valueOf(this.field_orderIndex));
        }
        if (this.f251846e) {
            contentValues.put("quickMsg", this.field_quickMsg);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseRtosQuickReplyInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS RtosQuickReplyInfo ( ");
        ht4.e0 e0Var = f251843n;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f251839g) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseRtosQuickReplyInfo", "createTableSql %s", str2);
            i0Var.i("RtosQuickReplyInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "RtosQuickReplyInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseRtosQuickReplyInfo", "updateTableSql %s", str3);
            i0Var.i("RtosQuickReplyInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseRtosQuickReplyInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f251843n;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f251844o;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f251838f;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f251838f.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("orderIndex")) {
            this.field_orderIndex = contentValues.getAsInteger("orderIndex").intValue();
            if (z16) {
                this.f251845d = true;
            }
        }
        if (contentValues.containsKey("quickMsg")) {
            this.field_quickMsg = contentValues.getAsString("quickMsg");
            if (z16) {
                this.f251846e = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
