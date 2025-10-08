package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.LinkedList;
import wq4.i96;

/* loaded from: classes9.dex */
public class c8 extends ht4.f0 {
    public static final lt4.i0 B;
    public static final String[] C;
    public static final int D;
    public static final int E;
    public static final int F;
    public static final int G;
    public static final int H;
    public static final int I;

    /* renamed from: J */
    public static final int f248724J;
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
    public static final ht4.e0 f248725p0;

    /* renamed from: x0 */
    public static final kt4.e f248726x0;
    public long field_beginShowTime;
    public long field_disappearTime;
    public String field_dynamicPath;
    public long field_exposureDisappearTime;
    public long field_exposureTime;
    public String field_extInfo;
    public String field_icon_url;
    public String field_lang;
    public int field_maxClientVersion;
    public int field_minClientVersion;
    public long field_overdueTime;
    public i96 field_parents;
    public int field_path;
    public int field_priority;
    public String field_regCountry;
    public int field_showType;
    public int field_state;
    public int field_tipId;
    public int field_tipType;
    public String field_title;
    public String field_uniqueId;

    /* renamed from: d */
    public boolean f248727d = true;

    /* renamed from: e */
    public boolean f248728e = true;

    /* renamed from: f */
    public boolean f248729f = true;

    /* renamed from: g */
    public boolean f248730g = true;

    /* renamed from: h */
    public boolean f248731h = true;

    /* renamed from: i */
    public boolean f248732i = true;

    /* renamed from: m */
    public boolean f248733m = true;

    /* renamed from: n */
    public boolean f248734n = true;

    /* renamed from: o */
    public boolean f248735o = true;

    /* renamed from: p */
    public boolean f248736p = true;

    /* renamed from: q */
    public boolean f248737q = true;

    /* renamed from: r */
    public boolean f248738r = true;

    /* renamed from: s */
    public boolean f248739s = true;

    /* renamed from: t */
    public boolean f248740t = true;

    /* renamed from: u */
    public boolean f248741u = true;

    /* renamed from: v */
    public boolean f248742v = true;

    /* renamed from: w */
    public boolean f248743w = true;

    /* renamed from: x */
    public boolean f248744x = true;

    /* renamed from: y */
    public boolean f248745y = true;

    /* renamed from: z */
    public boolean f248746z = true;
    public boolean A = true;

    static {
        lt4.i0 i0Var = new lt4.i0("NewTipsInfo2");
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
        D = -294460212;
        E = 3433509;
        F = -338815017;
        G = 110371416;
        H = -737588055;
        I = -793375479;
        f248724J = 110366486;
        K = -1165461084;
        L = -1311637899;
        M = 376569651;
        N = -1648924556;
        P = 1637261197;
        Q = -1596363504;
        R = 111723337;
        S = 1359467867;
        T = 1423336329;
        U = -1306498449;
        V = 109757585;
        W = -258801404;
        X = 3314158;
        Y = -1348655006;
        Z = 108705909;
        f248725p0 = initAutoDBInfo(c8.class);
        f248726x0 = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[21];
        String[] strArr = new String[22];
        e0Var.f264827c = strArr;
        strArr[0] = "uniqueId";
        e0Var.f264828d.put("uniqueId", "TEXT");
        e0Var.f264827c[1] = ConstantsKinda.INTENT_LITEAPP_PATH;
        e0Var.f264828d.put(ConstantsKinda.INTENT_LITEAPP_PATH, "INTEGER");
        e0Var.f264827c[2] = "showType";
        e0Var.f264828d.put("showType", "INTEGER");
        e0Var.f264827c[3] = FFmpegMetadataRetriever.METADATA_KEY_TITLE;
        e0Var.f264828d.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "TEXT");
        e0Var.f264827c[4] = "icon_url";
        e0Var.f264828d.put("icon_url", "TEXT");
        e0Var.f264827c[5] = "parents";
        e0Var.f264828d.put("parents", "BLOB");
        e0Var.f264827c[6] = "tipId";
        e0Var.f264828d.put("tipId", "INTEGER");
        e0Var.f264827c[7] = DownloadInfo.PRIORITY;
        e0Var.f264828d.put(DownloadInfo.PRIORITY, "INTEGER");
        e0Var.f264827c[8] = "tipType";
        e0Var.f264828d.put("tipType", "INTEGER");
        e0Var.f264827c[9] = "beginShowTime";
        e0Var.f264828d.put("beginShowTime", "LONG");
        e0Var.f264827c[10] = m.COL_EXPOSURETIME;
        e0Var.f264828d.put(m.COL_EXPOSURETIME, "LONG");
        e0Var.f264827c[11] = "overdueTime";
        e0Var.f264828d.put("overdueTime", "LONG");
        e0Var.f264827c[12] = "disappearTime";
        e0Var.f264828d.put("disappearTime", "LONG");
        e0Var.f264827c[13] = "exposureDisappearTime";
        e0Var.f264828d.put("exposureDisappearTime", "LONG");
        e0Var.f264827c[14] = "minClientVersion";
        e0Var.f264828d.put("minClientVersion", "INTEGER");
        e0Var.f264827c[15] = "maxClientVersion";
        e0Var.f264828d.put("maxClientVersion", "INTEGER");
        e0Var.f264827c[16] = "extInfo";
        e0Var.f264828d.put("extInfo", "TEXT");
        e0Var.f264827c[17] = "state";
        e0Var.f264828d.put("state", "INTEGER default '0' ");
        e0Var.f264827c[18] = "dynamicPath";
        e0Var.f264828d.put("dynamicPath", "TEXT");
        e0Var.f264827c[19] = "lang";
        e0Var.f264828d.put("lang", "TEXT");
        e0Var.f264827c[20] = "regCountry";
        e0Var.f264828d.put("regCountry", "TEXT");
        e0Var.f264827c[21] = "rowid";
        e0Var.f264829e = " uniqueId TEXT,  path INTEGER,  showType INTEGER,  title TEXT,  icon_url TEXT,  parents BLOB,  tipId INTEGER,  priority INTEGER,  tipType INTEGER,  beginShowTime LONG,  exposureTime LONG,  overdueTime LONG,  disappearTime LONG,  exposureDisappearTime LONG,  minClientVersion INTEGER,  maxClientVersion INTEGER,  extInfo TEXT,  state INTEGER default '0' ,  dynamicPath TEXT,  lang TEXT,  regCountry TEXT";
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
                    this.field_uniqueId = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseNewTipsInfo2", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    this.field_path = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseNewTipsInfo2", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_showType = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseNewTipsInfo2", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    this.field_title = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseNewTipsInfo2", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_icon_url = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseNewTipsInfo2", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I == iHashCode) {
                try {
                    byte[] blob = cursor.getBlob(i16);
                    if (blob != null && blob.length > 0) {
                        this.field_parents = (i96) new i96().parseFrom(blob);
                    }
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseNewTipsInfo2", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248724J == iHashCode) {
                try {
                    this.field_tipId = cursor.getInt(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseNewTipsInfo2", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K == iHashCode) {
                try {
                    this.field_priority = cursor.getInt(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseNewTipsInfo2", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (L == iHashCode) {
                try {
                    this.field_tipType = cursor.getInt(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseNewTipsInfo2", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (M == iHashCode) {
                try {
                    this.field_beginShowTime = cursor.getLong(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseNewTipsInfo2", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (N == iHashCode) {
                try {
                    this.field_exposureTime = cursor.getLong(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseNewTipsInfo2", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (P == iHashCode) {
                try {
                    this.field_overdueTime = cursor.getLong(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseNewTipsInfo2", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Q == iHashCode) {
                try {
                    this.field_disappearTime = cursor.getLong(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseNewTipsInfo2", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (R == iHashCode) {
                try {
                    this.field_exposureDisappearTime = cursor.getLong(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseNewTipsInfo2", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (S == iHashCode) {
                try {
                    this.field_minClientVersion = cursor.getInt(i16);
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseNewTipsInfo2", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (T == iHashCode) {
                try {
                    this.field_maxClientVersion = cursor.getInt(i16);
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseNewTipsInfo2", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (U == iHashCode) {
                try {
                    this.field_extInfo = cursor.getString(i16);
                } catch (Throwable th22) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseNewTipsInfo2", th22, "convertFrom %s", columnNames[i16]);
                    String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (V == iHashCode) {
                try {
                    this.field_state = cursor.getInt(i16);
                } catch (Throwable th23) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseNewTipsInfo2", th23, "convertFrom %s", columnNames[i16]);
                    String str18 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (W == iHashCode) {
                try {
                    this.field_dynamicPath = cursor.getString(i16);
                } catch (Throwable th24) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseNewTipsInfo2", th24, "convertFrom %s", columnNames[i16]);
                    String str19 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (X == iHashCode) {
                try {
                    this.field_lang = cursor.getString(i16);
                } catch (Throwable th25) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseNewTipsInfo2", th25, "convertFrom %s", columnNames[i16]);
                    String str20 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Y == iHashCode) {
                try {
                    this.field_regCountry = cursor.getString(i16);
                } catch (Throwable th26) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseNewTipsInfo2", th26, "convertFrom %s", columnNames[i16]);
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
        if (this.f248727d) {
            contentValues.put("uniqueId", this.field_uniqueId);
        }
        if (this.f248728e) {
            contentValues.put(ConstantsKinda.INTENT_LITEAPP_PATH, Integer.valueOf(this.field_path));
        }
        if (this.f248729f) {
            contentValues.put("showType", Integer.valueOf(this.field_showType));
        }
        if (this.f248730g) {
            contentValues.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, this.field_title);
        }
        if (this.f248731h) {
            contentValues.put("icon_url", this.field_icon_url);
        }
        if (this.f248732i) {
            i96 i96Var = this.field_parents;
            if (i96Var != null) {
                try {
                    contentValues.put("parents", i96Var.toByteArray());
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseNewTipsInfo2", e16.getMessage(), null);
                }
            } else {
                contentValues.put("parents", (byte[]) null);
            }
        }
        if (this.f248733m) {
            contentValues.put("tipId", Integer.valueOf(this.field_tipId));
        }
        if (this.f248734n) {
            contentValues.put(DownloadInfo.PRIORITY, Integer.valueOf(this.field_priority));
        }
        if (this.f248735o) {
            contentValues.put("tipType", Integer.valueOf(this.field_tipType));
        }
        if (this.f248736p) {
            contentValues.put("beginShowTime", Long.valueOf(this.field_beginShowTime));
        }
        if (this.f248737q) {
            contentValues.put(m.COL_EXPOSURETIME, Long.valueOf(this.field_exposureTime));
        }
        if (this.f248738r) {
            contentValues.put("overdueTime", Long.valueOf(this.field_overdueTime));
        }
        if (this.f248739s) {
            contentValues.put("disappearTime", Long.valueOf(this.field_disappearTime));
        }
        if (this.f248740t) {
            contentValues.put("exposureDisappearTime", Long.valueOf(this.field_exposureDisappearTime));
        }
        if (this.f248741u) {
            contentValues.put("minClientVersion", Integer.valueOf(this.field_minClientVersion));
        }
        if (this.f248742v) {
            contentValues.put("maxClientVersion", Integer.valueOf(this.field_maxClientVersion));
        }
        if (this.f248743w) {
            contentValues.put("extInfo", this.field_extInfo);
        }
        if (this.f248744x) {
            contentValues.put("state", Integer.valueOf(this.field_state));
        }
        if (this.f248745y) {
            contentValues.put("dynamicPath", this.field_dynamicPath);
        }
        if (this.f248746z) {
            contentValues.put("lang", this.field_lang);
        }
        if (this.A) {
            contentValues.put("regCountry", this.field_regCountry);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseNewTipsInfo2", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS NewTipsInfo2 ( ");
        ht4.e0 e0Var = f248725p0;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : C) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseNewTipsInfo2", "createTableSql %s", str2);
            i0Var.i("NewTipsInfo2", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "NewTipsInfo2", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseNewTipsInfo2", "updateTableSql %s", str3);
            i0Var.i("NewTipsInfo2", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseNewTipsInfo2", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f248725p0;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f248726x0;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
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
        if (contentValues.containsKey("uniqueId")) {
            this.field_uniqueId = contentValues.getAsString("uniqueId");
            if (z16) {
                this.f248727d = true;
            }
        }
        if (contentValues.containsKey(ConstantsKinda.INTENT_LITEAPP_PATH)) {
            this.field_path = contentValues.getAsInteger(ConstantsKinda.INTENT_LITEAPP_PATH).intValue();
            if (z16) {
                this.f248728e = true;
            }
        }
        if (contentValues.containsKey("showType")) {
            this.field_showType = contentValues.getAsInteger("showType").intValue();
            if (z16) {
                this.f248729f = true;
            }
        }
        if (contentValues.containsKey(FFmpegMetadataRetriever.METADATA_KEY_TITLE)) {
            this.field_title = contentValues.getAsString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            if (z16) {
                this.f248730g = true;
            }
        }
        if (contentValues.containsKey("icon_url")) {
            this.field_icon_url = contentValues.getAsString("icon_url");
            if (z16) {
                this.f248731h = true;
            }
        }
        if (contentValues.containsKey("parents")) {
            try {
                byte[] asByteArray = contentValues.getAsByteArray("parents");
                if (asByteArray != null && asByteArray.length > 0) {
                    this.field_parents = (i96) new i96().parseFrom(asByteArray);
                    if (z16) {
                        this.f248732i = true;
                    }
                }
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseNewTipsInfo2", e16.getMessage(), null);
            }
        }
        if (contentValues.containsKey("tipId")) {
            this.field_tipId = contentValues.getAsInteger("tipId").intValue();
            if (z16) {
                this.f248733m = true;
            }
        }
        if (contentValues.containsKey(DownloadInfo.PRIORITY)) {
            this.field_priority = contentValues.getAsInteger(DownloadInfo.PRIORITY).intValue();
            if (z16) {
                this.f248734n = true;
            }
        }
        if (contentValues.containsKey("tipType")) {
            this.field_tipType = contentValues.getAsInteger("tipType").intValue();
            if (z16) {
                this.f248735o = true;
            }
        }
        if (contentValues.containsKey("beginShowTime")) {
            this.field_beginShowTime = contentValues.getAsLong("beginShowTime").longValue();
            if (z16) {
                this.f248736p = true;
            }
        }
        if (contentValues.containsKey(m.COL_EXPOSURETIME)) {
            this.field_exposureTime = contentValues.getAsLong(m.COL_EXPOSURETIME).longValue();
            if (z16) {
                this.f248737q = true;
            }
        }
        if (contentValues.containsKey("overdueTime")) {
            this.field_overdueTime = contentValues.getAsLong("overdueTime").longValue();
            if (z16) {
                this.f248738r = true;
            }
        }
        if (contentValues.containsKey("disappearTime")) {
            this.field_disappearTime = contentValues.getAsLong("disappearTime").longValue();
            if (z16) {
                this.f248739s = true;
            }
        }
        if (contentValues.containsKey("exposureDisappearTime")) {
            this.field_exposureDisappearTime = contentValues.getAsLong("exposureDisappearTime").longValue();
            if (z16) {
                this.f248740t = true;
            }
        }
        if (contentValues.containsKey("minClientVersion")) {
            this.field_minClientVersion = contentValues.getAsInteger("minClientVersion").intValue();
            if (z16) {
                this.f248741u = true;
            }
        }
        if (contentValues.containsKey("maxClientVersion")) {
            this.field_maxClientVersion = contentValues.getAsInteger("maxClientVersion").intValue();
            if (z16) {
                this.f248742v = true;
            }
        }
        if (contentValues.containsKey("extInfo")) {
            this.field_extInfo = contentValues.getAsString("extInfo");
            if (z16) {
                this.f248743w = true;
            }
        }
        if (contentValues.containsKey("state")) {
            this.field_state = contentValues.getAsInteger("state").intValue();
            if (z16) {
                this.f248744x = true;
            }
        }
        if (contentValues.containsKey("dynamicPath")) {
            this.field_dynamicPath = contentValues.getAsString("dynamicPath");
            if (z16) {
                this.f248745y = true;
            }
        }
        if (contentValues.containsKey("lang")) {
            this.field_lang = contentValues.getAsString("lang");
            if (z16) {
                this.f248746z = true;
            }
        }
        if (contentValues.containsKey("regCountry")) {
            this.field_regCountry = contentValues.getAsString("regCountry");
            if (z16) {
                this.A = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
