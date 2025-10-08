package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class q1 extends ht4.f0 {

    /* renamed from: n, reason: collision with root package name */
    public static final lt4.i0 f251920n;

    /* renamed from: o, reason: collision with root package name */
    public static final String[] f251921o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f251922p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f251923q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f251924r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f251925s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f251926t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f251927u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f251928v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f251929w;

    /* renamed from: x, reason: collision with root package name */
    public static final ht4.e0 f251930x;

    /* renamed from: y, reason: collision with root package name */
    public static final kt4.e f251931y;
    public String field_card_id;
    public int field_expire_time_interval;
    public long field_fetch_time;
    public int field_lower_bound;
    public boolean field_need_insert_show_timestamp;
    public int field_show_expire_interval;
    public String field_show_timestamp_encrypt_key;

    /* renamed from: d, reason: collision with root package name */
    public boolean f251932d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f251933e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f251934f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f251935g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f251936h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f251937i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f251938m = true;

    static {
        lt4.i0 i0Var = new lt4.i0("CardQrCodeConfi");
        f251920n = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f251921o = new String[0];
        f251922p = 553933994;
        f251923q = -634010944;
        f251924r = -162366031;
        f251925s = -22811622;
        f251926t = -1056667945;
        f251927u = -1255079261;
        f251928v = 305998130;
        f251929w = 108705909;
        f251930x = initAutoDBInfo(q1.class);
        f251931y = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[7];
        String[] strArr = new String[8];
        e0Var.f264827c = strArr;
        strArr[0] = "card_id";
        e0Var.f264828d.put("card_id", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "card_id";
        e0Var.f264827c[1] = "lower_bound";
        e0Var.f264828d.put("lower_bound", "INTEGER");
        e0Var.f264827c[2] = "need_insert_show_timestamp";
        e0Var.f264828d.put("need_insert_show_timestamp", "INTEGER default 'false' ");
        e0Var.f264827c[3] = "show_timestamp_encrypt_key";
        e0Var.f264828d.put("show_timestamp_encrypt_key", "TEXT");
        e0Var.f264827c[4] = "expire_time_interval";
        e0Var.f264828d.put("expire_time_interval", "INTEGER");
        e0Var.f264827c[5] = "show_expire_interval";
        e0Var.f264828d.put("show_expire_interval", "INTEGER");
        e0Var.f264827c[6] = "fetch_time";
        e0Var.f264828d.put("fetch_time", "LONG");
        e0Var.f264827c[7] = "rowid";
        e0Var.f264829e = " card_id TEXT PRIMARY KEY ,  lower_bound INTEGER,  need_insert_show_timestamp INTEGER default 'false' ,  show_timestamp_encrypt_key TEXT,  expire_time_interval INTEGER,  show_expire_interval INTEGER,  fetch_time LONG";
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
            if (f251922p == iHashCode) {
                try {
                    this.field_card_id = cursor.getString(i16);
                    this.f251932d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCardQrCodeConfi", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251923q == iHashCode) {
                try {
                    this.field_lower_bound = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCardQrCodeConfi", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251924r == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_need_insert_show_timestamp = z16;
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCardQrCodeConfi", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251925s == iHashCode) {
                try {
                    this.field_show_timestamp_encrypt_key = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCardQrCodeConfi", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251926t == iHashCode) {
                try {
                    this.field_expire_time_interval = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCardQrCodeConfi", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251927u == iHashCode) {
                try {
                    this.field_show_expire_interval = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCardQrCodeConfi", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251928v == iHashCode) {
                try {
                    this.field_fetch_time = cursor.getLong(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCardQrCodeConfi", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251929w == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f251932d) {
            contentValues.put("card_id", this.field_card_id);
        }
        if (this.f251933e) {
            contentValues.put("lower_bound", Integer.valueOf(this.field_lower_bound));
        }
        if (this.f251934f) {
            if (this.field_need_insert_show_timestamp) {
                contentValues.put("need_insert_show_timestamp", (Integer) 1);
            } else {
                contentValues.put("need_insert_show_timestamp", (Integer) 0);
            }
        }
        if (this.f251935g) {
            contentValues.put("show_timestamp_encrypt_key", this.field_show_timestamp_encrypt_key);
        }
        if (this.f251936h) {
            contentValues.put("expire_time_interval", Integer.valueOf(this.field_expire_time_interval));
        }
        if (this.f251937i) {
            contentValues.put("show_expire_interval", Integer.valueOf(this.field_show_expire_interval));
        }
        if (this.f251938m) {
            contentValues.put("fetch_time", Long.valueOf(this.field_fetch_time));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseCardQrCodeConfi", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS CardQrCodeConfi ( ");
        ht4.e0 e0Var = f251930x;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f251921o) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseCardQrCodeConfi", "createTableSql %s", str2);
            i0Var.i("CardQrCodeConfi", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "CardQrCodeConfi", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseCardQrCodeConfi", "updateTableSql %s", str3);
            i0Var.i("CardQrCodeConfi", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseCardQrCodeConfi", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f251930x;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f251931y;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_card_id;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f251920n;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f251920n.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("card_id")) {
            this.field_card_id = contentValues.getAsString("card_id");
            if (z16) {
                this.f251932d = true;
            }
        }
        if (contentValues.containsKey("lower_bound")) {
            this.field_lower_bound = contentValues.getAsInteger("lower_bound").intValue();
            if (z16) {
                this.f251933e = true;
            }
        }
        if (contentValues.containsKey("need_insert_show_timestamp")) {
            this.field_need_insert_show_timestamp = contentValues.getAsInteger("need_insert_show_timestamp").intValue() != 0;
            if (z16) {
                this.f251934f = true;
            }
        }
        if (contentValues.containsKey("show_timestamp_encrypt_key")) {
            this.field_show_timestamp_encrypt_key = contentValues.getAsString("show_timestamp_encrypt_key");
            if (z16) {
                this.f251935g = true;
            }
        }
        if (contentValues.containsKey("expire_time_interval")) {
            this.field_expire_time_interval = contentValues.getAsInteger("expire_time_interval").intValue();
            if (z16) {
                this.f251936h = true;
            }
        }
        if (contentValues.containsKey("show_expire_interval")) {
            this.field_show_expire_interval = contentValues.getAsInteger("show_expire_interval").intValue();
            if (z16) {
                this.f251937i = true;
            }
        }
        if (contentValues.containsKey("fetch_time")) {
            this.field_fetch_time = contentValues.getAsLong("fetch_time").longValue();
            if (z16) {
                this.f251938m = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
