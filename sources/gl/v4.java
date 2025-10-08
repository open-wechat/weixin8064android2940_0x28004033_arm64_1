package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class v4 extends ht4.f0 {
    public static final int A;
    public static final int B;
    public static final int C;
    public static final int D;
    public static final int E;
    public static final int F;
    public static final int G;
    public static final int H;
    public static final ht4.e0 I;

    /* renamed from: J, reason: collision with root package name */
    public static final kt4.e f253098J;

    /* renamed from: s, reason: collision with root package name */
    public static final lt4.i0 f253099s;

    /* renamed from: t, reason: collision with root package name */
    public static final lt4.a f253100t;

    /* renamed from: u, reason: collision with root package name */
    public static final String[] f253101u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f253102v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f253103w;

    /* renamed from: x, reason: collision with root package name */
    public static final int f253104x;

    /* renamed from: y, reason: collision with root package name */
    public static final int f253105y;

    /* renamed from: z, reason: collision with root package name */
    public static final int f253106z;
    public int field_actionPermission;
    public int field_disableSendMsg;
    public boolean field_disableSendmsgNeedFollow;
    public int field_followFlag;
    public int field_rejectMsg;
    public String field_selfUsername;
    public int field_senderRoleType;
    public String field_senderUserName;
    public String field_sessionId;
    public String field_talker;
    public int field_type;
    public long field_updateTime;

    /* renamed from: d, reason: collision with root package name */
    public boolean f253107d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f253108e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f253109f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f253110g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f253111h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f253112i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f253113m = true;

    /* renamed from: n, reason: collision with root package name */
    public boolean f253114n = true;

    /* renamed from: o, reason: collision with root package name */
    public boolean f253115o = true;

    /* renamed from: p, reason: collision with root package name */
    public boolean f253116p = true;

    /* renamed from: q, reason: collision with root package name */
    public boolean f253117q = true;

    /* renamed from: r, reason: collision with root package name */
    public boolean f253118r = true;

    static {
        lt4.i0 i0Var = new lt4.i0("FinderSessionInfo");
        f253099s = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f253100t = new lt4.a("selfUsername", "string", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f253101u = new String[]{"CREATE INDEX IF NOT EXISTS FinderSessionInfo_sessionId_index ON FinderSessionInfo(sessionId)", "CREATE INDEX IF NOT EXISTS FinderSessionInfo_talker_index ON FinderSessionInfo(talker)", "CREATE INDEX IF NOT EXISTS FinderSessionInfo_selfUsername_index ON FinderSessionInfo(selfUsername)", "CREATE INDEX IF NOT EXISTS FinderSessionInfo_type_index ON FinderSessionInfo(type)", "CREATE INDEX IF NOT EXISTS FinderSessionInfo_senderUserName_index ON FinderSessionInfo(senderUserName)"};
        f253102v = 607796817;
        f253103w = -881080743;
        f253104x = -295931082;
        f253105y = 1229697090;
        f253106z = 3575610;
        A = 211768485;
        B = -1683545246;
        C = -740052271;
        D = 1667659339;
        E = 1667748389;
        F = -2027458883;
        G = 141309368;
        H = 108705909;
        I = initAutoDBInfo(v4.class);
        f253098J = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[12];
        String[] strArr = new String[13];
        e0Var.f264827c = strArr;
        strArr[0] = "sessionId";
        e0Var.f264828d.put("sessionId", "TEXT default ''  PRIMARY KEY ");
        e0Var.f264826b = "sessionId";
        e0Var.f264827c[1] = "talker";
        e0Var.f264828d.put("talker", "TEXT default '' ");
        e0Var.f264827c[2] = d4.COL_UPDATETIME;
        e0Var.f264828d.put(d4.COL_UPDATETIME, "LONG default '0' ");
        e0Var.f264827c[3] = "selfUsername";
        e0Var.f264828d.put("selfUsername", "TEXT default '' ");
        e0Var.f264827c[4] = "type";
        e0Var.f264828d.put("type", "INTEGER");
        e0Var.f264827c[5] = "actionPermission";
        e0Var.f264828d.put("actionPermission", "INTEGER");
        e0Var.f264827c[6] = "rejectMsg";
        e0Var.f264828d.put("rejectMsg", "INTEGER");
        e0Var.f264827c[7] = "disableSendMsg";
        e0Var.f264828d.put("disableSendMsg", "INTEGER");
        e0Var.f264827c[8] = "senderUserName";
        e0Var.f264828d.put("senderUserName", "TEXT default '' ");
        e0Var.f264827c[9] = "senderRoleType";
        e0Var.f264828d.put("senderRoleType", "INTEGER default '0' ");
        e0Var.f264827c[10] = "followFlag";
        e0Var.f264828d.put("followFlag", "INTEGER");
        e0Var.f264827c[11] = "disableSendmsgNeedFollow";
        e0Var.f264828d.put("disableSendmsgNeedFollow", "INTEGER");
        e0Var.f264827c[12] = "rowid";
        e0Var.f264829e = " sessionId TEXT default ''  PRIMARY KEY ,  talker TEXT default '' ,  updateTime LONG default '0' ,  selfUsername TEXT default '' ,  type INTEGER,  actionPermission INTEGER,  rejectMsg INTEGER,  disableSendMsg INTEGER,  senderUserName TEXT default '' ,  senderRoleType INTEGER default '0' ,  followFlag INTEGER,  disableSendmsgNeedFollow INTEGER";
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
            if (f253102v == iHashCode) {
                try {
                    this.field_sessionId = cursor.getString(i16);
                    this.f253107d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderSessionInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253103w == iHashCode) {
                try {
                    this.field_talker = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderSessionInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253104x == iHashCode) {
                try {
                    this.field_updateTime = cursor.getLong(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderSessionInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253105y == iHashCode) {
                try {
                    this.field_selfUsername = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderSessionInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253106z == iHashCode) {
                try {
                    this.field_type = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderSessionInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_actionPermission = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderSessionInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_rejectMsg = cursor.getInt(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderSessionInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    this.field_disableSendMsg = cursor.getInt(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderSessionInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_senderUserName = cursor.getString(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderSessionInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    this.field_senderRoleType = cursor.getInt(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderSessionInfo", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_followFlag = cursor.getInt(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderSessionInfo", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_disableSendmsgNeedFollow = z16;
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderSessionInfo", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.field_sessionId == null) {
            this.field_sessionId = "";
        }
        if (this.f253107d) {
            contentValues.put("sessionId", this.field_sessionId);
        }
        if (this.field_talker == null) {
            this.field_talker = "";
        }
        if (this.f253108e) {
            contentValues.put("talker", this.field_talker);
        }
        if (this.f253109f) {
            contentValues.put(d4.COL_UPDATETIME, Long.valueOf(this.field_updateTime));
        }
        if (this.field_selfUsername == null) {
            this.field_selfUsername = "";
        }
        if (this.f253110g) {
            contentValues.put("selfUsername", this.field_selfUsername);
        }
        if (this.f253111h) {
            contentValues.put("type", Integer.valueOf(this.field_type));
        }
        if (this.f253112i) {
            contentValues.put("actionPermission", Integer.valueOf(this.field_actionPermission));
        }
        if (this.f253113m) {
            contentValues.put("rejectMsg", Integer.valueOf(this.field_rejectMsg));
        }
        if (this.f253114n) {
            contentValues.put("disableSendMsg", Integer.valueOf(this.field_disableSendMsg));
        }
        if (this.field_senderUserName == null) {
            this.field_senderUserName = "";
        }
        if (this.f253115o) {
            contentValues.put("senderUserName", this.field_senderUserName);
        }
        if (this.f253116p) {
            contentValues.put("senderRoleType", Integer.valueOf(this.field_senderRoleType));
        }
        if (this.f253117q) {
            contentValues.put("followFlag", Integer.valueOf(this.field_followFlag));
        }
        if (this.f253118r) {
            if (this.field_disableSendmsgNeedFollow) {
                contentValues.put("disableSendmsgNeedFollow", (Integer) 1);
            } else {
                contentValues.put("disableSendmsgNeedFollow", (Integer) 0);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderSessionInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS FinderSessionInfo ( ");
        ht4.e0 e0Var = I;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f253101u) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderSessionInfo", "createTableSql %s", str2);
            i0Var.i("FinderSessionInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "FinderSessionInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderSessionInfo", "updateTableSql %s", str3);
            i0Var.i("FinderSessionInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderSessionInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return I;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f253098J;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_sessionId;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f253099s;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f253099s.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("sessionId")) {
            this.field_sessionId = contentValues.getAsString("sessionId");
            if (z16) {
                this.f253107d = true;
            }
        }
        if (contentValues.containsKey("talker")) {
            this.field_talker = contentValues.getAsString("talker");
            if (z16) {
                this.f253108e = true;
            }
        }
        if (contentValues.containsKey(d4.COL_UPDATETIME)) {
            this.field_updateTime = contentValues.getAsLong(d4.COL_UPDATETIME).longValue();
            if (z16) {
                this.f253109f = true;
            }
        }
        if (contentValues.containsKey("selfUsername")) {
            this.field_selfUsername = contentValues.getAsString("selfUsername");
            if (z16) {
                this.f253110g = true;
            }
        }
        if (contentValues.containsKey("type")) {
            this.field_type = contentValues.getAsInteger("type").intValue();
            if (z16) {
                this.f253111h = true;
            }
        }
        if (contentValues.containsKey("actionPermission")) {
            this.field_actionPermission = contentValues.getAsInteger("actionPermission").intValue();
            if (z16) {
                this.f253112i = true;
            }
        }
        if (contentValues.containsKey("rejectMsg")) {
            this.field_rejectMsg = contentValues.getAsInteger("rejectMsg").intValue();
            if (z16) {
                this.f253113m = true;
            }
        }
        if (contentValues.containsKey("disableSendMsg")) {
            this.field_disableSendMsg = contentValues.getAsInteger("disableSendMsg").intValue();
            if (z16) {
                this.f253114n = true;
            }
        }
        if (contentValues.containsKey("senderUserName")) {
            this.field_senderUserName = contentValues.getAsString("senderUserName");
            if (z16) {
                this.f253115o = true;
            }
        }
        if (contentValues.containsKey("senderRoleType")) {
            this.field_senderRoleType = contentValues.getAsInteger("senderRoleType").intValue();
            if (z16) {
                this.f253116p = true;
            }
        }
        if (contentValues.containsKey("followFlag")) {
            this.field_followFlag = contentValues.getAsInteger("followFlag").intValue();
            if (z16) {
                this.f253117q = true;
            }
        }
        if (contentValues.containsKey("disableSendmsgNeedFollow")) {
            this.field_disableSendmsgNeedFollow = contentValues.getAsInteger("disableSendmsgNeedFollow").intValue() != 0;
            if (z16) {
                this.f253118r = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
