package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class z9 extends ht4.f0 {

    /* renamed from: i, reason: collision with root package name */
    public static final lt4.i0 f254034i;

    /* renamed from: m, reason: collision with root package name */
    public static final String[] f254035m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f254036n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f254037o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f254038p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f254039q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f254040r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f254041s;

    /* renamed from: t, reason: collision with root package name */
    public static final ht4.e0 f254042t;

    /* renamed from: u, reason: collision with root package name */
    public static final kt4.e f254043u;
    public String field_card_id;
    public int field_retryCount;
    public long field_seq;
    public int field_state_flag;
    public long field_update_time;

    /* renamed from: d, reason: collision with root package name */
    public boolean f254044d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f254045e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f254046f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f254047g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f254048h = true;

    static {
        lt4.i0 i0Var = new lt4.i0("ShareCardSyncItemInfo");
        f254034i = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f254035m = new String[0];
        f254036n = 553933994;
        f254037o = -227989926;
        f254038p = -573446013;
        f254039q = 113759;
        f254040r = -1163811001;
        f254041s = 108705909;
        f254042t = initAutoDBInfo(z9.class);
        f254043u = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[5];
        String[] strArr = new String[6];
        e0Var.f264827c = strArr;
        strArr[0] = "card_id";
        e0Var.f264828d.put("card_id", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "card_id";
        e0Var.f264827c[1] = "state_flag";
        e0Var.f264828d.put("state_flag", "INTEGER");
        e0Var.f264827c[2] = "update_time";
        e0Var.f264828d.put("update_time", "LONG");
        e0Var.f264827c[3] = TPReportKeys.Common.COMMON_SEQ;
        e0Var.f264828d.put(TPReportKeys.Common.COMMON_SEQ, "LONG");
        e0Var.f264827c[4] = "retryCount";
        e0Var.f264828d.put("retryCount", "INTEGER");
        e0Var.f264827c[5] = "rowid";
        e0Var.f264829e = " card_id TEXT PRIMARY KEY ,  state_flag INTEGER,  update_time LONG,  seq LONG,  retryCount INTEGER";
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
            if (f254036n == iHashCode) {
                try {
                    this.field_card_id = cursor.getString(i16);
                    this.f254044d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShareCardSyncItemInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f254037o == iHashCode) {
                try {
                    this.field_state_flag = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShareCardSyncItemInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f254038p == iHashCode) {
                try {
                    this.field_update_time = cursor.getLong(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShareCardSyncItemInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f254039q == iHashCode) {
                try {
                    this.field_seq = cursor.getLong(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShareCardSyncItemInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f254040r == iHashCode) {
                try {
                    this.field_retryCount = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShareCardSyncItemInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f254041s == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f254044d) {
            contentValues.put("card_id", this.field_card_id);
        }
        if (this.f254045e) {
            contentValues.put("state_flag", Integer.valueOf(this.field_state_flag));
        }
        if (this.f254046f) {
            contentValues.put("update_time", Long.valueOf(this.field_update_time));
        }
        if (this.f254047g) {
            contentValues.put(TPReportKeys.Common.COMMON_SEQ, Long.valueOf(this.field_seq));
        }
        if (this.f254048h) {
            contentValues.put("retryCount", Integer.valueOf(this.field_retryCount));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseShareCardSyncItemInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS ShareCardSyncItemInfo ( ");
        ht4.e0 e0Var = f254042t;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f254035m) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseShareCardSyncItemInfo", "createTableSql %s", str2);
            i0Var.i("ShareCardSyncItemInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "ShareCardSyncItemInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseShareCardSyncItemInfo", "updateTableSql %s", str3);
            i0Var.i("ShareCardSyncItemInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseShareCardSyncItemInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f254042t;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f254043u;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_card_id;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f254034i;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f254034i.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("card_id")) {
            this.field_card_id = contentValues.getAsString("card_id");
            if (z16) {
                this.f254044d = true;
            }
        }
        if (contentValues.containsKey("state_flag")) {
            this.field_state_flag = contentValues.getAsInteger("state_flag").intValue();
            if (z16) {
                this.f254045e = true;
            }
        }
        if (contentValues.containsKey("update_time")) {
            this.field_update_time = contentValues.getAsLong("update_time").longValue();
            if (z16) {
                this.f254046f = true;
            }
        }
        if (contentValues.containsKey(TPReportKeys.Common.COMMON_SEQ)) {
            this.field_seq = contentValues.getAsLong(TPReportKeys.Common.COMMON_SEQ).longValue();
            if (z16) {
                this.f254047g = true;
            }
        }
        if (contentValues.containsKey("retryCount")) {
            this.field_retryCount = contentValues.getAsInteger("retryCount").intValue();
            if (z16) {
                this.f254048h = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
