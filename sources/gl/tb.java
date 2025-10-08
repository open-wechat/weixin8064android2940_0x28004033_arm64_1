package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class tb extends ht4.f0 {
    public static final int A;
    public static final int B;
    public static final int C;
    public static final int D;
    public static final int E;
    public static final int F;
    public static final int G;
    public static final ht4.e0 H;
    public static final kt4.e I;

    /* renamed from: s */
    public static final lt4.i0 f252710s;

    /* renamed from: t */
    public static final String[] f252711t;

    /* renamed from: u */
    public static final int f252712u;

    /* renamed from: v */
    public static final int f252713v;

    /* renamed from: w */
    public static final int f252714w;

    /* renamed from: x */
    public static final int f252715x;

    /* renamed from: y */
    public static final int f252716y;

    /* renamed from: z */
    public static final int f252717z;
    public String field_exclusiveUsername;
    public int field_hbStatus;
    public int field_hbType;
    public int field_invalidtime;
    public String field_mNativeUrl;
    public long field_msgLocalId;
    public long field_msgSvrId;
    public long field_receiveAmount;
    public int field_receiveStatus;
    public long field_receiveTime;
    public String field_sendId;
    public String field_sender;

    /* renamed from: d */
    public boolean f252718d = true;

    /* renamed from: e */
    public boolean f252719e = true;

    /* renamed from: f */
    public boolean f252720f = true;

    /* renamed from: g */
    public boolean f252721g = true;

    /* renamed from: h */
    public boolean f252722h = true;

    /* renamed from: i */
    public boolean f252723i = true;

    /* renamed from: m */
    public boolean f252724m = true;

    /* renamed from: n */
    public boolean f252725n = true;

    /* renamed from: o */
    public boolean f252726o = true;

    /* renamed from: p */
    public boolean f252727p = true;

    /* renamed from: q */
    public boolean f252728q = true;

    /* renamed from: r */
    public boolean f252729r = true;

    static {
        lt4.i0 i0Var = new lt4.i0("WalletLuckyMoney");
        f252710s = i0Var;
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
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f252711t = new String[0];
        f252712u = 1050590187;
        f252713v = -1224408236;
        f252714w = 984267035;
        f252715x = -2103439280;
        f252716y = 1505638581;
        f252717z = 131048844;
        A = -905962955;
        B = 774516116;
        C = -905963837;
        D = -952209084;
        E = -1294411543;
        F = -520067291;
        G = 108705909;
        H = initAutoDBInfo(tb.class);
        I = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[12];
        String[] strArr = new String[13];
        e0Var.f264827c = strArr;
        strArr[0] = "mNativeUrl";
        e0Var.f264828d.put("mNativeUrl", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "mNativeUrl";
        e0Var.f264827c[1] = "hbType";
        e0Var.f264828d.put("hbType", "INTEGER");
        e0Var.f264827c[2] = "receiveAmount";
        e0Var.f264828d.put("receiveAmount", "LONG");
        e0Var.f264827c[3] = "receiveTime";
        e0Var.f264828d.put("receiveTime", "LONG");
        e0Var.f264827c[4] = "receiveStatus";
        e0Var.f264828d.put("receiveStatus", "INTEGER");
        e0Var.f264827c[5] = "hbStatus";
        e0Var.f264828d.put("hbStatus", "INTEGER");
        e0Var.f264827c[6] = "sender";
        e0Var.f264828d.put("sender", "TEXT");
        e0Var.f264827c[7] = "exclusiveUsername";
        e0Var.f264828d.put("exclusiveUsername", "TEXT");
        e0Var.f264827c[8] = "sendId";
        e0Var.f264828d.put("sendId", "TEXT");
        e0Var.f264827c[9] = "invalidtime";
        e0Var.f264828d.put("invalidtime", "INTEGER");
        e0Var.f264827c[10] = "msgSvrId";
        e0Var.f264828d.put("msgSvrId", "LONG");
        e0Var.f264827c[11] = "msgLocalId";
        e0Var.f264828d.put("msgLocalId", "LONG");
        e0Var.f264827c[12] = "rowid";
        e0Var.f264829e = " mNativeUrl TEXT PRIMARY KEY ,  hbType INTEGER,  receiveAmount LONG,  receiveTime LONG,  receiveStatus INTEGER,  hbStatus INTEGER,  sender TEXT,  exclusiveUsername TEXT,  sendId TEXT,  invalidtime INTEGER,  msgSvrId LONG,  msgLocalId LONG";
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
            if (f252712u == iHashCode) {
                try {
                    this.field_mNativeUrl = cursor.getString(i16);
                    this.f252718d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletLuckyMoney", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252713v == iHashCode) {
                try {
                    this.field_hbType = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletLuckyMoney", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252714w == iHashCode) {
                try {
                    this.field_receiveAmount = cursor.getLong(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletLuckyMoney", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252715x == iHashCode) {
                try {
                    this.field_receiveTime = cursor.getLong(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletLuckyMoney", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252716y == iHashCode) {
                try {
                    this.field_receiveStatus = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletLuckyMoney", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252717z == iHashCode) {
                try {
                    this.field_hbStatus = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletLuckyMoney", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_sender = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletLuckyMoney", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_exclusiveUsername = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletLuckyMoney", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    this.field_sendId = cursor.getString(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletLuckyMoney", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_invalidtime = cursor.getInt(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletLuckyMoney", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    this.field_msgSvrId = cursor.getLong(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletLuckyMoney", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_msgLocalId = cursor.getLong(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletLuckyMoney", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f252718d) {
            contentValues.put("mNativeUrl", this.field_mNativeUrl);
        }
        if (this.f252719e) {
            contentValues.put("hbType", Integer.valueOf(this.field_hbType));
        }
        if (this.f252720f) {
            contentValues.put("receiveAmount", Long.valueOf(this.field_receiveAmount));
        }
        if (this.f252721g) {
            contentValues.put("receiveTime", Long.valueOf(this.field_receiveTime));
        }
        if (this.f252722h) {
            contentValues.put("receiveStatus", Integer.valueOf(this.field_receiveStatus));
        }
        if (this.f252723i) {
            contentValues.put("hbStatus", Integer.valueOf(this.field_hbStatus));
        }
        if (this.f252724m) {
            contentValues.put("sender", this.field_sender);
        }
        if (this.f252725n) {
            contentValues.put("exclusiveUsername", this.field_exclusiveUsername);
        }
        if (this.f252726o) {
            contentValues.put("sendId", this.field_sendId);
        }
        if (this.f252727p) {
            contentValues.put("invalidtime", Integer.valueOf(this.field_invalidtime));
        }
        if (this.f252728q) {
            contentValues.put("msgSvrId", Long.valueOf(this.field_msgSvrId));
        }
        if (this.f252729r) {
            contentValues.put("msgLocalId", Long.valueOf(this.field_msgLocalId));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseWalletLuckyMoney", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS WalletLuckyMoney ( ");
        ht4.e0 e0Var = H;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f252711t) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWalletLuckyMoney", "createTableSql %s", str2);
            i0Var.i("WalletLuckyMoney", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "WalletLuckyMoney", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWalletLuckyMoney", "updateTableSql %s", str3);
            i0Var.i("WalletLuckyMoney", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWalletLuckyMoney", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return H;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return I;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_mNativeUrl;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f252710s;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f252710s.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("mNativeUrl")) {
            this.field_mNativeUrl = contentValues.getAsString("mNativeUrl");
            if (z16) {
                this.f252718d = true;
            }
        }
        if (contentValues.containsKey("hbType")) {
            this.field_hbType = contentValues.getAsInteger("hbType").intValue();
            if (z16) {
                this.f252719e = true;
            }
        }
        if (contentValues.containsKey("receiveAmount")) {
            this.field_receiveAmount = contentValues.getAsLong("receiveAmount").longValue();
            if (z16) {
                this.f252720f = true;
            }
        }
        if (contentValues.containsKey("receiveTime")) {
            this.field_receiveTime = contentValues.getAsLong("receiveTime").longValue();
            if (z16) {
                this.f252721g = true;
            }
        }
        if (contentValues.containsKey("receiveStatus")) {
            this.field_receiveStatus = contentValues.getAsInteger("receiveStatus").intValue();
            if (z16) {
                this.f252722h = true;
            }
        }
        if (contentValues.containsKey("hbStatus")) {
            this.field_hbStatus = contentValues.getAsInteger("hbStatus").intValue();
            if (z16) {
                this.f252723i = true;
            }
        }
        if (contentValues.containsKey("sender")) {
            this.field_sender = contentValues.getAsString("sender");
            if (z16) {
                this.f252724m = true;
            }
        }
        if (contentValues.containsKey("exclusiveUsername")) {
            this.field_exclusiveUsername = contentValues.getAsString("exclusiveUsername");
            if (z16) {
                this.f252725n = true;
            }
        }
        if (contentValues.containsKey("sendId")) {
            this.field_sendId = contentValues.getAsString("sendId");
            if (z16) {
                this.f252726o = true;
            }
        }
        if (contentValues.containsKey("invalidtime")) {
            this.field_invalidtime = contentValues.getAsInteger("invalidtime").intValue();
            if (z16) {
                this.f252727p = true;
            }
        }
        if (contentValues.containsKey("msgSvrId")) {
            this.field_msgSvrId = contentValues.getAsLong("msgSvrId").longValue();
            if (z16) {
                this.f252728q = true;
            }
        }
        if (contentValues.containsKey("msgLocalId")) {
            this.field_msgLocalId = contentValues.getAsLong("msgLocalId").longValue();
            if (z16) {
                this.f252729r = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
