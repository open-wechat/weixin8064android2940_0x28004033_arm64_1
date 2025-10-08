package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class y7 extends ht4.f0 {
    public static final int A;
    public static final int B;
    public static final int C;
    public static final ht4.e0 D;
    public static final kt4.e E;

    /* renamed from: q, reason: collision with root package name */
    public static final lt4.i0 f253793q;

    /* renamed from: r, reason: collision with root package name */
    public static final String[] f253794r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f253795s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f253796t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f253797u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f253798v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f253799w;

    /* renamed from: x, reason: collision with root package name */
    public static final int f253800x;

    /* renamed from: y, reason: collision with root package name */
    public static final int f253801y;

    /* renamed from: z, reason: collision with root package name */
    public static final int f253802z;
    public long field_createTime;
    public String field_groupId;
    public long field_ilinkRoomId;
    public String field_inviteUserName;
    public int field_memberCount;
    public int field_roomId;
    public long field_roomKey;
    public int field_routeId;
    public int field_state;
    public String field_wxGroupId;

    /* renamed from: d, reason: collision with root package name */
    public boolean f253803d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f253804e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f253805f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f253806g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f253807h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f253808i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f253809m = true;

    /* renamed from: n, reason: collision with root package name */
    public boolean f253810n = true;

    /* renamed from: o, reason: collision with root package name */
    public boolean f253811o = true;

    /* renamed from: p, reason: collision with root package name */
    public boolean f253812p = true;

    static {
        lt4.i0 i0Var = new lt4.i0("MultiTalkInfo");
        f253793q = i0Var;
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
        f253794r = new String[0];
        f253795s = 303207897;
        f253796t = 293428218;
        f253797u = -925319338;
        f253798v = 1379873668;
        f253799w = 1385647428;
        f253800x = -500140257;
        f253801y = 1358063253;
        f253802z = 1369213417;
        A = 109757585;
        B = 1108625689;
        C = 108705909;
        D = initAutoDBInfo(y7.class);
        E = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[10];
        String[] strArr = new String[11];
        e0Var.f264827c = strArr;
        strArr[0] = "wxGroupId";
        e0Var.f264828d.put("wxGroupId", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "wxGroupId";
        e0Var.f264827c[1] = "groupId";
        e0Var.f264828d.put("groupId", "TEXT");
        e0Var.f264827c[2] = "roomId";
        e0Var.f264828d.put("roomId", "INTEGER");
        e0Var.f264827c[3] = "roomKey";
        e0Var.f264828d.put("roomKey", "LONG");
        e0Var.f264827c[4] = "routeId";
        e0Var.f264828d.put("routeId", "INTEGER");
        e0Var.f264827c[5] = "inviteUserName";
        e0Var.f264828d.put("inviteUserName", "TEXT");
        e0Var.f264827c[6] = "memberCount";
        e0Var.f264828d.put("memberCount", "INTEGER");
        e0Var.f264827c[7] = "createTime";
        e0Var.f264828d.put("createTime", "LONG");
        e0Var.f264827c[8] = "state";
        e0Var.f264828d.put("state", "INTEGER default '0' ");
        e0Var.f264827c[9] = "ilinkRoomId";
        e0Var.f264828d.put("ilinkRoomId", "LONG");
        e0Var.f264827c[10] = "rowid";
        e0Var.f264829e = " wxGroupId TEXT PRIMARY KEY ,  groupId TEXT,  roomId INTEGER,  roomKey LONG,  routeId INTEGER,  inviteUserName TEXT,  memberCount INTEGER,  createTime LONG,  state INTEGER default '0' ,  ilinkRoomId LONG";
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
            if (f253795s == iHashCode) {
                try {
                    this.field_wxGroupId = cursor.getString(i16);
                    this.f253803d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMultiTalkInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253796t == iHashCode) {
                try {
                    this.field_groupId = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMultiTalkInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253797u == iHashCode) {
                try {
                    this.field_roomId = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMultiTalkInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253798v == iHashCode) {
                try {
                    this.field_roomKey = cursor.getLong(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMultiTalkInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253799w == iHashCode) {
                try {
                    this.field_routeId = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMultiTalkInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253800x == iHashCode) {
                try {
                    this.field_inviteUserName = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMultiTalkInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253801y == iHashCode) {
                try {
                    this.field_memberCount = cursor.getInt(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMultiTalkInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253802z == iHashCode) {
                try {
                    this.field_createTime = cursor.getLong(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMultiTalkInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_state = cursor.getInt(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMultiTalkInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_ilinkRoomId = cursor.getLong(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMultiTalkInfo", th15, "convertFrom %s", columnNames[i16]);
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
        if (this.f253803d) {
            contentValues.put("wxGroupId", this.field_wxGroupId);
        }
        if (this.f253804e) {
            contentValues.put("groupId", this.field_groupId);
        }
        if (this.f253805f) {
            contentValues.put("roomId", Integer.valueOf(this.field_roomId));
        }
        if (this.f253806g) {
            contentValues.put("roomKey", Long.valueOf(this.field_roomKey));
        }
        if (this.f253807h) {
            contentValues.put("routeId", Integer.valueOf(this.field_routeId));
        }
        if (this.f253808i) {
            contentValues.put("inviteUserName", this.field_inviteUserName);
        }
        if (this.f253809m) {
            contentValues.put("memberCount", Integer.valueOf(this.field_memberCount));
        }
        if (this.f253810n) {
            contentValues.put("createTime", Long.valueOf(this.field_createTime));
        }
        if (this.f253811o) {
            contentValues.put("state", Integer.valueOf(this.field_state));
        }
        if (this.f253812p) {
            contentValues.put("ilinkRoomId", Long.valueOf(this.field_ilinkRoomId));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseMultiTalkInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS MultiTalkInfo ( ");
        ht4.e0 e0Var = D;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f253794r) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseMultiTalkInfo", "createTableSql %s", str2);
            i0Var.i("MultiTalkInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "MultiTalkInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseMultiTalkInfo", "updateTableSql %s", str3);
            i0Var.i("MultiTalkInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseMultiTalkInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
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
        return this.field_wxGroupId;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f253793q;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f253793q.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("wxGroupId")) {
            this.field_wxGroupId = contentValues.getAsString("wxGroupId");
            if (z16) {
                this.f253803d = true;
            }
        }
        if (contentValues.containsKey("groupId")) {
            this.field_groupId = contentValues.getAsString("groupId");
            if (z16) {
                this.f253804e = true;
            }
        }
        if (contentValues.containsKey("roomId")) {
            this.field_roomId = contentValues.getAsInteger("roomId").intValue();
            if (z16) {
                this.f253805f = true;
            }
        }
        if (contentValues.containsKey("roomKey")) {
            this.field_roomKey = contentValues.getAsLong("roomKey").longValue();
            if (z16) {
                this.f253806g = true;
            }
        }
        if (contentValues.containsKey("routeId")) {
            this.field_routeId = contentValues.getAsInteger("routeId").intValue();
            if (z16) {
                this.f253807h = true;
            }
        }
        if (contentValues.containsKey("inviteUserName")) {
            this.field_inviteUserName = contentValues.getAsString("inviteUserName");
            if (z16) {
                this.f253808i = true;
            }
        }
        if (contentValues.containsKey("memberCount")) {
            this.field_memberCount = contentValues.getAsInteger("memberCount").intValue();
            if (z16) {
                this.f253809m = true;
            }
        }
        if (contentValues.containsKey("createTime")) {
            this.field_createTime = contentValues.getAsLong("createTime").longValue();
            if (z16) {
                this.f253810n = true;
            }
        }
        if (contentValues.containsKey("state")) {
            this.field_state = contentValues.getAsInteger("state").intValue();
            if (z16) {
                this.f253811o = true;
            }
        }
        if (contentValues.containsKey("ilinkRoomId")) {
            this.field_ilinkRoomId = contentValues.getAsLong("ilinkRoomId").longValue();
            if (z16) {
                this.f253812p = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
