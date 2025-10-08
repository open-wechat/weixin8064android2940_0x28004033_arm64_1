package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.tmassistantsdk.storage.table.ClientInfoTable;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ea extends ht4.f0 {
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
    public static final int f249215J;
    public static final int K;
    public static final int L;
    public static final int M;
    public static final int N;
    public static final int P;
    public static final ht4.e0 Q;
    public static final kt4.e R;

    /* renamed from: w */
    public static final lt4.i0 f249216w;

    /* renamed from: x */
    public static final String[] f249217x;

    /* renamed from: y */
    public static final int f249218y;

    /* renamed from: z */
    public static final int f249219z;
    public String field_clientId;
    public long field_commentSvrID;
    public int field_commentflag;
    public int field_createTime;
    public byte[] field_curActionBuf;
    public short field_isRead;
    public int field_isReminding;
    public boolean field_isSend;
    public int field_isSilence;
    public int field_msgRelevanceType;
    public long field_parentID;
    public byte[] field_refActionBuf;
    public long field_snsID;
    public int field_springWishFlag;
    public String field_talker;
    public int field_type;

    /* renamed from: d */
    public boolean f249220d = true;

    /* renamed from: e */
    public boolean f249221e = true;

    /* renamed from: f */
    public boolean f249222f = true;

    /* renamed from: g */
    public boolean f249223g = true;

    /* renamed from: h */
    public boolean f249224h = true;

    /* renamed from: i */
    public boolean f249225i = true;

    /* renamed from: m */
    public boolean f249226m = true;

    /* renamed from: n */
    public boolean f249227n = true;

    /* renamed from: o */
    public boolean f249228o = true;

    /* renamed from: p */
    public boolean f249229p = true;

    /* renamed from: q */
    public boolean f249230q = true;

    /* renamed from: r */
    public boolean f249231r = true;

    /* renamed from: s */
    public boolean f249232s = true;

    /* renamed from: t */
    public boolean f249233t = true;

    /* renamed from: u */
    public boolean f249234u = true;

    /* renamed from: v */
    public boolean f249235v = true;

    static {
        lt4.i0 i0Var = new lt4.i0("SnsComment");
        f249216w = i0Var;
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
        f249217x = new String[]{"CREATE INDEX IF NOT EXISTS SnsComment_snsID_index ON SnsComment(snsID)", "CREATE INDEX IF NOT EXISTS SnsComment_parentID_index ON SnsComment(parentID)", "CREATE INDEX IF NOT EXISTS SnsComment_isRead_index ON SnsComment(isRead)", "CREATE INDEX IF NOT EXISTS SnsComment_isSend_index ON SnsComment(isSend)"};
        f249218y = 109594771;
        f249219z = 1175162693;
        A = -1180158496;
        B = 1369213417;
        C = -881080743;
        D = 3575610;
        E = -1180128302;
        F = 1378908669;
        G = 64794890;
        H = 784608427;
        I = 908408390;
        f249215J = 2104075851;
        K = 1512848407;
        L = -1207860768;
        M = 115171378;
        N = -2013356365;
        P = 108705909;
        Q = initAutoDBInfo(ea.class);
        R = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[16];
        String[] strArr = new String[17];
        e0Var.f264827c = strArr;
        strArr[0] = "snsID";
        e0Var.f264828d.put("snsID", "LONG");
        e0Var.f264827c[1] = "parentID";
        e0Var.f264828d.put("parentID", "LONG");
        e0Var.f264827c[2] = "isRead";
        e0Var.f264828d.put("isRead", "SHORT default '0' ");
        e0Var.f264827c[3] = "createTime";
        e0Var.f264828d.put("createTime", "INTEGER");
        e0Var.f264827c[4] = "talker";
        e0Var.f264828d.put("talker", "TEXT");
        e0Var.f264827c[5] = "type";
        e0Var.f264828d.put("type", "INTEGER");
        e0Var.f264827c[6] = "isSend";
        e0Var.f264828d.put("isSend", "INTEGER default 'false' ");
        e0Var.f264827c[7] = "curActionBuf";
        e0Var.f264828d.put("curActionBuf", "BLOB");
        e0Var.f264827c[8] = "refActionBuf";
        e0Var.f264828d.put("refActionBuf", "BLOB");
        e0Var.f264827c[9] = "commentSvrID";
        e0Var.f264828d.put("commentSvrID", "LONG");
        e0Var.f264827c[10] = ClientInfoTable.Columns.CLIENTID;
        e0Var.f264828d.put(ClientInfoTable.Columns.CLIENTID, "TEXT");
        e0Var.f264827c[11] = "commentflag";
        e0Var.f264828d.put("commentflag", "INTEGER");
        e0Var.f264827c[12] = "isSilence";
        e0Var.f264828d.put("isSilence", "INTEGER default '0' ");
        e0Var.f264827c[13] = "springWishFlag";
        e0Var.f264828d.put("springWishFlag", "INTEGER default '0' ");
        e0Var.f264827c[14] = "msgRelevanceType";
        e0Var.f264828d.put("msgRelevanceType", "INTEGER default '0' ");
        e0Var.f264827c[15] = "isReminding";
        e0Var.f264828d.put("isReminding", "INTEGER default '0' ");
        e0Var.f264827c[16] = "rowid";
        e0Var.f264829e = " snsID LONG,  parentID LONG,  isRead SHORT default '0' ,  createTime INTEGER,  talker TEXT,  type INTEGER,  isSend INTEGER default 'false' ,  curActionBuf BLOB,  refActionBuf BLOB,  commentSvrID LONG,  clientId TEXT,  commentflag INTEGER,  isSilence INTEGER default '0' ,  springWishFlag INTEGER default '0' ,  msgRelevanceType INTEGER default '0' ,  isReminding INTEGER default '0' ";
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
            if (f249218y == iHashCode) {
                try {
                    this.field_snsID = cursor.getLong(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsComment", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249219z == iHashCode) {
                try {
                    this.field_parentID = cursor.getLong(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsComment", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_isRead = cursor.getShort(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsComment", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_createTime = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsComment", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    this.field_talker = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsComment", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_type = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsComment", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    this.field_isSend = cursor.getInt(i16) != 0;
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsComment", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_curActionBuf = cursor.getBlob(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsComment", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    this.field_refActionBuf = cursor.getBlob(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsComment", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_commentSvrID = cursor.getLong(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsComment", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I == iHashCode) {
                try {
                    this.field_clientId = cursor.getString(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsComment", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249215J == iHashCode) {
                try {
                    this.field_commentflag = cursor.getInt(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsComment", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K == iHashCode) {
                try {
                    this.field_isSilence = cursor.getInt(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsComment", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (L == iHashCode) {
                try {
                    this.field_springWishFlag = cursor.getInt(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsComment", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (M == iHashCode) {
                try {
                    this.field_msgRelevanceType = cursor.getInt(i16);
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsComment", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (N == iHashCode) {
                try {
                    this.field_isReminding = cursor.getInt(i16);
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsComment", th21, "convertFrom %s", columnNames[i16]);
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
        if (this.f249220d) {
            contentValues.put("snsID", Long.valueOf(this.field_snsID));
        }
        if (this.f249221e) {
            contentValues.put("parentID", Long.valueOf(this.field_parentID));
        }
        if (this.f249222f) {
            contentValues.put("isRead", Short.valueOf(this.field_isRead));
        }
        if (this.f249223g) {
            contentValues.put("createTime", Integer.valueOf(this.field_createTime));
        }
        if (this.f249224h) {
            contentValues.put("talker", this.field_talker);
        }
        if (this.f249225i) {
            contentValues.put("type", Integer.valueOf(this.field_type));
        }
        if (this.f249226m) {
            if (this.field_isSend) {
                contentValues.put("isSend", (Integer) 1);
            } else {
                contentValues.put("isSend", (Integer) 0);
            }
        }
        if (this.f249227n) {
            contentValues.put("curActionBuf", this.field_curActionBuf);
        }
        if (this.f249228o) {
            contentValues.put("refActionBuf", this.field_refActionBuf);
        }
        if (this.f249229p) {
            contentValues.put("commentSvrID", Long.valueOf(this.field_commentSvrID));
        }
        if (this.f249230q) {
            contentValues.put(ClientInfoTable.Columns.CLIENTID, this.field_clientId);
        }
        if (this.f249231r) {
            contentValues.put("commentflag", Integer.valueOf(this.field_commentflag));
        }
        if (this.f249232s) {
            contentValues.put("isSilence", Integer.valueOf(this.field_isSilence));
        }
        if (this.f249233t) {
            contentValues.put("springWishFlag", Integer.valueOf(this.field_springWishFlag));
        }
        if (this.f249234u) {
            contentValues.put("msgRelevanceType", Integer.valueOf(this.field_msgRelevanceType));
        }
        if (this.f249235v) {
            contentValues.put("isReminding", Integer.valueOf(this.field_isReminding));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseSnsComment", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS SnsComment ( ");
        ht4.e0 e0Var = Q;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f249217x) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseSnsComment", "createTableSql %s", str2);
            i0Var.i("SnsComment", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "SnsComment", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseSnsComment", "updateTableSql %s", str3);
            i0Var.i("SnsComment", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseSnsComment", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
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
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f249216w;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f249216w.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("snsID")) {
            this.field_snsID = contentValues.getAsLong("snsID").longValue();
            if (z16) {
                this.f249220d = true;
            }
        }
        if (contentValues.containsKey("parentID")) {
            this.field_parentID = contentValues.getAsLong("parentID").longValue();
            if (z16) {
                this.f249221e = true;
            }
        }
        if (contentValues.containsKey("isRead")) {
            this.field_isRead = contentValues.getAsShort("isRead").shortValue();
            if (z16) {
                this.f249222f = true;
            }
        }
        if (contentValues.containsKey("createTime")) {
            this.field_createTime = contentValues.getAsInteger("createTime").intValue();
            if (z16) {
                this.f249223g = true;
            }
        }
        if (contentValues.containsKey("talker")) {
            this.field_talker = contentValues.getAsString("talker");
            if (z16) {
                this.f249224h = true;
            }
        }
        if (contentValues.containsKey("type")) {
            this.field_type = contentValues.getAsInteger("type").intValue();
            if (z16) {
                this.f249225i = true;
            }
        }
        if (contentValues.containsKey("isSend")) {
            this.field_isSend = contentValues.getAsInteger("isSend").intValue() != 0;
            if (z16) {
                this.f249226m = true;
            }
        }
        if (contentValues.containsKey("curActionBuf")) {
            this.field_curActionBuf = contentValues.getAsByteArray("curActionBuf");
            if (z16) {
                this.f249227n = true;
            }
        }
        if (contentValues.containsKey("refActionBuf")) {
            this.field_refActionBuf = contentValues.getAsByteArray("refActionBuf");
            if (z16) {
                this.f249228o = true;
            }
        }
        if (contentValues.containsKey("commentSvrID")) {
            this.field_commentSvrID = contentValues.getAsLong("commentSvrID").longValue();
            if (z16) {
                this.f249229p = true;
            }
        }
        if (contentValues.containsKey(ClientInfoTable.Columns.CLIENTID)) {
            this.field_clientId = contentValues.getAsString(ClientInfoTable.Columns.CLIENTID);
            if (z16) {
                this.f249230q = true;
            }
        }
        if (contentValues.containsKey("commentflag")) {
            this.field_commentflag = contentValues.getAsInteger("commentflag").intValue();
            if (z16) {
                this.f249231r = true;
            }
        }
        if (contentValues.containsKey("isSilence")) {
            this.field_isSilence = contentValues.getAsInteger("isSilence").intValue();
            if (z16) {
                this.f249232s = true;
            }
        }
        if (contentValues.containsKey("springWishFlag")) {
            this.field_springWishFlag = contentValues.getAsInteger("springWishFlag").intValue();
            if (z16) {
                this.f249233t = true;
            }
        }
        if (contentValues.containsKey("msgRelevanceType")) {
            this.field_msgRelevanceType = contentValues.getAsInteger("msgRelevanceType").intValue();
            if (z16) {
                this.f249234u = true;
            }
        }
        if (contentValues.containsKey("isReminding")) {
            this.field_isReminding = contentValues.getAsInteger("isReminding").intValue();
            if (z16) {
                this.f249235v = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
