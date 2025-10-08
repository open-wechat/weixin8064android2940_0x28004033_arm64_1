package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class pb extends ht4.f0 {

    /* renamed from: m */
    public static final lt4.i0 f251860m;

    /* renamed from: n */
    public static final String[] f251861n;

    /* renamed from: o */
    public static final int f251862o;

    /* renamed from: p */
    public static final int f251863p;

    /* renamed from: q */
    public static final int f251864q;

    /* renamed from: r */
    public static final int f251865r;

    /* renamed from: s */
    public static final int f251866s;

    /* renamed from: t */
    public static final int f251867t;

    /* renamed from: u */
    public static final int f251868u;

    /* renamed from: v */
    public static final ht4.e0 f251869v;

    /* renamed from: w */
    public static final kt4.e f251870w;
    public String field_banner_list;
    public String field_function_list;
    public int field_isShowSetting;
    public String field_new_list;
    public String field_type_name_list;
    public int field_wallet_region;

    /* renamed from: d */
    public boolean f251871d = true;

    /* renamed from: e */
    public boolean f251872e = true;

    /* renamed from: f */
    public boolean f251873f = true;

    /* renamed from: g */
    public boolean f251874g = true;

    /* renamed from: h */
    public boolean f251875h = true;

    /* renamed from: i */
    public boolean f251876i = true;

    static {
        lt4.i0 i0Var = new lt4.i0("WalletFunciontList");
        f251860m = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f251861n = new String[0];
        f251862o = -1553000966;
        f251863p = 2053414053;
        f251864q = 1377092573;
        f251865r = -1907063343;
        f251866s = 556341005;
        f251867t = 964067593;
        f251868u = 108705909;
        f251869v = initAutoDBInfo(pb.class);
        f251870w = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[6];
        String[] strArr = new String[7];
        e0Var.f264827c = strArr;
        strArr[0] = "wallet_region";
        e0Var.f264828d.put("wallet_region", "INTEGER PRIMARY KEY ");
        e0Var.f264826b = "wallet_region";
        e0Var.f264827c[1] = "function_list";
        e0Var.f264828d.put("function_list", "TEXT");
        e0Var.f264827c[2] = "new_list";
        e0Var.f264828d.put("new_list", "TEXT");
        e0Var.f264827c[3] = "banner_list";
        e0Var.f264828d.put("banner_list", "TEXT");
        e0Var.f264827c[4] = "type_name_list";
        e0Var.f264828d.put("type_name_list", "TEXT");
        e0Var.f264827c[5] = "isShowSetting";
        e0Var.f264828d.put("isShowSetting", "INTEGER");
        e0Var.f264827c[6] = "rowid";
        e0Var.f264829e = " wallet_region INTEGER PRIMARY KEY ,  function_list TEXT,  new_list TEXT,  banner_list TEXT,  type_name_list TEXT,  isShowSetting INTEGER";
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
            if (f251862o == iHashCode) {
                try {
                    this.field_wallet_region = cursor.getInt(i16);
                    this.f251871d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletFunciontList", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251863p == iHashCode) {
                try {
                    this.field_function_list = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletFunciontList", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251864q == iHashCode) {
                try {
                    this.field_new_list = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletFunciontList", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251865r == iHashCode) {
                try {
                    this.field_banner_list = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletFunciontList", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251866s == iHashCode) {
                try {
                    this.field_type_name_list = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletFunciontList", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251867t == iHashCode) {
                try {
                    this.field_isShowSetting = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletFunciontList", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251868u == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f251871d) {
            contentValues.put("wallet_region", Integer.valueOf(this.field_wallet_region));
        }
        if (this.f251872e) {
            contentValues.put("function_list", this.field_function_list);
        }
        if (this.f251873f) {
            contentValues.put("new_list", this.field_new_list);
        }
        if (this.f251874g) {
            contentValues.put("banner_list", this.field_banner_list);
        }
        if (this.f251875h) {
            contentValues.put("type_name_list", this.field_type_name_list);
        }
        if (this.f251876i) {
            contentValues.put("isShowSetting", Integer.valueOf(this.field_isShowSetting));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseWalletFunciontList", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS WalletFunciontList ( ");
        ht4.e0 e0Var = f251869v;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f251861n) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWalletFunciontList", "createTableSql %s", str2);
            i0Var.i("WalletFunciontList", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "WalletFunciontList", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWalletFunciontList", "updateTableSql %s", str3);
            i0Var.i("WalletFunciontList", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWalletFunciontList", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f251869v;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f251870w;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Integer.valueOf(this.field_wallet_region);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f251860m;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f251860m.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("wallet_region")) {
            this.field_wallet_region = contentValues.getAsInteger("wallet_region").intValue();
            if (z16) {
                this.f251871d = true;
            }
        }
        if (contentValues.containsKey("function_list")) {
            this.field_function_list = contentValues.getAsString("function_list");
            if (z16) {
                this.f251872e = true;
            }
        }
        if (contentValues.containsKey("new_list")) {
            this.field_new_list = contentValues.getAsString("new_list");
            if (z16) {
                this.f251873f = true;
            }
        }
        if (contentValues.containsKey("banner_list")) {
            this.field_banner_list = contentValues.getAsString("banner_list");
            if (z16) {
                this.f251874g = true;
            }
        }
        if (contentValues.containsKey("type_name_list")) {
            this.field_type_name_list = contentValues.getAsString("type_name_list");
            if (z16) {
                this.f251875h = true;
            }
        }
        if (contentValues.containsKey("isShowSetting")) {
            this.field_isShowSetting = contentValues.getAsInteger("isShowSetting").intValue();
            if (z16) {
                this.f251876i = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
