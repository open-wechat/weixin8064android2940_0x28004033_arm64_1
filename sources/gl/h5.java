package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class h5 extends ht4.f0 {
    public static final int A;
    public static final int B;
    public static final int C;
    public static final ht4.e0 D;
    public static final kt4.e E;

    /* renamed from: q */
    public static final lt4.i0 f249845q;

    /* renamed from: r */
    public static final String[] f249846r;

    /* renamed from: s */
    public static final int f249847s;

    /* renamed from: t */
    public static final int f249848t;

    /* renamed from: u */
    public static final int f249849u;

    /* renamed from: v */
    public static final int f249850v;

    /* renamed from: w */
    public static final int f249851w;

    /* renamed from: x */
    public static final int f249852x;

    /* renamed from: y */
    public static final int f249853y;

    /* renamed from: z */
    public static final int f249854z;
    public String field_digest;
    public long field_digestFlag;
    public String field_digestPrefix;
    public String field_editingMsg;
    public long field_lastMsgID;
    public String field_selfUserName;
    public String field_sessionId;
    public String field_talker;
    public int field_unReadCount;
    public long field_updateTime;

    /* renamed from: d */
    public boolean f249855d = true;

    /* renamed from: e */
    public boolean f249856e = true;

    /* renamed from: f */
    public boolean f249857f = true;

    /* renamed from: g */
    public boolean f249858g = true;

    /* renamed from: h */
    public boolean f249859h = true;

    /* renamed from: i */
    public boolean f249860i = true;

    /* renamed from: m */
    public boolean f249861m = true;

    /* renamed from: n */
    public boolean f249862n = true;

    /* renamed from: o */
    public boolean f249863o = true;

    /* renamed from: p */
    public boolean f249864p = true;

    static {
        lt4.i0 i0Var = new lt4.i0("GameLifeConversation");
        f249845q = i0Var;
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
        f249846r = new String[]{"CREATE INDEX IF NOT EXISTS GameLifeConversation_sessionId_index ON GameLifeConversation(sessionId)", "CREATE INDEX IF NOT EXISTS GameLifeConversation_talker_index ON GameLifeConversation(talker)", "CREATE INDEX IF NOT EXISTS GameLifeConversation_selfUserName_index ON GameLifeConversation(selfUserName)", "CREATE INDEX IF NOT EXISTS GameLifeConversation_updateTime_index ON GameLifeConversation(updateTime)"};
        f249847s = 607796817;
        f249848t = -881080743;
        f249849u = 1228743778;
        f249850v = 932971136;
        f249851w = -295931082;
        f249852x = -1331913276;
        f249853y = 1996652390;
        f249854z = -1309569200;
        A = 221370742;
        B = -1731317047;
        C = 108705909;
        D = initAutoDBInfo(h5.class);
        E = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[10];
        String[] strArr = new String[11];
        e0Var.f264827c = strArr;
        strArr[0] = "sessionId";
        e0Var.f264828d.put("sessionId", "TEXT default ''  PRIMARY KEY ");
        e0Var.f264826b = "sessionId";
        e0Var.f264827c[1] = "talker";
        e0Var.f264828d.put("talker", "TEXT default '' ");
        e0Var.f264827c[2] = "selfUserName";
        e0Var.f264828d.put("selfUserName", "TEXT default '' ");
        e0Var.f264827c[3] = "unReadCount";
        e0Var.f264828d.put("unReadCount", "INTEGER default '0' ");
        e0Var.f264827c[4] = d4.COL_UPDATETIME;
        e0Var.f264828d.put(d4.COL_UPDATETIME, "LONG default '0' ");
        e0Var.f264827c[5] = "digest";
        e0Var.f264828d.put("digest", "TEXT default '' ");
        e0Var.f264827c[6] = "lastMsgID";
        e0Var.f264828d.put("lastMsgID", "LONG");
        e0Var.f264827c[7] = "digestFlag";
        e0Var.f264828d.put("digestFlag", "LONG default '0' ");
        e0Var.f264827c[8] = "digestPrefix";
        e0Var.f264828d.put("digestPrefix", "TEXT default '' ");
        e0Var.f264827c[9] = "editingMsg";
        e0Var.f264828d.put("editingMsg", "TEXT default '' ");
        e0Var.f264827c[10] = "rowid";
        e0Var.f264829e = " sessionId TEXT default ''  PRIMARY KEY ,  talker TEXT default '' ,  selfUserName TEXT default '' ,  unReadCount INTEGER default '0' ,  updateTime LONG default '0' ,  digest TEXT default '' ,  lastMsgID LONG,  digestFlag LONG default '0' ,  digestPrefix TEXT default '' ,  editingMsg TEXT default '' ";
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
            if (f249847s == iHashCode) {
                try {
                    this.field_sessionId = cursor.getString(i16);
                    this.f249855d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameLifeConversation", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249848t == iHashCode) {
                try {
                    this.field_talker = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameLifeConversation", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249849u == iHashCode) {
                try {
                    this.field_selfUserName = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameLifeConversation", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249850v == iHashCode) {
                try {
                    this.field_unReadCount = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameLifeConversation", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249851w == iHashCode) {
                try {
                    this.field_updateTime = cursor.getLong(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameLifeConversation", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249852x == iHashCode) {
                try {
                    this.field_digest = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameLifeConversation", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249853y == iHashCode) {
                try {
                    this.field_lastMsgID = cursor.getLong(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameLifeConversation", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249854z == iHashCode) {
                try {
                    this.field_digestFlag = cursor.getLong(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameLifeConversation", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_digestPrefix = cursor.getString(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameLifeConversation", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_editingMsg = cursor.getString(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameLifeConversation", th15, "convertFrom %s", columnNames[i16]);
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
        if (this.field_sessionId == null) {
            this.field_sessionId = "";
        }
        if (this.f249855d) {
            contentValues.put("sessionId", this.field_sessionId);
        }
        if (this.field_talker == null) {
            this.field_talker = "";
        }
        if (this.f249856e) {
            contentValues.put("talker", this.field_talker);
        }
        if (this.field_selfUserName == null) {
            this.field_selfUserName = "";
        }
        if (this.f249857f) {
            contentValues.put("selfUserName", this.field_selfUserName);
        }
        if (this.f249858g) {
            contentValues.put("unReadCount", Integer.valueOf(this.field_unReadCount));
        }
        if (this.f249859h) {
            contentValues.put(d4.COL_UPDATETIME, Long.valueOf(this.field_updateTime));
        }
        if (this.field_digest == null) {
            this.field_digest = "";
        }
        if (this.f249860i) {
            contentValues.put("digest", this.field_digest);
        }
        if (this.f249861m) {
            contentValues.put("lastMsgID", Long.valueOf(this.field_lastMsgID));
        }
        if (this.f249862n) {
            contentValues.put("digestFlag", Long.valueOf(this.field_digestFlag));
        }
        if (this.field_digestPrefix == null) {
            this.field_digestPrefix = "";
        }
        if (this.f249863o) {
            contentValues.put("digestPrefix", this.field_digestPrefix);
        }
        if (this.field_editingMsg == null) {
            this.field_editingMsg = "";
        }
        if (this.f249864p) {
            contentValues.put("editingMsg", this.field_editingMsg);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseGameLifeConversation", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS GameLifeConversation ( ");
        ht4.e0 e0Var = D;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f249846r) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGameLifeConversation", "createTableSql %s", str2);
            i0Var.i("GameLifeConversation", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "GameLifeConversation", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGameLifeConversation", "updateTableSql %s", str3);
            i0Var.i("GameLifeConversation", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGameLifeConversation", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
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
        return this.field_sessionId;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f249845q;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f249845q.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("sessionId")) {
            this.field_sessionId = contentValues.getAsString("sessionId");
            if (z16) {
                this.f249855d = true;
            }
        }
        if (contentValues.containsKey("talker")) {
            this.field_talker = contentValues.getAsString("talker");
            if (z16) {
                this.f249856e = true;
            }
        }
        if (contentValues.containsKey("selfUserName")) {
            this.field_selfUserName = contentValues.getAsString("selfUserName");
            if (z16) {
                this.f249857f = true;
            }
        }
        if (contentValues.containsKey("unReadCount")) {
            this.field_unReadCount = contentValues.getAsInteger("unReadCount").intValue();
            if (z16) {
                this.f249858g = true;
            }
        }
        if (contentValues.containsKey(d4.COL_UPDATETIME)) {
            this.field_updateTime = contentValues.getAsLong(d4.COL_UPDATETIME).longValue();
            if (z16) {
                this.f249859h = true;
            }
        }
        if (contentValues.containsKey("digest")) {
            this.field_digest = contentValues.getAsString("digest");
            if (z16) {
                this.f249860i = true;
            }
        }
        if (contentValues.containsKey("lastMsgID")) {
            this.field_lastMsgID = contentValues.getAsLong("lastMsgID").longValue();
            if (z16) {
                this.f249861m = true;
            }
        }
        if (contentValues.containsKey("digestFlag")) {
            this.field_digestFlag = contentValues.getAsLong("digestFlag").longValue();
            if (z16) {
                this.f249862n = true;
            }
        }
        if (contentValues.containsKey("digestPrefix")) {
            this.field_digestPrefix = contentValues.getAsString("digestPrefix");
            if (z16) {
                this.f249863o = true;
            }
        }
        if (contentValues.containsKey("editingMsg")) {
            this.field_editingMsg = contentValues.getAsString("editingMsg");
            if (z16) {
                this.f249864p = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
