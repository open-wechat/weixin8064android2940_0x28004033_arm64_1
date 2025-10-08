package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public class i6 extends ht4.f0 {

    /* renamed from: h, reason: collision with root package name */
    public static final lt4.i0 f250083h;

    /* renamed from: i, reason: collision with root package name */
    public static final String[] f250084i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f250085m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f250086n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f250087o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f250088p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f250089q;

    /* renamed from: r, reason: collision with root package name */
    public static final ht4.e0 f250090r;

    /* renamed from: s, reason: collision with root package name */
    public static final kt4.e f250091s;
    public String field_contactId;
    public String field_sortKey;
    public String field_systemAddressBookUsername;
    public String field_wechatUsername;

    /* renamed from: d, reason: collision with root package name */
    public boolean f250092d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f250093e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f250094f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f250095g = true;

    static {
        lt4.i0 i0Var = new lt4.i0("IPCallAddressItem");
        f250083h = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f250084i = new String[0];
        f250085m = 1094709788;
        f250086n = -929414588;
        f250087o = -411130533;
        f250088p = -2024610847;
        f250089q = 108705909;
        f250090r = initAutoDBInfo(i6.class);
        f250091s = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[4];
        String[] strArr = new String[5];
        e0Var.f264827c = strArr;
        strArr[0] = "wechatUsername";
        e0Var.f264828d.put("wechatUsername", "TEXT");
        e0Var.f264827c[1] = "systemAddressBookUsername";
        e0Var.f264828d.put("systemAddressBookUsername", "TEXT");
        e0Var.f264827c[2] = "contactId";
        e0Var.f264828d.put("contactId", "TEXT");
        e0Var.f264827c[3] = "sortKey";
        e0Var.f264828d.put("sortKey", "TEXT");
        e0Var.f264827c[4] = "rowid";
        e0Var.f264829e = " wechatUsername TEXT,  systemAddressBookUsername TEXT,  contactId TEXT,  sortKey TEXT";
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
            if (f250085m == iHashCode) {
                try {
                    this.field_wechatUsername = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseIPCallAddressItem", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250086n == iHashCode) {
                try {
                    this.field_systemAddressBookUsername = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseIPCallAddressItem", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250087o == iHashCode) {
                try {
                    this.field_contactId = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseIPCallAddressItem", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250088p == iHashCode) {
                try {
                    this.field_sortKey = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseIPCallAddressItem", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250089q == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f250092d) {
            contentValues.put("wechatUsername", this.field_wechatUsername);
        }
        if (this.f250093e) {
            contentValues.put("systemAddressBookUsername", this.field_systemAddressBookUsername);
        }
        if (this.f250094f) {
            contentValues.put("contactId", this.field_contactId);
        }
        if (this.f250095g) {
            contentValues.put("sortKey", this.field_sortKey);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseIPCallAddressItem", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS IPCallAddressItem ( ");
        ht4.e0 e0Var = f250090r;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f250084i) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseIPCallAddressItem", "createTableSql %s", str2);
            i0Var.i("IPCallAddressItem", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "IPCallAddressItem", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseIPCallAddressItem", "updateTableSql %s", str3);
            i0Var.i("IPCallAddressItem", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseIPCallAddressItem", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f250090r;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f250091s;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f250083h;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f250083h.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("wechatUsername")) {
            this.field_wechatUsername = contentValues.getAsString("wechatUsername");
            if (z16) {
                this.f250092d = true;
            }
        }
        if (contentValues.containsKey("systemAddressBookUsername")) {
            this.field_systemAddressBookUsername = contentValues.getAsString("systemAddressBookUsername");
            if (z16) {
                this.f250093e = true;
            }
        }
        if (contentValues.containsKey("contactId")) {
            this.field_contactId = contentValues.getAsString("contactId");
            if (z16) {
                this.f250094f = true;
            }
        }
        if (contentValues.containsKey("sortKey")) {
            this.field_sortKey = contentValues.getAsString("sortKey");
            if (z16) {
                this.f250095g = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
