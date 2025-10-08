package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class a1 extends ht4.f0 {
    public static final int A;
    public static final int B;
    public static final int C;
    public static final int D;
    public static final int E;
    public static final int F;
    public static final int G;
    public static final int H;
    public static final int I;

    /* renamed from: J, reason: collision with root package name */
    public static final int f248099J;
    public static final int K;
    public static final int L;
    public static final int M;
    public static final int N;
    public static final int P;
    public static final int Q;
    public static final int R;
    public static final ht4.e0 S;
    public static final kt4.e T;

    /* renamed from: x, reason: collision with root package name */
    public static final lt4.i0 f248100x;

    /* renamed from: y, reason: collision with root package name */
    public static final String[] f248101y;

    /* renamed from: z, reason: collision with root package name */
    public static final int f248102z;
    public boolean field_chatOpen;
    public boolean field_hide_colleage_invite;
    public boolean field_hide_create_chat;
    public boolean field_hide_mod_chat_member;
    public int field_qyUin;
    public byte[] field_raw_attrs;
    public boolean field_show_confirm;
    public boolean field_use_preset_banner_tips;
    public int field_userFlag;
    public String field_userName;
    public int field_userType;
    public int field_userUin;
    public long field_wwCorpId;
    public int field_wwExposeTimes;
    public int field_wwMaxExposeTimes;
    public int field_wwUnreadCnt;
    public long field_wwUserVid;

    /* renamed from: d, reason: collision with root package name */
    public boolean f248103d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f248104e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f248105f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f248106g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f248107h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f248108i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f248109m = true;

    /* renamed from: n, reason: collision with root package name */
    public boolean f248110n = true;

    /* renamed from: o, reason: collision with root package name */
    public boolean f248111o = true;

    /* renamed from: p, reason: collision with root package name */
    public boolean f248112p = true;

    /* renamed from: q, reason: collision with root package name */
    public boolean f248113q = true;

    /* renamed from: r, reason: collision with root package name */
    public boolean f248114r = true;

    /* renamed from: s, reason: collision with root package name */
    public boolean f248115s = true;

    /* renamed from: t, reason: collision with root package name */
    public boolean f248116t = true;

    /* renamed from: u, reason: collision with root package name */
    public boolean f248117u = true;

    /* renamed from: v, reason: collision with root package name */
    public boolean f248118v = true;

    /* renamed from: w, reason: collision with root package name */
    public boolean f248119w = true;

    static {
        lt4.i0 i0Var = new lt4.i0("BizEnterprise");
        f248100x = i0Var;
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
        f248101y = new String[0];
        f248102z = -266666762;
        A = 108047634;
        B = -147142513;
        C = -266894889;
        D = 1941392098;
        E = -1951888162;
        F = 1498925413;
        G = -1880172218;
        H = -266464859;
        I = 1437254082;
        f248099J = -497938374;
        K = -1902240898;
        L = -1180598077;
        M = -1878109890;
        N = 1894056615;
        P = -1622122235;
        Q = -1585790517;
        R = 108705909;
        S = initAutoDBInfo(a1.class);
        T = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[17];
        String[] strArr = new String[18];
        e0Var.f264827c = strArr;
        strArr[0] = "userName";
        e0Var.f264828d.put("userName", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "userName";
        e0Var.f264827c[1] = "qyUin";
        e0Var.f264828d.put("qyUin", "INTEGER");
        e0Var.f264827c[2] = "userUin";
        e0Var.f264828d.put("userUin", "INTEGER");
        e0Var.f264827c[3] = "userFlag";
        e0Var.f264828d.put("userFlag", "INTEGER");
        e0Var.f264827c[4] = "wwExposeTimes";
        e0Var.f264828d.put("wwExposeTimes", "INTEGER");
        e0Var.f264827c[5] = "wwMaxExposeTimes";
        e0Var.f264828d.put("wwMaxExposeTimes", "INTEGER");
        e0Var.f264827c[6] = "wwCorpId";
        e0Var.f264828d.put("wwCorpId", "LONG");
        e0Var.f264827c[7] = "wwUserVid";
        e0Var.f264828d.put("wwUserVid", "LONG");
        e0Var.f264827c[8] = "userType";
        e0Var.f264828d.put("userType", "INTEGER");
        e0Var.f264827c[9] = "chatOpen";
        e0Var.f264828d.put("chatOpen", "INTEGER");
        e0Var.f264827c[10] = "wwUnreadCnt";
        e0Var.f264828d.put("wwUnreadCnt", "INTEGER default '0' ");
        e0Var.f264827c[11] = "show_confirm";
        e0Var.f264828d.put("show_confirm", "INTEGER");
        e0Var.f264827c[12] = "use_preset_banner_tips";
        e0Var.f264828d.put("use_preset_banner_tips", "INTEGER");
        e0Var.f264827c[13] = "hide_create_chat";
        e0Var.f264828d.put("hide_create_chat", "INTEGER");
        e0Var.f264827c[14] = "hide_mod_chat_member";
        e0Var.f264828d.put("hide_mod_chat_member", "INTEGER");
        e0Var.f264827c[15] = "hide_colleage_invite";
        e0Var.f264828d.put("hide_colleage_invite", "INTEGER default 'true' ");
        e0Var.f264827c[16] = "raw_attrs";
        e0Var.f264828d.put("raw_attrs", "BLOB");
        e0Var.f264827c[17] = "rowid";
        e0Var.f264829e = " userName TEXT PRIMARY KEY ,  qyUin INTEGER,  userUin INTEGER,  userFlag INTEGER,  wwExposeTimes INTEGER,  wwMaxExposeTimes INTEGER,  wwCorpId LONG,  wwUserVid LONG,  userType INTEGER,  chatOpen INTEGER,  wwUnreadCnt INTEGER default '0' ,  show_confirm INTEGER,  use_preset_banner_tips INTEGER,  hide_create_chat INTEGER,  hide_mod_chat_member INTEGER,  hide_colleage_invite INTEGER default 'true' ,  raw_attrs BLOB";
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
            if (f248102z == iHashCode) {
                try {
                    this.field_userName = cursor.getString(i16);
                    this.f248103d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizEnterprise", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_qyUin = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizEnterprise", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_userUin = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizEnterprise", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    this.field_userFlag = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizEnterprise", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_wwExposeTimes = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizEnterprise", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    this.field_wwMaxExposeTimes = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizEnterprise", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_wwCorpId = cursor.getLong(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizEnterprise", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    this.field_wwUserVid = cursor.getLong(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizEnterprise", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_userType = cursor.getInt(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizEnterprise", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_chatOpen = z16;
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizEnterprise", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248099J == iHashCode) {
                try {
                    this.field_wwUnreadCnt = cursor.getInt(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizEnterprise", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_show_confirm = z16;
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizEnterprise", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (L == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_use_preset_banner_tips = z16;
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizEnterprise", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (M == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_hide_create_chat = z16;
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizEnterprise", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (N == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_hide_mod_chat_member = z16;
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizEnterprise", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (P == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_hide_colleage_invite = z16;
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizEnterprise", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Q == iHashCode) {
                try {
                    this.field_raw_attrs = cursor.getBlob(i16);
                } catch (Throwable th22) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizEnterprise", th22, "convertFrom %s", columnNames[i16]);
                    String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (R == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f248103d) {
            contentValues.put("userName", this.field_userName);
        }
        if (this.f248104e) {
            contentValues.put("qyUin", Integer.valueOf(this.field_qyUin));
        }
        if (this.f248105f) {
            contentValues.put("userUin", Integer.valueOf(this.field_userUin));
        }
        if (this.f248106g) {
            contentValues.put("userFlag", Integer.valueOf(this.field_userFlag));
        }
        if (this.f248107h) {
            contentValues.put("wwExposeTimes", Integer.valueOf(this.field_wwExposeTimes));
        }
        if (this.f248108i) {
            contentValues.put("wwMaxExposeTimes", Integer.valueOf(this.field_wwMaxExposeTimes));
        }
        if (this.f248109m) {
            contentValues.put("wwCorpId", Long.valueOf(this.field_wwCorpId));
        }
        if (this.f248110n) {
            contentValues.put("wwUserVid", Long.valueOf(this.field_wwUserVid));
        }
        if (this.f248111o) {
            contentValues.put("userType", Integer.valueOf(this.field_userType));
        }
        if (this.f248112p) {
            if (this.field_chatOpen) {
                contentValues.put("chatOpen", (Integer) 1);
            } else {
                contentValues.put("chatOpen", (Integer) 0);
            }
        }
        if (this.f248113q) {
            contentValues.put("wwUnreadCnt", Integer.valueOf(this.field_wwUnreadCnt));
        }
        if (this.f248114r) {
            if (this.field_show_confirm) {
                contentValues.put("show_confirm", (Integer) 1);
            } else {
                contentValues.put("show_confirm", (Integer) 0);
            }
        }
        if (this.f248115s) {
            if (this.field_use_preset_banner_tips) {
                contentValues.put("use_preset_banner_tips", (Integer) 1);
            } else {
                contentValues.put("use_preset_banner_tips", (Integer) 0);
            }
        }
        if (this.f248116t) {
            if (this.field_hide_create_chat) {
                contentValues.put("hide_create_chat", (Integer) 1);
            } else {
                contentValues.put("hide_create_chat", (Integer) 0);
            }
        }
        if (this.f248117u) {
            if (this.field_hide_mod_chat_member) {
                contentValues.put("hide_mod_chat_member", (Integer) 1);
            } else {
                contentValues.put("hide_mod_chat_member", (Integer) 0);
            }
        }
        if (this.f248118v) {
            if (this.field_hide_colleage_invite) {
                contentValues.put("hide_colleage_invite", (Integer) 1);
            } else {
                contentValues.put("hide_colleage_invite", (Integer) 0);
            }
        }
        if (this.f248119w) {
            contentValues.put("raw_attrs", this.field_raw_attrs);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseBizEnterprise", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS BizEnterprise ( ");
        ht4.e0 e0Var = S;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f248101y) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBizEnterprise", "createTableSql %s", str2);
            i0Var.i("BizEnterprise", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "BizEnterprise", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBizEnterprise", "updateTableSql %s", str3);
            i0Var.i("BizEnterprise", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBizEnterprise", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return S;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return T;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_userName;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f248100x;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f248100x.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("userName")) {
            this.field_userName = contentValues.getAsString("userName");
            if (z16) {
                this.f248103d = true;
            }
        }
        if (contentValues.containsKey("qyUin")) {
            this.field_qyUin = contentValues.getAsInteger("qyUin").intValue();
            if (z16) {
                this.f248104e = true;
            }
        }
        if (contentValues.containsKey("userUin")) {
            this.field_userUin = contentValues.getAsInteger("userUin").intValue();
            if (z16) {
                this.f248105f = true;
            }
        }
        if (contentValues.containsKey("userFlag")) {
            this.field_userFlag = contentValues.getAsInteger("userFlag").intValue();
            if (z16) {
                this.f248106g = true;
            }
        }
        if (contentValues.containsKey("wwExposeTimes")) {
            this.field_wwExposeTimes = contentValues.getAsInteger("wwExposeTimes").intValue();
            if (z16) {
                this.f248107h = true;
            }
        }
        if (contentValues.containsKey("wwMaxExposeTimes")) {
            this.field_wwMaxExposeTimes = contentValues.getAsInteger("wwMaxExposeTimes").intValue();
            if (z16) {
                this.f248108i = true;
            }
        }
        if (contentValues.containsKey("wwCorpId")) {
            this.field_wwCorpId = contentValues.getAsLong("wwCorpId").longValue();
            if (z16) {
                this.f248109m = true;
            }
        }
        if (contentValues.containsKey("wwUserVid")) {
            this.field_wwUserVid = contentValues.getAsLong("wwUserVid").longValue();
            if (z16) {
                this.f248110n = true;
            }
        }
        if (contentValues.containsKey("userType")) {
            this.field_userType = contentValues.getAsInteger("userType").intValue();
            if (z16) {
                this.f248111o = true;
            }
        }
        if (contentValues.containsKey("chatOpen")) {
            this.field_chatOpen = contentValues.getAsInteger("chatOpen").intValue() != 0;
            if (z16) {
                this.f248112p = true;
            }
        }
        if (contentValues.containsKey("wwUnreadCnt")) {
            this.field_wwUnreadCnt = contentValues.getAsInteger("wwUnreadCnt").intValue();
            if (z16) {
                this.f248113q = true;
            }
        }
        if (contentValues.containsKey("show_confirm")) {
            this.field_show_confirm = contentValues.getAsInteger("show_confirm").intValue() != 0;
            if (z16) {
                this.f248114r = true;
            }
        }
        if (contentValues.containsKey("use_preset_banner_tips")) {
            this.field_use_preset_banner_tips = contentValues.getAsInteger("use_preset_banner_tips").intValue() != 0;
            if (z16) {
                this.f248115s = true;
            }
        }
        if (contentValues.containsKey("hide_create_chat")) {
            this.field_hide_create_chat = contentValues.getAsInteger("hide_create_chat").intValue() != 0;
            if (z16) {
                this.f248116t = true;
            }
        }
        if (contentValues.containsKey("hide_mod_chat_member")) {
            this.field_hide_mod_chat_member = contentValues.getAsInteger("hide_mod_chat_member").intValue() != 0;
            if (z16) {
                this.f248117u = true;
            }
        }
        if (contentValues.containsKey("hide_colleage_invite")) {
            this.field_hide_colleage_invite = contentValues.getAsInteger("hide_colleage_invite").intValue() != 0;
            if (z16) {
                this.f248118v = true;
            }
        }
        if (contentValues.containsKey("raw_attrs")) {
            this.field_raw_attrs = contentValues.getAsByteArray("raw_attrs");
            if (z16) {
                this.f248119w = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
