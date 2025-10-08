package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.LinkedList;
import wq4.tl0;

/* loaded from: classes7.dex */
public class l9 extends ht4.f0 {
    public static final int A;
    public static final int B;
    public static final int C;
    public static final int D;
    public static final int E;
    public static final int F;
    public static final int G;
    public static final ht4.e0 H;
    public static final kt4.e I;

    /* renamed from: r, reason: collision with root package name */
    public static final lt4.i0 f250812r;

    /* renamed from: s, reason: collision with root package name */
    public static final lt4.a f250813s;

    /* renamed from: t, reason: collision with root package name */
    public static final lt4.a f250814t;

    /* renamed from: u, reason: collision with root package name */
    public static final String[] f250815u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f250816v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f250817w;

    /* renamed from: x, reason: collision with root package name */
    public static final int f250818x;

    /* renamed from: y, reason: collision with root package name */
    public static final int f250819y;

    /* renamed from: z, reason: collision with root package name */
    public static final int f250820z;
    public tl0 field_dataProto;
    public String field_desc;
    public String field_favFrom;
    public int field_localId;
    public long field_msgId;
    public long field_oriMsgId;
    public String field_oriMsgTalker;
    public int field_status;
    public String field_title;
    public String field_toUser;
    public int field_type;

    /* renamed from: d, reason: collision with root package name */
    public boolean f250821d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f250822e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f250823f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f250824g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f250825h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f250826i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f250827m = true;

    /* renamed from: n, reason: collision with root package name */
    public boolean f250828n = true;

    /* renamed from: o, reason: collision with root package name */
    public boolean f250829o = true;

    /* renamed from: p, reason: collision with root package name */
    public boolean f250830p = true;

    /* renamed from: q, reason: collision with root package name */
    public boolean f250831q = true;

    static {
        lt4.i0 i0Var = new lt4.i0("RecordMessageInfo");
        f250812r = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f250813s = new lt4.a("msgId", "long", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f250814t = new lt4.a("type", "int", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f250815u = new String[0];
        f250816v = 338409958;
        f250817w = 104191100;
        f250818x = 1355322678;
        f250819y = -868828954;
        f250820z = 110371416;
        A = 3079825;
        B = -377281442;
        C = 3575610;
        D = -892481550;
        E = -1075703451;
        F = -163788556;
        G = 108705909;
        H = initAutoDBInfo(l9.class);
        I = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[11];
        String[] strArr = new String[12];
        e0Var.f264827c = strArr;
        strArr[0] = d4.COL_LOCALID;
        e0Var.f264828d.put(d4.COL_LOCALID, "INTEGER PRIMARY KEY ");
        e0Var.f264826b = d4.COL_LOCALID;
        e0Var.f264827c[1] = "msgId";
        e0Var.f264828d.put("msgId", "LONG default '-1' ");
        e0Var.f264827c[2] = "oriMsgId";
        e0Var.f264828d.put("oriMsgId", "LONG default '-1' ");
        e0Var.f264827c[3] = "toUser";
        e0Var.f264828d.put("toUser", "TEXT default '' ");
        e0Var.f264827c[4] = FFmpegMetadataRetriever.METADATA_KEY_TITLE;
        e0Var.f264828d.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "TEXT");
        e0Var.f264827c[5] = "desc";
        e0Var.f264828d.put("desc", "TEXT");
        e0Var.f264827c[6] = "dataProto";
        e0Var.f264828d.put("dataProto", "BLOB");
        e0Var.f264827c[7] = "type";
        e0Var.f264828d.put("type", "INTEGER default '0' ");
        e0Var.f264827c[8] = "status";
        e0Var.f264828d.put("status", "INTEGER default '0' ");
        e0Var.f264827c[9] = "favFrom";
        e0Var.f264828d.put("favFrom", "TEXT");
        e0Var.f264827c[10] = "oriMsgTalker";
        e0Var.f264828d.put("oriMsgTalker", "TEXT default '' ");
        e0Var.f264827c[11] = "rowid";
        e0Var.f264829e = " localId INTEGER PRIMARY KEY ,  msgId LONG default '-1' ,  oriMsgId LONG default '-1' ,  toUser TEXT default '' ,  title TEXT,  desc TEXT,  dataProto BLOB,  type INTEGER default '0' ,  status INTEGER default '0' ,  favFrom TEXT,  oriMsgTalker TEXT default '' ";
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
            if (f250816v == iHashCode) {
                try {
                    this.field_localId = cursor.getInt(i16);
                    this.f250821d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseRecordMessageInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250817w == iHashCode) {
                try {
                    this.field_msgId = cursor.getLong(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseRecordMessageInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250818x == iHashCode) {
                try {
                    this.field_oriMsgId = cursor.getLong(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseRecordMessageInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250819y == iHashCode) {
                try {
                    this.field_toUser = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseRecordMessageInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250820z == iHashCode) {
                try {
                    this.field_title = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseRecordMessageInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_desc = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseRecordMessageInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    byte[] blob = cursor.getBlob(i16);
                    if (blob != null && blob.length > 0) {
                        this.field_dataProto = (tl0) new tl0().parseFrom(blob);
                    }
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseRecordMessageInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    this.field_type = cursor.getInt(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseRecordMessageInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_status = cursor.getInt(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseRecordMessageInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    this.field_favFrom = cursor.getString(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseRecordMessageInfo", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_oriMsgTalker = cursor.getString(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseRecordMessageInfo", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f250821d) {
            contentValues.put(d4.COL_LOCALID, Integer.valueOf(this.field_localId));
        }
        if (this.f250822e) {
            contentValues.put("msgId", Long.valueOf(this.field_msgId));
        }
        if (this.f250823f) {
            contentValues.put("oriMsgId", Long.valueOf(this.field_oriMsgId));
        }
        if (this.field_toUser == null) {
            this.field_toUser = "";
        }
        if (this.f250824g) {
            contentValues.put("toUser", this.field_toUser);
        }
        if (this.f250825h) {
            contentValues.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, this.field_title);
        }
        if (this.f250826i) {
            contentValues.put("desc", this.field_desc);
        }
        if (this.f250827m) {
            tl0 tl0Var = this.field_dataProto;
            if (tl0Var != null) {
                try {
                    contentValues.put("dataProto", tl0Var.toByteArray());
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseRecordMessageInfo", e16.getMessage(), null);
                }
            } else {
                contentValues.put("dataProto", (byte[]) null);
            }
        }
        if (this.f250828n) {
            contentValues.put("type", Integer.valueOf(this.field_type));
        }
        if (this.f250829o) {
            contentValues.put("status", Integer.valueOf(this.field_status));
        }
        if (this.f250830p) {
            contentValues.put("favFrom", this.field_favFrom);
        }
        if (this.field_oriMsgTalker == null) {
            this.field_oriMsgTalker = "";
        }
        if (this.f250831q) {
            contentValues.put("oriMsgTalker", this.field_oriMsgTalker);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseRecordMessageInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS RecordMessageInfo ( ");
        ht4.e0 e0Var = H;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f250815u) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseRecordMessageInfo", "createTableSql %s", str2);
            i0Var.i("RecordMessageInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "RecordMessageInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseRecordMessageInfo", "updateTableSql %s", str3);
            i0Var.i("RecordMessageInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseRecordMessageInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return H;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return I;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Integer.valueOf(this.field_localId);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f250812r;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f250812r.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey(d4.COL_LOCALID)) {
            this.field_localId = contentValues.getAsInteger(d4.COL_LOCALID).intValue();
            if (z16) {
                this.f250821d = true;
            }
        }
        if (contentValues.containsKey("msgId")) {
            this.field_msgId = contentValues.getAsLong("msgId").longValue();
            if (z16) {
                this.f250822e = true;
            }
        }
        if (contentValues.containsKey("oriMsgId")) {
            this.field_oriMsgId = contentValues.getAsLong("oriMsgId").longValue();
            if (z16) {
                this.f250823f = true;
            }
        }
        if (contentValues.containsKey("toUser")) {
            this.field_toUser = contentValues.getAsString("toUser");
            if (z16) {
                this.f250824g = true;
            }
        }
        if (contentValues.containsKey(FFmpegMetadataRetriever.METADATA_KEY_TITLE)) {
            this.field_title = contentValues.getAsString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            if (z16) {
                this.f250825h = true;
            }
        }
        if (contentValues.containsKey("desc")) {
            this.field_desc = contentValues.getAsString("desc");
            if (z16) {
                this.f250826i = true;
            }
        }
        if (contentValues.containsKey("dataProto")) {
            try {
                byte[] asByteArray = contentValues.getAsByteArray("dataProto");
                if (asByteArray != null && asByteArray.length > 0) {
                    this.field_dataProto = (tl0) new tl0().parseFrom(asByteArray);
                    if (z16) {
                        this.f250827m = true;
                    }
                }
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseRecordMessageInfo", e16.getMessage(), null);
            }
        }
        if (contentValues.containsKey("type")) {
            this.field_type = contentValues.getAsInteger("type").intValue();
            if (z16) {
                this.f250828n = true;
            }
        }
        if (contentValues.containsKey("status")) {
            this.field_status = contentValues.getAsInteger("status").intValue();
            if (z16) {
                this.f250829o = true;
            }
        }
        if (contentValues.containsKey("favFrom")) {
            this.field_favFrom = contentValues.getAsString("favFrom");
            if (z16) {
                this.f250830p = true;
            }
        }
        if (contentValues.containsKey("oriMsgTalker")) {
            this.field_oriMsgTalker = contentValues.getAsString("oriMsgTalker");
            if (z16) {
                this.f250831q = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
