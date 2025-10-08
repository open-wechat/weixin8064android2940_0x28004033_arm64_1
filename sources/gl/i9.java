package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class i9 extends ht4.f0 {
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
    public static final int f250135J;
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
    public static final lt4.i0 f250136x;

    /* renamed from: y, reason: collision with root package name */
    public static final String[] f250137y;

    /* renamed from: z, reason: collision with root package name */
    public static final int f250138z;
    public String field_allArticleWording;
    public String field_banReason;
    public String field_bizAccountListStr;
    public long field_cacheTime;
    public String field_decryptUserName;
    public int field_friendSubscribeCount;
    public int field_hiddenAvatar;
    public int field_hiddenButtonBeforeFocus;
    public String field_historyArticlesUrl;
    public String field_messageListStr;
    public String field_newBanReason;
    public int field_originalArticleCount;
    public String field_serviceInfoListStr;
    public int field_showRecommendArticle;
    public int field_showService;
    public int field_userRole;
    public String field_username;

    /* renamed from: d, reason: collision with root package name */
    public boolean f250139d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f250140e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f250141f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f250142g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f250143h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f250144i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f250145m = true;

    /* renamed from: n, reason: collision with root package name */
    public boolean f250146n = true;

    /* renamed from: o, reason: collision with root package name */
    public boolean f250147o = true;

    /* renamed from: p, reason: collision with root package name */
    public boolean f250148p = true;

    /* renamed from: q, reason: collision with root package name */
    public boolean f250149q = true;

    /* renamed from: r, reason: collision with root package name */
    public boolean f250150r = true;

    /* renamed from: s, reason: collision with root package name */
    public boolean f250151s = true;

    /* renamed from: t, reason: collision with root package name */
    public boolean f250152t = true;

    /* renamed from: u, reason: collision with root package name */
    public boolean f250153u = true;

    /* renamed from: v, reason: collision with root package name */
    public boolean f250154v = true;

    /* renamed from: w, reason: collision with root package name */
    public boolean f250155w = true;

    static {
        lt4.i0 i0Var = new lt4.i0("ProfileInfo");
        f250136x = i0Var;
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
        f250137y = new String[0];
        f250138z = -265713450;
        A = 1600383530;
        B = 1975266339;
        C = 2141634243;
        D = 1503253694;
        E = -266534175;
        F = 1797026611;
        G = 1525468599;
        H = -1922654984;
        I = 1039022764;
        f250135J = -518280656;
        K = 844465593;
        L = -553589393;
        M = 1127144867;
        N = -1245715549;
        P = 539612541;
        Q = 2101460339;
        R = 108705909;
        S = initAutoDBInfo(i9.class);
        T = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[17];
        String[] strArr = new String[18];
        e0Var.f264827c = strArr;
        strArr[0] = d4.COL_USERNAME;
        e0Var.f264828d.put(d4.COL_USERNAME, "TEXT PRIMARY KEY ");
        e0Var.f264826b = d4.COL_USERNAME;
        e0Var.f264827c[1] = "originalArticleCount";
        e0Var.f264828d.put("originalArticleCount", "INTEGER default '1' ");
        e0Var.f264827c[2] = "friendSubscribeCount";
        e0Var.f264828d.put("friendSubscribeCount", "INTEGER default '1' ");
        e0Var.f264827c[3] = "allArticleWording";
        e0Var.f264828d.put("allArticleWording", "TEXT");
        e0Var.f264827c[4] = "historyArticlesUrl";
        e0Var.f264828d.put("historyArticlesUrl", "TEXT");
        e0Var.f264827c[5] = "userRole";
        e0Var.f264828d.put("userRole", "INTEGER default '1' ");
        e0Var.f264827c[6] = "banReason";
        e0Var.f264828d.put("banReason", "TEXT");
        e0Var.f264827c[7] = "showRecommendArticle";
        e0Var.f264828d.put("showRecommendArticle", "INTEGER default '0' ");
        e0Var.f264827c[8] = "showService";
        e0Var.f264828d.put("showService", "INTEGER default '0' ");
        e0Var.f264827c[9] = "messageListStr";
        e0Var.f264828d.put("messageListStr", "TEXT");
        e0Var.f264827c[10] = "serviceInfoListStr";
        e0Var.f264828d.put("serviceInfoListStr", "TEXT");
        e0Var.f264827c[11] = "bizAccountListStr";
        e0Var.f264828d.put("bizAccountListStr", "TEXT");
        e0Var.f264827c[12] = "cacheTime";
        e0Var.f264828d.put("cacheTime", "LONG default '0' ");
        e0Var.f264827c[13] = "decryptUserName";
        e0Var.f264828d.put("decryptUserName", "TEXT default '' ");
        e0Var.f264827c[14] = "hiddenAvatar";
        e0Var.f264828d.put("hiddenAvatar", "INTEGER default '0' ");
        e0Var.f264827c[15] = "hiddenButtonBeforeFocus";
        e0Var.f264828d.put("hiddenButtonBeforeFocus", "INTEGER default '0' ");
        e0Var.f264827c[16] = "newBanReason";
        e0Var.f264828d.put("newBanReason", "TEXT");
        e0Var.f264827c[17] = "rowid";
        e0Var.f264829e = " username TEXT PRIMARY KEY ,  originalArticleCount INTEGER default '1' ,  friendSubscribeCount INTEGER default '1' ,  allArticleWording TEXT,  historyArticlesUrl TEXT,  userRole INTEGER default '1' ,  banReason TEXT,  showRecommendArticle INTEGER default '0' ,  showService INTEGER default '0' ,  messageListStr TEXT,  serviceInfoListStr TEXT,  bizAccountListStr TEXT,  cacheTime LONG default '0' ,  decryptUserName TEXT default '' ,  hiddenAvatar INTEGER default '0' ,  hiddenButtonBeforeFocus INTEGER default '0' ,  newBanReason TEXT";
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
            if (f250138z == iHashCode) {
                try {
                    this.field_username = cursor.getString(i16);
                    this.f250139d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseProfileInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_originalArticleCount = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseProfileInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_friendSubscribeCount = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseProfileInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    this.field_allArticleWording = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseProfileInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_historyArticlesUrl = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseProfileInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    this.field_userRole = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseProfileInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_banReason = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseProfileInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    this.field_showRecommendArticle = cursor.getInt(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseProfileInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_showService = cursor.getInt(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseProfileInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I == iHashCode) {
                try {
                    this.field_messageListStr = cursor.getString(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseProfileInfo", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250135J == iHashCode) {
                try {
                    this.field_serviceInfoListStr = cursor.getString(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseProfileInfo", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K == iHashCode) {
                try {
                    this.field_bizAccountListStr = cursor.getString(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseProfileInfo", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (L == iHashCode) {
                try {
                    this.field_cacheTime = cursor.getLong(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseProfileInfo", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (M == iHashCode) {
                try {
                    this.field_decryptUserName = cursor.getString(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseProfileInfo", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (N == iHashCode) {
                try {
                    this.field_hiddenAvatar = cursor.getInt(i16);
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseProfileInfo", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (P == iHashCode) {
                try {
                    this.field_hiddenButtonBeforeFocus = cursor.getInt(i16);
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseProfileInfo", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Q == iHashCode) {
                try {
                    this.field_newBanReason = cursor.getString(i16);
                } catch (Throwable th22) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseProfileInfo", th22, "convertFrom %s", columnNames[i16]);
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
        if (this.f250139d) {
            contentValues.put(d4.COL_USERNAME, this.field_username);
        }
        if (this.f250140e) {
            contentValues.put("originalArticleCount", Integer.valueOf(this.field_originalArticleCount));
        }
        if (this.f250141f) {
            contentValues.put("friendSubscribeCount", Integer.valueOf(this.field_friendSubscribeCount));
        }
        if (this.f250142g) {
            contentValues.put("allArticleWording", this.field_allArticleWording);
        }
        if (this.f250143h) {
            contentValues.put("historyArticlesUrl", this.field_historyArticlesUrl);
        }
        if (this.f250144i) {
            contentValues.put("userRole", Integer.valueOf(this.field_userRole));
        }
        if (this.f250145m) {
            contentValues.put("banReason", this.field_banReason);
        }
        if (this.f250146n) {
            contentValues.put("showRecommendArticle", Integer.valueOf(this.field_showRecommendArticle));
        }
        if (this.f250147o) {
            contentValues.put("showService", Integer.valueOf(this.field_showService));
        }
        if (this.f250148p) {
            contentValues.put("messageListStr", this.field_messageListStr);
        }
        if (this.f250149q) {
            contentValues.put("serviceInfoListStr", this.field_serviceInfoListStr);
        }
        if (this.f250150r) {
            contentValues.put("bizAccountListStr", this.field_bizAccountListStr);
        }
        if (this.f250151s) {
            contentValues.put("cacheTime", Long.valueOf(this.field_cacheTime));
        }
        if (this.field_decryptUserName == null) {
            this.field_decryptUserName = "";
        }
        if (this.f250152t) {
            contentValues.put("decryptUserName", this.field_decryptUserName);
        }
        if (this.f250153u) {
            contentValues.put("hiddenAvatar", Integer.valueOf(this.field_hiddenAvatar));
        }
        if (this.f250154v) {
            contentValues.put("hiddenButtonBeforeFocus", Integer.valueOf(this.field_hiddenButtonBeforeFocus));
        }
        if (this.f250155w) {
            contentValues.put("newBanReason", this.field_newBanReason);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseProfileInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS ProfileInfo ( ");
        ht4.e0 e0Var = S;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f250137y) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseProfileInfo", "createTableSql %s", str2);
            i0Var.i("ProfileInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "ProfileInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseProfileInfo", "updateTableSql %s", str3);
            i0Var.i("ProfileInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseProfileInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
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
        return this.field_username;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f250136x;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f250136x.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey(d4.COL_USERNAME)) {
            this.field_username = contentValues.getAsString(d4.COL_USERNAME);
            if (z16) {
                this.f250139d = true;
            }
        }
        if (contentValues.containsKey("originalArticleCount")) {
            this.field_originalArticleCount = contentValues.getAsInteger("originalArticleCount").intValue();
            if (z16) {
                this.f250140e = true;
            }
        }
        if (contentValues.containsKey("friendSubscribeCount")) {
            this.field_friendSubscribeCount = contentValues.getAsInteger("friendSubscribeCount").intValue();
            if (z16) {
                this.f250141f = true;
            }
        }
        if (contentValues.containsKey("allArticleWording")) {
            this.field_allArticleWording = contentValues.getAsString("allArticleWording");
            if (z16) {
                this.f250142g = true;
            }
        }
        if (contentValues.containsKey("historyArticlesUrl")) {
            this.field_historyArticlesUrl = contentValues.getAsString("historyArticlesUrl");
            if (z16) {
                this.f250143h = true;
            }
        }
        if (contentValues.containsKey("userRole")) {
            this.field_userRole = contentValues.getAsInteger("userRole").intValue();
            if (z16) {
                this.f250144i = true;
            }
        }
        if (contentValues.containsKey("banReason")) {
            this.field_banReason = contentValues.getAsString("banReason");
            if (z16) {
                this.f250145m = true;
            }
        }
        if (contentValues.containsKey("showRecommendArticle")) {
            this.field_showRecommendArticle = contentValues.getAsInteger("showRecommendArticle").intValue();
            if (z16) {
                this.f250146n = true;
            }
        }
        if (contentValues.containsKey("showService")) {
            this.field_showService = contentValues.getAsInteger("showService").intValue();
            if (z16) {
                this.f250147o = true;
            }
        }
        if (contentValues.containsKey("messageListStr")) {
            this.field_messageListStr = contentValues.getAsString("messageListStr");
            if (z16) {
                this.f250148p = true;
            }
        }
        if (contentValues.containsKey("serviceInfoListStr")) {
            this.field_serviceInfoListStr = contentValues.getAsString("serviceInfoListStr");
            if (z16) {
                this.f250149q = true;
            }
        }
        if (contentValues.containsKey("bizAccountListStr")) {
            this.field_bizAccountListStr = contentValues.getAsString("bizAccountListStr");
            if (z16) {
                this.f250150r = true;
            }
        }
        if (contentValues.containsKey("cacheTime")) {
            this.field_cacheTime = contentValues.getAsLong("cacheTime").longValue();
            if (z16) {
                this.f250151s = true;
            }
        }
        if (contentValues.containsKey("decryptUserName")) {
            this.field_decryptUserName = contentValues.getAsString("decryptUserName");
            if (z16) {
                this.f250152t = true;
            }
        }
        if (contentValues.containsKey("hiddenAvatar")) {
            this.field_hiddenAvatar = contentValues.getAsInteger("hiddenAvatar").intValue();
            if (z16) {
                this.f250153u = true;
            }
        }
        if (contentValues.containsKey("hiddenButtonBeforeFocus")) {
            this.field_hiddenButtonBeforeFocus = contentValues.getAsInteger("hiddenButtonBeforeFocus").intValue();
            if (z16) {
                this.f250154v = true;
            }
        }
        if (contentValues.containsKey("newBanReason")) {
            this.field_newBanReason = contentValues.getAsString("newBanReason");
            if (z16) {
                this.f250155w = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
