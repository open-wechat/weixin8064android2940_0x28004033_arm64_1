package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class k9 extends ht4.f0 {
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
    public static final int f250596J;
    public static final int K;
    public static final int L;
    public static final int M;
    public static final int N;
    public static final int P;
    public static final int Q;
    public static final int R;
    public static final int S;
    public static final int T;
    public static final ht4.e0 U;
    public static final kt4.e V;

    /* renamed from: y */
    public static final lt4.i0 f250597y;

    /* renamed from: z */
    public static final String[] f250598z;
    public String field_cdnKey;
    public String field_cdnUrl;
    public String field_dataId;
    public int field_errCode;
    public int field_fileType;
    public boolean field_isThumb;
    public int field_localId;
    public String field_mediaId;
    public int field_offset;
    public String field_path;
    public int field_recordLocalId;
    public int field_status;
    public String field_toUser;
    public int field_totalLen;
    public String field_tpaeskey;
    public String field_tpauthkey;
    public String field_tpdataurl;
    public int field_type;

    /* renamed from: d */
    public boolean f250599d = true;

    /* renamed from: e */
    public boolean f250600e = true;

    /* renamed from: f */
    public boolean f250601f = true;

    /* renamed from: g */
    public boolean f250602g = true;

    /* renamed from: h */
    public boolean f250603h = true;

    /* renamed from: i */
    public boolean f250604i = true;

    /* renamed from: m */
    public boolean f250605m = true;

    /* renamed from: n */
    public boolean f250606n = true;

    /* renamed from: o */
    public boolean f250607o = true;

    /* renamed from: p */
    public boolean f250608p = true;

    /* renamed from: q */
    public boolean f250609q = true;

    /* renamed from: r */
    public boolean f250610r = true;

    /* renamed from: s */
    public boolean f250611s = true;

    /* renamed from: t */
    public boolean f250612t = true;

    /* renamed from: u */
    public boolean f250613u = true;

    /* renamed from: v */
    public boolean f250614v = true;

    /* renamed from: w */
    public boolean f250615w = true;

    /* renamed from: x */
    public boolean f250616x = true;

    static {
        lt4.i0 i0Var = new lt4.i0("RecordCDNInfo");
        f250597y = i0Var;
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
        f250598z = new String[]{"CREATE INDEX IF NOT EXISTS record_localid_index ON RecordCDNInfo(recordLocalId)"};
        A = 338409958;
        B = -779380651;
        C = -868828954;
        D = -1338919323;
        E = 940773407;
        F = 3433509;
        G = -1364966910;
        H = -1364976910;
        I = -849913807;
        f250596J = 2071748300;
        K = -1019779949;
        L = 3575610;
        M = -735520042;
        N = -892481550;
        P = -1480298254;
        Q = -502431572;
        R = 2063396283;
        S = -141841527;
        T = 108705909;
        U = initAutoDBInfo(k9.class);
        V = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[18];
        String[] strArr = new String[19];
        e0Var.f264827c = strArr;
        strArr[0] = d4.COL_LOCALID;
        e0Var.f264828d.put(d4.COL_LOCALID, "INTEGER PRIMARY KEY ");
        e0Var.f264826b = d4.COL_LOCALID;
        e0Var.f264827c[1] = "recordLocalId";
        e0Var.f264828d.put("recordLocalId", "INTEGER");
        e0Var.f264827c[2] = "toUser";
        e0Var.f264828d.put("toUser", "TEXT default '' ");
        e0Var.f264827c[3] = "dataId";
        e0Var.f264828d.put("dataId", "TEXT");
        e0Var.f264827c[4] = "mediaId";
        e0Var.f264828d.put("mediaId", "TEXT");
        e0Var.f264827c[5] = ConstantsKinda.INTENT_LITEAPP_PATH;
        e0Var.f264828d.put(ConstantsKinda.INTENT_LITEAPP_PATH, "TEXT");
        e0Var.f264827c[6] = "cdnUrl";
        e0Var.f264828d.put("cdnUrl", "TEXT");
        e0Var.f264827c[7] = "cdnKey";
        e0Var.f264828d.put("cdnKey", "TEXT");
        e0Var.f264827c[8] = "totalLen";
        e0Var.f264828d.put("totalLen", "INTEGER default '0' ");
        e0Var.f264827c[9] = "isThumb";
        e0Var.f264828d.put("isThumb", "INTEGER default 'false' ");
        e0Var.f264827c[10] = "offset";
        e0Var.f264828d.put("offset", "INTEGER default '0' ");
        e0Var.f264827c[11] = "type";
        e0Var.f264828d.put("type", "INTEGER default '0' ");
        e0Var.f264827c[12] = "fileType";
        e0Var.f264828d.put("fileType", "INTEGER default '5' ");
        e0Var.f264827c[13] = "status";
        e0Var.f264828d.put("status", "INTEGER default '0' ");
        e0Var.f264827c[14] = "errCode";
        e0Var.f264828d.put("errCode", "INTEGER default '0' ");
        e0Var.f264827c[15] = "tpaeskey";
        e0Var.f264828d.put("tpaeskey", "TEXT");
        e0Var.f264827c[16] = "tpauthkey";
        e0Var.f264828d.put("tpauthkey", "TEXT");
        e0Var.f264827c[17] = "tpdataurl";
        e0Var.f264828d.put("tpdataurl", "TEXT");
        e0Var.f264827c[18] = "rowid";
        e0Var.f264829e = " localId INTEGER PRIMARY KEY ,  recordLocalId INTEGER,  toUser TEXT default '' ,  dataId TEXT,  mediaId TEXT,  path TEXT,  cdnUrl TEXT,  cdnKey TEXT,  totalLen INTEGER default '0' ,  isThumb INTEGER default 'false' ,  offset INTEGER default '0' ,  type INTEGER default '0' ,  fileType INTEGER default '5' ,  status INTEGER default '0' ,  errCode INTEGER default '0' ,  tpaeskey TEXT,  tpauthkey TEXT,  tpdataurl TEXT";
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
            if (A == iHashCode) {
                try {
                    this.field_localId = cursor.getInt(i16);
                    this.f250599d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseRecordCDNInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_recordLocalId = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseRecordCDNInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    this.field_toUser = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseRecordCDNInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_dataId = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseRecordCDNInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    this.field_mediaId = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseRecordCDNInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_path = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseRecordCDNInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    this.field_cdnUrl = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseRecordCDNInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_cdnKey = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseRecordCDNInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I == iHashCode) {
                try {
                    this.field_totalLen = cursor.getInt(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseRecordCDNInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250596J == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_isThumb = z16;
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseRecordCDNInfo", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K == iHashCode) {
                try {
                    this.field_offset = cursor.getInt(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseRecordCDNInfo", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (L == iHashCode) {
                try {
                    this.field_type = cursor.getInt(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseRecordCDNInfo", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (M == iHashCode) {
                try {
                    this.field_fileType = cursor.getInt(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseRecordCDNInfo", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (N == iHashCode) {
                try {
                    this.field_status = cursor.getInt(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseRecordCDNInfo", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (P == iHashCode) {
                try {
                    this.field_errCode = cursor.getInt(i16);
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseRecordCDNInfo", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Q == iHashCode) {
                try {
                    this.field_tpaeskey = cursor.getString(i16);
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseRecordCDNInfo", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (R == iHashCode) {
                try {
                    this.field_tpauthkey = cursor.getString(i16);
                } catch (Throwable th22) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseRecordCDNInfo", th22, "convertFrom %s", columnNames[i16]);
                    String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (S == iHashCode) {
                try {
                    this.field_tpdataurl = cursor.getString(i16);
                } catch (Throwable th23) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseRecordCDNInfo", th23, "convertFrom %s", columnNames[i16]);
                    String str18 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (T == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f250599d) {
            contentValues.put(d4.COL_LOCALID, Integer.valueOf(this.field_localId));
        }
        if (this.f250600e) {
            contentValues.put("recordLocalId", Integer.valueOf(this.field_recordLocalId));
        }
        if (this.field_toUser == null) {
            this.field_toUser = "";
        }
        if (this.f250601f) {
            contentValues.put("toUser", this.field_toUser);
        }
        if (this.f250602g) {
            contentValues.put("dataId", this.field_dataId);
        }
        if (this.f250603h) {
            contentValues.put("mediaId", this.field_mediaId);
        }
        if (this.f250604i) {
            contentValues.put(ConstantsKinda.INTENT_LITEAPP_PATH, this.field_path);
        }
        if (this.f250605m) {
            contentValues.put("cdnUrl", this.field_cdnUrl);
        }
        if (this.f250606n) {
            contentValues.put("cdnKey", this.field_cdnKey);
        }
        if (this.f250607o) {
            contentValues.put("totalLen", Integer.valueOf(this.field_totalLen));
        }
        if (this.f250608p) {
            if (this.field_isThumb) {
                contentValues.put("isThumb", (Integer) 1);
            } else {
                contentValues.put("isThumb", (Integer) 0);
            }
        }
        if (this.f250609q) {
            contentValues.put("offset", Integer.valueOf(this.field_offset));
        }
        if (this.f250610r) {
            contentValues.put("type", Integer.valueOf(this.field_type));
        }
        if (this.f250611s) {
            contentValues.put("fileType", Integer.valueOf(this.field_fileType));
        }
        if (this.f250612t) {
            contentValues.put("status", Integer.valueOf(this.field_status));
        }
        if (this.f250613u) {
            contentValues.put("errCode", Integer.valueOf(this.field_errCode));
        }
        if (this.f250614v) {
            contentValues.put("tpaeskey", this.field_tpaeskey);
        }
        if (this.f250615w) {
            contentValues.put("tpauthkey", this.field_tpauthkey);
        }
        if (this.f250616x) {
            contentValues.put("tpdataurl", this.field_tpdataurl);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseRecordCDNInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS RecordCDNInfo ( ");
        ht4.e0 e0Var = U;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f250598z) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseRecordCDNInfo", "createTableSql %s", str2);
            i0Var.i("RecordCDNInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "RecordCDNInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseRecordCDNInfo", "updateTableSql %s", str3);
            i0Var.i("RecordCDNInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseRecordCDNInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return U;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return V;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Integer.valueOf(this.field_localId);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f250597y;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f250597y.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey(d4.COL_LOCALID)) {
            this.field_localId = contentValues.getAsInteger(d4.COL_LOCALID).intValue();
            if (z16) {
                this.f250599d = true;
            }
        }
        if (contentValues.containsKey("recordLocalId")) {
            this.field_recordLocalId = contentValues.getAsInteger("recordLocalId").intValue();
            if (z16) {
                this.f250600e = true;
            }
        }
        if (contentValues.containsKey("toUser")) {
            this.field_toUser = contentValues.getAsString("toUser");
            if (z16) {
                this.f250601f = true;
            }
        }
        if (contentValues.containsKey("dataId")) {
            this.field_dataId = contentValues.getAsString("dataId");
            if (z16) {
                this.f250602g = true;
            }
        }
        if (contentValues.containsKey("mediaId")) {
            this.field_mediaId = contentValues.getAsString("mediaId");
            if (z16) {
                this.f250603h = true;
            }
        }
        if (contentValues.containsKey(ConstantsKinda.INTENT_LITEAPP_PATH)) {
            this.field_path = contentValues.getAsString(ConstantsKinda.INTENT_LITEAPP_PATH);
            if (z16) {
                this.f250604i = true;
            }
        }
        if (contentValues.containsKey("cdnUrl")) {
            this.field_cdnUrl = contentValues.getAsString("cdnUrl");
            if (z16) {
                this.f250605m = true;
            }
        }
        if (contentValues.containsKey("cdnKey")) {
            this.field_cdnKey = contentValues.getAsString("cdnKey");
            if (z16) {
                this.f250606n = true;
            }
        }
        if (contentValues.containsKey("totalLen")) {
            this.field_totalLen = contentValues.getAsInteger("totalLen").intValue();
            if (z16) {
                this.f250607o = true;
            }
        }
        if (contentValues.containsKey("isThumb")) {
            this.field_isThumb = contentValues.getAsInteger("isThumb").intValue() != 0;
            if (z16) {
                this.f250608p = true;
            }
        }
        if (contentValues.containsKey("offset")) {
            this.field_offset = contentValues.getAsInteger("offset").intValue();
            if (z16) {
                this.f250609q = true;
            }
        }
        if (contentValues.containsKey("type")) {
            this.field_type = contentValues.getAsInteger("type").intValue();
            if (z16) {
                this.f250610r = true;
            }
        }
        if (contentValues.containsKey("fileType")) {
            this.field_fileType = contentValues.getAsInteger("fileType").intValue();
            if (z16) {
                this.f250611s = true;
            }
        }
        if (contentValues.containsKey("status")) {
            this.field_status = contentValues.getAsInteger("status").intValue();
            if (z16) {
                this.f250612t = true;
            }
        }
        if (contentValues.containsKey("errCode")) {
            this.field_errCode = contentValues.getAsInteger("errCode").intValue();
            if (z16) {
                this.f250613u = true;
            }
        }
        if (contentValues.containsKey("tpaeskey")) {
            this.field_tpaeskey = contentValues.getAsString("tpaeskey");
            if (z16) {
                this.f250614v = true;
            }
        }
        if (contentValues.containsKey("tpauthkey")) {
            this.field_tpauthkey = contentValues.getAsString("tpauthkey");
            if (z16) {
                this.f250615w = true;
            }
        }
        if (contentValues.containsKey("tpdataurl")) {
            this.field_tpdataurl = contentValues.getAsString("tpdataurl");
            if (z16) {
                this.f250616x = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
