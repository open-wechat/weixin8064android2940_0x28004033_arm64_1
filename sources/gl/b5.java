package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.google.android.gms.dynamite.ProviderConstants;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.LinkedList;
import wq4.xn;

/* loaded from: classes13.dex */
public class b5 extends ht4.f0 {
    public static final lt4.i0 C;
    public static final String[] D;
    public static final int E;
    public static final int F;
    public static final int G;
    public static final int H;
    public static final int I;

    /* renamed from: J */
    public static final int f248453J;
    public static final int K;
    public static final int L;
    public static final int M;
    public static final int N;
    public static final int P;
    public static final int Q;
    public static final int R;
    public static final int S;
    public static final int T;
    public static final int U;
    public static final int V;
    public static final int W;
    public static final int X;
    public static final int Y;
    public static final int Z;

    /* renamed from: l1 */
    public static final kt4.e f248454l1;

    /* renamed from: p0 */
    public static final int f248455p0;

    /* renamed from: x0 */
    public static final int f248456x0;

    /* renamed from: y0 */
    public static final ht4.e0 f248457y0;
    public long field_actionTime;
    public wq4.b4 field_addMsg;
    public wq4.d4 field_addMsgs;
    public xn field_businessInfo;
    public String field_cgi;
    public int field_cmdid;
    public String field_custombuff;
    public String field_defaultContent;
    public long field_delayTime;
    public int field_failkey;
    public int field_finalfailkey;
    public String field_functionmsgid;
    public boolean field_needShow;
    public int field_opCode;
    public long field_preVersion;
    public int field_reportid;
    public int field_retryCount;
    public int field_retryCountLimit;
    public int field_retryinterval;
    public int field_status;
    public int field_successkey;
    public long field_version;

    /* renamed from: d */
    public boolean f248458d = true;

    /* renamed from: e */
    public boolean f248459e = true;

    /* renamed from: f */
    public boolean f248460f = true;

    /* renamed from: g */
    public boolean f248461g = true;

    /* renamed from: h */
    public boolean f248462h = true;

    /* renamed from: i */
    public boolean f248463i = true;

    /* renamed from: m */
    public boolean f248464m = true;

    /* renamed from: n */
    public boolean f248465n = true;

    /* renamed from: o */
    public boolean f248466o = true;

    /* renamed from: p */
    public boolean f248467p = true;

    /* renamed from: q */
    public boolean f248468q = true;

    /* renamed from: r */
    public boolean f248469r = true;

    /* renamed from: s */
    public boolean f248470s = true;

    /* renamed from: t */
    public boolean f248471t = true;

    /* renamed from: u */
    public boolean f248472u = true;

    /* renamed from: v */
    public boolean f248473v = true;

    /* renamed from: w */
    public boolean f248474w = true;

    /* renamed from: x */
    public boolean f248475x = true;

    /* renamed from: y */
    public boolean f248476y = true;

    /* renamed from: z */
    public boolean f248477z = true;
    public boolean A = true;
    public boolean B = true;

    static {
        lt4.i0 i0Var = new lt4.i0("FunctionMsgItem");
        C = i0Var;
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
        D = new String[0];
        E = 98437;
        F = 94775253;
        G = 2066549636;
        H = 351608024;
        I = 1520391349;
        f248453J = -1239621779;
        K = -427039409;
        L = -733627524;
        M = -1086584191;
        N = -632498101;
        P = -1581270204;
        Q = -1422530784;
        R = -892481550;
        S = 865639603;
        T = -1339319560;
        U = 1851865635;
        V = -469104912;
        W = -1163811001;
        X = 953624756;
        Y = -673073010;
        Z = -1011591314;
        f248455p0 = -1148781229;
        f248456x0 = 108705909;
        f248457y0 = initAutoDBInfo(b5.class);
        f248454l1 = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[22];
        String[] strArr = new String[23];
        e0Var.f264827c = strArr;
        strArr[0] = "cgi";
        e0Var.f264828d.put("cgi", "TEXT");
        e0Var.f264827c[1] = "cmdid";
        e0Var.f264828d.put("cmdid", "INTEGER");
        e0Var.f264827c[2] = "functionmsgid";
        e0Var.f264828d.put("functionmsgid", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "functionmsgid";
        e0Var.f264827c[3] = ProviderConstants.API_COLNAME_FEATURE_VERSION;
        e0Var.f264828d.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, "LONG");
        e0Var.f264827c[4] = "preVersion";
        e0Var.f264828d.put("preVersion", "LONG");
        e0Var.f264827c[5] = "retryinterval";
        e0Var.f264828d.put("retryinterval", "INTEGER");
        e0Var.f264827c[6] = "reportid";
        e0Var.f264828d.put("reportid", "INTEGER");
        e0Var.f264827c[7] = "successkey";
        e0Var.f264828d.put("successkey", "INTEGER");
        e0Var.f264827c[8] = "failkey";
        e0Var.f264828d.put("failkey", "INTEGER");
        e0Var.f264827c[9] = "finalfailkey";
        e0Var.f264828d.put("finalfailkey", "INTEGER");
        e0Var.f264827c[10] = "custombuff";
        e0Var.f264828d.put("custombuff", "TEXT");
        e0Var.f264827c[11] = "addMsg";
        e0Var.f264828d.put("addMsg", "BLOB");
        e0Var.f264827c[12] = "status";
        e0Var.f264828d.put("status", "INTEGER default '-1' ");
        e0Var.f264827c[13] = "needShow";
        e0Var.f264828d.put("needShow", "INTEGER default 'false' ");
        e0Var.f264827c[14] = "defaultContent";
        e0Var.f264828d.put("defaultContent", "TEXT");
        e0Var.f264827c[15] = "actionTime";
        e0Var.f264828d.put("actionTime", "LONG default '-1' ");
        e0Var.f264827c[16] = "delayTime";
        e0Var.f264828d.put("delayTime", "LONG default '-1' ");
        e0Var.f264827c[17] = "retryCount";
        e0Var.f264828d.put("retryCount", "INTEGER default '0' ");
        e0Var.f264827c[18] = "retryCountLimit";
        e0Var.f264828d.put("retryCountLimit", "INTEGER default '0' ");
        e0Var.f264827c[19] = "businessInfo";
        e0Var.f264828d.put("businessInfo", "BLOB");
        e0Var.f264827c[20] = "opCode";
        e0Var.f264828d.put("opCode", "INTEGER default '-1' ");
        e0Var.f264827c[21] = "addMsgs";
        e0Var.f264828d.put("addMsgs", "BLOB");
        e0Var.f264827c[22] = "rowid";
        e0Var.f264829e = " cgi TEXT,  cmdid INTEGER,  functionmsgid TEXT PRIMARY KEY ,  version LONG,  preVersion LONG,  retryinterval INTEGER,  reportid INTEGER,  successkey INTEGER,  failkey INTEGER,  finalfailkey INTEGER,  custombuff TEXT,  addMsg BLOB,  status INTEGER default '-1' ,  needShow INTEGER default 'false' ,  defaultContent TEXT,  actionTime LONG default '-1' ,  delayTime LONG default '-1' ,  retryCount INTEGER default '0' ,  retryCountLimit INTEGER default '0' ,  businessInfo BLOB,  opCode INTEGER default '-1' ,  addMsgs BLOB";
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
            if (E == iHashCode) {
                try {
                    this.field_cgi = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFunctionMsgItem", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_cmdid = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFunctionMsgItem", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else {
                boolean z16 = true;
                if (G == iHashCode) {
                    try {
                        this.field_functionmsgid = cursor.getString(i16);
                        this.f248460f = true;
                    } catch (Throwable th8) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFunctionMsgItem", th8, "convertFrom %s", columnNames[i16]);
                        String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (H == iHashCode) {
                    try {
                        this.field_version = cursor.getLong(i16);
                    } catch (Throwable th9) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFunctionMsgItem", th9, "convertFrom %s", columnNames[i16]);
                        String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (I == iHashCode) {
                    try {
                        this.field_preVersion = cursor.getLong(i16);
                    } catch (Throwable th10) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFunctionMsgItem", th10, "convertFrom %s", columnNames[i16]);
                        String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (f248453J == iHashCode) {
                    try {
                        this.field_retryinterval = cursor.getInt(i16);
                    } catch (Throwable th11) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFunctionMsgItem", th11, "convertFrom %s", columnNames[i16]);
                        String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (K == iHashCode) {
                    try {
                        this.field_reportid = cursor.getInt(i16);
                    } catch (Throwable th12) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFunctionMsgItem", th12, "convertFrom %s", columnNames[i16]);
                        String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (L == iHashCode) {
                    try {
                        this.field_successkey = cursor.getInt(i16);
                    } catch (Throwable th13) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFunctionMsgItem", th13, "convertFrom %s", columnNames[i16]);
                        String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (M == iHashCode) {
                    try {
                        this.field_failkey = cursor.getInt(i16);
                    } catch (Throwable th14) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFunctionMsgItem", th14, "convertFrom %s", columnNames[i16]);
                        String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (N == iHashCode) {
                    try {
                        this.field_finalfailkey = cursor.getInt(i16);
                    } catch (Throwable th15) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFunctionMsgItem", th15, "convertFrom %s", columnNames[i16]);
                        String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (P == iHashCode) {
                    try {
                        this.field_custombuff = cursor.getString(i16);
                    } catch (Throwable th16) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFunctionMsgItem", th16, "convertFrom %s", columnNames[i16]);
                        String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (Q == iHashCode) {
                    try {
                        byte[] blob = cursor.getBlob(i16);
                        if (blob != null && blob.length > 0) {
                            this.field_addMsg = (wq4.b4) new wq4.b4().parseFrom(blob);
                        }
                    } catch (Throwable th17) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFunctionMsgItem", th17, "convertFrom %s", columnNames[i16]);
                        String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (R == iHashCode) {
                    try {
                        this.field_status = cursor.getInt(i16);
                    } catch (Throwable th18) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFunctionMsgItem", th18, "convertFrom %s", columnNames[i16]);
                        String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (S == iHashCode) {
                    try {
                        if (cursor.getInt(i16) == 0) {
                            z16 = false;
                        }
                        this.field_needShow = z16;
                    } catch (Throwable th19) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFunctionMsgItem", th19, "convertFrom %s", columnNames[i16]);
                        String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (T == iHashCode) {
                    try {
                        this.field_defaultContent = cursor.getString(i16);
                    } catch (Throwable th20) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFunctionMsgItem", th20, "convertFrom %s", columnNames[i16]);
                        String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (U == iHashCode) {
                    try {
                        this.field_actionTime = cursor.getLong(i16);
                    } catch (Throwable th21) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFunctionMsgItem", th21, "convertFrom %s", columnNames[i16]);
                        String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (V == iHashCode) {
                    try {
                        this.field_delayTime = cursor.getLong(i16);
                    } catch (Throwable th22) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFunctionMsgItem", th22, "convertFrom %s", columnNames[i16]);
                        String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (W == iHashCode) {
                    try {
                        this.field_retryCount = cursor.getInt(i16);
                    } catch (Throwable th23) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFunctionMsgItem", th23, "convertFrom %s", columnNames[i16]);
                        String str18 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (X == iHashCode) {
                    try {
                        this.field_retryCountLimit = cursor.getInt(i16);
                    } catch (Throwable th24) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFunctionMsgItem", th24, "convertFrom %s", columnNames[i16]);
                        String str19 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (Y == iHashCode) {
                    try {
                        byte[] blob2 = cursor.getBlob(i16);
                        if (blob2 != null && blob2.length > 0) {
                            this.field_businessInfo = (xn) new xn().parseFrom(blob2);
                        }
                    } catch (Throwable th25) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFunctionMsgItem", th25, "convertFrom %s", columnNames[i16]);
                        String str20 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (Z == iHashCode) {
                    try {
                        this.field_opCode = cursor.getInt(i16);
                    } catch (Throwable th26) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFunctionMsgItem", th26, "convertFrom %s", columnNames[i16]);
                        String str21 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (f248455p0 == iHashCode) {
                    try {
                        byte[] blob3 = cursor.getBlob(i16);
                        if (blob3 != null && blob3.length > 0) {
                            this.field_addMsgs = (wq4.d4) new wq4.d4().parseFrom(blob3);
                        }
                    } catch (Throwable th27) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFunctionMsgItem", th27, "convertFrom %s", columnNames[i16]);
                        String str22 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (f248456x0 == iHashCode) {
                    this.systemRowid = cursor.getLong(i16);
                }
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f248458d) {
            contentValues.put("cgi", this.field_cgi);
        }
        if (this.f248459e) {
            contentValues.put("cmdid", Integer.valueOf(this.field_cmdid));
        }
        if (this.f248460f) {
            contentValues.put("functionmsgid", this.field_functionmsgid);
        }
        if (this.f248461g) {
            contentValues.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, Long.valueOf(this.field_version));
        }
        if (this.f248462h) {
            contentValues.put("preVersion", Long.valueOf(this.field_preVersion));
        }
        if (this.f248463i) {
            contentValues.put("retryinterval", Integer.valueOf(this.field_retryinterval));
        }
        if (this.f248464m) {
            contentValues.put("reportid", Integer.valueOf(this.field_reportid));
        }
        if (this.f248465n) {
            contentValues.put("successkey", Integer.valueOf(this.field_successkey));
        }
        if (this.f248466o) {
            contentValues.put("failkey", Integer.valueOf(this.field_failkey));
        }
        if (this.f248467p) {
            contentValues.put("finalfailkey", Integer.valueOf(this.field_finalfailkey));
        }
        if (this.f248468q) {
            contentValues.put("custombuff", this.field_custombuff);
        }
        if (this.f248469r) {
            wq4.b4 b4Var = this.field_addMsg;
            if (b4Var != null) {
                try {
                    contentValues.put("addMsg", b4Var.toByteArray());
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFunctionMsgItem", e16.getMessage(), null);
                }
            } else {
                contentValues.put("addMsg", (byte[]) null);
            }
        }
        if (this.f248470s) {
            contentValues.put("status", Integer.valueOf(this.field_status));
        }
        if (this.f248471t) {
            if (this.field_needShow) {
                contentValues.put("needShow", (Integer) 1);
            } else {
                contentValues.put("needShow", (Integer) 0);
            }
        }
        if (this.f248472u) {
            contentValues.put("defaultContent", this.field_defaultContent);
        }
        if (this.f248473v) {
            contentValues.put("actionTime", Long.valueOf(this.field_actionTime));
        }
        if (this.f248474w) {
            contentValues.put("delayTime", Long.valueOf(this.field_delayTime));
        }
        if (this.f248475x) {
            contentValues.put("retryCount", Integer.valueOf(this.field_retryCount));
        }
        if (this.f248476y) {
            contentValues.put("retryCountLimit", Integer.valueOf(this.field_retryCountLimit));
        }
        if (this.f248477z) {
            xn xnVar = this.field_businessInfo;
            if (xnVar != null) {
                try {
                    contentValues.put("businessInfo", xnVar.toByteArray());
                } catch (IOException e17) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFunctionMsgItem", e17.getMessage(), null);
                }
            } else {
                contentValues.put("businessInfo", (byte[]) null);
            }
        }
        if (this.A) {
            contentValues.put("opCode", Integer.valueOf(this.field_opCode));
        }
        if (this.B) {
            wq4.d4 d4Var = this.field_addMsgs;
            if (d4Var != null) {
                try {
                    contentValues.put("addMsgs", d4Var.toByteArray());
                } catch (IOException e18) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFunctionMsgItem", e18.getMessage(), null);
                }
            } else {
                contentValues.put("addMsgs", (byte[]) null);
            }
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFunctionMsgItem", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS FunctionMsgItem ( ");
        ht4.e0 e0Var = f248457y0;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : D) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFunctionMsgItem", "createTableSql %s", str2);
            i0Var.i("FunctionMsgItem", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "FunctionMsgItem", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFunctionMsgItem", "updateTableSql %s", str3);
            i0Var.i("FunctionMsgItem", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFunctionMsgItem", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f248457y0;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f248454l1;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_functionmsgid;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return C;
    }

    @Override // ht4.f0
    public String getTableName() {
        return C.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("cgi")) {
            this.field_cgi = contentValues.getAsString("cgi");
            if (z16) {
                this.f248458d = true;
            }
        }
        if (contentValues.containsKey("cmdid")) {
            this.field_cmdid = contentValues.getAsInteger("cmdid").intValue();
            if (z16) {
                this.f248459e = true;
            }
        }
        if (contentValues.containsKey("functionmsgid")) {
            this.field_functionmsgid = contentValues.getAsString("functionmsgid");
            if (z16) {
                this.f248460f = true;
            }
        }
        if (contentValues.containsKey(ProviderConstants.API_COLNAME_FEATURE_VERSION)) {
            this.field_version = contentValues.getAsLong(ProviderConstants.API_COLNAME_FEATURE_VERSION).longValue();
            if (z16) {
                this.f248461g = true;
            }
        }
        if (contentValues.containsKey("preVersion")) {
            this.field_preVersion = contentValues.getAsLong("preVersion").longValue();
            if (z16) {
                this.f248462h = true;
            }
        }
        if (contentValues.containsKey("retryinterval")) {
            this.field_retryinterval = contentValues.getAsInteger("retryinterval").intValue();
            if (z16) {
                this.f248463i = true;
            }
        }
        if (contentValues.containsKey("reportid")) {
            this.field_reportid = contentValues.getAsInteger("reportid").intValue();
            if (z16) {
                this.f248464m = true;
            }
        }
        if (contentValues.containsKey("successkey")) {
            this.field_successkey = contentValues.getAsInteger("successkey").intValue();
            if (z16) {
                this.f248465n = true;
            }
        }
        if (contentValues.containsKey("failkey")) {
            this.field_failkey = contentValues.getAsInteger("failkey").intValue();
            if (z16) {
                this.f248466o = true;
            }
        }
        if (contentValues.containsKey("finalfailkey")) {
            this.field_finalfailkey = contentValues.getAsInteger("finalfailkey").intValue();
            if (z16) {
                this.f248467p = true;
            }
        }
        if (contentValues.containsKey("custombuff")) {
            this.field_custombuff = contentValues.getAsString("custombuff");
            if (z16) {
                this.f248468q = true;
            }
        }
        if (contentValues.containsKey("addMsg")) {
            try {
                byte[] asByteArray = contentValues.getAsByteArray("addMsg");
                if (asByteArray != null && asByteArray.length > 0) {
                    this.field_addMsg = (wq4.b4) new wq4.b4().parseFrom(asByteArray);
                    if (z16) {
                        this.f248469r = true;
                    }
                }
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFunctionMsgItem", e16.getMessage(), null);
            }
        }
        if (contentValues.containsKey("status")) {
            this.field_status = contentValues.getAsInteger("status").intValue();
            if (z16) {
                this.f248470s = true;
            }
        }
        if (contentValues.containsKey("needShow")) {
            this.field_needShow = contentValues.getAsInteger("needShow").intValue() != 0;
            if (z16) {
                this.f248471t = true;
            }
        }
        if (contentValues.containsKey("defaultContent")) {
            this.field_defaultContent = contentValues.getAsString("defaultContent");
            if (z16) {
                this.f248472u = true;
            }
        }
        if (contentValues.containsKey("actionTime")) {
            this.field_actionTime = contentValues.getAsLong("actionTime").longValue();
            if (z16) {
                this.f248473v = true;
            }
        }
        if (contentValues.containsKey("delayTime")) {
            this.field_delayTime = contentValues.getAsLong("delayTime").longValue();
            if (z16) {
                this.f248474w = true;
            }
        }
        if (contentValues.containsKey("retryCount")) {
            this.field_retryCount = contentValues.getAsInteger("retryCount").intValue();
            if (z16) {
                this.f248475x = true;
            }
        }
        if (contentValues.containsKey("retryCountLimit")) {
            this.field_retryCountLimit = contentValues.getAsInteger("retryCountLimit").intValue();
            if (z16) {
                this.f248476y = true;
            }
        }
        if (contentValues.containsKey("businessInfo")) {
            try {
                byte[] asByteArray2 = contentValues.getAsByteArray("businessInfo");
                if (asByteArray2 != null && asByteArray2.length > 0) {
                    this.field_businessInfo = (xn) new xn().parseFrom(asByteArray2);
                    if (z16) {
                        this.f248477z = true;
                    }
                }
            } catch (IOException e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFunctionMsgItem", e17.getMessage(), null);
            }
        }
        if (contentValues.containsKey("opCode")) {
            this.field_opCode = contentValues.getAsInteger("opCode").intValue();
            if (z16) {
                this.A = true;
            }
        }
        if (contentValues.containsKey("addMsgs")) {
            try {
                byte[] asByteArray3 = contentValues.getAsByteArray("addMsgs");
                if (asByteArray3 != null && asByteArray3.length > 0) {
                    this.field_addMsgs = (wq4.d4) new wq4.d4().parseFrom(asByteArray3);
                    if (z16) {
                        this.B = true;
                    }
                }
            } catch (IOException e18) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFunctionMsgItem", e18.getMessage(), null);
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
