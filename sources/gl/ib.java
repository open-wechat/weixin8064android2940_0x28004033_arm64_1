package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ib extends ht4.f0 {
    public static final lt4.i0 B;
    public static final String[] C;
    public static final int D;
    public static final int E;
    public static final int F;
    public static final int G;
    public static final int H;
    public static final int I;

    /* renamed from: J */
    public static final int f250176J;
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

    /* renamed from: p0 */
    public static final ht4.e0 f250177p0;

    /* renamed from: x0 */
    public static final kt4.e f250178x0;
    public int field_audioBitrate;
    public int field_audioChannelCount;
    public int field_audioSampleRate;
    public byte[] field_baseItemData;
    public String field_blurBgPath;
    public long field_expiredTime;
    public byte[] field_extraConfig;
    public int field_frameRate;
    public int field_fromScene;
    public byte[] field_location;
    public int field_mixFlag;
    public int field_mixRetryTime;
    public String field_reportInfo;
    public int field_status;
    public int field_targetHeight;
    public int field_targetWidth;
    public String field_taskId;
    public long field_timeStamp;
    public String field_userData;
    public int field_videoBitrate;
    public int field_videoRotate;

    /* renamed from: d */
    public boolean f250179d = true;

    /* renamed from: e */
    public boolean f250180e = true;

    /* renamed from: f */
    public boolean f250181f = true;

    /* renamed from: g */
    public boolean f250182g = true;

    /* renamed from: h */
    public boolean f250183h = true;

    /* renamed from: i */
    public boolean f250184i = true;

    /* renamed from: m */
    public boolean f250185m = true;

    /* renamed from: n */
    public boolean f250186n = true;

    /* renamed from: o */
    public boolean f250187o = true;

    /* renamed from: p */
    public boolean f250188p = true;

    /* renamed from: q */
    public boolean f250189q = true;

    /* renamed from: r */
    public boolean f250190r = true;

    /* renamed from: s */
    public boolean f250191s = true;

    /* renamed from: t */
    public boolean f250192t = true;

    /* renamed from: u */
    public boolean f250193u = true;

    /* renamed from: v */
    public boolean f250194v = true;

    /* renamed from: w */
    public boolean f250195w = true;

    /* renamed from: x */
    public boolean f250196x = true;

    /* renamed from: y */
    public boolean f250197y = true;

    /* renamed from: z */
    public boolean f250198z = true;
    public boolean A = true;

    static {
        lt4.i0 i0Var = new lt4.i0("VideoEditInfo");
        B = i0Var;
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
        C = new String[0];
        D = -880873088;
        E = -492230834;
        F = 25573622;
        G = 374093465;
        H = -92515438;
        I = -892481550;
        f250176J = -2092294475;
        K = -869614056;
        L = -249426318;
        M = -1688626505;
        N = -1475447264;
        P = -739414846;
        Q = 545057773;
        R = 1009735094;
        S = 902870898;
        T = 1931047938;
        U = -266964459;
        V = 1901043637;
        W = 1072729064;
        X = -1881330351;
        Y = 69094146;
        Z = 108705909;
        f250177p0 = initAutoDBInfo(ib.class);
        f250178x0 = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[21];
        String[] strArr = new String[22];
        e0Var.f264827c = strArr;
        strArr[0] = "taskId";
        e0Var.f264828d.put("taskId", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "taskId";
        e0Var.f264827c[1] = "baseItemData";
        e0Var.f264828d.put("baseItemData", "BLOB");
        e0Var.f264827c[2] = "timeStamp";
        e0Var.f264828d.put("timeStamp", "LONG");
        e0Var.f264827c[3] = "mixRetryTime";
        e0Var.f264828d.put("mixRetryTime", "INTEGER");
        e0Var.f264827c[4] = "expiredTime";
        e0Var.f264828d.put("expiredTime", "LONG");
        e0Var.f264827c[5] = "status";
        e0Var.f264828d.put("status", "INTEGER");
        e0Var.f264827c[6] = "targetWidth";
        e0Var.f264828d.put("targetWidth", "INTEGER");
        e0Var.f264827c[7] = "targetHeight";
        e0Var.f264828d.put("targetHeight", "INTEGER");
        e0Var.f264827c[8] = "videoBitrate";
        e0Var.f264828d.put("videoBitrate", "INTEGER");
        e0Var.f264827c[9] = "audioBitrate";
        e0Var.f264828d.put("audioBitrate", "INTEGER");
        e0Var.f264827c[10] = "audioSampleRate";
        e0Var.f264828d.put("audioSampleRate", "INTEGER");
        e0Var.f264827c[11] = "audioChannelCount";
        e0Var.f264828d.put("audioChannelCount", "INTEGER");
        e0Var.f264827c[12] = "frameRate";
        e0Var.f264828d.put("frameRate", "INTEGER");
        e0Var.f264827c[13] = "videoRotate";
        e0Var.f264828d.put("videoRotate", "INTEGER");
        e0Var.f264827c[14] = "extraConfig";
        e0Var.f264828d.put("extraConfig", "BLOB");
        e0Var.f264827c[15] = "reportInfo";
        e0Var.f264828d.put("reportInfo", "TEXT");
        e0Var.f264827c[16] = "userData";
        e0Var.f264828d.put("userData", "TEXT");
        e0Var.f264827c[17] = oa.b.LOCATION;
        e0Var.f264828d.put(oa.b.LOCATION, "BLOB");
        e0Var.f264827c[18] = "mixFlag";
        e0Var.f264828d.put("mixFlag", "INTEGER");
        e0Var.f264827c[19] = "blurBgPath";
        e0Var.f264828d.put("blurBgPath", "TEXT");
        e0Var.f264827c[20] = "fromScene";
        e0Var.f264828d.put("fromScene", "INTEGER");
        e0Var.f264827c[21] = "rowid";
        e0Var.f264829e = " taskId TEXT PRIMARY KEY ,  baseItemData BLOB,  timeStamp LONG,  mixRetryTime INTEGER,  expiredTime LONG,  status INTEGER,  targetWidth INTEGER,  targetHeight INTEGER,  videoBitrate INTEGER,  audioBitrate INTEGER,  audioSampleRate INTEGER,  audioChannelCount INTEGER,  frameRate INTEGER,  videoRotate INTEGER,  extraConfig BLOB,  reportInfo TEXT,  userData TEXT,  location BLOB,  mixFlag INTEGER,  blurBgPath TEXT,  fromScene INTEGER";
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
            if (D == iHashCode) {
                try {
                    this.field_taskId = cursor.getString(i16);
                    this.f250179d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVideoEditInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    this.field_baseItemData = cursor.getBlob(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVideoEditInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_timeStamp = cursor.getLong(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVideoEditInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    this.field_mixRetryTime = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVideoEditInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_expiredTime = cursor.getLong(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVideoEditInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I == iHashCode) {
                try {
                    this.field_status = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVideoEditInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250176J == iHashCode) {
                try {
                    this.field_targetWidth = cursor.getInt(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVideoEditInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K == iHashCode) {
                try {
                    this.field_targetHeight = cursor.getInt(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVideoEditInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (L == iHashCode) {
                try {
                    this.field_videoBitrate = cursor.getInt(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVideoEditInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (M == iHashCode) {
                try {
                    this.field_audioBitrate = cursor.getInt(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVideoEditInfo", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (N == iHashCode) {
                try {
                    this.field_audioSampleRate = cursor.getInt(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVideoEditInfo", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (P == iHashCode) {
                try {
                    this.field_audioChannelCount = cursor.getInt(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVideoEditInfo", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Q == iHashCode) {
                try {
                    this.field_frameRate = cursor.getInt(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVideoEditInfo", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (R == iHashCode) {
                try {
                    this.field_videoRotate = cursor.getInt(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVideoEditInfo", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (S == iHashCode) {
                try {
                    this.field_extraConfig = cursor.getBlob(i16);
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVideoEditInfo", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (T == iHashCode) {
                try {
                    this.field_reportInfo = cursor.getString(i16);
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVideoEditInfo", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (U == iHashCode) {
                try {
                    this.field_userData = cursor.getString(i16);
                } catch (Throwable th22) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVideoEditInfo", th22, "convertFrom %s", columnNames[i16]);
                    String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (V == iHashCode) {
                try {
                    this.field_location = cursor.getBlob(i16);
                } catch (Throwable th23) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVideoEditInfo", th23, "convertFrom %s", columnNames[i16]);
                    String str18 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (W == iHashCode) {
                try {
                    this.field_mixFlag = cursor.getInt(i16);
                } catch (Throwable th24) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVideoEditInfo", th24, "convertFrom %s", columnNames[i16]);
                    String str19 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (X == iHashCode) {
                try {
                    this.field_blurBgPath = cursor.getString(i16);
                } catch (Throwable th25) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVideoEditInfo", th25, "convertFrom %s", columnNames[i16]);
                    String str20 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Y == iHashCode) {
                try {
                    this.field_fromScene = cursor.getInt(i16);
                } catch (Throwable th26) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVideoEditInfo", th26, "convertFrom %s", columnNames[i16]);
                    String str21 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Z == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f250179d) {
            contentValues.put("taskId", this.field_taskId);
        }
        if (this.f250180e) {
            contentValues.put("baseItemData", this.field_baseItemData);
        }
        if (this.f250181f) {
            contentValues.put("timeStamp", Long.valueOf(this.field_timeStamp));
        }
        if (this.f250182g) {
            contentValues.put("mixRetryTime", Integer.valueOf(this.field_mixRetryTime));
        }
        if (this.f250183h) {
            contentValues.put("expiredTime", Long.valueOf(this.field_expiredTime));
        }
        if (this.f250184i) {
            contentValues.put("status", Integer.valueOf(this.field_status));
        }
        if (this.f250185m) {
            contentValues.put("targetWidth", Integer.valueOf(this.field_targetWidth));
        }
        if (this.f250186n) {
            contentValues.put("targetHeight", Integer.valueOf(this.field_targetHeight));
        }
        if (this.f250187o) {
            contentValues.put("videoBitrate", Integer.valueOf(this.field_videoBitrate));
        }
        if (this.f250188p) {
            contentValues.put("audioBitrate", Integer.valueOf(this.field_audioBitrate));
        }
        if (this.f250189q) {
            contentValues.put("audioSampleRate", Integer.valueOf(this.field_audioSampleRate));
        }
        if (this.f250190r) {
            contentValues.put("audioChannelCount", Integer.valueOf(this.field_audioChannelCount));
        }
        if (this.f250191s) {
            contentValues.put("frameRate", Integer.valueOf(this.field_frameRate));
        }
        if (this.f250192t) {
            contentValues.put("videoRotate", Integer.valueOf(this.field_videoRotate));
        }
        if (this.f250193u) {
            contentValues.put("extraConfig", this.field_extraConfig);
        }
        if (this.f250194v) {
            contentValues.put("reportInfo", this.field_reportInfo);
        }
        if (this.f250195w) {
            contentValues.put("userData", this.field_userData);
        }
        if (this.f250196x) {
            contentValues.put(oa.b.LOCATION, this.field_location);
        }
        if (this.f250197y) {
            contentValues.put("mixFlag", Integer.valueOf(this.field_mixFlag));
        }
        if (this.f250198z) {
            contentValues.put("blurBgPath", this.field_blurBgPath);
        }
        if (this.A) {
            contentValues.put("fromScene", Integer.valueOf(this.field_fromScene));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseVideoEditInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS VideoEditInfo ( ");
        ht4.e0 e0Var = f250177p0;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : C) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseVideoEditInfo", "createTableSql %s", str2);
            i0Var.i("VideoEditInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "VideoEditInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseVideoEditInfo", "updateTableSql %s", str3);
            i0Var.i("VideoEditInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseVideoEditInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f250177p0;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f250178x0;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_taskId;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return B;
    }

    @Override // ht4.f0
    public String getTableName() {
        return B.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("taskId")) {
            this.field_taskId = contentValues.getAsString("taskId");
            if (z16) {
                this.f250179d = true;
            }
        }
        if (contentValues.containsKey("baseItemData")) {
            this.field_baseItemData = contentValues.getAsByteArray("baseItemData");
            if (z16) {
                this.f250180e = true;
            }
        }
        if (contentValues.containsKey("timeStamp")) {
            this.field_timeStamp = contentValues.getAsLong("timeStamp").longValue();
            if (z16) {
                this.f250181f = true;
            }
        }
        if (contentValues.containsKey("mixRetryTime")) {
            this.field_mixRetryTime = contentValues.getAsInteger("mixRetryTime").intValue();
            if (z16) {
                this.f250182g = true;
            }
        }
        if (contentValues.containsKey("expiredTime")) {
            this.field_expiredTime = contentValues.getAsLong("expiredTime").longValue();
            if (z16) {
                this.f250183h = true;
            }
        }
        if (contentValues.containsKey("status")) {
            this.field_status = contentValues.getAsInteger("status").intValue();
            if (z16) {
                this.f250184i = true;
            }
        }
        if (contentValues.containsKey("targetWidth")) {
            this.field_targetWidth = contentValues.getAsInteger("targetWidth").intValue();
            if (z16) {
                this.f250185m = true;
            }
        }
        if (contentValues.containsKey("targetHeight")) {
            this.field_targetHeight = contentValues.getAsInteger("targetHeight").intValue();
            if (z16) {
                this.f250186n = true;
            }
        }
        if (contentValues.containsKey("videoBitrate")) {
            this.field_videoBitrate = contentValues.getAsInteger("videoBitrate").intValue();
            if (z16) {
                this.f250187o = true;
            }
        }
        if (contentValues.containsKey("audioBitrate")) {
            this.field_audioBitrate = contentValues.getAsInteger("audioBitrate").intValue();
            if (z16) {
                this.f250188p = true;
            }
        }
        if (contentValues.containsKey("audioSampleRate")) {
            this.field_audioSampleRate = contentValues.getAsInteger("audioSampleRate").intValue();
            if (z16) {
                this.f250189q = true;
            }
        }
        if (contentValues.containsKey("audioChannelCount")) {
            this.field_audioChannelCount = contentValues.getAsInteger("audioChannelCount").intValue();
            if (z16) {
                this.f250190r = true;
            }
        }
        if (contentValues.containsKey("frameRate")) {
            this.field_frameRate = contentValues.getAsInteger("frameRate").intValue();
            if (z16) {
                this.f250191s = true;
            }
        }
        if (contentValues.containsKey("videoRotate")) {
            this.field_videoRotate = contentValues.getAsInteger("videoRotate").intValue();
            if (z16) {
                this.f250192t = true;
            }
        }
        if (contentValues.containsKey("extraConfig")) {
            this.field_extraConfig = contentValues.getAsByteArray("extraConfig");
            if (z16) {
                this.f250193u = true;
            }
        }
        if (contentValues.containsKey("reportInfo")) {
            this.field_reportInfo = contentValues.getAsString("reportInfo");
            if (z16) {
                this.f250194v = true;
            }
        }
        if (contentValues.containsKey("userData")) {
            this.field_userData = contentValues.getAsString("userData");
            if (z16) {
                this.f250195w = true;
            }
        }
        if (contentValues.containsKey(oa.b.LOCATION)) {
            this.field_location = contentValues.getAsByteArray(oa.b.LOCATION);
            if (z16) {
                this.f250196x = true;
            }
        }
        if (contentValues.containsKey("mixFlag")) {
            this.field_mixFlag = contentValues.getAsInteger("mixFlag").intValue();
            if (z16) {
                this.f250197y = true;
            }
        }
        if (contentValues.containsKey("blurBgPath")) {
            this.field_blurBgPath = contentValues.getAsString("blurBgPath");
            if (z16) {
                this.f250198z = true;
            }
        }
        if (contentValues.containsKey("fromScene")) {
            this.field_fromScene = contentValues.getAsInteger("fromScene").intValue();
            if (z16) {
                this.A = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
