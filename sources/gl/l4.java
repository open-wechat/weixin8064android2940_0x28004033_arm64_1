package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class l4 extends ht4.f0 {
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
    public static final int f250736J;
    public static final int K;
    public static final ht4.e0 L;
    public static final kt4.e M;

    /* renamed from: u, reason: collision with root package name */
    public static final lt4.i0 f250737u;

    /* renamed from: v, reason: collision with root package name */
    public static final String[] f250738v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f250739w;

    /* renamed from: x, reason: collision with root package name */
    public static final int f250740x;

    /* renamed from: y, reason: collision with root package name */
    public static final int f250741y;

    /* renamed from: z, reason: collision with root package name */
    public static final int f250742z;
    public byte[] field_businessBuf;
    public String field_bypInfo;
    public int field_controlFlag;
    public int field_ctrlInfoType;
    public int field_exposureStatus;
    public String field_feedId;
    public String field_forcePushId;
    public long field_insertTime;
    public String field_liveId;
    public int field_liveStatus;
    public long field_msgId;
    public String field_noticeId;
    public String field_revokeId;
    public String field_tipsId;

    /* renamed from: d, reason: collision with root package name */
    public boolean f250743d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f250744e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f250745f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f250746g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f250747h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f250748i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f250749m = true;

    /* renamed from: n, reason: collision with root package name */
    public boolean f250750n = true;

    /* renamed from: o, reason: collision with root package name */
    public boolean f250751o = true;

    /* renamed from: p, reason: collision with root package name */
    public boolean f250752p = true;

    /* renamed from: q, reason: collision with root package name */
    public boolean f250753q = true;

    /* renamed from: r, reason: collision with root package name */
    public boolean f250754r = true;

    /* renamed from: s, reason: collision with root package name */
    public boolean f250755s = true;

    /* renamed from: t, reason: collision with root package name */
    public boolean f250756t = true;

    static {
        lt4.i0 i0Var = new lt4.i0("FinderLiveNotifyExposureInfo");
        f250737u = i0Var;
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
        f250738v = new String[]{"CREATE INDEX IF NOT EXISTS FinderLiveNotifyExposureInfo_revokeId_index ON FinderLiveNotifyExposureInfo(revokeId)", "CREATE INDEX IF NOT EXISTS FinderLiveNotifyExposureInfo_msgId_index ON FinderLiveNotifyExposureInfo(msgId)", "CREATE INDEX IF NOT EXISTS FinderLiveNotifyExposureInfo_liveId ON FinderLiveNotifyExposureInfo(liveId)"};
        f250739w = -255488447;
        f250740x = 104191100;
        f250741y = 207624153;
        f250742z = 870321150;
        A = 1225207443;
        B = 966165798;
        C = -873566605;
        D = -1102434521;
        E = -1715674519;
        F = -544951136;
        G = -715330413;
        H = 350892871;
        I = -1278410919;
        f250736J = 1585269267;
        K = 108705909;
        L = initAutoDBInfo(l4.class);
        M = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[14];
        String[] strArr = new String[15];
        e0Var.f264827c = strArr;
        strArr[0] = "revokeId";
        e0Var.f264828d.put("revokeId", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "revokeId";
        e0Var.f264827c[1] = "msgId";
        e0Var.f264828d.put("msgId", "LONG");
        e0Var.f264827c[2] = "exposureStatus";
        e0Var.f264828d.put("exposureStatus", "INTEGER default '0' ");
        e0Var.f264827c[3] = "liveStatus";
        e0Var.f264828d.put("liveStatus", "INTEGER default '1' ");
        e0Var.f264827c[4] = "businessBuf";
        e0Var.f264828d.put("businessBuf", "BLOB");
        e0Var.f264827c[5] = "insertTime";
        e0Var.f264828d.put("insertTime", "LONG");
        e0Var.f264827c[6] = "tipsId";
        e0Var.f264828d.put("tipsId", "TEXT");
        e0Var.f264827c[7] = "liveId";
        e0Var.f264828d.put("liveId", "TEXT");
        e0Var.f264827c[8] = "controlFlag";
        e0Var.f264828d.put("controlFlag", "INTEGER");
        e0Var.f264827c[9] = "forcePushId";
        e0Var.f264828d.put("forcePushId", "TEXT");
        e0Var.f264827c[10] = "ctrlInfoType";
        e0Var.f264828d.put("ctrlInfoType", "INTEGER default '0' ");
        e0Var.f264827c[11] = "bypInfo";
        e0Var.f264828d.put("bypInfo", "TEXT");
        e0Var.f264827c[12] = "feedId";
        e0Var.f264828d.put("feedId", "TEXT");
        e0Var.f264827c[13] = "noticeId";
        e0Var.f264828d.put("noticeId", "TEXT");
        e0Var.f264827c[14] = "rowid";
        e0Var.f264829e = " revokeId TEXT PRIMARY KEY ,  msgId LONG,  exposureStatus INTEGER default '0' ,  liveStatus INTEGER default '1' ,  businessBuf BLOB,  insertTime LONG,  tipsId TEXT,  liveId TEXT,  controlFlag INTEGER,  forcePushId TEXT,  ctrlInfoType INTEGER default '0' ,  bypInfo TEXT,  feedId TEXT,  noticeId TEXT";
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
            if (f250739w == iHashCode) {
                try {
                    this.field_revokeId = cursor.getString(i16);
                    this.f250743d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveNotifyExposureInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250740x == iHashCode) {
                try {
                    this.field_msgId = cursor.getLong(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveNotifyExposureInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250741y == iHashCode) {
                try {
                    this.field_exposureStatus = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveNotifyExposureInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250742z == iHashCode) {
                try {
                    this.field_liveStatus = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveNotifyExposureInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_businessBuf = cursor.getBlob(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveNotifyExposureInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_insertTime = cursor.getLong(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveNotifyExposureInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    this.field_tipsId = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveNotifyExposureInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_liveId = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveNotifyExposureInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    this.field_controlFlag = cursor.getInt(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveNotifyExposureInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_forcePushId = cursor.getString(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveNotifyExposureInfo", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    this.field_ctrlInfoType = cursor.getInt(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveNotifyExposureInfo", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_bypInfo = cursor.getString(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveNotifyExposureInfo", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I == iHashCode) {
                try {
                    this.field_feedId = cursor.getString(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveNotifyExposureInfo", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250736J == iHashCode) {
                try {
                    this.field_noticeId = cursor.getString(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveNotifyExposureInfo", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f250743d) {
            contentValues.put("revokeId", this.field_revokeId);
        }
        if (this.f250744e) {
            contentValues.put("msgId", Long.valueOf(this.field_msgId));
        }
        if (this.f250745f) {
            contentValues.put("exposureStatus", Integer.valueOf(this.field_exposureStatus));
        }
        if (this.f250746g) {
            contentValues.put("liveStatus", Integer.valueOf(this.field_liveStatus));
        }
        if (this.f250747h) {
            contentValues.put("businessBuf", this.field_businessBuf);
        }
        if (this.f250748i) {
            contentValues.put("insertTime", Long.valueOf(this.field_insertTime));
        }
        if (this.f250749m) {
            contentValues.put("tipsId", this.field_tipsId);
        }
        if (this.f250750n) {
            contentValues.put("liveId", this.field_liveId);
        }
        if (this.f250751o) {
            contentValues.put("controlFlag", Integer.valueOf(this.field_controlFlag));
        }
        if (this.f250752p) {
            contentValues.put("forcePushId", this.field_forcePushId);
        }
        if (this.f250753q) {
            contentValues.put("ctrlInfoType", Integer.valueOf(this.field_ctrlInfoType));
        }
        if (this.f250754r) {
            contentValues.put("bypInfo", this.field_bypInfo);
        }
        if (this.f250755s) {
            contentValues.put("feedId", this.field_feedId);
        }
        if (this.f250756t) {
            contentValues.put("noticeId", this.field_noticeId);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderLiveNotifyExposureInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS FinderLiveNotifyExposureInfo ( ");
        ht4.e0 e0Var = L;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f250738v) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderLiveNotifyExposureInfo", "createTableSql %s", str2);
            i0Var.i("FinderLiveNotifyExposureInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "FinderLiveNotifyExposureInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderLiveNotifyExposureInfo", "updateTableSql %s", str3);
            i0Var.i("FinderLiveNotifyExposureInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderLiveNotifyExposureInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return L;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return M;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_revokeId;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f250737u;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f250737u.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("revokeId")) {
            this.field_revokeId = contentValues.getAsString("revokeId");
            if (z16) {
                this.f250743d = true;
            }
        }
        if (contentValues.containsKey("msgId")) {
            this.field_msgId = contentValues.getAsLong("msgId").longValue();
            if (z16) {
                this.f250744e = true;
            }
        }
        if (contentValues.containsKey("exposureStatus")) {
            this.field_exposureStatus = contentValues.getAsInteger("exposureStatus").intValue();
            if (z16) {
                this.f250745f = true;
            }
        }
        if (contentValues.containsKey("liveStatus")) {
            this.field_liveStatus = contentValues.getAsInteger("liveStatus").intValue();
            if (z16) {
                this.f250746g = true;
            }
        }
        if (contentValues.containsKey("businessBuf")) {
            this.field_businessBuf = contentValues.getAsByteArray("businessBuf");
            if (z16) {
                this.f250747h = true;
            }
        }
        if (contentValues.containsKey("insertTime")) {
            this.field_insertTime = contentValues.getAsLong("insertTime").longValue();
            if (z16) {
                this.f250748i = true;
            }
        }
        if (contentValues.containsKey("tipsId")) {
            this.field_tipsId = contentValues.getAsString("tipsId");
            if (z16) {
                this.f250749m = true;
            }
        }
        if (contentValues.containsKey("liveId")) {
            this.field_liveId = contentValues.getAsString("liveId");
            if (z16) {
                this.f250750n = true;
            }
        }
        if (contentValues.containsKey("controlFlag")) {
            this.field_controlFlag = contentValues.getAsInteger("controlFlag").intValue();
            if (z16) {
                this.f250751o = true;
            }
        }
        if (contentValues.containsKey("forcePushId")) {
            this.field_forcePushId = contentValues.getAsString("forcePushId");
            if (z16) {
                this.f250752p = true;
            }
        }
        if (contentValues.containsKey("ctrlInfoType")) {
            this.field_ctrlInfoType = contentValues.getAsInteger("ctrlInfoType").intValue();
            if (z16) {
                this.f250753q = true;
            }
        }
        if (contentValues.containsKey("bypInfo")) {
            this.field_bypInfo = contentValues.getAsString("bypInfo");
            if (z16) {
                this.f250754r = true;
            }
        }
        if (contentValues.containsKey("feedId")) {
            this.field_feedId = contentValues.getAsString("feedId");
            if (z16) {
                this.f250755s = true;
            }
        }
        if (contentValues.containsKey("noticeId")) {
            this.field_noticeId = contentValues.getAsString("noticeId");
            if (z16) {
                this.f250756t = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
