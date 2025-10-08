package g64;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import ht4.e0;
import ht4.f0;
import ht4.l0;
import java.lang.reflect.Field;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import lt4.i0;

/* loaded from: classes9.dex */
public class h extends f0 {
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
    public static final int f236410J;
    public static final int K;
    public static final int L;
    public static final e0 M;
    public static final kt4.e N;

    /* renamed from: u */
    public static final i0 f236411u;

    /* renamed from: v */
    public static final lt4.a f236412v;

    /* renamed from: w */
    public static final String[] f236413w;

    /* renamed from: x */
    public static final int f236414x;

    /* renamed from: y */
    public static final int f236415y;

    /* renamed from: z */
    public static final int f236416z;
    public String field_bigHeadImgUrl;
    public int field_block;
    public int field_canTalk;
    public String field_city;
    public String field_country;
    public String field_nickname;
    public String field_province;
    public String field_sessionId;
    public int field_sex;
    public String field_signature;
    public String field_smallHeadImgUrl;
    public String field_textStatusExtInfo;
    public String field_textStatusId;
    public String field_userName;

    /* renamed from: d */
    public boolean f236417d = true;

    /* renamed from: e */
    public boolean f236418e = true;

    /* renamed from: f */
    public boolean f236419f = true;

    /* renamed from: g */
    public boolean f236420g = true;

    /* renamed from: h */
    public boolean f236421h = true;

    /* renamed from: i */
    public boolean f236422i = true;

    /* renamed from: m */
    public boolean f236423m = true;

    /* renamed from: n */
    public boolean f236424n = true;

    /* renamed from: o */
    public boolean f236425o = true;

    /* renamed from: p */
    public boolean f236426p = true;

    /* renamed from: q */
    public boolean f236427q = true;

    /* renamed from: r */
    public boolean f236428r = true;

    /* renamed from: s */
    public boolean f236429s = true;

    /* renamed from: t */
    public boolean f236430t = true;

    static {
        i0 i0Var = new i0("TextStatusStrangerContact");
        f236411u = i0Var;
        String tableName = i0Var.f300486a;
        o.g(tableName, "tableName");
        f236412v = new lt4.a("sessionId", "string", tableName, "");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        f236413w = new String[]{"CREATE INDEX IF NOT EXISTS TextStatusStrangerContact_sessionId_index ON TextStatusStrangerContact(sessionId)", "CREATE INDEX IF NOT EXISTS TextStatusStrangerContact_userName_index ON TextStatusStrangerContact(userName)"};
        f236414x = 607796817;
        f236415y = -266666762;
        f236416z = 70690926;
        A = 113766;
        B = -987485392;
        C = 3053931;
        D = 1073584312;
        E = 447997388;
        F = -1262690029;
        G = 1921923568;
        H = 957831062;
        I = 1050464506;
        f236410J = 93832333;
        K = 549765276;
        L = 108705909;
        M = initAutoDBInfo(h.class);
        N = new kt4.e();
    }

    public static e0 initAutoDBInfo(Class cls) {
        e0 e0Var = new e0();
        e0Var.f264825a = new Field[14];
        String[] strArr = new String[15];
        e0Var.f264827c = strArr;
        strArr[0] = "sessionId";
        e0Var.f264828d.put("sessionId", "TEXT default ''  PRIMARY KEY ");
        e0Var.f264826b = "sessionId";
        e0Var.f264827c[1] = "userName";
        e0Var.f264828d.put("userName", "TEXT default '' ");
        e0Var.f264827c[2] = "nickname";
        e0Var.f264828d.put("nickname", "TEXT");
        e0Var.f264827c[3] = "sex";
        e0Var.f264828d.put("sex", "INTEGER");
        e0Var.f264827c[4] = "province";
        e0Var.f264828d.put("province", "TEXT");
        e0Var.f264827c[5] = "city";
        e0Var.f264828d.put("city", "TEXT");
        e0Var.f264827c[6] = "signature";
        e0Var.f264828d.put("signature", "TEXT");
        e0Var.f264827c[7] = "bigHeadImgUrl";
        e0Var.f264828d.put("bigHeadImgUrl", "TEXT");
        e0Var.f264827c[8] = "smallHeadImgUrl";
        e0Var.f264828d.put("smallHeadImgUrl", "TEXT");
        e0Var.f264827c[9] = "textStatusExtInfo";
        e0Var.f264828d.put("textStatusExtInfo", "TEXT");
        e0Var.f264827c[10] = "country";
        e0Var.f264828d.put("country", "TEXT");
        e0Var.f264827c[11] = "textStatusId";
        e0Var.f264828d.put("textStatusId", "TEXT");
        e0Var.f264827c[12] = "block";
        e0Var.f264828d.put("block", "INTEGER");
        e0Var.f264827c[13] = "canTalk";
        e0Var.f264828d.put("canTalk", "INTEGER");
        e0Var.f264827c[14] = "rowid";
        e0Var.f264829e = " sessionId TEXT default ''  PRIMARY KEY ,  userName TEXT default '' ,  nickname TEXT,  sex INTEGER,  province TEXT,  city TEXT,  signature TEXT,  bigHeadImgUrl TEXT,  smallHeadImgUrl TEXT,  textStatusExtInfo TEXT,  country TEXT,  textStatusId TEXT,  block INTEGER,  canTalk INTEGER";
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
            if (f236414x == iHashCode) {
                try {
                    this.field_sessionId = cursor.getString(i16);
                    this.f236417d = true;
                } catch (Throwable th6) {
                    m2.n("MicroMsg.SDK.BaseTextStatusStrangerContact", th6, "convertFrom %s", columnNames[i16]);
                    String str = z.f182616a;
                }
            } else if (f236415y == iHashCode) {
                try {
                    this.field_userName = cursor.getString(i16);
                } catch (Throwable th7) {
                    m2.n("MicroMsg.SDK.BaseTextStatusStrangerContact", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = z.f182616a;
                }
            } else if (f236416z == iHashCode) {
                try {
                    this.field_nickname = cursor.getString(i16);
                } catch (Throwable th8) {
                    m2.n("MicroMsg.SDK.BaseTextStatusStrangerContact", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_sex = cursor.getInt(i16);
                } catch (Throwable th9) {
                    m2.n("MicroMsg.SDK.BaseTextStatusStrangerContact", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_province = cursor.getString(i16);
                } catch (Throwable th10) {
                    m2.n("MicroMsg.SDK.BaseTextStatusStrangerContact", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    this.field_city = cursor.getString(i16);
                } catch (Throwable th11) {
                    m2.n("MicroMsg.SDK.BaseTextStatusStrangerContact", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_signature = cursor.getString(i16);
                } catch (Throwable th12) {
                    m2.n("MicroMsg.SDK.BaseTextStatusStrangerContact", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    this.field_bigHeadImgUrl = cursor.getString(i16);
                } catch (Throwable th13) {
                    m2.n("MicroMsg.SDK.BaseTextStatusStrangerContact", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_smallHeadImgUrl = cursor.getString(i16);
                } catch (Throwable th14) {
                    m2.n("MicroMsg.SDK.BaseTextStatusStrangerContact", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    this.field_textStatusExtInfo = cursor.getString(i16);
                } catch (Throwable th15) {
                    m2.n("MicroMsg.SDK.BaseTextStatusStrangerContact", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_country = cursor.getString(i16);
                } catch (Throwable th16) {
                    m2.n("MicroMsg.SDK.BaseTextStatusStrangerContact", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = z.f182616a;
                }
            } else if (I == iHashCode) {
                try {
                    this.field_textStatusId = cursor.getString(i16);
                } catch (Throwable th17) {
                    m2.n("MicroMsg.SDK.BaseTextStatusStrangerContact", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = z.f182616a;
                }
            } else if (f236410J == iHashCode) {
                try {
                    this.field_block = cursor.getInt(i16);
                } catch (Throwable th18) {
                    m2.n("MicroMsg.SDK.BaseTextStatusStrangerContact", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = z.f182616a;
                }
            } else if (K == iHashCode) {
                try {
                    this.field_canTalk = cursor.getInt(i16);
                } catch (Throwable th19) {
                    m2.n("MicroMsg.SDK.BaseTextStatusStrangerContact", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = z.f182616a;
                }
            } else if (L == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.field_sessionId == null) {
            this.field_sessionId = "";
        }
        if (this.f236417d) {
            contentValues.put("sessionId", this.field_sessionId);
        }
        if (this.field_userName == null) {
            this.field_userName = "";
        }
        if (this.f236418e) {
            contentValues.put("userName", this.field_userName);
        }
        if (this.f236419f) {
            contentValues.put("nickname", this.field_nickname);
        }
        if (this.f236420g) {
            contentValues.put("sex", Integer.valueOf(this.field_sex));
        }
        if (this.f236421h) {
            contentValues.put("province", this.field_province);
        }
        if (this.f236422i) {
            contentValues.put("city", this.field_city);
        }
        if (this.f236423m) {
            contentValues.put("signature", this.field_signature);
        }
        if (this.f236424n) {
            contentValues.put("bigHeadImgUrl", this.field_bigHeadImgUrl);
        }
        if (this.f236425o) {
            contentValues.put("smallHeadImgUrl", this.field_smallHeadImgUrl);
        }
        if (this.f236426p) {
            contentValues.put("textStatusExtInfo", this.field_textStatusExtInfo);
        }
        if (this.f236427q) {
            contentValues.put("country", this.field_country);
        }
        if (this.f236428r) {
            contentValues.put("textStatusId", this.field_textStatusId);
        }
        if (this.f236429s) {
            contentValues.put("block", Integer.valueOf(this.field_block));
        }
        if (this.f236430t) {
            contentValues.put("canTalk", Integer.valueOf(this.field_canTalk));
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
            m2.e("MicroMsg.SDK.BaseTextStatusStrangerContact", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS TextStatusStrangerContact ( ");
        e0 e0Var = M;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f236413w) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            m2.j("MicroMsg.SDK.BaseTextStatusStrangerContact", "createTableSql %s", str2);
            i0Var.i("TextStatusStrangerContact", str2);
        }
        for (String str3 : l0.getUpdateSQLs(e0Var, "TextStatusStrangerContact", i0Var)) {
            m2.j("MicroMsg.SDK.BaseTextStatusStrangerContact", "updateTableSql %s", str3);
            i0Var.i("TextStatusStrangerContact", str3);
        }
        m2.j("MicroMsg.SDK.BaseTextStatusStrangerContact", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public e0 getDBInfo() {
        return M;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return N;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_sessionId;
    }

    @Override // ht4.f0
    public i0 getTable() {
        return f236411u;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f236411u.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("sessionId")) {
            this.field_sessionId = contentValues.getAsString("sessionId");
            if (z16) {
                this.f236417d = true;
            }
        }
        if (contentValues.containsKey("userName")) {
            this.field_userName = contentValues.getAsString("userName");
            if (z16) {
                this.f236418e = true;
            }
        }
        if (contentValues.containsKey("nickname")) {
            this.field_nickname = contentValues.getAsString("nickname");
            if (z16) {
                this.f236419f = true;
            }
        }
        if (contentValues.containsKey("sex")) {
            this.field_sex = contentValues.getAsInteger("sex").intValue();
            if (z16) {
                this.f236420g = true;
            }
        }
        if (contentValues.containsKey("province")) {
            this.field_province = contentValues.getAsString("province");
            if (z16) {
                this.f236421h = true;
            }
        }
        if (contentValues.containsKey("city")) {
            this.field_city = contentValues.getAsString("city");
            if (z16) {
                this.f236422i = true;
            }
        }
        if (contentValues.containsKey("signature")) {
            this.field_signature = contentValues.getAsString("signature");
            if (z16) {
                this.f236423m = true;
            }
        }
        if (contentValues.containsKey("bigHeadImgUrl")) {
            this.field_bigHeadImgUrl = contentValues.getAsString("bigHeadImgUrl");
            if (z16) {
                this.f236424n = true;
            }
        }
        if (contentValues.containsKey("smallHeadImgUrl")) {
            this.field_smallHeadImgUrl = contentValues.getAsString("smallHeadImgUrl");
            if (z16) {
                this.f236425o = true;
            }
        }
        if (contentValues.containsKey("textStatusExtInfo")) {
            this.field_textStatusExtInfo = contentValues.getAsString("textStatusExtInfo");
            if (z16) {
                this.f236426p = true;
            }
        }
        if (contentValues.containsKey("country")) {
            this.field_country = contentValues.getAsString("country");
            if (z16) {
                this.f236427q = true;
            }
        }
        if (contentValues.containsKey("textStatusId")) {
            this.field_textStatusId = contentValues.getAsString("textStatusId");
            if (z16) {
                this.f236428r = true;
            }
        }
        if (contentValues.containsKey("block")) {
            this.field_block = contentValues.getAsInteger("block").intValue();
            if (z16) {
                this.f236429s = true;
            }
        }
        if (contentValues.containsKey("canTalk")) {
            this.field_canTalk = contentValues.getAsInteger("canTalk").intValue();
            if (z16) {
                this.f236430t = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
