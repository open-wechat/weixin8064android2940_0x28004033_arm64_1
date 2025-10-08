package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class kb extends ht4.f0 {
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
    public static final int f250617J;
    public static final int K;
    public static final int L;
    public static final int M;
    public static final int N;
    public static final int P;
    public static final int Q;
    public static final int R;
    public static final ht4.e0 S;
    public static final kt4.e T;

    /* renamed from: x */
    public static final lt4.i0 f250618x;

    /* renamed from: y */
    public static final String[] f250619y;

    /* renamed from: z */
    public static final int f250620z;
    public String field_clientid;
    public long field_createtime;
    public String field_filename;
    public int field_filenowsize;
    public String field_human;
    public long field_lastmodifytime;
    public long field_msgid;
    public int field_msglocalid;
    public int field_nettimes;
    public int field_offset;
    public int field_reserved1;
    public String field_reserved2;
    public int field_status;
    public int field_totallen;
    public String field_user;
    public int field_voiceformat;
    public int field_voicelenght;

    /* renamed from: d */
    public boolean f250621d = true;

    /* renamed from: e */
    public boolean f250622e = true;

    /* renamed from: f */
    public boolean f250623f = true;

    /* renamed from: g */
    public boolean f250624g = true;

    /* renamed from: h */
    public boolean f250625h = true;

    /* renamed from: i */
    public boolean f250626i = true;

    /* renamed from: m */
    public boolean f250627m = true;

    /* renamed from: n */
    public boolean f250628n = true;

    /* renamed from: o */
    public boolean f250629o = true;

    /* renamed from: p */
    public boolean f250630p = true;

    /* renamed from: q */
    public boolean f250631q = true;

    /* renamed from: r */
    public boolean f250632r = true;

    /* renamed from: s */
    public boolean f250633s = true;

    /* renamed from: t */
    public boolean f250634t = true;

    /* renamed from: u */
    public boolean f250635u = true;

    /* renamed from: v */
    public boolean f250636v = true;

    /* renamed from: w */
    public boolean f250637w = true;

    static {
        lt4.i0 i0Var = new lt4.i0("VoiceRemindInfo");
        f250618x = i0Var;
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
        f250619y = new String[]{"CREATE INDEX IF NOT EXISTS voiceRemindFileNameIndex ON VoiceRemindInfo(filename)"};
        f250620z = -734768633;
        A = 3599307;
        B = 104192092;
        C = -1019779949;
        D = -1928440101;
        E = -849883055;
        F = -892481550;
        G = 1370166729;
        H = -572019299;
        I = 908409382;
        f250617J = 642510128;
        K = 2110247717;
        L = 99639597;
        M = 480095145;
        N = 1310513097;
        P = 2022955529;
        Q = 2022955530;
        R = 108705909;
        S = initAutoDBInfo(kb.class);
        T = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[17];
        String[] strArr = new String[18];
        e0Var.f264827c = strArr;
        strArr[0] = FFmpegMetadataRetriever.METADATA_KEY_FILENAME;
        e0Var.f264828d.put(FFmpegMetadataRetriever.METADATA_KEY_FILENAME, "TEXT");
        e0Var.f264827c[1] = "user";
        e0Var.f264828d.put("user", "TEXT");
        e0Var.f264827c[2] = "msgid";
        e0Var.f264828d.put("msgid", "LONG");
        e0Var.f264827c[3] = "offset";
        e0Var.f264828d.put("offset", "INTEGER");
        e0Var.f264827c[4] = "filenowsize";
        e0Var.f264828d.put("filenowsize", "INTEGER");
        e0Var.f264827c[5] = "totallen";
        e0Var.f264828d.put("totallen", "INTEGER");
        e0Var.f264827c[6] = "status";
        e0Var.f264828d.put("status", "INTEGER");
        e0Var.f264827c[7] = "createtime";
        e0Var.f264828d.put("createtime", "LONG");
        e0Var.f264827c[8] = "lastmodifytime";
        e0Var.f264828d.put("lastmodifytime", "LONG");
        e0Var.f264827c[9] = "clientid";
        e0Var.f264828d.put("clientid", "TEXT");
        e0Var.f264827c[10] = "voicelenght";
        e0Var.f264828d.put("voicelenght", "INTEGER");
        e0Var.f264827c[11] = "msglocalid";
        e0Var.f264828d.put("msglocalid", "INTEGER");
        e0Var.f264827c[12] = "human";
        e0Var.f264828d.put("human", "TEXT");
        e0Var.f264827c[13] = "voiceformat";
        e0Var.f264828d.put("voiceformat", "INTEGER");
        e0Var.f264827c[14] = "nettimes";
        e0Var.f264828d.put("nettimes", "INTEGER");
        e0Var.f264827c[15] = "reserved1";
        e0Var.f264828d.put("reserved1", "INTEGER");
        e0Var.f264827c[16] = "reserved2";
        e0Var.f264828d.put("reserved2", "TEXT");
        e0Var.f264827c[17] = "rowid";
        e0Var.f264829e = " filename TEXT,  user TEXT,  msgid LONG,  offset INTEGER,  filenowsize INTEGER,  totallen INTEGER,  status INTEGER,  createtime LONG,  lastmodifytime LONG,  clientid TEXT,  voicelenght INTEGER,  msglocalid INTEGER,  human TEXT,  voiceformat INTEGER,  nettimes INTEGER,  reserved1 INTEGER,  reserved2 TEXT";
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
            if (f250620z == iHashCode) {
                try {
                    this.field_filename = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVoiceRemindInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_user = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVoiceRemindInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_msgid = cursor.getLong(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVoiceRemindInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    this.field_offset = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVoiceRemindInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_filenowsize = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVoiceRemindInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    this.field_totallen = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVoiceRemindInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_status = cursor.getInt(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVoiceRemindInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    this.field_createtime = cursor.getLong(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVoiceRemindInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_lastmodifytime = cursor.getLong(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVoiceRemindInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I == iHashCode) {
                try {
                    this.field_clientid = cursor.getString(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVoiceRemindInfo", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250617J == iHashCode) {
                try {
                    this.field_voicelenght = cursor.getInt(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVoiceRemindInfo", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K == iHashCode) {
                try {
                    this.field_msglocalid = cursor.getInt(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVoiceRemindInfo", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (L == iHashCode) {
                try {
                    this.field_human = cursor.getString(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVoiceRemindInfo", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (M == iHashCode) {
                try {
                    this.field_voiceformat = cursor.getInt(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVoiceRemindInfo", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (N == iHashCode) {
                try {
                    this.field_nettimes = cursor.getInt(i16);
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVoiceRemindInfo", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (P == iHashCode) {
                try {
                    this.field_reserved1 = cursor.getInt(i16);
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVoiceRemindInfo", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Q == iHashCode) {
                try {
                    this.field_reserved2 = cursor.getString(i16);
                } catch (Throwable th22) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVoiceRemindInfo", th22, "convertFrom %s", columnNames[i16]);
                    String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (R == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f250621d) {
            contentValues.put(FFmpegMetadataRetriever.METADATA_KEY_FILENAME, this.field_filename);
        }
        if (this.f250622e) {
            contentValues.put("user", this.field_user);
        }
        if (this.f250623f) {
            contentValues.put("msgid", Long.valueOf(this.field_msgid));
        }
        if (this.f250624g) {
            contentValues.put("offset", Integer.valueOf(this.field_offset));
        }
        if (this.f250625h) {
            contentValues.put("filenowsize", Integer.valueOf(this.field_filenowsize));
        }
        if (this.f250626i) {
            contentValues.put("totallen", Integer.valueOf(this.field_totallen));
        }
        if (this.f250627m) {
            contentValues.put("status", Integer.valueOf(this.field_status));
        }
        if (this.f250628n) {
            contentValues.put("createtime", Long.valueOf(this.field_createtime));
        }
        if (this.f250629o) {
            contentValues.put("lastmodifytime", Long.valueOf(this.field_lastmodifytime));
        }
        if (this.f250630p) {
            contentValues.put("clientid", this.field_clientid);
        }
        if (this.f250631q) {
            contentValues.put("voicelenght", Integer.valueOf(this.field_voicelenght));
        }
        if (this.f250632r) {
            contentValues.put("msglocalid", Integer.valueOf(this.field_msglocalid));
        }
        if (this.f250633s) {
            contentValues.put("human", this.field_human);
        }
        if (this.f250634t) {
            contentValues.put("voiceformat", Integer.valueOf(this.field_voiceformat));
        }
        if (this.f250635u) {
            contentValues.put("nettimes", Integer.valueOf(this.field_nettimes));
        }
        if (this.f250636v) {
            contentValues.put("reserved1", Integer.valueOf(this.field_reserved1));
        }
        if (this.f250637w) {
            contentValues.put("reserved2", this.field_reserved2);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseVoiceRemindInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS VoiceRemindInfo ( ");
        ht4.e0 e0Var = S;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f250619y) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseVoiceRemindInfo", "createTableSql %s", str2);
            i0Var.i("VoiceRemindInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "VoiceRemindInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseVoiceRemindInfo", "updateTableSql %s", str3);
            i0Var.i("VoiceRemindInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseVoiceRemindInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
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
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f250618x;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f250618x.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey(FFmpegMetadataRetriever.METADATA_KEY_FILENAME)) {
            this.field_filename = contentValues.getAsString(FFmpegMetadataRetriever.METADATA_KEY_FILENAME);
            if (z16) {
                this.f250621d = true;
            }
        }
        if (contentValues.containsKey("user")) {
            this.field_user = contentValues.getAsString("user");
            if (z16) {
                this.f250622e = true;
            }
        }
        if (contentValues.containsKey("msgid")) {
            this.field_msgid = contentValues.getAsLong("msgid").longValue();
            if (z16) {
                this.f250623f = true;
            }
        }
        if (contentValues.containsKey("offset")) {
            this.field_offset = contentValues.getAsInteger("offset").intValue();
            if (z16) {
                this.f250624g = true;
            }
        }
        if (contentValues.containsKey("filenowsize")) {
            this.field_filenowsize = contentValues.getAsInteger("filenowsize").intValue();
            if (z16) {
                this.f250625h = true;
            }
        }
        if (contentValues.containsKey("totallen")) {
            this.field_totallen = contentValues.getAsInteger("totallen").intValue();
            if (z16) {
                this.f250626i = true;
            }
        }
        if (contentValues.containsKey("status")) {
            this.field_status = contentValues.getAsInteger("status").intValue();
            if (z16) {
                this.f250627m = true;
            }
        }
        if (contentValues.containsKey("createtime")) {
            this.field_createtime = contentValues.getAsLong("createtime").longValue();
            if (z16) {
                this.f250628n = true;
            }
        }
        if (contentValues.containsKey("lastmodifytime")) {
            this.field_lastmodifytime = contentValues.getAsLong("lastmodifytime").longValue();
            if (z16) {
                this.f250629o = true;
            }
        }
        if (contentValues.containsKey("clientid")) {
            this.field_clientid = contentValues.getAsString("clientid");
            if (z16) {
                this.f250630p = true;
            }
        }
        if (contentValues.containsKey("voicelenght")) {
            this.field_voicelenght = contentValues.getAsInteger("voicelenght").intValue();
            if (z16) {
                this.f250631q = true;
            }
        }
        if (contentValues.containsKey("msglocalid")) {
            this.field_msglocalid = contentValues.getAsInteger("msglocalid").intValue();
            if (z16) {
                this.f250632r = true;
            }
        }
        if (contentValues.containsKey("human")) {
            this.field_human = contentValues.getAsString("human");
            if (z16) {
                this.f250633s = true;
            }
        }
        if (contentValues.containsKey("voiceformat")) {
            this.field_voiceformat = contentValues.getAsInteger("voiceformat").intValue();
            if (z16) {
                this.f250634t = true;
            }
        }
        if (contentValues.containsKey("nettimes")) {
            this.field_nettimes = contentValues.getAsInteger("nettimes").intValue();
            if (z16) {
                this.f250635u = true;
            }
        }
        if (contentValues.containsKey("reserved1")) {
            this.field_reserved1 = contentValues.getAsInteger("reserved1").intValue();
            if (z16) {
                this.f250636v = true;
            }
        }
        if (contentValues.containsKey("reserved2")) {
            this.field_reserved2 = contentValues.getAsString("reserved2");
            if (z16) {
                this.f250637w = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
