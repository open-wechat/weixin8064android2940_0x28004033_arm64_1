package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class i5 extends ht4.f0 {

    /* renamed from: h */
    public static final lt4.i0 f250070h;

    /* renamed from: i */
    public static final String[] f250071i;

    /* renamed from: m */
    public static final int f250072m;

    /* renamed from: n */
    public static final int f250073n;

    /* renamed from: o */
    public static final int f250074o;

    /* renamed from: p */
    public static final int f250075p;

    /* renamed from: q */
    public static final int f250076q;

    /* renamed from: r */
    public static final ht4.e0 f250077r;

    /* renamed from: s */
    public static final kt4.e f250078s;
    public ew2.c field_extInfo;
    public String field_selfUserName;
    public String field_sessionId;
    public String field_talker;

    /* renamed from: d */
    public boolean f250079d = true;

    /* renamed from: e */
    public boolean f250080e = true;

    /* renamed from: f */
    public boolean f250081f = true;

    /* renamed from: g */
    public boolean f250082g = true;

    static {
        lt4.i0 i0Var = new lt4.i0("GameLifeSessionInfo");
        f250070h = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f250071i = new String[]{"CREATE INDEX IF NOT EXISTS GameLifeSessionInfo_sessionId_index ON GameLifeSessionInfo(sessionId)", "CREATE INDEX IF NOT EXISTS GameLifeSessionInfo_talker_index ON GameLifeSessionInfo(talker)", "CREATE INDEX IF NOT EXISTS GameLifeSessionInfo_selfUsername_index ON GameLifeSessionInfo(selfUserName)"};
        f250072m = 607796817;
        f250073n = -881080743;
        f250074o = 1228743778;
        f250075p = -1306498449;
        f250076q = 108705909;
        f250077r = initAutoDBInfo(i5.class);
        f250078s = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[4];
        String[] strArr = new String[5];
        e0Var.f264827c = strArr;
        strArr[0] = "sessionId";
        e0Var.f264828d.put("sessionId", "TEXT default ''  PRIMARY KEY ");
        e0Var.f264826b = "sessionId";
        e0Var.f264827c[1] = "talker";
        e0Var.f264828d.put("talker", "TEXT default '' ");
        e0Var.f264827c[2] = "selfUserName";
        e0Var.f264828d.put("selfUserName", "TEXT default '' ");
        e0Var.f264827c[3] = "extInfo";
        e0Var.f264828d.put("extInfo", "BLOB");
        e0Var.f264827c[4] = "rowid";
        e0Var.f264829e = " sessionId TEXT default ''  PRIMARY KEY ,  talker TEXT default '' ,  selfUserName TEXT default '' ,  extInfo BLOB";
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
            if (f250072m == iHashCode) {
                try {
                    this.field_sessionId = cursor.getString(i16);
                    this.f250079d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameLifeSessionInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250073n == iHashCode) {
                try {
                    this.field_talker = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameLifeSessionInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250074o == iHashCode) {
                try {
                    this.field_selfUserName = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameLifeSessionInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250075p == iHashCode) {
                try {
                    byte[] blob = cursor.getBlob(i16);
                    if (blob != null && blob.length > 0) {
                        this.field_extInfo = (ew2.c) new ew2.c().parseFrom(blob);
                    }
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameLifeSessionInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250076q == iHashCode) {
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
        if (this.f250079d) {
            contentValues.put("sessionId", this.field_sessionId);
        }
        if (this.field_talker == null) {
            this.field_talker = "";
        }
        if (this.f250080e) {
            contentValues.put("talker", this.field_talker);
        }
        if (this.field_selfUserName == null) {
            this.field_selfUserName = "";
        }
        if (this.f250081f) {
            contentValues.put("selfUserName", this.field_selfUserName);
        }
        if (this.f250082g) {
            ew2.c cVar = this.field_extInfo;
            if (cVar != null) {
                try {
                    contentValues.put("extInfo", cVar.toByteArray());
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseGameLifeSessionInfo", e16.getMessage(), null);
                }
            } else {
                contentValues.put("extInfo", (byte[]) null);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseGameLifeSessionInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS GameLifeSessionInfo ( ");
        ht4.e0 e0Var = f250077r;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f250071i) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGameLifeSessionInfo", "createTableSql %s", str2);
            i0Var.i("GameLifeSessionInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "GameLifeSessionInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGameLifeSessionInfo", "updateTableSql %s", str3);
            i0Var.i("GameLifeSessionInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGameLifeSessionInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f250077r;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f250078s;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_sessionId;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f250070h;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f250070h.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("sessionId")) {
            this.field_sessionId = contentValues.getAsString("sessionId");
            if (z16) {
                this.f250079d = true;
            }
        }
        if (contentValues.containsKey("talker")) {
            this.field_talker = contentValues.getAsString("talker");
            if (z16) {
                this.f250080e = true;
            }
        }
        if (contentValues.containsKey("selfUserName")) {
            this.field_selfUserName = contentValues.getAsString("selfUserName");
            if (z16) {
                this.f250081f = true;
            }
        }
        if (contentValues.containsKey("extInfo")) {
            try {
                byte[] asByteArray = contentValues.getAsByteArray("extInfo");
                if (asByteArray != null && asByteArray.length > 0) {
                    this.field_extInfo = (ew2.c) new ew2.c().parseFrom(asByteArray);
                    if (z16) {
                        this.f250082g = true;
                    }
                }
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseGameLifeSessionInfo", e16.getMessage(), null);
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
