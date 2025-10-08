package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class o9 extends ht4.f0 {
    public static final int A;
    public static final int B;
    public static final int C;
    public static final int D;
    public static final int E;
    public static final ht4.e0 F;
    public static final kt4.e G;

    /* renamed from: o */
    public static final lt4.i0 f251533o;

    /* renamed from: p */
    public static final lt4.a f251534p;

    /* renamed from: q */
    public static final lt4.a f251535q;

    /* renamed from: r */
    public static final lt4.a f251536r;

    /* renamed from: s */
    public static final lt4.a f251537s;

    /* renamed from: t */
    public static final lt4.a f251538t;

    /* renamed from: u */
    public static final lt4.a f251539u;

    /* renamed from: v */
    public static final String[] f251540v;

    /* renamed from: w */
    public static final int f251541w;

    /* renamed from: x */
    public static final int f251542x;

    /* renamed from: y */
    public static final int f251543y;

    /* renamed from: z */
    public static final int f251544z;
    public String field_chatRoomName;
    public byte[] field_data;
    public String field_hashKey;
    public long field_msgId;
    public String field_primaryKey;
    public int field_read;
    public int field_state;
    public long field_updateTime;

    /* renamed from: d */
    public boolean f251545d = true;

    /* renamed from: e */
    public boolean f251546e = true;

    /* renamed from: f */
    public boolean f251547f = true;

    /* renamed from: g */
    public boolean f251548g = true;

    /* renamed from: h */
    public boolean f251549h = true;

    /* renamed from: i */
    public boolean f251550i = true;

    /* renamed from: m */
    public boolean f251551m = true;

    /* renamed from: n */
    public boolean f251552n = true;

    static {
        lt4.i0 i0Var = new lt4.i0("RoomVerifyApplicationStg");
        f251533o = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f251534p = new lt4.a("hashKey", "string", tableName, "");
        f251535q = new lt4.a("chatRoomName", "string", tableName, "");
        f251536r = new lt4.a("msgId", "long", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f251537s = new lt4.a("state", "int", tableName, "");
        f251538t = new lt4.a("read", "int", tableName, "");
        f251539u = new lt4.a(d4.COL_UPDATETIME, "long", tableName, "");
        f251540v = new String[0];
        f251541w = -1274920707;
        f251542x = 697508465;
        f251543y = 787786110;
        f251544z = 104191100;
        A = 3076010;
        B = 109757585;
        C = 3496342;
        D = -295931082;
        E = 108705909;
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[8];
        String[] strArr = new String[9];
        e0Var.f264827c = strArr;
        strArr[0] = "primaryKey";
        e0Var.f264828d.put("primaryKey", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "primaryKey";
        e0Var.f264827c[1] = "hashKey";
        e0Var.f264828d.put("hashKey", "TEXT");
        e0Var.f264827c[2] = "chatRoomName";
        e0Var.f264828d.put("chatRoomName", "TEXT");
        e0Var.f264827c[3] = "msgId";
        e0Var.f264828d.put("msgId", "LONG");
        e0Var.f264827c[4] = "data";
        e0Var.f264828d.put("data", "BLOB");
        e0Var.f264827c[5] = "state";
        e0Var.f264828d.put("state", "INTEGER");
        e0Var.f264827c[6] = "read";
        e0Var.f264828d.put("read", "INTEGER");
        e0Var.f264827c[7] = d4.COL_UPDATETIME;
        e0Var.f264828d.put(d4.COL_UPDATETIME, "LONG");
        e0Var.f264827c[8] = "rowid";
        e0Var.f264829e = " primaryKey TEXT PRIMARY KEY ,  hashKey TEXT,  chatRoomName TEXT,  msgId LONG,  data BLOB,  state INTEGER,  read INTEGER,  updateTime LONG";
        if (e0Var.f264826b == null) {
            e0Var.f264826b = "rowid";
        }
        F = e0Var;
        G = new kt4.e();
    }

    public static void createTable(ht4.i0 i0Var) {
        if (i0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseRoomVerifyApplicationStg", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS RoomVerifyApplicationStg ( ");
        ht4.e0 e0Var = F;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f251540v) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseRoomVerifyApplicationStg", "createTableSql %s", str2);
            i0Var.i("RoomVerifyApplicationStg", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "RoomVerifyApplicationStg", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseRoomVerifyApplicationStg", "updateTableSql %s", str3);
            i0Var.i("RoomVerifyApplicationStg", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseRoomVerifyApplicationStg", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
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
            if (f251541w == iHashCode) {
                try {
                    this.field_primaryKey = cursor.getString(i16);
                    this.f251545d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseRoomVerifyApplicationStg", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251542x == iHashCode) {
                try {
                    this.field_hashKey = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseRoomVerifyApplicationStg", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251543y == iHashCode) {
                try {
                    this.field_chatRoomName = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseRoomVerifyApplicationStg", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251544z == iHashCode) {
                try {
                    this.field_msgId = cursor.getLong(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseRoomVerifyApplicationStg", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_data = cursor.getBlob(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseRoomVerifyApplicationStg", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_state = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseRoomVerifyApplicationStg", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    this.field_read = cursor.getInt(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseRoomVerifyApplicationStg", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_updateTime = cursor.getLong(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseRoomVerifyApplicationStg", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f251545d) {
            contentValues.put("primaryKey", this.field_primaryKey);
        }
        if (this.f251546e) {
            contentValues.put("hashKey", this.field_hashKey);
        }
        if (this.f251547f) {
            contentValues.put("chatRoomName", this.field_chatRoomName);
        }
        if (this.f251548g) {
            contentValues.put("msgId", Long.valueOf(this.field_msgId));
        }
        if (this.f251549h) {
            contentValues.put("data", this.field_data);
        }
        if (this.f251550i) {
            contentValues.put("state", Integer.valueOf(this.field_state));
        }
        if (this.f251551m) {
            contentValues.put("read", Integer.valueOf(this.field_read));
        }
        if (this.f251552n) {
            contentValues.put(d4.COL_UPDATETIME, Long.valueOf(this.field_updateTime));
        }
        long j16 = this.systemRowid;
        if (j16 > 0) {
            contentValues.put("rowid", Long.valueOf(j16));
        }
        return contentValues;
    }

    @Override // ht4.f0
    public void createMyTable(ht4.i0 i0Var) {
        createTable(i0Var);
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return F;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return G;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_primaryKey;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f251533o;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f251533o.f300486a;
    }

    public int updateToDB(ht4.i0 i0Var, boolean z16) {
        it4.e eVar;
        if (z16) {
            kt4.c cVar = new kt4.c(kt4.b.f294021d, String.valueOf(this.field_primaryKey), "MicroMsg.SDK.BaseRoomVerifyApplicationStg");
            cVar.f294028d = this;
            eVar = new it4.e(this, cVar, G, "MicroMsg.SDK.BaseRoomVerifyApplicationStg");
        } else {
            eVar = new it4.e(this, null, null, "MicroMsg.SDK.BaseRoomVerifyApplicationStg");
        }
        return eVar.a(i0Var);
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("primaryKey")) {
            this.field_primaryKey = contentValues.getAsString("primaryKey");
            if (z16) {
                this.f251545d = true;
            }
        }
        if (contentValues.containsKey("hashKey")) {
            this.field_hashKey = contentValues.getAsString("hashKey");
            if (z16) {
                this.f251546e = true;
            }
        }
        if (contentValues.containsKey("chatRoomName")) {
            this.field_chatRoomName = contentValues.getAsString("chatRoomName");
            if (z16) {
                this.f251547f = true;
            }
        }
        if (contentValues.containsKey("msgId")) {
            this.field_msgId = contentValues.getAsLong("msgId").longValue();
            if (z16) {
                this.f251548g = true;
            }
        }
        if (contentValues.containsKey("data")) {
            this.field_data = contentValues.getAsByteArray("data");
            if (z16) {
                this.f251549h = true;
            }
        }
        if (contentValues.containsKey("state")) {
            this.field_state = contentValues.getAsInteger("state").intValue();
            if (z16) {
                this.f251550i = true;
            }
        }
        if (contentValues.containsKey("read")) {
            this.field_read = contentValues.getAsInteger("read").intValue();
            if (z16) {
                this.f251551m = true;
            }
        }
        if (contentValues.containsKey(d4.COL_UPDATETIME)) {
            this.field_updateTime = contentValues.getAsLong(d4.COL_UPDATETIME).longValue();
            if (z16) {
                this.f251552n = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
