package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class sb extends ht4.f0 {
    public static final int A;
    public static final int B;
    public static final int C;
    public static final int D;
    public static final int E;
    public static final int F;
    public static final int G;
    public static final int H;
    public static final int I;

    /* renamed from: J */
    public static final int f252514J;
    public static final ht4.e0 K;
    public static final kt4.e L;

    /* renamed from: p */
    public static final lt4.i0 f252515p;

    /* renamed from: q */
    public static final lt4.a f252516q;

    /* renamed from: r */
    public static final lt4.a f252517r;

    /* renamed from: s */
    public static final lt4.a f252518s;

    /* renamed from: t */
    public static final lt4.a f252519t;

    /* renamed from: u */
    public static final lt4.a f252520u;

    /* renamed from: v */
    public static final lt4.a f252521v;

    /* renamed from: w */
    public static final lt4.a f252522w;

    /* renamed from: x */
    public static final lt4.a f252523x;

    /* renamed from: y */
    public static final lt4.a f252524y;

    /* renamed from: z */
    public static final String[] f252525z;
    private int field_msgDate;
    private long field_msgLocalId;
    private long field_msgTime;
    private String field_talker;
    private long field_tradeAmount;
    private int field_tradeDirection;
    private int field_tradeType;
    private String field_tradeUser;
    private String field_transferId;

    /* renamed from: d */
    public boolean f252526d = false;

    /* renamed from: e */
    public boolean f252527e = false;

    /* renamed from: f */
    public boolean f252528f = false;

    /* renamed from: g */
    public boolean f252529g = false;

    /* renamed from: h */
    public boolean f252530h = false;

    /* renamed from: i */
    public boolean f252531i = false;

    /* renamed from: m */
    public boolean f252532m = false;

    /* renamed from: n */
    public boolean f252533n = false;

    /* renamed from: o */
    public boolean f252534o = false;

    static {
        lt4.i0 i0Var = new lt4.i0("WalletLedgerRecord");
        f252515p = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f252516q = new lt4.a("transferId", "string", tableName, "");
        lt4.a aVar = new lt4.a("talker", "string", tableName, "");
        f252517r = aVar;
        lt4.a aVar2 = new lt4.a("msgTime", "long", tableName, "");
        f252518s = aVar2;
        lt4.a aVar3 = new lt4.a("msgDate", "int", tableName, "");
        f252519t = aVar3;
        f252520u = new lt4.a("msgLocalId", "long", tableName, "");
        f252521v = new lt4.a("tradeUser", "string", tableName, "");
        lt4.a aVar4 = new lt4.a("tradeType", "int", tableName, "");
        f252522w = aVar4;
        f252523x = new lt4.a("tradeAmount", "long", tableName, "");
        f252524y = new lt4.a("tradeDirection", "int", tableName, "");
        lt4.r rVarF = i0Var.f("talkerTimeIndex");
        rVarF.b(aVar, aVar2);
        lt4.s sVarA = rVarF.a();
        lt4.r rVarF2 = i0Var.f("talkerDateIndex");
        rVarF2.b(aVar, aVar3);
        lt4.s sVarA2 = rVarF2.a();
        lt4.r rVarF3 = i0Var.f("talkerTypeTimeIndex");
        rVarF3.b(aVar, aVar4, aVar2);
        f252525z = new String[]{sVarA.f300524a, sVarA2.f300524a, rVarF3.a().f300524a};
        A = -1727368602;
        B = -881080743;
        C = 1343735278;
        D = 1343251151;
        E = -520067291;
        F = 752942927;
        G = 752919230;
        H = 1445827292;
        I = 1099531899;
        f252514J = 108705909;
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[9];
        String[] strArr = new String[10];
        e0Var.f264827c = strArr;
        strArr[0] = "transferId";
        e0Var.f264828d.put("transferId", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "transferId";
        e0Var.f264827c[1] = "talker";
        e0Var.f264828d.put("talker", "TEXT");
        e0Var.f264827c[2] = "msgTime";
        e0Var.f264828d.put("msgTime", "LONG default '-1' ");
        e0Var.f264827c[3] = "msgDate";
        e0Var.f264828d.put("msgDate", "INTEGER default '-1' ");
        e0Var.f264827c[4] = "msgLocalId";
        e0Var.f264828d.put("msgLocalId", "LONG default '-1' ");
        e0Var.f264827c[5] = "tradeUser";
        e0Var.f264828d.put("tradeUser", "TEXT");
        e0Var.f264827c[6] = "tradeType";
        e0Var.f264828d.put("tradeType", "INTEGER default '-1' ");
        e0Var.f264827c[7] = "tradeAmount";
        e0Var.f264828d.put("tradeAmount", "LONG default '-1' ");
        e0Var.f264827c[8] = "tradeDirection";
        e0Var.f264828d.put("tradeDirection", "INTEGER default '-1' ");
        e0Var.f264827c[9] = "rowid";
        e0Var.f264829e = " transferId TEXT PRIMARY KEY ,  talker TEXT,  msgTime LONG default '-1' ,  msgDate INTEGER default '-1' ,  msgLocalId LONG default '-1' ,  tradeUser TEXT,  tradeType INTEGER default '-1' ,  tradeAmount LONG default '-1' ,  tradeDirection INTEGER default '-1' ";
        if (e0Var.f264826b == null) {
            e0Var.f264826b = "rowid";
        }
        K = e0Var;
        L = new kt4.e();
    }

    public static final lt4.g0 O0(String str) {
        lt4.d0 d0VarI = f252515p.i();
        d0VarI.f300465d = f252516q.j(str);
        d0VarI.f300464c = "MicroMsg.SDK.BaseWalletLedgerRecord";
        return d0VarI.a();
    }

    public long D0() {
        return this.field_msgLocalId;
    }

    public long E0() {
        return this.field_msgTime;
    }

    public String F0() {
        return this.field_talker;
    }

    public long G0() {
        return this.field_tradeAmount;
    }

    public int I0() {
        return this.field_tradeDirection;
    }

    public int J0() {
        return this.field_tradeType;
    }

    public String K0() {
        return this.field_tradeUser;
    }

    public String L0() {
        return this.field_transferId;
    }

    public void P0(int i16) {
        this.field_msgDate = i16;
        this.f252529g = true;
    }

    public void Q0(long j16) {
        this.field_msgLocalId = j16;
        this.f252530h = true;
    }

    public void R0(long j16) {
        this.field_msgTime = j16;
        this.f252528f = true;
    }

    public void S0(String str) {
        this.field_talker = str;
        this.f252527e = true;
    }

    public void V0(long j16) {
        this.field_tradeAmount = j16;
        this.f252533n = true;
    }

    public void W0(int i16) {
        this.field_tradeDirection = i16;
        this.f252534o = true;
    }

    public void Y0(int i16) {
        this.field_tradeType = i16;
        this.f252532m = true;
    }

    public void Z0(String str) {
        this.field_tradeUser = str;
        this.f252531i = true;
    }

    public void c1(String str) {
        this.field_transferId = str;
        this.f252526d = true;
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
            if (A == iHashCode) {
                try {
                    this.field_transferId = cursor.getString(i16);
                    this.f252526d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletLedgerRecord", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_talker = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletLedgerRecord", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    this.field_msgTime = cursor.getLong(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletLedgerRecord", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_msgDate = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletLedgerRecord", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    this.field_msgLocalId = cursor.getLong(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletLedgerRecord", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_tradeUser = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletLedgerRecord", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    this.field_tradeType = cursor.getInt(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletLedgerRecord", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_tradeAmount = cursor.getLong(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletLedgerRecord", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I == iHashCode) {
                try {
                    this.field_tradeDirection = cursor.getInt(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletLedgerRecord", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252514J == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f252526d) {
            contentValues.put("transferId", this.field_transferId);
        }
        if (this.f252527e) {
            contentValues.put("talker", this.field_talker);
        }
        if (this.f252528f) {
            contentValues.put("msgTime", Long.valueOf(this.field_msgTime));
        }
        if (this.f252529g) {
            contentValues.put("msgDate", Integer.valueOf(this.field_msgDate));
        }
        if (this.f252530h) {
            contentValues.put("msgLocalId", Long.valueOf(this.field_msgLocalId));
        }
        if (this.f252531i) {
            contentValues.put("tradeUser", this.field_tradeUser);
        }
        if (this.f252532m) {
            contentValues.put("tradeType", Integer.valueOf(this.field_tradeType));
        }
        if (this.f252533n) {
            contentValues.put("tradeAmount", Long.valueOf(this.field_tradeAmount));
        }
        if (this.f252534o) {
            contentValues.put("tradeDirection", Integer.valueOf(this.field_tradeDirection));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseWalletLedgerRecord", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS WalletLedgerRecord ( ");
        ht4.e0 e0Var = K;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f252525z) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWalletLedgerRecord", "createTableSql %s", str2);
            i0Var.i("WalletLedgerRecord", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "WalletLedgerRecord", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWalletLedgerRecord", "updateTableSql %s", str3);
            i0Var.i("WalletLedgerRecord", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWalletLedgerRecord", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return K;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return L;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_transferId;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f252515p;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f252515p.f300486a;
    }

    public long insertToDB(ht4.i0 i0Var, boolean z16) {
        it4.c cVar;
        if (z16) {
            kt4.c cVar2 = new kt4.c(kt4.b.f294020c, String.valueOf(this.field_transferId), "MicroMsg.SDK.BaseWalletLedgerRecord");
            cVar2.f294028d = this;
            cVar = new it4.c(this, true, cVar2, L, "MicroMsg.SDK.BaseWalletLedgerRecord");
        } else {
            cVar = new it4.c(this, true, null, null, "MicroMsg.SDK.BaseWalletLedgerRecord");
        }
        return cVar.a(i0Var);
    }

    public int updateToDB(ht4.i0 i0Var, boolean z16) {
        it4.e eVar;
        if (z16) {
            kt4.c cVar = new kt4.c(kt4.b.f294021d, String.valueOf(this.field_transferId), "MicroMsg.SDK.BaseWalletLedgerRecord");
            cVar.f294028d = this;
            eVar = new it4.e(this, cVar, L, "MicroMsg.SDK.BaseWalletLedgerRecord");
        } else {
            eVar = new it4.e(this, null, null, "MicroMsg.SDK.BaseWalletLedgerRecord");
        }
        return eVar.a(i0Var);
    }

    public int y0() {
        return this.field_msgDate;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("transferId")) {
            this.field_transferId = contentValues.getAsString("transferId");
            if (z16) {
                this.f252526d = true;
            }
        }
        if (contentValues.containsKey("talker")) {
            this.field_talker = contentValues.getAsString("talker");
            if (z16) {
                this.f252527e = true;
            }
        }
        if (contentValues.containsKey("msgTime")) {
            this.field_msgTime = contentValues.getAsLong("msgTime").longValue();
            if (z16) {
                this.f252528f = true;
            }
        }
        if (contentValues.containsKey("msgDate")) {
            this.field_msgDate = contentValues.getAsInteger("msgDate").intValue();
            if (z16) {
                this.f252529g = true;
            }
        }
        if (contentValues.containsKey("msgLocalId")) {
            this.field_msgLocalId = contentValues.getAsLong("msgLocalId").longValue();
            if (z16) {
                this.f252530h = true;
            }
        }
        if (contentValues.containsKey("tradeUser")) {
            this.field_tradeUser = contentValues.getAsString("tradeUser");
            if (z16) {
                this.f252531i = true;
            }
        }
        if (contentValues.containsKey("tradeType")) {
            this.field_tradeType = contentValues.getAsInteger("tradeType").intValue();
            if (z16) {
                this.f252532m = true;
            }
        }
        if (contentValues.containsKey("tradeAmount")) {
            this.field_tradeAmount = contentValues.getAsLong("tradeAmount").longValue();
            if (z16) {
                this.f252533n = true;
            }
        }
        if (contentValues.containsKey("tradeDirection")) {
            this.field_tradeDirection = contentValues.getAsInteger("tradeDirection").intValue();
            if (z16) {
                this.f252534o = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
