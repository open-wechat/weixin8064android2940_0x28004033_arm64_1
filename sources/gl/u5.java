package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class u5 extends ht4.f0 {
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
    public static final int f252875J;
    public static final int K;
    public static final int L;
    public static final int M;
    public static final int N;
    public static final int P;
    public static final ht4.e0 Q;
    public static final kt4.e R;

    /* renamed from: w, reason: collision with root package name */
    public static final lt4.i0 f252876w;

    /* renamed from: x, reason: collision with root package name */
    public static final String[] f252877x;

    /* renamed from: y, reason: collision with root package name */
    public static final int f252878y;

    /* renamed from: z, reason: collision with root package name */
    public static final int f252879z;
    public String field_big_url;
    public String field_contecttype;
    public int field_googlecgistatus;
    public String field_googlegmail;
    public String field_googleid;
    public String field_googleitemid;
    public String field_googlename;
    public String field_googlenamepy;
    public String field_googlephotourl;
    public String field_nickname;
    public String field_nicknameqp;
    public int field_ret;
    public String field_small_url;
    public int field_status;
    public String field_username;
    public String field_usernamepy;

    /* renamed from: d, reason: collision with root package name */
    public boolean f252880d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f252881e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f252882f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f252883g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f252884h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f252885i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f252886m = true;

    /* renamed from: n, reason: collision with root package name */
    public boolean f252887n = true;

    /* renamed from: o, reason: collision with root package name */
    public boolean f252888o = true;

    /* renamed from: p, reason: collision with root package name */
    public boolean f252889p = true;

    /* renamed from: q, reason: collision with root package name */
    public boolean f252890q = true;

    /* renamed from: r, reason: collision with root package name */
    public boolean f252891r = true;

    /* renamed from: s, reason: collision with root package name */
    public boolean f252892s = true;

    /* renamed from: t, reason: collision with root package name */
    public boolean f252893t = true;

    /* renamed from: u, reason: collision with root package name */
    public boolean f252894u = true;

    /* renamed from: v, reason: collision with root package name */
    public boolean f252895v = true;

    static {
        lt4.i0 i0Var = new lt4.i0("GoogleFriend");
        f252876w = i0Var;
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
        f252877x = new String[0];
        f252878y = 2125775124;
        f252879z = -1534389180;
        A = -887187658;
        B = -327542779;
        C = -265713450;
        D = 70690926;
        E = -785493235;
        F = -1947551393;
        G = -1622888905;
        H = -114822736;
        I = 112801;
        f252875J = -892481550;
        K = -1500045593;
        L = 1786555038;
        M = -703098786;
        N = -1374215859;
        P = 108705909;
        Q = initAutoDBInfo(u5.class);
        R = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[16];
        String[] strArr = new String[17];
        e0Var.f264827c = strArr;
        strArr[0] = "googleid";
        e0Var.f264828d.put("googleid", "TEXT");
        e0Var.f264827c[1] = "googlename";
        e0Var.f264828d.put("googlename", "TEXT");
        e0Var.f264827c[2] = "googlephotourl";
        e0Var.f264828d.put("googlephotourl", "TEXT");
        e0Var.f264827c[3] = "googlegmail";
        e0Var.f264828d.put("googlegmail", "TEXT");
        e0Var.f264827c[4] = d4.COL_USERNAME;
        e0Var.f264828d.put(d4.COL_USERNAME, "TEXT");
        e0Var.f264827c[5] = "nickname";
        e0Var.f264828d.put("nickname", "TEXT");
        e0Var.f264827c[6] = "nicknameqp";
        e0Var.f264828d.put("nicknameqp", "TEXT");
        e0Var.f264827c[7] = "usernamepy";
        e0Var.f264828d.put("usernamepy", "TEXT");
        e0Var.f264827c[8] = "small_url";
        e0Var.f264828d.put("small_url", "TEXT");
        e0Var.f264827c[9] = "big_url";
        e0Var.f264828d.put("big_url", "TEXT");
        e0Var.f264827c[10] = "ret";
        e0Var.f264828d.put("ret", "INTEGER");
        e0Var.f264827c[11] = "status";
        e0Var.f264828d.put("status", "INTEGER");
        e0Var.f264827c[12] = "googleitemid";
        e0Var.f264828d.put("googleitemid", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "googleitemid";
        e0Var.f264827c[13] = "googlecgistatus";
        e0Var.f264828d.put("googlecgistatus", "INTEGER default '2' ");
        e0Var.f264827c[14] = "contecttype";
        e0Var.f264828d.put("contecttype", "TEXT");
        e0Var.f264827c[15] = "googlenamepy";
        e0Var.f264828d.put("googlenamepy", "TEXT");
        e0Var.f264827c[16] = "rowid";
        e0Var.f264829e = " googleid TEXT,  googlename TEXT,  googlephotourl TEXT,  googlegmail TEXT,  username TEXT,  nickname TEXT,  nicknameqp TEXT,  usernamepy TEXT,  small_url TEXT,  big_url TEXT,  ret INTEGER,  status INTEGER,  googleitemid TEXT PRIMARY KEY ,  googlecgistatus INTEGER default '2' ,  contecttype TEXT,  googlenamepy TEXT";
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
            if (f252878y == iHashCode) {
                try {
                    this.field_googleid = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGoogleFriend", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252879z == iHashCode) {
                try {
                    this.field_googlename = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGoogleFriend", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_googlephotourl = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGoogleFriend", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_googlegmail = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGoogleFriend", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    this.field_username = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGoogleFriend", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_nickname = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGoogleFriend", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    this.field_nicknameqp = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGoogleFriend", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_usernamepy = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGoogleFriend", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    this.field_small_url = cursor.getString(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGoogleFriend", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_big_url = cursor.getString(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGoogleFriend", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I == iHashCode) {
                try {
                    this.field_ret = cursor.getInt(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGoogleFriend", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252875J == iHashCode) {
                try {
                    this.field_status = cursor.getInt(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGoogleFriend", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K == iHashCode) {
                try {
                    this.field_googleitemid = cursor.getString(i16);
                    this.f252892s = true;
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGoogleFriend", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (L == iHashCode) {
                try {
                    this.field_googlecgistatus = cursor.getInt(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGoogleFriend", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (M == iHashCode) {
                try {
                    this.field_contecttype = cursor.getString(i16);
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGoogleFriend", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (N == iHashCode) {
                try {
                    this.field_googlenamepy = cursor.getString(i16);
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGoogleFriend", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (P == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f252880d) {
            contentValues.put("googleid", this.field_googleid);
        }
        if (this.f252881e) {
            contentValues.put("googlename", this.field_googlename);
        }
        if (this.f252882f) {
            contentValues.put("googlephotourl", this.field_googlephotourl);
        }
        if (this.f252883g) {
            contentValues.put("googlegmail", this.field_googlegmail);
        }
        if (this.f252884h) {
            contentValues.put(d4.COL_USERNAME, this.field_username);
        }
        if (this.f252885i) {
            contentValues.put("nickname", this.field_nickname);
        }
        if (this.f252886m) {
            contentValues.put("nicknameqp", this.field_nicknameqp);
        }
        if (this.f252887n) {
            contentValues.put("usernamepy", this.field_usernamepy);
        }
        if (this.f252888o) {
            contentValues.put("small_url", this.field_small_url);
        }
        if (this.f252889p) {
            contentValues.put("big_url", this.field_big_url);
        }
        if (this.f252890q) {
            contentValues.put("ret", Integer.valueOf(this.field_ret));
        }
        if (this.f252891r) {
            contentValues.put("status", Integer.valueOf(this.field_status));
        }
        if (this.f252892s) {
            contentValues.put("googleitemid", this.field_googleitemid);
        }
        if (this.f252893t) {
            contentValues.put("googlecgistatus", Integer.valueOf(this.field_googlecgistatus));
        }
        if (this.f252894u) {
            contentValues.put("contecttype", this.field_contecttype);
        }
        if (this.f252895v) {
            contentValues.put("googlenamepy", this.field_googlenamepy);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseGoogleFriend", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS GoogleFriend ( ");
        ht4.e0 e0Var = Q;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f252877x) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGoogleFriend", "createTableSql %s", str2);
            i0Var.i("GoogleFriend", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "GoogleFriend", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGoogleFriend", "updateTableSql %s", str3);
            i0Var.i("GoogleFriend", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGoogleFriend", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return Q;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return R;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_googleitemid;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f252876w;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f252876w.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("googleid")) {
            this.field_googleid = contentValues.getAsString("googleid");
            if (z16) {
                this.f252880d = true;
            }
        }
        if (contentValues.containsKey("googlename")) {
            this.field_googlename = contentValues.getAsString("googlename");
            if (z16) {
                this.f252881e = true;
            }
        }
        if (contentValues.containsKey("googlephotourl")) {
            this.field_googlephotourl = contentValues.getAsString("googlephotourl");
            if (z16) {
                this.f252882f = true;
            }
        }
        if (contentValues.containsKey("googlegmail")) {
            this.field_googlegmail = contentValues.getAsString("googlegmail");
            if (z16) {
                this.f252883g = true;
            }
        }
        if (contentValues.containsKey(d4.COL_USERNAME)) {
            this.field_username = contentValues.getAsString(d4.COL_USERNAME);
            if (z16) {
                this.f252884h = true;
            }
        }
        if (contentValues.containsKey("nickname")) {
            this.field_nickname = contentValues.getAsString("nickname");
            if (z16) {
                this.f252885i = true;
            }
        }
        if (contentValues.containsKey("nicknameqp")) {
            this.field_nicknameqp = contentValues.getAsString("nicknameqp");
            if (z16) {
                this.f252886m = true;
            }
        }
        if (contentValues.containsKey("usernamepy")) {
            this.field_usernamepy = contentValues.getAsString("usernamepy");
            if (z16) {
                this.f252887n = true;
            }
        }
        if (contentValues.containsKey("small_url")) {
            this.field_small_url = contentValues.getAsString("small_url");
            if (z16) {
                this.f252888o = true;
            }
        }
        if (contentValues.containsKey("big_url")) {
            this.field_big_url = contentValues.getAsString("big_url");
            if (z16) {
                this.f252889p = true;
            }
        }
        if (contentValues.containsKey("ret")) {
            this.field_ret = contentValues.getAsInteger("ret").intValue();
            if (z16) {
                this.f252890q = true;
            }
        }
        if (contentValues.containsKey("status")) {
            this.field_status = contentValues.getAsInteger("status").intValue();
            if (z16) {
                this.f252891r = true;
            }
        }
        if (contentValues.containsKey("googleitemid")) {
            this.field_googleitemid = contentValues.getAsString("googleitemid");
            if (z16) {
                this.f252892s = true;
            }
        }
        if (contentValues.containsKey("googlecgistatus")) {
            this.field_googlecgistatus = contentValues.getAsInteger("googlecgistatus").intValue();
            if (z16) {
                this.f252893t = true;
            }
        }
        if (contentValues.containsKey("contecttype")) {
            this.field_contecttype = contentValues.getAsString("contecttype");
            if (z16) {
                this.f252894u = true;
            }
        }
        if (contentValues.containsKey("googlenamepy")) {
            this.field_googlenamepy = contentValues.getAsString("googlenamepy");
            if (z16) {
                this.f252895v = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
