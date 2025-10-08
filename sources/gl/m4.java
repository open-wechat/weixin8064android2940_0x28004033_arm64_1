package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class m4 extends ht4.f0 {
    public static final int A;
    public static final int B;
    public static final int C;
    public static final ht4.e0 D;
    public static final kt4.e E;

    /* renamed from: q, reason: collision with root package name */
    public static final lt4.i0 f250893q;

    /* renamed from: r, reason: collision with root package name */
    public static final String[] f250894r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f250895s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f250896t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f250897u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f250898v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f250899w;

    /* renamed from: x, reason: collision with root package name */
    public static final int f250900x;

    /* renamed from: y, reason: collision with root package name */
    public static final int f250901y;

    /* renamed from: z, reason: collision with root package name */
    public static final int f250902z;
    public String field_anchorFinderNickname;
    public String field_anchorFinderUsername;
    public String field_anchorWxUsername;
    public String field_finderNonceId;
    public long field_finderObjectId;
    public String field_hostRoomId;
    public long field_liveId;
    public boolean field_markRead;
    public int field_sourceType;
    public long field_timeStamp;

    /* renamed from: d, reason: collision with root package name */
    public boolean f250903d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f250904e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f250905f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f250906g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f250907h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f250908i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f250909m = true;

    /* renamed from: n, reason: collision with root package name */
    public boolean f250910n = true;

    /* renamed from: o, reason: collision with root package name */
    public boolean f250911o = true;

    /* renamed from: p, reason: collision with root package name */
    public boolean f250912p = true;

    static {
        lt4.i0 i0Var = new lt4.i0("FinderLiveTipsBar");
        f250893q = i0Var;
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
        f250894r = new String[]{"CREATE INDEX IF NOT EXISTS FinderLiveTipsBar_hostRoomId ON FinderLiveTipsBar(hostRoomId)", "CREATE INDEX IF NOT EXISTS FinderLiveTipsBar_anchorWxUsername ON FinderLiveTipsBar(anchorWxUsername)"};
        f250895s = -1102434521;
        f250896t = -1137065186;
        f250897u = 25573622;
        f250898v = 1870138220;
        f250899w = 678300977;
        f250900x = 1014705353;
        f250901y = -1166463232;
        f250902z = 974703204;
        A = 246392323;
        B = -1111431691;
        C = 108705909;
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[10];
        String[] strArr = new String[11];
        e0Var.f264827c = strArr;
        strArr[0] = "liveId";
        e0Var.f264828d.put("liveId", "LONG default '0'  PRIMARY KEY ");
        e0Var.f264826b = "liveId";
        e0Var.f264827c[1] = "hostRoomId";
        e0Var.f264828d.put("hostRoomId", "TEXT default '' ");
        e0Var.f264827c[2] = "timeStamp";
        e0Var.f264828d.put("timeStamp", "LONG default '0' ");
        e0Var.f264827c[3] = "anchorWxUsername";
        e0Var.f264828d.put("anchorWxUsername", "TEXT default '' ");
        e0Var.f264827c[4] = "anchorFinderUsername";
        e0Var.f264828d.put("anchorFinderUsername", "TEXT default '' ");
        e0Var.f264827c[5] = "anchorFinderNickname";
        e0Var.f264828d.put("anchorFinderNickname", "TEXT default '' ");
        e0Var.f264827c[6] = "finderObjectId";
        e0Var.f264828d.put("finderObjectId", "LONG default '' ");
        e0Var.f264827c[7] = "finderNonceId";
        e0Var.f264828d.put("finderNonceId", "TEXT default '' ");
        e0Var.f264827c[8] = "markRead";
        e0Var.f264828d.put("markRead", "INTEGER default 'false' ");
        e0Var.f264827c[9] = "sourceType";
        e0Var.f264828d.put("sourceType", "INTEGER");
        e0Var.f264827c[10] = "rowid";
        e0Var.f264829e = " liveId LONG default '0'  PRIMARY KEY ,  hostRoomId TEXT default '' ,  timeStamp LONG default '0' ,  anchorWxUsername TEXT default '' ,  anchorFinderUsername TEXT default '' ,  anchorFinderNickname TEXT default '' ,  finderObjectId LONG default '' ,  finderNonceId TEXT default '' ,  markRead INTEGER default 'false' ,  sourceType INTEGER";
        if (e0Var.f264826b == null) {
            e0Var.f264826b = "rowid";
        }
        D = e0Var;
        E = new kt4.e();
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
            if (f250895s == iHashCode) {
                try {
                    this.field_liveId = cursor.getLong(i16);
                    this.f250903d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveTipsBar", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250896t == iHashCode) {
                try {
                    this.field_hostRoomId = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveTipsBar", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250897u == iHashCode) {
                try {
                    this.field_timeStamp = cursor.getLong(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveTipsBar", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250898v == iHashCode) {
                try {
                    this.field_anchorWxUsername = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveTipsBar", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250899w == iHashCode) {
                try {
                    this.field_anchorFinderUsername = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveTipsBar", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250900x == iHashCode) {
                try {
                    this.field_anchorFinderNickname = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveTipsBar", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250901y == iHashCode) {
                try {
                    this.field_finderObjectId = cursor.getLong(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveTipsBar", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250902z == iHashCode) {
                try {
                    this.field_finderNonceId = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveTipsBar", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_markRead = z16;
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveTipsBar", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_sourceType = cursor.getInt(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveTipsBar", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f250903d) {
            contentValues.put("liveId", Long.valueOf(this.field_liveId));
        }
        if (this.field_hostRoomId == null) {
            this.field_hostRoomId = "";
        }
        if (this.f250904e) {
            contentValues.put("hostRoomId", this.field_hostRoomId);
        }
        if (this.f250905f) {
            contentValues.put("timeStamp", Long.valueOf(this.field_timeStamp));
        }
        if (this.field_anchorWxUsername == null) {
            this.field_anchorWxUsername = "";
        }
        if (this.f250906g) {
            contentValues.put("anchorWxUsername", this.field_anchorWxUsername);
        }
        if (this.field_anchorFinderUsername == null) {
            this.field_anchorFinderUsername = "";
        }
        if (this.f250907h) {
            contentValues.put("anchorFinderUsername", this.field_anchorFinderUsername);
        }
        if (this.field_anchorFinderNickname == null) {
            this.field_anchorFinderNickname = "";
        }
        if (this.f250908i) {
            contentValues.put("anchorFinderNickname", this.field_anchorFinderNickname);
        }
        if (this.f250909m) {
            contentValues.put("finderObjectId", Long.valueOf(this.field_finderObjectId));
        }
        if (this.field_finderNonceId == null) {
            this.field_finderNonceId = "";
        }
        if (this.f250910n) {
            contentValues.put("finderNonceId", this.field_finderNonceId);
        }
        if (this.f250911o) {
            if (this.field_markRead) {
                contentValues.put("markRead", (Integer) 1);
            } else {
                contentValues.put("markRead", (Integer) 0);
            }
        }
        if (this.f250912p) {
            contentValues.put("sourceType", Integer.valueOf(this.field_sourceType));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderLiveTipsBar", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS FinderLiveTipsBar ( ");
        ht4.e0 e0Var = D;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f250894r) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderLiveTipsBar", "createTableSql %s", str2);
            i0Var.i("FinderLiveTipsBar", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "FinderLiveTipsBar", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderLiveTipsBar", "updateTableSql %s", str3);
            i0Var.i("FinderLiveTipsBar", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderLiveTipsBar", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return D;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return E;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.field_liveId);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f250893q;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f250893q.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("liveId")) {
            this.field_liveId = contentValues.getAsLong("liveId").longValue();
            if (z16) {
                this.f250903d = true;
            }
        }
        if (contentValues.containsKey("hostRoomId")) {
            this.field_hostRoomId = contentValues.getAsString("hostRoomId");
            if (z16) {
                this.f250904e = true;
            }
        }
        if (contentValues.containsKey("timeStamp")) {
            this.field_timeStamp = contentValues.getAsLong("timeStamp").longValue();
            if (z16) {
                this.f250905f = true;
            }
        }
        if (contentValues.containsKey("anchorWxUsername")) {
            this.field_anchorWxUsername = contentValues.getAsString("anchorWxUsername");
            if (z16) {
                this.f250906g = true;
            }
        }
        if (contentValues.containsKey("anchorFinderUsername")) {
            this.field_anchorFinderUsername = contentValues.getAsString("anchorFinderUsername");
            if (z16) {
                this.f250907h = true;
            }
        }
        if (contentValues.containsKey("anchorFinderNickname")) {
            this.field_anchorFinderNickname = contentValues.getAsString("anchorFinderNickname");
            if (z16) {
                this.f250908i = true;
            }
        }
        if (contentValues.containsKey("finderObjectId")) {
            this.field_finderObjectId = contentValues.getAsLong("finderObjectId").longValue();
            if (z16) {
                this.f250909m = true;
            }
        }
        if (contentValues.containsKey("finderNonceId")) {
            this.field_finderNonceId = contentValues.getAsString("finderNonceId");
            if (z16) {
                this.f250910n = true;
            }
        }
        if (contentValues.containsKey("markRead")) {
            this.field_markRead = contentValues.getAsInteger("markRead").intValue() != 0;
            if (z16) {
                this.f250911o = true;
            }
        }
        if (contentValues.containsKey("sourceType")) {
            this.field_sourceType = contentValues.getAsInteger("sourceType").intValue();
            if (z16) {
                this.f250912p = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
