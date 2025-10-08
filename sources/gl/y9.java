package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes13.dex */
public class y9 extends ht4.f0 {
    public static final String[] A;
    public static final int B;
    public static final int C;
    public static final int D;
    public static final int E;
    public static final int F;
    public static final int G;
    public static final int H;
    public static final int I;

    /* renamed from: J */
    public static final int f253826J;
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
    public static final ht4.e0 W;
    public static final kt4.e X;

    /* renamed from: z */
    public static final lt4.i0 f253827z;
    public String field_app_id;
    public long field_begin_time;
    public long field_block_mask;
    public byte[] field_cardTpInfoData;
    public String field_card_id;
    public String field_card_tp_id;
    public int field_categoryType;
    public String field_consumer;
    public byte[] field_dataInfoData;
    public long field_end_time;
    public String field_from_username;
    public int field_itemIndex;
    public long field_local_updateTime;
    public byte[] field_shareInfoData;
    public long field_share_time;
    public byte[] field_shopInfoData;
    public int field_status;
    public long field_updateSeq;
    public long field_updateTime;

    /* renamed from: d */
    public boolean f253828d = true;

    /* renamed from: e */
    public boolean f253829e = true;

    /* renamed from: f */
    public boolean f253830f = true;

    /* renamed from: g */
    public boolean f253831g = true;

    /* renamed from: h */
    public boolean f253832h = true;

    /* renamed from: i */
    public boolean f253833i = true;

    /* renamed from: m */
    public boolean f253834m = true;

    /* renamed from: n */
    public boolean f253835n = true;

    /* renamed from: o */
    public boolean f253836o = true;

    /* renamed from: p */
    public boolean f253837p = true;

    /* renamed from: q */
    public boolean f253838q = true;

    /* renamed from: r */
    public boolean f253839r = true;

    /* renamed from: s */
    public boolean f253840s = true;

    /* renamed from: t */
    public boolean f253841t = true;

    /* renamed from: u */
    public boolean f253842u = true;

    /* renamed from: v */
    public boolean f253843v = true;

    /* renamed from: w */
    public boolean f253844w = true;

    /* renamed from: x */
    public boolean f253845x = true;

    /* renamed from: y */
    public boolean f253846y = true;

    static {
        lt4.i0 i0Var = new lt4.i0("ShareCardInfo");
        f253827z = i0Var;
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
        A = new String[]{"CREATE INDEX IF NOT EXISTS ShareCardInfo_card_tp_id_index ON ShareCardInfo(card_tp_id)"};
        B = 553933994;
        C = 993874895;
        D = -45243957;
        E = -567770122;
        F = -1411074055;
        G = -892481550;
        H = -1787965651;
        I = 1178839178;
        f253826J = -295931082;
        K = 1112183971;
        L = 1725551537;
        M = -1949209898;
        N = 1286327134;
        P = 1504693058;
        Q = 1666431812;
        R = 97592951;
        S = -907236722;
        T = 426250584;
        U = 2133307775;
        V = 108705909;
        W = initAutoDBInfo(y9.class);
        X = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[19];
        String[] strArr = new String[20];
        e0Var.f264827c = strArr;
        strArr[0] = "card_id";
        e0Var.f264828d.put("card_id", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "card_id";
        e0Var.f264827c[1] = "card_tp_id";
        e0Var.f264828d.put("card_tp_id", "TEXT");
        e0Var.f264827c[2] = "from_username";
        e0Var.f264828d.put("from_username", "TEXT");
        e0Var.f264827c[3] = "consumer";
        e0Var.f264828d.put("consumer", "TEXT");
        e0Var.f264827c[4] = ConstantsKinda.INTENT_LITEAPP_APPID;
        e0Var.f264828d.put(ConstantsKinda.INTENT_LITEAPP_APPID, "TEXT");
        e0Var.f264827c[5] = "status";
        e0Var.f264828d.put("status", "INTEGER");
        e0Var.f264827c[6] = "share_time";
        e0Var.f264828d.put("share_time", "LONG");
        e0Var.f264827c[7] = "local_updateTime";
        e0Var.f264828d.put("local_updateTime", "LONG");
        e0Var.f264827c[8] = d4.COL_UPDATETIME;
        e0Var.f264828d.put(d4.COL_UPDATETIME, "LONG");
        e0Var.f264827c[9] = "begin_time";
        e0Var.f264828d.put("begin_time", "LONG");
        e0Var.f264827c[10] = "end_time";
        e0Var.f264828d.put("end_time", "LONG");
        e0Var.f264827c[11] = "updateSeq";
        e0Var.f264828d.put("updateSeq", "LONG");
        e0Var.f264827c[12] = "block_mask";
        e0Var.f264828d.put("block_mask", "LONG");
        e0Var.f264827c[13] = "dataInfoData";
        e0Var.f264828d.put("dataInfoData", "BLOB");
        e0Var.f264827c[14] = "cardTpInfoData";
        e0Var.f264828d.put("cardTpInfoData", "BLOB");
        e0Var.f264827c[15] = "shareInfoData";
        e0Var.f264828d.put("shareInfoData", "BLOB");
        e0Var.f264827c[16] = "shopInfoData";
        e0Var.f264828d.put("shopInfoData", "BLOB");
        e0Var.f264827c[17] = "categoryType";
        e0Var.f264828d.put("categoryType", "INTEGER default '0' ");
        e0Var.f264827c[18] = "itemIndex";
        e0Var.f264828d.put("itemIndex", "INTEGER default '0' ");
        e0Var.f264827c[19] = "rowid";
        e0Var.f264829e = " card_id TEXT PRIMARY KEY ,  card_tp_id TEXT,  from_username TEXT,  consumer TEXT,  app_id TEXT,  status INTEGER,  share_time LONG,  local_updateTime LONG,  updateTime LONG,  begin_time LONG,  end_time LONG,  updateSeq LONG,  block_mask LONG,  dataInfoData BLOB,  cardTpInfoData BLOB,  shareInfoData BLOB,  shopInfoData BLOB,  categoryType INTEGER default '0' ,  itemIndex INTEGER default '0' ";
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
            if (B == iHashCode) {
                try {
                    this.field_card_id = cursor.getString(i16);
                    this.f253828d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShareCardInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    this.field_card_tp_id = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShareCardInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_from_username = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShareCardInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    this.field_consumer = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShareCardInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_app_id = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShareCardInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    this.field_status = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShareCardInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_share_time = cursor.getLong(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShareCardInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I == iHashCode) {
                try {
                    this.field_local_updateTime = cursor.getLong(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShareCardInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253826J == iHashCode) {
                try {
                    this.field_updateTime = cursor.getLong(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShareCardInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K == iHashCode) {
                try {
                    this.field_begin_time = cursor.getLong(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShareCardInfo", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (L == iHashCode) {
                try {
                    this.field_end_time = cursor.getLong(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShareCardInfo", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (M == iHashCode) {
                try {
                    this.field_updateSeq = cursor.getLong(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShareCardInfo", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (N == iHashCode) {
                try {
                    this.field_block_mask = cursor.getLong(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShareCardInfo", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (P == iHashCode) {
                try {
                    this.field_dataInfoData = cursor.getBlob(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShareCardInfo", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Q == iHashCode) {
                try {
                    this.field_cardTpInfoData = cursor.getBlob(i16);
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShareCardInfo", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (R == iHashCode) {
                try {
                    this.field_shareInfoData = cursor.getBlob(i16);
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShareCardInfo", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (S == iHashCode) {
                try {
                    this.field_shopInfoData = cursor.getBlob(i16);
                } catch (Throwable th22) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShareCardInfo", th22, "convertFrom %s", columnNames[i16]);
                    String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (T == iHashCode) {
                try {
                    this.field_categoryType = cursor.getInt(i16);
                } catch (Throwable th23) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShareCardInfo", th23, "convertFrom %s", columnNames[i16]);
                    String str18 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (U == iHashCode) {
                try {
                    this.field_itemIndex = cursor.getInt(i16);
                } catch (Throwable th24) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShareCardInfo", th24, "convertFrom %s", columnNames[i16]);
                    String str19 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (V == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f253828d) {
            contentValues.put("card_id", this.field_card_id);
        }
        if (this.f253829e) {
            contentValues.put("card_tp_id", this.field_card_tp_id);
        }
        if (this.f253830f) {
            contentValues.put("from_username", this.field_from_username);
        }
        if (this.f253831g) {
            contentValues.put("consumer", this.field_consumer);
        }
        if (this.f253832h) {
            contentValues.put(ConstantsKinda.INTENT_LITEAPP_APPID, this.field_app_id);
        }
        if (this.f253833i) {
            contentValues.put("status", Integer.valueOf(this.field_status));
        }
        if (this.f253834m) {
            contentValues.put("share_time", Long.valueOf(this.field_share_time));
        }
        if (this.f253835n) {
            contentValues.put("local_updateTime", Long.valueOf(this.field_local_updateTime));
        }
        if (this.f253836o) {
            contentValues.put(d4.COL_UPDATETIME, Long.valueOf(this.field_updateTime));
        }
        if (this.f253837p) {
            contentValues.put("begin_time", Long.valueOf(this.field_begin_time));
        }
        if (this.f253838q) {
            contentValues.put("end_time", Long.valueOf(this.field_end_time));
        }
        if (this.f253839r) {
            contentValues.put("updateSeq", Long.valueOf(this.field_updateSeq));
        }
        if (this.f253840s) {
            contentValues.put("block_mask", Long.valueOf(this.field_block_mask));
        }
        if (this.f253841t) {
            contentValues.put("dataInfoData", this.field_dataInfoData);
        }
        if (this.f253842u) {
            contentValues.put("cardTpInfoData", this.field_cardTpInfoData);
        }
        if (this.f253843v) {
            contentValues.put("shareInfoData", this.field_shareInfoData);
        }
        if (this.f253844w) {
            contentValues.put("shopInfoData", this.field_shopInfoData);
        }
        if (this.f253845x) {
            contentValues.put("categoryType", Integer.valueOf(this.field_categoryType));
        }
        if (this.f253846y) {
            contentValues.put("itemIndex", Integer.valueOf(this.field_itemIndex));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseShareCardInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS ShareCardInfo ( ");
        ht4.e0 e0Var = W;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : A) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseShareCardInfo", "createTableSql %s", str2);
            i0Var.i("ShareCardInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "ShareCardInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseShareCardInfo", "updateTableSql %s", str3);
            i0Var.i("ShareCardInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseShareCardInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return W;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return X;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_card_id;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f253827z;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f253827z.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("card_id")) {
            this.field_card_id = contentValues.getAsString("card_id");
            if (z16) {
                this.f253828d = true;
            }
        }
        if (contentValues.containsKey("card_tp_id")) {
            this.field_card_tp_id = contentValues.getAsString("card_tp_id");
            if (z16) {
                this.f253829e = true;
            }
        }
        if (contentValues.containsKey("from_username")) {
            this.field_from_username = contentValues.getAsString("from_username");
            if (z16) {
                this.f253830f = true;
            }
        }
        if (contentValues.containsKey("consumer")) {
            this.field_consumer = contentValues.getAsString("consumer");
            if (z16) {
                this.f253831g = true;
            }
        }
        if (contentValues.containsKey(ConstantsKinda.INTENT_LITEAPP_APPID)) {
            this.field_app_id = contentValues.getAsString(ConstantsKinda.INTENT_LITEAPP_APPID);
            if (z16) {
                this.f253832h = true;
            }
        }
        if (contentValues.containsKey("status")) {
            this.field_status = contentValues.getAsInteger("status").intValue();
            if (z16) {
                this.f253833i = true;
            }
        }
        if (contentValues.containsKey("share_time")) {
            this.field_share_time = contentValues.getAsLong("share_time").longValue();
            if (z16) {
                this.f253834m = true;
            }
        }
        if (contentValues.containsKey("local_updateTime")) {
            this.field_local_updateTime = contentValues.getAsLong("local_updateTime").longValue();
            if (z16) {
                this.f253835n = true;
            }
        }
        if (contentValues.containsKey(d4.COL_UPDATETIME)) {
            this.field_updateTime = contentValues.getAsLong(d4.COL_UPDATETIME).longValue();
            if (z16) {
                this.f253836o = true;
            }
        }
        if (contentValues.containsKey("begin_time")) {
            this.field_begin_time = contentValues.getAsLong("begin_time").longValue();
            if (z16) {
                this.f253837p = true;
            }
        }
        if (contentValues.containsKey("end_time")) {
            this.field_end_time = contentValues.getAsLong("end_time").longValue();
            if (z16) {
                this.f253838q = true;
            }
        }
        if (contentValues.containsKey("updateSeq")) {
            this.field_updateSeq = contentValues.getAsLong("updateSeq").longValue();
            if (z16) {
                this.f253839r = true;
            }
        }
        if (contentValues.containsKey("block_mask")) {
            this.field_block_mask = contentValues.getAsLong("block_mask").longValue();
            if (z16) {
                this.f253840s = true;
            }
        }
        if (contentValues.containsKey("dataInfoData")) {
            this.field_dataInfoData = contentValues.getAsByteArray("dataInfoData");
            if (z16) {
                this.f253841t = true;
            }
        }
        if (contentValues.containsKey("cardTpInfoData")) {
            this.field_cardTpInfoData = contentValues.getAsByteArray("cardTpInfoData");
            if (z16) {
                this.f253842u = true;
            }
        }
        if (contentValues.containsKey("shareInfoData")) {
            this.field_shareInfoData = contentValues.getAsByteArray("shareInfoData");
            if (z16) {
                this.f253843v = true;
            }
        }
        if (contentValues.containsKey("shopInfoData")) {
            this.field_shopInfoData = contentValues.getAsByteArray("shopInfoData");
            if (z16) {
                this.f253844w = true;
            }
        }
        if (contentValues.containsKey("categoryType")) {
            this.field_categoryType = contentValues.getAsInteger("categoryType").intValue();
            if (z16) {
                this.f253845x = true;
            }
        }
        if (contentValues.containsKey("itemIndex")) {
            this.field_itemIndex = contentValues.getAsInteger("itemIndex").intValue();
            if (z16) {
                this.f253846y = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
