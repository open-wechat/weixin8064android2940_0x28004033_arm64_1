package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public class z7 extends ht4.f0 {

    /* renamed from: n, reason: collision with root package name */
    public static final lt4.i0 f254002n;

    /* renamed from: o, reason: collision with root package name */
    public static final String[] f254003o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f254004p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f254005q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f254006r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f254007s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f254008t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f254009u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f254010v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f254011w;

    /* renamed from: x, reason: collision with root package name */
    public static final ht4.e0 f254012x;

    /* renamed from: y, reason: collision with root package name */
    public static final kt4.e f254013y;
    public long field_createTime;
    public String field_inviteUserName;
    public long field_memberId;
    public long field_memberUuid;
    public int field_status;
    public String field_userName;
    public String field_wxGroupId;

    /* renamed from: d, reason: collision with root package name */
    public boolean f254014d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f254015e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f254016f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f254017g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f254018h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f254019i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f254020m = true;

    static {
        lt4.i0 i0Var = new lt4.i0("MultiTalkMember");
        f254002n = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f254003o = new String[0];
        f254004p = -1341123211;
        f254005q = 303207897;
        f254006r = -266666762;
        f254007s = -500140257;
        f254008t = -649439915;
        f254009u = -892481550;
        f254010v = 1369213417;
        f254011w = 108705909;
        f254012x = initAutoDBInfo(z7.class);
        f254013y = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[7];
        String[] strArr = new String[8];
        e0Var.f264827c = strArr;
        strArr[0] = "memberUuid";
        e0Var.f264828d.put("memberUuid", "LONG");
        e0Var.f264827c[1] = "wxGroupId";
        e0Var.f264828d.put("wxGroupId", "TEXT");
        e0Var.f264827c[2] = "userName";
        e0Var.f264828d.put("userName", "TEXT");
        e0Var.f264827c[3] = "inviteUserName";
        e0Var.f264828d.put("inviteUserName", "TEXT");
        e0Var.f264827c[4] = "memberId";
        e0Var.f264828d.put("memberId", "LONG");
        e0Var.f264827c[5] = "status";
        e0Var.f264828d.put("status", "INTEGER");
        e0Var.f264827c[6] = "createTime";
        e0Var.f264828d.put("createTime", "LONG");
        e0Var.f264827c[7] = "rowid";
        e0Var.f264829e = " memberUuid LONG,  wxGroupId TEXT,  userName TEXT,  inviteUserName TEXT,  memberId LONG,  status INTEGER,  createTime LONG";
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
            if (f254004p == iHashCode) {
                try {
                    this.field_memberUuid = cursor.getLong(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMultiTalkMember", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f254005q == iHashCode) {
                try {
                    this.field_wxGroupId = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMultiTalkMember", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f254006r == iHashCode) {
                try {
                    this.field_userName = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMultiTalkMember", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f254007s == iHashCode) {
                try {
                    this.field_inviteUserName = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMultiTalkMember", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f254008t == iHashCode) {
                try {
                    this.field_memberId = cursor.getLong(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMultiTalkMember", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f254009u == iHashCode) {
                try {
                    this.field_status = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMultiTalkMember", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f254010v == iHashCode) {
                try {
                    this.field_createTime = cursor.getLong(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMultiTalkMember", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f254011w == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f254014d) {
            contentValues.put("memberUuid", Long.valueOf(this.field_memberUuid));
        }
        if (this.f254015e) {
            contentValues.put("wxGroupId", this.field_wxGroupId);
        }
        if (this.f254016f) {
            contentValues.put("userName", this.field_userName);
        }
        if (this.f254017g) {
            contentValues.put("inviteUserName", this.field_inviteUserName);
        }
        if (this.f254018h) {
            contentValues.put("memberId", Long.valueOf(this.field_memberId));
        }
        if (this.f254019i) {
            contentValues.put("status", Integer.valueOf(this.field_status));
        }
        if (this.f254020m) {
            contentValues.put("createTime", Long.valueOf(this.field_createTime));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseMultiTalkMember", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS MultiTalkMember ( ");
        ht4.e0 e0Var = f254012x;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f254003o) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseMultiTalkMember", "createTableSql %s", str2);
            i0Var.i("MultiTalkMember", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "MultiTalkMember", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseMultiTalkMember", "updateTableSql %s", str3);
            i0Var.i("MultiTalkMember", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseMultiTalkMember", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f254012x;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f254013y;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f254002n;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f254002n.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("memberUuid")) {
            this.field_memberUuid = contentValues.getAsLong("memberUuid").longValue();
            if (z16) {
                this.f254014d = true;
            }
        }
        if (contentValues.containsKey("wxGroupId")) {
            this.field_wxGroupId = contentValues.getAsString("wxGroupId");
            if (z16) {
                this.f254015e = true;
            }
        }
        if (contentValues.containsKey("userName")) {
            this.field_userName = contentValues.getAsString("userName");
            if (z16) {
                this.f254016f = true;
            }
        }
        if (contentValues.containsKey("inviteUserName")) {
            this.field_inviteUserName = contentValues.getAsString("inviteUserName");
            if (z16) {
                this.f254017g = true;
            }
        }
        if (contentValues.containsKey("memberId")) {
            this.field_memberId = contentValues.getAsLong("memberId").longValue();
            if (z16) {
                this.f254018h = true;
            }
        }
        if (contentValues.containsKey("status")) {
            this.field_status = contentValues.getAsInteger("status").intValue();
            if (z16) {
                this.f254019i = true;
            }
        }
        if (contentValues.containsKey("createTime")) {
            this.field_createTime = contentValues.getAsLong("createTime").longValue();
            if (z16) {
                this.f254020m = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
