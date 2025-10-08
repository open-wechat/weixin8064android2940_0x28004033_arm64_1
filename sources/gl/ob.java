package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class ob extends ht4.f0 {
    public static final int A;
    public static final ht4.e0 B;
    public static final kt4.e C;

    /* renamed from: p, reason: collision with root package name */
    public static final lt4.i0 f251568p;

    /* renamed from: q, reason: collision with root package name */
    public static final String[] f251569q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f251570r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f251571s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f251572t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f251573u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f251574v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f251575w;

    /* renamed from: x, reason: collision with root package name */
    public static final int f251576x;

    /* renamed from: y, reason: collision with root package name */
    public static final int f251577y;

    /* renamed from: z, reason: collision with root package name */
    public static final int f251578z;
    public String field_bulletin_content;
    public String field_bulletin_scene;
    public String field_bulletin_url;
    public int field_is_show_notice;
    public String field_jump_url;
    public String field_left_icon;
    public String field_notice_id;
    public int field_type;
    public String field_wording;

    /* renamed from: d, reason: collision with root package name */
    public boolean f251579d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f251580e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f251581f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f251582g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f251583h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f251584i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f251585m = true;

    /* renamed from: n, reason: collision with root package name */
    public boolean f251586n = true;

    /* renamed from: o, reason: collision with root package name */
    public boolean f251587o = true;

    static {
        lt4.i0 i0Var = new lt4.i0("WalletBulletin");
        f251568p = i0Var;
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
        f251569q = new String[0];
        f251570r = 387619828;
        f251571s = -2122613279;
        f251572t = 1207108311;
        f251573u = -1155412283;
        f251574v = 1524956312;
        f251575w = 1741636017;
        f251576x = -254991906;
        f251577y = 1898728418;
        f251578z = 3575610;
        A = 108705909;
        B = initAutoDBInfo(ob.class);
        C = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[9];
        String[] strArr = new String[10];
        e0Var.f264827c = strArr;
        strArr[0] = "bulletin_scene";
        e0Var.f264828d.put("bulletin_scene", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "bulletin_scene";
        e0Var.f264827c[1] = "bulletin_content";
        e0Var.f264828d.put("bulletin_content", "TEXT");
        e0Var.f264827c[2] = "bulletin_url";
        e0Var.f264828d.put("bulletin_url", "TEXT");
        e0Var.f264827c[3] = "is_show_notice";
        e0Var.f264828d.put("is_show_notice", "INTEGER");
        e0Var.f264827c[4] = "wording";
        e0Var.f264828d.put("wording", "TEXT");
        e0Var.f264827c[5] = "left_icon";
        e0Var.f264828d.put("left_icon", "TEXT");
        e0Var.f264827c[6] = "jump_url";
        e0Var.f264828d.put("jump_url", "TEXT");
        e0Var.f264827c[7] = "notice_id";
        e0Var.f264828d.put("notice_id", "TEXT");
        e0Var.f264827c[8] = "type";
        e0Var.f264828d.put("type", "INTEGER default '1' ");
        e0Var.f264827c[9] = "rowid";
        e0Var.f264829e = " bulletin_scene TEXT PRIMARY KEY ,  bulletin_content TEXT,  bulletin_url TEXT,  is_show_notice INTEGER,  wording TEXT,  left_icon TEXT,  jump_url TEXT,  notice_id TEXT,  type INTEGER default '1' ";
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
            if (f251570r == iHashCode) {
                try {
                    this.field_bulletin_scene = cursor.getString(i16);
                    this.f251579d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBulletin", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251571s == iHashCode) {
                try {
                    this.field_bulletin_content = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBulletin", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251572t == iHashCode) {
                try {
                    this.field_bulletin_url = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBulletin", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251573u == iHashCode) {
                try {
                    this.field_is_show_notice = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBulletin", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251574v == iHashCode) {
                try {
                    this.field_wording = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBulletin", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251575w == iHashCode) {
                try {
                    this.field_left_icon = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBulletin", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251576x == iHashCode) {
                try {
                    this.field_jump_url = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBulletin", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251577y == iHashCode) {
                try {
                    this.field_notice_id = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBulletin", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251578z == iHashCode) {
                try {
                    this.field_type = cursor.getInt(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBulletin", th14, "convertFrom %s", columnNames[i16]);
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
        if (this.f251579d) {
            contentValues.put("bulletin_scene", this.field_bulletin_scene);
        }
        if (this.f251580e) {
            contentValues.put("bulletin_content", this.field_bulletin_content);
        }
        if (this.f251581f) {
            contentValues.put("bulletin_url", this.field_bulletin_url);
        }
        if (this.f251582g) {
            contentValues.put("is_show_notice", Integer.valueOf(this.field_is_show_notice));
        }
        if (this.f251583h) {
            contentValues.put("wording", this.field_wording);
        }
        if (this.f251584i) {
            contentValues.put("left_icon", this.field_left_icon);
        }
        if (this.f251585m) {
            contentValues.put("jump_url", this.field_jump_url);
        }
        if (this.f251586n) {
            contentValues.put("notice_id", this.field_notice_id);
        }
        if (this.f251587o) {
            contentValues.put("type", Integer.valueOf(this.field_type));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseWalletBulletin", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS WalletBulletin ( ");
        ht4.e0 e0Var = B;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f251569q) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWalletBulletin", "createTableSql %s", str2);
            i0Var.i("WalletBulletin", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "WalletBulletin", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWalletBulletin", "updateTableSql %s", str3);
            i0Var.i("WalletBulletin", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWalletBulletin", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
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
        return this.field_bulletin_scene;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f251568p;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f251568p.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("bulletin_scene")) {
            this.field_bulletin_scene = contentValues.getAsString("bulletin_scene");
            if (z16) {
                this.f251579d = true;
            }
        }
        if (contentValues.containsKey("bulletin_content")) {
            this.field_bulletin_content = contentValues.getAsString("bulletin_content");
            if (z16) {
                this.f251580e = true;
            }
        }
        if (contentValues.containsKey("bulletin_url")) {
            this.field_bulletin_url = contentValues.getAsString("bulletin_url");
            if (z16) {
                this.f251581f = true;
            }
        }
        if (contentValues.containsKey("is_show_notice")) {
            this.field_is_show_notice = contentValues.getAsInteger("is_show_notice").intValue();
            if (z16) {
                this.f251582g = true;
            }
        }
        if (contentValues.containsKey("wording")) {
            this.field_wording = contentValues.getAsString("wording");
            if (z16) {
                this.f251583h = true;
            }
        }
        if (contentValues.containsKey("left_icon")) {
            this.field_left_icon = contentValues.getAsString("left_icon");
            if (z16) {
                this.f251584i = true;
            }
        }
        if (contentValues.containsKey("jump_url")) {
            this.field_jump_url = contentValues.getAsString("jump_url");
            if (z16) {
                this.f251585m = true;
            }
        }
        if (contentValues.containsKey("notice_id")) {
            this.field_notice_id = contentValues.getAsString("notice_id");
            if (z16) {
                this.f251586n = true;
            }
        }
        if (contentValues.containsKey("type")) {
            this.field_type = contentValues.getAsInteger("type").intValue();
            if (z16) {
                this.f251587o = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
