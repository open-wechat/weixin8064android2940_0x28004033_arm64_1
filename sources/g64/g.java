package g64;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import gl.d4;
import ht4.e0;
import ht4.f0;
import ht4.l0;
import java.lang.reflect.Field;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import lt4.i0;

/* loaded from: classes9.dex */
public class g extends f0 {
    public static final int A;
    public static final int B;
    public static final int C;
    public static final e0 D;
    public static final kt4.e E;

    /* renamed from: q */
    public static final i0 f236390q;

    /* renamed from: r */
    public static final String[] f236391r;

    /* renamed from: s */
    public static final int f236392s;

    /* renamed from: t */
    public static final int f236393t;

    /* renamed from: u */
    public static final int f236394u;

    /* renamed from: v */
    public static final int f236395v;

    /* renamed from: w */
    public static final int f236396w;

    /* renamed from: x */
    public static final int f236397x;

    /* renamed from: y */
    public static final int f236398y;

    /* renamed from: z */
    public static final int f236399z;
    public int field_actionPermission;
    public int field_disableSendMsg;
    public int field_rejectMsg;
    public String field_selfUsername;
    public int field_senderRoleType;
    public String field_senderUserName;
    public String field_sessionId;
    public String field_talker;
    public int field_type;
    public long field_updateTime;

    /* renamed from: d */
    public boolean f236400d = true;

    /* renamed from: e */
    public boolean f236401e = true;

    /* renamed from: f */
    public boolean f236402f = true;

    /* renamed from: g */
    public boolean f236403g = true;

    /* renamed from: h */
    public boolean f236404h = true;

    /* renamed from: i */
    public boolean f236405i = true;

    /* renamed from: m */
    public boolean f236406m = true;

    /* renamed from: n */
    public boolean f236407n = true;

    /* renamed from: o */
    public boolean f236408o = true;

    /* renamed from: p */
    public boolean f236409p = true;

    static {
        i0 i0Var = new i0("TextStatusSessionInfo");
        f236390q = i0Var;
        String tableName = i0Var.f300486a;
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        f236391r = new String[]{"CREATE INDEX IF NOT EXISTS TextStatusSessionInfo_sessionId_index ON TextStatusSessionInfo(sessionId)", "CREATE INDEX IF NOT EXISTS TextStatusSessionInfo_talker_index ON TextStatusSessionInfo(talker)", "CREATE INDEX IF NOT EXISTS TextStatusSessionInfo_selfUsername_index ON TextStatusSessionInfo(selfUsername)", "CREATE INDEX IF NOT EXISTS TextStatusSessionInfo_type_index ON TextStatusSessionInfo(type)", "CREATE INDEX IF NOT EXISTS TextStatusSessionInfo_senderUserName_index ON TextStatusSessionInfo(senderUserName)"};
        f236392s = 607796817;
        f236393t = -881080743;
        f236394u = -295931082;
        f236395v = 1229697090;
        f236396w = 3575610;
        f236397x = 211768485;
        f236398y = -1683545246;
        f236399z = -740052271;
        A = 1667659339;
        B = 1667748389;
        C = 108705909;
        D = initAutoDBInfo(g.class);
        E = new kt4.e();
    }

    public static e0 initAutoDBInfo(Class cls) {
        e0 e0Var = new e0();
        e0Var.f264825a = new Field[10];
        String[] strArr = new String[11];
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
        e0Var.f264827c[10] = "rowid";
        e0Var.f264829e = " sessionId TEXT default ''  PRIMARY KEY ,  talker TEXT default '' ,  updateTime LONG default '0' ,  selfUsername TEXT default '' ,  type INTEGER,  actionPermission INTEGER,  rejectMsg INTEGER,  disableSendMsg INTEGER,  senderUserName TEXT default '' ,  senderRoleType INTEGER default '0' ";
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
            if (f236392s == iHashCode) {
                try {
                    this.field_sessionId = cursor.getString(i16);
                    this.f236400d = true;
                } catch (Throwable th6) {
                    m2.n("MicroMsg.SDK.BaseTextStatusSessionInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = z.f182616a;
                }
            } else if (f236393t == iHashCode) {
                try {
                    this.field_talker = cursor.getString(i16);
                } catch (Throwable th7) {
                    m2.n("MicroMsg.SDK.BaseTextStatusSessionInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = z.f182616a;
                }
            } else if (f236394u == iHashCode) {
                try {
                    this.field_updateTime = cursor.getLong(i16);
                } catch (Throwable th8) {
                    m2.n("MicroMsg.SDK.BaseTextStatusSessionInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = z.f182616a;
                }
            } else if (f236395v == iHashCode) {
                try {
                    this.field_selfUsername = cursor.getString(i16);
                } catch (Throwable th9) {
                    m2.n("MicroMsg.SDK.BaseTextStatusSessionInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = z.f182616a;
                }
            } else if (f236396w == iHashCode) {
                try {
                    this.field_type = cursor.getInt(i16);
                } catch (Throwable th10) {
                    m2.n("MicroMsg.SDK.BaseTextStatusSessionInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = z.f182616a;
                }
            } else if (f236397x == iHashCode) {
                try {
                    this.field_actionPermission = cursor.getInt(i16);
                } catch (Throwable th11) {
                    m2.n("MicroMsg.SDK.BaseTextStatusSessionInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = z.f182616a;
                }
            } else if (f236398y == iHashCode) {
                try {
                    this.field_rejectMsg = cursor.getInt(i16);
                } catch (Throwable th12) {
                    m2.n("MicroMsg.SDK.BaseTextStatusSessionInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = z.f182616a;
                }
            } else if (f236399z == iHashCode) {
                try {
                    this.field_disableSendMsg = cursor.getInt(i16);
                } catch (Throwable th13) {
                    m2.n("MicroMsg.SDK.BaseTextStatusSessionInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_senderUserName = cursor.getString(i16);
                } catch (Throwable th14) {
                    m2.n("MicroMsg.SDK.BaseTextStatusSessionInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_senderRoleType = cursor.getInt(i16);
                } catch (Throwable th15) {
                    m2.n("MicroMsg.SDK.BaseTextStatusSessionInfo", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = z.f182616a;
                }
            } else if (C == iHashCode) {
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
        if (this.f236400d) {
            contentValues.put("sessionId", this.field_sessionId);
        }
        if (this.field_talker == null) {
            this.field_talker = "";
        }
        if (this.f236401e) {
            contentValues.put("talker", this.field_talker);
        }
        if (this.f236402f) {
            contentValues.put(d4.COL_UPDATETIME, Long.valueOf(this.field_updateTime));
        }
        if (this.field_selfUsername == null) {
            this.field_selfUsername = "";
        }
        if (this.f236403g) {
            contentValues.put("selfUsername", this.field_selfUsername);
        }
        if (this.f236404h) {
            contentValues.put("type", Integer.valueOf(this.field_type));
        }
        if (this.f236405i) {
            contentValues.put("actionPermission", Integer.valueOf(this.field_actionPermission));
        }
        if (this.f236406m) {
            contentValues.put("rejectMsg", Integer.valueOf(this.field_rejectMsg));
        }
        if (this.f236407n) {
            contentValues.put("disableSendMsg", Integer.valueOf(this.field_disableSendMsg));
        }
        if (this.field_senderUserName == null) {
            this.field_senderUserName = "";
        }
        if (this.f236408o) {
            contentValues.put("senderUserName", this.field_senderUserName);
        }
        if (this.f236409p) {
            contentValues.put("senderRoleType", Integer.valueOf(this.field_senderRoleType));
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
            m2.e("MicroMsg.SDK.BaseTextStatusSessionInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS TextStatusSessionInfo ( ");
        e0 e0Var = D;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f236391r) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            m2.j("MicroMsg.SDK.BaseTextStatusSessionInfo", "createTableSql %s", str2);
            i0Var.i("TextStatusSessionInfo", str2);
        }
        for (String str3 : l0.getUpdateSQLs(e0Var, "TextStatusSessionInfo", i0Var)) {
            m2.j("MicroMsg.SDK.BaseTextStatusSessionInfo", "updateTableSql %s", str3);
            i0Var.i("TextStatusSessionInfo", str3);
        }
        m2.j("MicroMsg.SDK.BaseTextStatusSessionInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public e0 getDBInfo() {
        return D;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return E;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_sessionId;
    }

    @Override // ht4.f0
    public i0 getTable() {
        return f236390q;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f236390q.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("sessionId")) {
            this.field_sessionId = contentValues.getAsString("sessionId");
            if (z16) {
                this.f236400d = true;
            }
        }
        if (contentValues.containsKey("talker")) {
            this.field_talker = contentValues.getAsString("talker");
            if (z16) {
                this.f236401e = true;
            }
        }
        if (contentValues.containsKey(d4.COL_UPDATETIME)) {
            this.field_updateTime = contentValues.getAsLong(d4.COL_UPDATETIME).longValue();
            if (z16) {
                this.f236402f = true;
            }
        }
        if (contentValues.containsKey("selfUsername")) {
            this.field_selfUsername = contentValues.getAsString("selfUsername");
            if (z16) {
                this.f236403g = true;
            }
        }
        if (contentValues.containsKey("type")) {
            this.field_type = contentValues.getAsInteger("type").intValue();
            if (z16) {
                this.f236404h = true;
            }
        }
        if (contentValues.containsKey("actionPermission")) {
            this.field_actionPermission = contentValues.getAsInteger("actionPermission").intValue();
            if (z16) {
                this.f236405i = true;
            }
        }
        if (contentValues.containsKey("rejectMsg")) {
            this.field_rejectMsg = contentValues.getAsInteger("rejectMsg").intValue();
            if (z16) {
                this.f236406m = true;
            }
        }
        if (contentValues.containsKey("disableSendMsg")) {
            this.field_disableSendMsg = contentValues.getAsInteger("disableSendMsg").intValue();
            if (z16) {
                this.f236407n = true;
            }
        }
        if (contentValues.containsKey("senderUserName")) {
            this.field_senderUserName = contentValues.getAsString("senderUserName");
            if (z16) {
                this.f236408o = true;
            }
        }
        if (contentValues.containsKey("senderRoleType")) {
            this.field_senderRoleType = contentValues.getAsInteger("senderRoleType").intValue();
            if (z16) {
                this.f236409p = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
