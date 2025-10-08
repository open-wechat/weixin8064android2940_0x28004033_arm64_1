package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public class qb extends ht4.f0 {

    /* renamed from: m */
    public static final lt4.i0 f252088m;

    /* renamed from: n */
    public static final String[] f252089n;

    /* renamed from: o */
    public static final int f252090o;

    /* renamed from: p */
    public static final int f252091p;

    /* renamed from: q */
    public static final int f252092q;

    /* renamed from: r */
    public static final int f252093r;

    /* renamed from: s */
    public static final int f252094s;

    /* renamed from: t */
    public static final int f252095t;

    /* renamed from: u */
    public static final int f252096u;

    /* renamed from: v */
    public static final ht4.e0 f252097v;

    /* renamed from: w */
    public static final kt4.e f252098w;
    public int field_wallet_balance;
    public String field_wallet_name;
    public int field_wallet_selected;
    public String field_wallet_tpa_country;
    public int field_wallet_tpa_country_mask;
    public int field_wallet_type;

    /* renamed from: d */
    public boolean f252099d = true;

    /* renamed from: e */
    public boolean f252100e = true;

    /* renamed from: f */
    public boolean f252101f = true;

    /* renamed from: g */
    public boolean f252102g = true;

    /* renamed from: h */
    public boolean f252103h = true;

    /* renamed from: i */
    public boolean f252104i = true;

    static {
        lt4.i0 i0Var = new lt4.i0("WalletKindInfo");
        f252088m = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f252089n = new String[0];
        f252090o = 1483411318;
        f252091p = -801536064;
        f252092q = -801737967;
        f252093r = -198363103;
        f252094s = 1971282070;
        f252095t = -1712330219;
        f252096u = 108705909;
        f252097v = initAutoDBInfo(qb.class);
        f252098w = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[6];
        String[] strArr = new String[7];
        e0Var.f264827c = strArr;
        strArr[0] = "wallet_tpa_country";
        e0Var.f264828d.put("wallet_tpa_country", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "wallet_tpa_country";
        e0Var.f264827c[1] = "wallet_type";
        e0Var.f264828d.put("wallet_type", "INTEGER");
        e0Var.f264827c[2] = "wallet_name";
        e0Var.f264828d.put("wallet_name", "TEXT");
        e0Var.f264827c[3] = "wallet_selected";
        e0Var.f264828d.put("wallet_selected", "INTEGER");
        e0Var.f264827c[4] = "wallet_balance";
        e0Var.f264828d.put("wallet_balance", "INTEGER");
        e0Var.f264827c[5] = "wallet_tpa_country_mask";
        e0Var.f264828d.put("wallet_tpa_country_mask", "INTEGER");
        e0Var.f264827c[6] = "rowid";
        e0Var.f264829e = " wallet_tpa_country TEXT PRIMARY KEY ,  wallet_type INTEGER,  wallet_name TEXT,  wallet_selected INTEGER,  wallet_balance INTEGER,  wallet_tpa_country_mask INTEGER";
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
            if (f252090o == iHashCode) {
                try {
                    this.field_wallet_tpa_country = cursor.getString(i16);
                    this.f252099d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletKindInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252091p == iHashCode) {
                try {
                    this.field_wallet_type = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletKindInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252092q == iHashCode) {
                try {
                    this.field_wallet_name = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletKindInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252093r == iHashCode) {
                try {
                    this.field_wallet_selected = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletKindInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252094s == iHashCode) {
                try {
                    this.field_wallet_balance = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletKindInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252095t == iHashCode) {
                try {
                    this.field_wallet_tpa_country_mask = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletKindInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252096u == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f252099d) {
            contentValues.put("wallet_tpa_country", this.field_wallet_tpa_country);
        }
        if (this.f252100e) {
            contentValues.put("wallet_type", Integer.valueOf(this.field_wallet_type));
        }
        if (this.f252101f) {
            contentValues.put("wallet_name", this.field_wallet_name);
        }
        if (this.f252102g) {
            contentValues.put("wallet_selected", Integer.valueOf(this.field_wallet_selected));
        }
        if (this.f252103h) {
            contentValues.put("wallet_balance", Integer.valueOf(this.field_wallet_balance));
        }
        if (this.f252104i) {
            contentValues.put("wallet_tpa_country_mask", Integer.valueOf(this.field_wallet_tpa_country_mask));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseWalletKindInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS WalletKindInfo ( ");
        ht4.e0 e0Var = f252097v;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f252089n) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWalletKindInfo", "createTableSql %s", str2);
            i0Var.i("WalletKindInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "WalletKindInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWalletKindInfo", "updateTableSql %s", str3);
            i0Var.i("WalletKindInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWalletKindInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f252097v;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f252098w;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_wallet_tpa_country;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f252088m;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f252088m.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("wallet_tpa_country")) {
            this.field_wallet_tpa_country = contentValues.getAsString("wallet_tpa_country");
            if (z16) {
                this.f252099d = true;
            }
        }
        if (contentValues.containsKey("wallet_type")) {
            this.field_wallet_type = contentValues.getAsInteger("wallet_type").intValue();
            if (z16) {
                this.f252100e = true;
            }
        }
        if (contentValues.containsKey("wallet_name")) {
            this.field_wallet_name = contentValues.getAsString("wallet_name");
            if (z16) {
                this.f252101f = true;
            }
        }
        if (contentValues.containsKey("wallet_selected")) {
            this.field_wallet_selected = contentValues.getAsInteger("wallet_selected").intValue();
            if (z16) {
                this.f252102g = true;
            }
        }
        if (contentValues.containsKey("wallet_balance")) {
            this.field_wallet_balance = contentValues.getAsInteger("wallet_balance").intValue();
            if (z16) {
                this.f252103h = true;
            }
        }
        if (contentValues.containsKey("wallet_tpa_country_mask")) {
            this.field_wallet_tpa_country_mask = contentValues.getAsInteger("wallet_tpa_country_mask").intValue();
            if (z16) {
                this.f252104i = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
