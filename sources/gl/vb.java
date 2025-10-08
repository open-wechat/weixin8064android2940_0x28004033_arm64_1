package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class vb extends ht4.f0 {

    /* renamed from: f */
    public static final lt4.i0 f253214f;

    /* renamed from: g */
    public static final String[] f253215g;

    /* renamed from: h */
    public static final int f253216h;

    /* renamed from: i */
    public static final int f253217i;

    /* renamed from: m */
    public static final int f253218m;

    /* renamed from: n */
    public static final ht4.e0 f253219n;

    /* renamed from: o */
    public static final kt4.e f253220o;

    /* renamed from: d */
    public boolean f253221d = true;

    /* renamed from: e */
    public boolean f253222e = true;
    public byte[] field_wallet_grey_item_buf;
    public int field_wallet_region;

    static {
        lt4.i0 i0Var = new lt4.i0("WalletRegionGreyAreaList");
        f253214f = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f253215g = new String[0];
        f253216h = -1553000966;
        f253217i = -89975071;
        f253218m = 108705909;
        f253219n = initAutoDBInfo(vb.class);
        f253220o = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[2];
        String[] strArr = new String[3];
        e0Var.f264827c = strArr;
        strArr[0] = "wallet_region";
        e0Var.f264828d.put("wallet_region", "INTEGER PRIMARY KEY ");
        e0Var.f264826b = "wallet_region";
        e0Var.f264827c[1] = "wallet_grey_item_buf";
        e0Var.f264828d.put("wallet_grey_item_buf", "BLOB");
        e0Var.f264827c[2] = "rowid";
        e0Var.f264829e = " wallet_region INTEGER PRIMARY KEY ,  wallet_grey_item_buf BLOB";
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
            if (f253216h == iHashCode) {
                try {
                    this.field_wallet_region = cursor.getInt(i16);
                    this.f253221d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletRegionGreyAreaList", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253217i == iHashCode) {
                try {
                    this.field_wallet_grey_item_buf = cursor.getBlob(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletRegionGreyAreaList", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253218m == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f253221d) {
            contentValues.put("wallet_region", Integer.valueOf(this.field_wallet_region));
        }
        if (this.f253222e) {
            contentValues.put("wallet_grey_item_buf", this.field_wallet_grey_item_buf);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseWalletRegionGreyAreaList", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS WalletRegionGreyAreaList ( ");
        ht4.e0 e0Var = f253219n;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f253215g) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWalletRegionGreyAreaList", "createTableSql %s", str2);
            i0Var.i("WalletRegionGreyAreaList", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "WalletRegionGreyAreaList", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWalletRegionGreyAreaList", "updateTableSql %s", str3);
            i0Var.i("WalletRegionGreyAreaList", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWalletRegionGreyAreaList", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f253219n;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f253220o;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Integer.valueOf(this.field_wallet_region);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f253214f;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f253214f.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("wallet_region")) {
            this.field_wallet_region = contentValues.getAsInteger("wallet_region").intValue();
            if (z16) {
                this.f253221d = true;
            }
        }
        if (contentValues.containsKey("wallet_grey_item_buf")) {
            this.field_wallet_grey_item_buf = contentValues.getAsByteArray("wallet_grey_item_buf");
            if (z16) {
                this.f253222e = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
