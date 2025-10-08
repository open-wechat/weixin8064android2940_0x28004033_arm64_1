package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class u1 extends ht4.f0 {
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
    public static final ht4.e0 f252765J;
    public static final kt4.e K;

    /* renamed from: p */
    public static final lt4.i0 f252766p;

    /* renamed from: q */
    public static final lt4.a f252767q;

    /* renamed from: r */
    public static final lt4.a f252768r;

    /* renamed from: s */
    public static final lt4.a f252769s;

    /* renamed from: t */
    public static final lt4.a f252770t;

    /* renamed from: u */
    public static final lt4.a f252771u;

    /* renamed from: v */
    public static final lt4.a f252772v;

    /* renamed from: w */
    public static final lt4.a f252773w;

    /* renamed from: x */
    public static final lt4.a f252774x;

    /* renamed from: y */
    public static final String[] f252775y;

    /* renamed from: z */
    public static final int f252776z;
    private int field_InteractiveMode;
    private String field_menu;
    private String field_openIMCustomInfo;
    private String field_openIMDescId;
    private String field_openIMId;
    private String field_profileInfoDetail;
    private String field_serviceAgreement;
    private long field_toolbarFlag;
    private String field_userName;

    /* renamed from: d */
    public boolean f252777d = false;

    /* renamed from: e */
    public boolean f252778e = false;

    /* renamed from: f */
    public boolean f252779f = false;

    /* renamed from: g */
    public boolean f252780g = false;

    /* renamed from: h */
    public boolean f252781h = false;

    /* renamed from: i */
    public boolean f252782i = false;

    /* renamed from: m */
    public boolean f252783m = false;

    /* renamed from: n */
    public boolean f252784n = false;

    /* renamed from: o */
    public boolean f252785o = false;

    static {
        lt4.i0 i0Var = new lt4.i0("ChatBotConfig");
        f252766p = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f252767q = new lt4.a("userName", "string", tableName, "");
        f252768r = new lt4.a("menu", "string", tableName, "");
        f252769s = new lt4.a("profileInfoDetail", "string", tableName, "");
        f252770t = new lt4.a("serviceAgreement", "string", tableName, "");
        f252771u = new lt4.a("toolbarFlag", "long", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f252772v = new lt4.a("openIMId", "string", tableName, "");
        f252773w = new lt4.a("openIMDescId", "string", tableName, "");
        f252774x = new lt4.a("openIMCustomInfo", "string", tableName, "");
        f252775y = new String[0];
        f252776z = -266666762;
        A = 3347807;
        B = -1369123544;
        C = 472082133;
        D = 1815398791;
        E = -1862536315;
        F = -505001303;
        G = -1833275878;
        H = -905768115;
        I = 108705909;
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[9];
        String[] strArr = new String[10];
        e0Var.f264827c = strArr;
        strArr[0] = "userName";
        e0Var.f264828d.put("userName", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "userName";
        e0Var.f264827c[1] = "menu";
        e0Var.f264828d.put("menu", "TEXT");
        e0Var.f264827c[2] = "profileInfoDetail";
        e0Var.f264828d.put("profileInfoDetail", "TEXT");
        e0Var.f264827c[3] = "serviceAgreement";
        e0Var.f264828d.put("serviceAgreement", "TEXT");
        e0Var.f264827c[4] = "toolbarFlag";
        e0Var.f264828d.put("toolbarFlag", "LONG");
        e0Var.f264827c[5] = "InteractiveMode";
        e0Var.f264828d.put("InteractiveMode", "INTEGER");
        e0Var.f264827c[6] = "openIMId";
        e0Var.f264828d.put("openIMId", "TEXT");
        e0Var.f264827c[7] = "openIMDescId";
        e0Var.f264828d.put("openIMDescId", "TEXT");
        e0Var.f264827c[8] = "openIMCustomInfo";
        e0Var.f264828d.put("openIMCustomInfo", "TEXT");
        e0Var.f264827c[9] = "rowid";
        e0Var.f264829e = " userName TEXT PRIMARY KEY ,  menu TEXT,  profileInfoDetail TEXT,  serviceAgreement TEXT,  toolbarFlag LONG,  InteractiveMode INTEGER,  openIMId TEXT,  openIMDescId TEXT,  openIMCustomInfo TEXT";
        if (e0Var.f264826b == null) {
            e0Var.f264826b = "rowid";
        }
        f252765J = e0Var;
        K = new kt4.e();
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
            if (f252776z == iHashCode) {
                try {
                    this.field_userName = cursor.getString(i16);
                    this.f252777d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChatBotConfig", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_menu = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChatBotConfig", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_profileInfoDetail = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChatBotConfig", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    this.field_serviceAgreement = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChatBotConfig", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_toolbarFlag = cursor.getLong(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChatBotConfig", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    this.field_InteractiveMode = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChatBotConfig", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_openIMId = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChatBotConfig", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    this.field_openIMDescId = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChatBotConfig", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_openIMCustomInfo = cursor.getString(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChatBotConfig", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f252777d) {
            contentValues.put("userName", this.field_userName);
        }
        if (this.f252778e) {
            contentValues.put("menu", this.field_menu);
        }
        if (this.f252779f) {
            contentValues.put("profileInfoDetail", this.field_profileInfoDetail);
        }
        if (this.f252780g) {
            contentValues.put("serviceAgreement", this.field_serviceAgreement);
        }
        if (this.f252781h) {
            contentValues.put("toolbarFlag", Long.valueOf(this.field_toolbarFlag));
        }
        if (this.f252782i) {
            contentValues.put("InteractiveMode", Integer.valueOf(this.field_InteractiveMode));
        }
        if (this.f252783m) {
            contentValues.put("openIMId", this.field_openIMId);
        }
        if (this.f252784n) {
            contentValues.put("openIMDescId", this.field_openIMDescId);
        }
        if (this.f252785o) {
            contentValues.put("openIMCustomInfo", this.field_openIMCustomInfo);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseChatBotConfig", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS ChatBotConfig ( ");
        ht4.e0 e0Var = f252765J;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f252775y) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseChatBotConfig", "createTableSql %s", str2);
            i0Var.i("ChatBotConfig", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "ChatBotConfig", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseChatBotConfig", "updateTableSql %s", str3);
            i0Var.i("ChatBotConfig", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseChatBotConfig", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f252765J;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return K;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_userName;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f252766p;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f252766p.f300486a;
    }

    public void setUserName(String str) {
        this.field_userName = str;
        this.f252777d = true;
    }

    public ContentValues y0() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("userName", this.field_userName);
        contentValues.put("menu", this.field_menu);
        contentValues.put("profileInfoDetail", this.field_profileInfoDetail);
        contentValues.put("serviceAgreement", this.field_serviceAgreement);
        contentValues.put("toolbarFlag", Long.valueOf(this.field_toolbarFlag));
        contentValues.put("InteractiveMode", Integer.valueOf(this.field_InteractiveMode));
        contentValues.put("openIMId", this.field_openIMId);
        contentValues.put("openIMDescId", this.field_openIMDescId);
        contentValues.put("openIMCustomInfo", this.field_openIMCustomInfo);
        long j16 = this.systemRowid;
        if (j16 > 0) {
            contentValues.put("rowid", Long.valueOf(j16));
        }
        return contentValues;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("userName")) {
            this.field_userName = contentValues.getAsString("userName");
            if (z16) {
                this.f252777d = true;
            }
        }
        if (contentValues.containsKey("menu")) {
            this.field_menu = contentValues.getAsString("menu");
            if (z16) {
                this.f252778e = true;
            }
        }
        if (contentValues.containsKey("profileInfoDetail")) {
            this.field_profileInfoDetail = contentValues.getAsString("profileInfoDetail");
            if (z16) {
                this.f252779f = true;
            }
        }
        if (contentValues.containsKey("serviceAgreement")) {
            this.field_serviceAgreement = contentValues.getAsString("serviceAgreement");
            if (z16) {
                this.f252780g = true;
            }
        }
        if (contentValues.containsKey("toolbarFlag")) {
            this.field_toolbarFlag = contentValues.getAsLong("toolbarFlag").longValue();
            if (z16) {
                this.f252781h = true;
            }
        }
        if (contentValues.containsKey("InteractiveMode")) {
            this.field_InteractiveMode = contentValues.getAsInteger("InteractiveMode").intValue();
            if (z16) {
                this.f252782i = true;
            }
        }
        if (contentValues.containsKey("openIMId")) {
            this.field_openIMId = contentValues.getAsString("openIMId");
            if (z16) {
                this.f252783m = true;
            }
        }
        if (contentValues.containsKey("openIMDescId")) {
            this.field_openIMDescId = contentValues.getAsString("openIMDescId");
            if (z16) {
                this.f252784n = true;
            }
        }
        if (contentValues.containsKey("openIMCustomInfo")) {
            this.field_openIMCustomInfo = contentValues.getAsString("openIMCustomInfo");
            if (z16) {
                this.f252785o = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
