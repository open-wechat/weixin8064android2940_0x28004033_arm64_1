package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class wa extends ht4.f0 {

    /* renamed from: i */
    public static final lt4.i0 f253377i;

    /* renamed from: m */
    public static final String[] f253378m;

    /* renamed from: n */
    public static final int f253379n;

    /* renamed from: o */
    public static final int f253380o;

    /* renamed from: p */
    public static final int f253381p;

    /* renamed from: q */
    public static final int f253382q;

    /* renamed from: r */
    public static final int f253383r;

    /* renamed from: s */
    public static final int f253384s;

    /* renamed from: t */
    public static final ht4.e0 f253385t;

    /* renamed from: u */
    public static final kt4.e f253386u;
    public byte[] field_extbuf;
    public String field_newStoryList;
    public long field_nextSyncTime;
    public String field_roomname;
    public int field_userStoryFlag;

    /* renamed from: d */
    public boolean f253387d = true;

    /* renamed from: e */
    public boolean f253388e = true;

    /* renamed from: f */
    public boolean f253389f = true;

    /* renamed from: g */
    public boolean f253390g = true;

    /* renamed from: h */
    public boolean f253391h = true;

    static {
        lt4.i0 i0Var = new lt4.i0("StoryRoomInfo");
        f253377i = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f253378m = new String[0];
        f253379n = -172550682;
        f253380o = -620940682;
        f253381p = 2014635379;
        f253382q = -1289046862;
        f253383r = 774006811;
        f253384s = 108705909;
        f253385t = initAutoDBInfo(wa.class);
        f253386u = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[5];
        String[] strArr = new String[6];
        e0Var.f264827c = strArr;
        strArr[0] = "roomname";
        e0Var.f264828d.put("roomname", "TEXT default ''  PRIMARY KEY ");
        e0Var.f264826b = "roomname";
        e0Var.f264827c[1] = "userStoryFlag";
        e0Var.f264828d.put("userStoryFlag", "INTEGER");
        e0Var.f264827c[2] = "newStoryList";
        e0Var.f264828d.put("newStoryList", "TEXT");
        e0Var.f264827c[3] = "extbuf";
        e0Var.f264828d.put("extbuf", "BLOB");
        e0Var.f264827c[4] = "nextSyncTime";
        e0Var.f264828d.put("nextSyncTime", "LONG");
        e0Var.f264827c[5] = "rowid";
        e0Var.f264829e = " roomname TEXT default ''  PRIMARY KEY ,  userStoryFlag INTEGER,  newStoryList TEXT,  extbuf BLOB,  nextSyncTime LONG";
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
            if (f253379n == iHashCode) {
                try {
                    this.field_roomname = cursor.getString(i16);
                    this.f253387d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStoryRoomInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253380o == iHashCode) {
                try {
                    this.field_userStoryFlag = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStoryRoomInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253381p == iHashCode) {
                try {
                    this.field_newStoryList = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStoryRoomInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253382q == iHashCode) {
                try {
                    this.field_extbuf = cursor.getBlob(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStoryRoomInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253383r == iHashCode) {
                try {
                    this.field_nextSyncTime = cursor.getLong(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStoryRoomInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253384s == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.field_roomname == null) {
            this.field_roomname = "";
        }
        if (this.f253387d) {
            contentValues.put("roomname", this.field_roomname);
        }
        if (this.f253388e) {
            contentValues.put("userStoryFlag", Integer.valueOf(this.field_userStoryFlag));
        }
        if (this.f253389f) {
            contentValues.put("newStoryList", this.field_newStoryList);
        }
        if (this.f253390g) {
            contentValues.put("extbuf", this.field_extbuf);
        }
        if (this.f253391h) {
            contentValues.put("nextSyncTime", Long.valueOf(this.field_nextSyncTime));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseStoryRoomInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS StoryRoomInfo ( ");
        ht4.e0 e0Var = f253385t;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f253378m) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseStoryRoomInfo", "createTableSql %s", str2);
            i0Var.i("StoryRoomInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "StoryRoomInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseStoryRoomInfo", "updateTableSql %s", str3);
            i0Var.i("StoryRoomInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseStoryRoomInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f253385t;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f253386u;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_roomname;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f253377i;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f253377i.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("roomname")) {
            this.field_roomname = contentValues.getAsString("roomname");
            if (z16) {
                this.f253387d = true;
            }
        }
        if (contentValues.containsKey("userStoryFlag")) {
            this.field_userStoryFlag = contentValues.getAsInteger("userStoryFlag").intValue();
            if (z16) {
                this.f253388e = true;
            }
        }
        if (contentValues.containsKey("newStoryList")) {
            this.field_newStoryList = contentValues.getAsString("newStoryList");
            if (z16) {
                this.f253389f = true;
            }
        }
        if (contentValues.containsKey("extbuf")) {
            this.field_extbuf = contentValues.getAsByteArray("extbuf");
            if (z16) {
                this.f253390g = true;
            }
        }
        if (contentValues.containsKey("nextSyncTime")) {
            this.field_nextSyncTime = contentValues.getAsLong("nextSyncTime").longValue();
            if (z16) {
                this.f253391h = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
