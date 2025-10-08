package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class i7 extends ht4.f0 {

    /* renamed from: n */
    public static final lt4.i0 f250096n;

    /* renamed from: o */
    public static final String[] f250097o;

    /* renamed from: p */
    public static final int f250098p;

    /* renamed from: q */
    public static final int f250099q;

    /* renamed from: r */
    public static final int f250100r;

    /* renamed from: s */
    public static final int f250101s;

    /* renamed from: t */
    public static final int f250102t;

    /* renamed from: u */
    public static final int f250103u;

    /* renamed from: v */
    public static final int f250104v;

    /* renamed from: w */
    public static final int f250105w;

    /* renamed from: x */
    public static final ht4.e0 f250106x;

    /* renamed from: y */
    public static final kt4.e f250107y;
    public String field_anchorUsername;
    public String field_hostRoomId;
    public boolean field_isSender;
    public long field_liveId;
    public String field_liveName;
    public String field_thumbUrl;
    public long field_timeStamp;

    /* renamed from: d */
    public boolean f250108d = true;

    /* renamed from: e */
    public boolean f250109e = true;

    /* renamed from: f */
    public boolean f250110f = true;

    /* renamed from: g */
    public boolean f250111g = true;

    /* renamed from: h */
    public boolean f250112h = true;

    /* renamed from: i */
    public boolean f250113i = true;

    /* renamed from: m */
    public boolean f250114m = true;

    static {
        lt4.i0 i0Var = new lt4.i0("LiveTipsBar");
        f250096n = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f250097o = new String[0];
        f250098p = -1102434521;
        f250099q = -1137065186;
        f250100r = 1417496983;
        f250101s = 1566917561;
        f250102t = 1850157739;
        f250103u = -231928833;
        f250104v = 25573622;
        f250105w = 108705909;
        f250106x = initAutoDBInfo(i7.class);
        f250107y = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[7];
        String[] strArr = new String[8];
        e0Var.f264827c = strArr;
        strArr[0] = "liveId";
        e0Var.f264828d.put("liveId", "LONG default '0'  PRIMARY KEY ");
        e0Var.f264826b = "liveId";
        e0Var.f264827c[1] = "hostRoomId";
        e0Var.f264828d.put("hostRoomId", "TEXT default '' ");
        e0Var.f264827c[2] = "liveName";
        e0Var.f264828d.put("liveName", "TEXT default '' ");
        e0Var.f264827c[3] = "thumbUrl";
        e0Var.f264828d.put("thumbUrl", "TEXT default '' ");
        e0Var.f264827c[4] = "anchorUsername";
        e0Var.f264828d.put("anchorUsername", "TEXT default '' ");
        e0Var.f264827c[5] = "isSender";
        e0Var.f264828d.put("isSender", "INTEGER default 'false' ");
        e0Var.f264827c[6] = "timeStamp";
        e0Var.f264828d.put("timeStamp", "LONG default '0' ");
        e0Var.f264827c[7] = "rowid";
        e0Var.f264829e = " liveId LONG default '0'  PRIMARY KEY ,  hostRoomId TEXT default '' ,  liveName TEXT default '' ,  thumbUrl TEXT default '' ,  anchorUsername TEXT default '' ,  isSender INTEGER default 'false' ,  timeStamp LONG default '0' ";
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
            if (f250098p == iHashCode) {
                try {
                    this.field_liveId = cursor.getLong(i16);
                    this.f250108d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLiveTipsBar", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250099q == iHashCode) {
                try {
                    this.field_hostRoomId = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLiveTipsBar", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250100r == iHashCode) {
                try {
                    this.field_liveName = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLiveTipsBar", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250101s == iHashCode) {
                try {
                    this.field_thumbUrl = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLiveTipsBar", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250102t == iHashCode) {
                try {
                    this.field_anchorUsername = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLiveTipsBar", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250103u == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_isSender = z16;
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLiveTipsBar", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250104v == iHashCode) {
                try {
                    this.field_timeStamp = cursor.getLong(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLiveTipsBar", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250105w == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f250108d) {
            contentValues.put("liveId", Long.valueOf(this.field_liveId));
        }
        if (this.field_hostRoomId == null) {
            this.field_hostRoomId = "";
        }
        if (this.f250109e) {
            contentValues.put("hostRoomId", this.field_hostRoomId);
        }
        if (this.field_liveName == null) {
            this.field_liveName = "";
        }
        if (this.f250110f) {
            contentValues.put("liveName", this.field_liveName);
        }
        if (this.field_thumbUrl == null) {
            this.field_thumbUrl = "";
        }
        if (this.f250111g) {
            contentValues.put("thumbUrl", this.field_thumbUrl);
        }
        if (this.field_anchorUsername == null) {
            this.field_anchorUsername = "";
        }
        if (this.f250112h) {
            contentValues.put("anchorUsername", this.field_anchorUsername);
        }
        if (this.f250113i) {
            if (this.field_isSender) {
                contentValues.put("isSender", (Integer) 1);
            } else {
                contentValues.put("isSender", (Integer) 0);
            }
        }
        if (this.f250114m) {
            contentValues.put("timeStamp", Long.valueOf(this.field_timeStamp));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseLiveTipsBar", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS LiveTipsBar ( ");
        ht4.e0 e0Var = f250106x;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f250097o) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseLiveTipsBar", "createTableSql %s", str2);
            i0Var.i("LiveTipsBar", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "LiveTipsBar", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseLiveTipsBar", "updateTableSql %s", str3);
            i0Var.i("LiveTipsBar", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseLiveTipsBar", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f250106x;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f250107y;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.field_liveId);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f250096n;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f250096n.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("liveId")) {
            this.field_liveId = contentValues.getAsLong("liveId").longValue();
            if (z16) {
                this.f250108d = true;
            }
        }
        if (contentValues.containsKey("hostRoomId")) {
            this.field_hostRoomId = contentValues.getAsString("hostRoomId");
            if (z16) {
                this.f250109e = true;
            }
        }
        if (contentValues.containsKey("liveName")) {
            this.field_liveName = contentValues.getAsString("liveName");
            if (z16) {
                this.f250110f = true;
            }
        }
        if (contentValues.containsKey("thumbUrl")) {
            this.field_thumbUrl = contentValues.getAsString("thumbUrl");
            if (z16) {
                this.f250111g = true;
            }
        }
        if (contentValues.containsKey("anchorUsername")) {
            this.field_anchorUsername = contentValues.getAsString("anchorUsername");
            if (z16) {
                this.f250112h = true;
            }
        }
        if (contentValues.containsKey("isSender")) {
            this.field_isSender = contentValues.getAsInteger("isSender").intValue() != 0;
            if (z16) {
                this.f250113i = true;
            }
        }
        if (contentValues.containsKey("timeStamp")) {
            this.field_timeStamp = contentValues.getAsLong("timeStamp").longValue();
            if (z16) {
                this.f250114m = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
