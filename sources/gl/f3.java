package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import java.lang.reflect.Field;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class f3 extends ht4.f0 {
    public static final lt4.a A;
    public static final String[] B;
    public static final int C;
    public static final int D;
    public static final int E;
    public static final int F;
    public static final int G;
    public static final int H;
    public static final int I;

    /* renamed from: J */
    public static final int f249353J;
    public static final int K;
    public static final int L;
    public static final int M;
    public static final int N;
    public static final int P;
    public static final int Q;
    public static final int R;
    public static final ht4.e0 S;
    public static final kt4.e T;

    /* renamed from: u */
    public static final lt4.i0 f249354u;

    /* renamed from: v */
    public static final lt4.a f249355v;

    /* renamed from: w */
    public static final lt4.a f249356w;

    /* renamed from: x */
    public static final lt4.a f249357x;

    /* renamed from: y */
    public static final lt4.a f249358y;

    /* renamed from: z */
    public static final lt4.a f249359z;
    public long field_attrFlag;
    public String field_cdnKey;
    public String field_cdnUrl;
    public String field_dataId;
    public int field_dataType;
    public int field_extFlag;
    public long field_favLocalId;
    public long field_modifyTime;
    public int field_offset;
    public String field_path;
    public int field_retryTime;
    public int field_status;
    public int field_totalLen;
    public int field_type;

    /* renamed from: d */
    public boolean f249360d = true;

    /* renamed from: e */
    public boolean f249361e = true;

    /* renamed from: f */
    public boolean f249362f = true;

    /* renamed from: g */
    public boolean f249363g = true;

    /* renamed from: h */
    public boolean f249364h = true;

    /* renamed from: i */
    public boolean f249365i = true;

    /* renamed from: m */
    public boolean f249366m = true;

    /* renamed from: n */
    public boolean f249367n = true;

    /* renamed from: o */
    public boolean f249368o = true;

    /* renamed from: p */
    public boolean f249369p = true;

    /* renamed from: q */
    public boolean f249370q = true;

    /* renamed from: r */
    public boolean f249371r = true;

    /* renamed from: s */
    public boolean f249372s = true;

    /* renamed from: t */
    public boolean f249373t = true;

    static {
        lt4.i0 i0Var = new lt4.i0("FavCdnInfo");
        f249354u = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f249355v = new lt4.a("dataId", "string", tableName, "");
        f249356w = new lt4.a("favLocalId", "long", tableName, "");
        f249357x = new lt4.a("type", "int", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f249358y = new lt4.a("status", "int", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f249359z = new lt4.a("modifyTime", "long", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        A = new lt4.a("retryTime", "int", tableName, "");
        B = new String[]{"CREATE INDEX IF NOT EXISTS FavCdnTransferInfo_LocalId ON FavCdnInfo(favLocalId)", "CREATE INDEX IF NOT EXISTS FavCDNInfo_modifyTime_Index ON FavCdnInfo(modifyTime)"};
        C = -1338919323;
        D = -597679541;
        E = 3575610;
        F = -1364966910;
        G = -1364976910;
        H = -849913807;
        I = -1019779949;
        f249353J = -892481550;
        K = 3433509;
        L = 1789070852;
        M = 1211388583;
        N = -1306589907;
        P = 553577725;
        Q = -1006873195;
        R = 108705909;
        S = initAutoDBInfo(f3.class);
        T = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[14];
        String[] strArr = new String[15];
        e0Var.f264827c = strArr;
        strArr[0] = "dataId";
        e0Var.f264828d.put("dataId", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "dataId";
        e0Var.f264827c[1] = "favLocalId";
        e0Var.f264828d.put("favLocalId", "LONG");
        e0Var.f264827c[2] = "type";
        e0Var.f264828d.put("type", "INTEGER");
        e0Var.f264827c[3] = "cdnUrl";
        e0Var.f264828d.put("cdnUrl", "TEXT");
        e0Var.f264827c[4] = "cdnKey";
        e0Var.f264828d.put("cdnKey", "TEXT");
        e0Var.f264827c[5] = "totalLen";
        e0Var.f264828d.put("totalLen", "INTEGER");
        e0Var.f264827c[6] = "offset";
        e0Var.f264828d.put("offset", "INTEGER");
        e0Var.f264827c[7] = "status";
        e0Var.f264828d.put("status", "INTEGER");
        e0Var.f264827c[8] = ConstantsKinda.INTENT_LITEAPP_PATH;
        e0Var.f264828d.put(ConstantsKinda.INTENT_LITEAPP_PATH, "TEXT");
        e0Var.f264827c[9] = "dataType";
        e0Var.f264828d.put("dataType", "INTEGER");
        e0Var.f264827c[10] = "modifyTime";
        e0Var.f264828d.put("modifyTime", "LONG default '0' ");
        e0Var.f264827c[11] = "extFlag";
        e0Var.f264828d.put("extFlag", "INTEGER default '0' ");
        e0Var.f264827c[12] = "attrFlag";
        e0Var.f264828d.put("attrFlag", "LONG default '0' ");
        e0Var.f264827c[13] = "retryTime";
        e0Var.f264828d.put("retryTime", "INTEGER default '0' ");
        e0Var.f264827c[14] = "rowid";
        e0Var.f264829e = " dataId TEXT PRIMARY KEY ,  favLocalId LONG,  type INTEGER,  cdnUrl TEXT,  cdnKey TEXT,  totalLen INTEGER,  offset INTEGER,  status INTEGER,  path TEXT,  dataType INTEGER,  modifyTime LONG default '0' ,  extFlag INTEGER default '0' ,  attrFlag LONG default '0' ,  retryTime INTEGER default '0' ";
        if (e0Var.f264826b == null) {
            e0Var.f264826b = "rowid";
        }
        return e0Var;
    }

    public static final lt4.g0 y0(String str) {
        lt4.d0 d0VarI = f249354u.i();
        d0VarI.f300465d = f249355v.j(str);
        d0VarI.f300464c = "MicroMsg.SDK.BaseFavCdnInfo";
        return d0VarI.a();
    }

    @Override // ht4.f0
    /* renamed from: D0 */
    public JSONObject toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            oy0.f.b(jSONObject, "dataId", this.field_dataId);
            oy0.f.b(jSONObject, "favLocalId", Long.valueOf(this.field_favLocalId));
            oy0.f.b(jSONObject, "type", Integer.valueOf(this.field_type));
            oy0.f.b(jSONObject, "cdnUrl", this.field_cdnUrl);
            oy0.f.b(jSONObject, "cdnKey", this.field_cdnKey);
            oy0.f.b(jSONObject, "totalLen", Integer.valueOf(this.field_totalLen));
            oy0.f.b(jSONObject, "offset", Integer.valueOf(this.field_offset));
            oy0.f.b(jSONObject, "status", Integer.valueOf(this.field_status));
            oy0.f.b(jSONObject, ConstantsKinda.INTENT_LITEAPP_PATH, this.field_path);
            oy0.f.b(jSONObject, "dataType", Integer.valueOf(this.field_dataType));
            oy0.f.b(jSONObject, "modifyTime", Long.valueOf(this.field_modifyTime));
            oy0.f.b(jSONObject, "extFlag", Integer.valueOf(this.field_extFlag));
            oy0.f.b(jSONObject, "attrFlag", Long.valueOf(this.field_attrFlag));
            oy0.f.b(jSONObject, "retryTime", Integer.valueOf(this.field_retryTime));
        } catch (Exception unused) {
        }
        return jSONObject;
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
            if (C == iHashCode) {
                try {
                    this.field_dataId = cursor.getString(i16);
                    this.f249360d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavCdnInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_favLocalId = cursor.getLong(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavCdnInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    this.field_type = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavCdnInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_cdnUrl = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavCdnInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    this.field_cdnKey = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavCdnInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_totalLen = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavCdnInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I == iHashCode) {
                try {
                    this.field_offset = cursor.getInt(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavCdnInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249353J == iHashCode) {
                try {
                    this.field_status = cursor.getInt(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavCdnInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K == iHashCode) {
                try {
                    this.field_path = cursor.getString(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavCdnInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (L == iHashCode) {
                try {
                    this.field_dataType = cursor.getInt(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavCdnInfo", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (M == iHashCode) {
                try {
                    this.field_modifyTime = cursor.getLong(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavCdnInfo", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (N == iHashCode) {
                try {
                    this.field_extFlag = cursor.getInt(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavCdnInfo", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (P == iHashCode) {
                try {
                    this.field_attrFlag = cursor.getLong(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavCdnInfo", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Q == iHashCode) {
                try {
                    this.field_retryTime = cursor.getInt(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavCdnInfo", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (R == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f249360d) {
            contentValues.put("dataId", this.field_dataId);
        }
        if (this.f249361e) {
            contentValues.put("favLocalId", Long.valueOf(this.field_favLocalId));
        }
        if (this.f249362f) {
            contentValues.put("type", Integer.valueOf(this.field_type));
        }
        if (this.f249363g) {
            contentValues.put("cdnUrl", this.field_cdnUrl);
        }
        if (this.f249364h) {
            contentValues.put("cdnKey", this.field_cdnKey);
        }
        if (this.f249365i) {
            contentValues.put("totalLen", Integer.valueOf(this.field_totalLen));
        }
        if (this.f249366m) {
            contentValues.put("offset", Integer.valueOf(this.field_offset));
        }
        if (this.f249367n) {
            contentValues.put("status", Integer.valueOf(this.field_status));
        }
        if (this.f249368o) {
            contentValues.put(ConstantsKinda.INTENT_LITEAPP_PATH, this.field_path);
        }
        if (this.f249369p) {
            contentValues.put("dataType", Integer.valueOf(this.field_dataType));
        }
        if (this.f249370q) {
            contentValues.put("modifyTime", Long.valueOf(this.field_modifyTime));
        }
        if (this.f249371r) {
            contentValues.put("extFlag", Integer.valueOf(this.field_extFlag));
        }
        if (this.f249372s) {
            contentValues.put("attrFlag", Long.valueOf(this.field_attrFlag));
        }
        if (this.f249373t) {
            contentValues.put("retryTime", Integer.valueOf(this.field_retryTime));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFavCdnInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS FavCdnInfo ( ");
        ht4.e0 e0Var = S;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : B) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFavCdnInfo", "createTableSql %s", str2);
            i0Var.i("FavCdnInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "FavCdnInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFavCdnInfo", "updateTableSql %s", str3);
            i0Var.i("FavCdnInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFavCdnInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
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
        return this.field_dataId;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f249354u;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f249354u.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("dataId")) {
            this.field_dataId = contentValues.getAsString("dataId");
            if (z16) {
                this.f249360d = true;
            }
        }
        if (contentValues.containsKey("favLocalId")) {
            this.field_favLocalId = contentValues.getAsLong("favLocalId").longValue();
            if (z16) {
                this.f249361e = true;
            }
        }
        if (contentValues.containsKey("type")) {
            this.field_type = contentValues.getAsInteger("type").intValue();
            if (z16) {
                this.f249362f = true;
            }
        }
        if (contentValues.containsKey("cdnUrl")) {
            this.field_cdnUrl = contentValues.getAsString("cdnUrl");
            if (z16) {
                this.f249363g = true;
            }
        }
        if (contentValues.containsKey("cdnKey")) {
            this.field_cdnKey = contentValues.getAsString("cdnKey");
            if (z16) {
                this.f249364h = true;
            }
        }
        if (contentValues.containsKey("totalLen")) {
            this.field_totalLen = contentValues.getAsInteger("totalLen").intValue();
            if (z16) {
                this.f249365i = true;
            }
        }
        if (contentValues.containsKey("offset")) {
            this.field_offset = contentValues.getAsInteger("offset").intValue();
            if (z16) {
                this.f249366m = true;
            }
        }
        if (contentValues.containsKey("status")) {
            this.field_status = contentValues.getAsInteger("status").intValue();
            if (z16) {
                this.f249367n = true;
            }
        }
        if (contentValues.containsKey(ConstantsKinda.INTENT_LITEAPP_PATH)) {
            this.field_path = contentValues.getAsString(ConstantsKinda.INTENT_LITEAPP_PATH);
            if (z16) {
                this.f249368o = true;
            }
        }
        if (contentValues.containsKey("dataType")) {
            this.field_dataType = contentValues.getAsInteger("dataType").intValue();
            if (z16) {
                this.f249369p = true;
            }
        }
        if (contentValues.containsKey("modifyTime")) {
            this.field_modifyTime = contentValues.getAsLong("modifyTime").longValue();
            if (z16) {
                this.f249370q = true;
            }
        }
        if (contentValues.containsKey("extFlag")) {
            this.field_extFlag = contentValues.getAsInteger("extFlag").intValue();
            if (z16) {
                this.f249371r = true;
            }
        }
        if (contentValues.containsKey("attrFlag")) {
            this.field_attrFlag = contentValues.getAsLong("attrFlag").longValue();
            if (z16) {
                this.f249372s = true;
            }
        }
        if (contentValues.containsKey("retryTime")) {
            this.field_retryTime = contentValues.getAsInteger("retryTime").intValue();
            if (z16) {
                this.f249373t = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
