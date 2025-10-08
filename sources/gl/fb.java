package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes13.dex */
public class fb extends ht4.f0 {
    public static final lt4.i0 C;
    public static final String[] D;
    public static final int E;
    public static final int F;
    public static final int G;
    public static final int H;
    public static final int I;

    /* renamed from: J */
    public static final int f249501J;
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
    public static final kt4.e f249502l1;

    /* renamed from: p0 */
    public static final int f249503p0;

    /* renamed from: x0 */
    public static final int f249504x0;

    /* renamed from: y0 */
    public static final ht4.e0 f249505y0;
    public long field_begin_time;
    public String field_block_mask;
    public byte[] field_cardTpInfoData;
    public String field_card_id;
    public String field_card_tp_id;
    public int field_card_type;
    public long field_create_time;
    public byte[] field_dataInfoData;
    public int field_delete_state_flag;
    public long field_end_time;
    public String field_from_username;
    public boolean field_is_dynamic;
    public String field_label_wording;
    public long field_local_updateTime;
    public byte[] field_shareInfoData;
    public byte[] field_shopInfoData;
    public int field_status;
    public String field_stickyAnnouncement;
    public int field_stickyEndTime;
    public int field_stickyIndex;
    public long field_updateSeq;
    public long field_updateTime;

    /* renamed from: d */
    public boolean f249506d = true;

    /* renamed from: e */
    public boolean f249507e = true;

    /* renamed from: f */
    public boolean f249508f = true;

    /* renamed from: g */
    public boolean f249509g = true;

    /* renamed from: h */
    public boolean f249510h = true;

    /* renamed from: i */
    public boolean f249511i = true;

    /* renamed from: m */
    public boolean f249512m = true;

    /* renamed from: n */
    public boolean f249513n = true;

    /* renamed from: o */
    public boolean f249514o = true;

    /* renamed from: p */
    public boolean f249515p = true;

    /* renamed from: q */
    public boolean f249516q = true;

    /* renamed from: r */
    public boolean f249517r = true;

    /* renamed from: s */
    public boolean f249518s = true;

    /* renamed from: t */
    public boolean f249519t = true;

    /* renamed from: u */
    public boolean f249520u = true;

    /* renamed from: v */
    public boolean f249521v = true;

    /* renamed from: w */
    public boolean f249522w = true;

    /* renamed from: x */
    public boolean f249523x = true;

    /* renamed from: y */
    public boolean f249524y = true;

    /* renamed from: z */
    public boolean f249525z = true;
    public boolean A = true;
    public boolean B = true;

    static {
        lt4.i0 i0Var = new lt4.i0("UserCardInfo");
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
        D = new String[]{"CREATE INDEX IF NOT EXISTS UserCardInfo_card_type_index ON UserCardInfo(card_type)"};
        E = 553933994;
        F = 993874895;
        G = -45243957;
        H = -892481550;
        I = -709538450;
        f249501J = 1178839178;
        K = -295931082;
        L = -1949209898;
        M = -493574096;
        N = 1112183971;
        P = 1725551537;
        Q = 1286327134;
        R = 1504693058;
        S = 1666431812;
        T = 97592951;
        U = -907236722;
        V = 2132201577;
        W = 1090750495;
        X = 1442069968;
        Y = -245025015;
        Z = 1584393805;
        f249503p0 = -669890006;
        f249504x0 = 108705909;
        f249505y0 = initAutoDBInfo(fb.class);
        f249502l1 = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[22];
        String[] strArr = new String[23];
        e0Var.f264827c = strArr;
        strArr[0] = "card_id";
        e0Var.f264828d.put("card_id", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "card_id";
        e0Var.f264827c[1] = "card_tp_id";
        e0Var.f264828d.put("card_tp_id", "TEXT");
        e0Var.f264827c[2] = "from_username";
        e0Var.f264828d.put("from_username", "TEXT");
        e0Var.f264827c[3] = "status";
        e0Var.f264828d.put("status", "INTEGER");
        e0Var.f264827c[4] = "delete_state_flag";
        e0Var.f264828d.put("delete_state_flag", "INTEGER");
        e0Var.f264827c[5] = "local_updateTime";
        e0Var.f264828d.put("local_updateTime", "LONG");
        e0Var.f264827c[6] = d4.COL_UPDATETIME;
        e0Var.f264828d.put(d4.COL_UPDATETIME, "LONG");
        e0Var.f264827c[7] = "updateSeq";
        e0Var.f264828d.put("updateSeq", "LONG");
        e0Var.f264827c[8] = "create_time";
        e0Var.f264828d.put("create_time", "LONG");
        e0Var.f264827c[9] = "begin_time";
        e0Var.f264828d.put("begin_time", "LONG");
        e0Var.f264827c[10] = "end_time";
        e0Var.f264828d.put("end_time", "LONG");
        e0Var.f264827c[11] = "block_mask";
        e0Var.f264828d.put("block_mask", "TEXT");
        e0Var.f264827c[12] = "dataInfoData";
        e0Var.f264828d.put("dataInfoData", "BLOB");
        e0Var.f264827c[13] = "cardTpInfoData";
        e0Var.f264828d.put("cardTpInfoData", "BLOB");
        e0Var.f264827c[14] = "shareInfoData";
        e0Var.f264828d.put("shareInfoData", "BLOB");
        e0Var.f264827c[15] = "shopInfoData";
        e0Var.f264828d.put("shopInfoData", "BLOB");
        e0Var.f264827c[16] = "stickyIndex";
        e0Var.f264828d.put("stickyIndex", "INTEGER");
        e0Var.f264827c[17] = "stickyEndTime";
        e0Var.f264828d.put("stickyEndTime", "INTEGER");
        e0Var.f264827c[18] = "stickyAnnouncement";
        e0Var.f264828d.put("stickyAnnouncement", "TEXT");
        e0Var.f264827c[19] = "card_type";
        e0Var.f264828d.put("card_type", "INTEGER default '-1' ");
        e0Var.f264827c[20] = "label_wording";
        e0Var.f264828d.put("label_wording", "TEXT");
        e0Var.f264827c[21] = "is_dynamic";
        e0Var.f264828d.put("is_dynamic", "INTEGER");
        e0Var.f264827c[22] = "rowid";
        e0Var.f264829e = " card_id TEXT PRIMARY KEY ,  card_tp_id TEXT,  from_username TEXT,  status INTEGER,  delete_state_flag INTEGER,  local_updateTime LONG,  updateTime LONG,  updateSeq LONG,  create_time LONG,  begin_time LONG,  end_time LONG,  block_mask TEXT,  dataInfoData BLOB,  cardTpInfoData BLOB,  shareInfoData BLOB,  shopInfoData BLOB,  stickyIndex INTEGER,  stickyEndTime INTEGER,  stickyAnnouncement TEXT,  card_type INTEGER default '-1' ,  label_wording TEXT,  is_dynamic INTEGER";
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
            if (E == iHashCode) {
                try {
                    this.field_card_id = cursor.getString(i16);
                    this.f249506d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseUserCardInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_card_tp_id = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseUserCardInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    this.field_from_username = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseUserCardInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_status = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseUserCardInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I == iHashCode) {
                try {
                    this.field_delete_state_flag = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseUserCardInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249501J == iHashCode) {
                try {
                    this.field_local_updateTime = cursor.getLong(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseUserCardInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K == iHashCode) {
                try {
                    this.field_updateTime = cursor.getLong(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseUserCardInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (L == iHashCode) {
                try {
                    this.field_updateSeq = cursor.getLong(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseUserCardInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (M == iHashCode) {
                try {
                    this.field_create_time = cursor.getLong(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseUserCardInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (N == iHashCode) {
                try {
                    this.field_begin_time = cursor.getLong(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseUserCardInfo", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (P == iHashCode) {
                try {
                    this.field_end_time = cursor.getLong(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseUserCardInfo", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Q == iHashCode) {
                try {
                    this.field_block_mask = cursor.getString(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseUserCardInfo", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (R == iHashCode) {
                try {
                    this.field_dataInfoData = cursor.getBlob(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseUserCardInfo", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (S == iHashCode) {
                try {
                    this.field_cardTpInfoData = cursor.getBlob(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseUserCardInfo", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (T == iHashCode) {
                try {
                    this.field_shareInfoData = cursor.getBlob(i16);
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseUserCardInfo", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (U == iHashCode) {
                try {
                    this.field_shopInfoData = cursor.getBlob(i16);
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseUserCardInfo", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (V == iHashCode) {
                try {
                    this.field_stickyIndex = cursor.getInt(i16);
                } catch (Throwable th22) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseUserCardInfo", th22, "convertFrom %s", columnNames[i16]);
                    String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (W == iHashCode) {
                try {
                    this.field_stickyEndTime = cursor.getInt(i16);
                } catch (Throwable th23) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseUserCardInfo", th23, "convertFrom %s", columnNames[i16]);
                    String str18 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (X == iHashCode) {
                try {
                    this.field_stickyAnnouncement = cursor.getString(i16);
                } catch (Throwable th24) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseUserCardInfo", th24, "convertFrom %s", columnNames[i16]);
                    String str19 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Y == iHashCode) {
                try {
                    this.field_card_type = cursor.getInt(i16);
                } catch (Throwable th25) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseUserCardInfo", th25, "convertFrom %s", columnNames[i16]);
                    String str20 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Z == iHashCode) {
                try {
                    this.field_label_wording = cursor.getString(i16);
                } catch (Throwable th26) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseUserCardInfo", th26, "convertFrom %s", columnNames[i16]);
                    String str21 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249503p0 == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_is_dynamic = z16;
                } catch (Throwable th27) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseUserCardInfo", th27, "convertFrom %s", columnNames[i16]);
                    String str22 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249504x0 == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f249506d) {
            contentValues.put("card_id", this.field_card_id);
        }
        if (this.f249507e) {
            contentValues.put("card_tp_id", this.field_card_tp_id);
        }
        if (this.f249508f) {
            contentValues.put("from_username", this.field_from_username);
        }
        if (this.f249509g) {
            contentValues.put("status", Integer.valueOf(this.field_status));
        }
        if (this.f249510h) {
            contentValues.put("delete_state_flag", Integer.valueOf(this.field_delete_state_flag));
        }
        if (this.f249511i) {
            contentValues.put("local_updateTime", Long.valueOf(this.field_local_updateTime));
        }
        if (this.f249512m) {
            contentValues.put(d4.COL_UPDATETIME, Long.valueOf(this.field_updateTime));
        }
        if (this.f249513n) {
            contentValues.put("updateSeq", Long.valueOf(this.field_updateSeq));
        }
        if (this.f249514o) {
            contentValues.put("create_time", Long.valueOf(this.field_create_time));
        }
        if (this.f249515p) {
            contentValues.put("begin_time", Long.valueOf(this.field_begin_time));
        }
        if (this.f249516q) {
            contentValues.put("end_time", Long.valueOf(this.field_end_time));
        }
        if (this.f249517r) {
            contentValues.put("block_mask", this.field_block_mask);
        }
        if (this.f249518s) {
            contentValues.put("dataInfoData", this.field_dataInfoData);
        }
        if (this.f249519t) {
            contentValues.put("cardTpInfoData", this.field_cardTpInfoData);
        }
        if (this.f249520u) {
            contentValues.put("shareInfoData", this.field_shareInfoData);
        }
        if (this.f249521v) {
            contentValues.put("shopInfoData", this.field_shopInfoData);
        }
        if (this.f249522w) {
            contentValues.put("stickyIndex", Integer.valueOf(this.field_stickyIndex));
        }
        if (this.f249523x) {
            contentValues.put("stickyEndTime", Integer.valueOf(this.field_stickyEndTime));
        }
        if (this.f249524y) {
            contentValues.put("stickyAnnouncement", this.field_stickyAnnouncement);
        }
        if (this.f249525z) {
            contentValues.put("card_type", Integer.valueOf(this.field_card_type));
        }
        if (this.A) {
            contentValues.put("label_wording", this.field_label_wording);
        }
        if (this.B) {
            if (this.field_is_dynamic) {
                contentValues.put("is_dynamic", (Integer) 1);
            } else {
                contentValues.put("is_dynamic", (Integer) 0);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseUserCardInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS UserCardInfo ( ");
        ht4.e0 e0Var = f249505y0;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : D) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseUserCardInfo", "createTableSql %s", str2);
            i0Var.i("UserCardInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "UserCardInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseUserCardInfo", "updateTableSql %s", str3);
            i0Var.i("UserCardInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseUserCardInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f249505y0;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f249502l1;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_card_id;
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
        if (contentValues.containsKey("card_id")) {
            this.field_card_id = contentValues.getAsString("card_id");
            if (z16) {
                this.f249506d = true;
            }
        }
        if (contentValues.containsKey("card_tp_id")) {
            this.field_card_tp_id = contentValues.getAsString("card_tp_id");
            if (z16) {
                this.f249507e = true;
            }
        }
        if (contentValues.containsKey("from_username")) {
            this.field_from_username = contentValues.getAsString("from_username");
            if (z16) {
                this.f249508f = true;
            }
        }
        if (contentValues.containsKey("status")) {
            this.field_status = contentValues.getAsInteger("status").intValue();
            if (z16) {
                this.f249509g = true;
            }
        }
        if (contentValues.containsKey("delete_state_flag")) {
            this.field_delete_state_flag = contentValues.getAsInteger("delete_state_flag").intValue();
            if (z16) {
                this.f249510h = true;
            }
        }
        if (contentValues.containsKey("local_updateTime")) {
            this.field_local_updateTime = contentValues.getAsLong("local_updateTime").longValue();
            if (z16) {
                this.f249511i = true;
            }
        }
        if (contentValues.containsKey(d4.COL_UPDATETIME)) {
            this.field_updateTime = contentValues.getAsLong(d4.COL_UPDATETIME).longValue();
            if (z16) {
                this.f249512m = true;
            }
        }
        if (contentValues.containsKey("updateSeq")) {
            this.field_updateSeq = contentValues.getAsLong("updateSeq").longValue();
            if (z16) {
                this.f249513n = true;
            }
        }
        if (contentValues.containsKey("create_time")) {
            this.field_create_time = contentValues.getAsLong("create_time").longValue();
            if (z16) {
                this.f249514o = true;
            }
        }
        if (contentValues.containsKey("begin_time")) {
            this.field_begin_time = contentValues.getAsLong("begin_time").longValue();
            if (z16) {
                this.f249515p = true;
            }
        }
        if (contentValues.containsKey("end_time")) {
            this.field_end_time = contentValues.getAsLong("end_time").longValue();
            if (z16) {
                this.f249516q = true;
            }
        }
        if (contentValues.containsKey("block_mask")) {
            this.field_block_mask = contentValues.getAsString("block_mask");
            if (z16) {
                this.f249517r = true;
            }
        }
        if (contentValues.containsKey("dataInfoData")) {
            this.field_dataInfoData = contentValues.getAsByteArray("dataInfoData");
            if (z16) {
                this.f249518s = true;
            }
        }
        if (contentValues.containsKey("cardTpInfoData")) {
            this.field_cardTpInfoData = contentValues.getAsByteArray("cardTpInfoData");
            if (z16) {
                this.f249519t = true;
            }
        }
        if (contentValues.containsKey("shareInfoData")) {
            this.field_shareInfoData = contentValues.getAsByteArray("shareInfoData");
            if (z16) {
                this.f249520u = true;
            }
        }
        if (contentValues.containsKey("shopInfoData")) {
            this.field_shopInfoData = contentValues.getAsByteArray("shopInfoData");
            if (z16) {
                this.f249521v = true;
            }
        }
        if (contentValues.containsKey("stickyIndex")) {
            this.field_stickyIndex = contentValues.getAsInteger("stickyIndex").intValue();
            if (z16) {
                this.f249522w = true;
            }
        }
        if (contentValues.containsKey("stickyEndTime")) {
            this.field_stickyEndTime = contentValues.getAsInteger("stickyEndTime").intValue();
            if (z16) {
                this.f249523x = true;
            }
        }
        if (contentValues.containsKey("stickyAnnouncement")) {
            this.field_stickyAnnouncement = contentValues.getAsString("stickyAnnouncement");
            if (z16) {
                this.f249524y = true;
            }
        }
        if (contentValues.containsKey("card_type")) {
            this.field_card_type = contentValues.getAsInteger("card_type").intValue();
            if (z16) {
                this.f249525z = true;
            }
        }
        if (contentValues.containsKey("label_wording")) {
            this.field_label_wording = contentValues.getAsString("label_wording");
            if (z16) {
                this.A = true;
            }
        }
        if (contentValues.containsKey("is_dynamic")) {
            this.field_is_dynamic = contentValues.getAsInteger("is_dynamic").intValue() != 0;
            if (z16) {
                this.B = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
