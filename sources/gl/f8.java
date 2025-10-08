package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class f8 extends ht4.f0 {

    /* renamed from: i, reason: collision with root package name */
    public static final lt4.i0 f249439i;

    /* renamed from: m, reason: collision with root package name */
    public static final lt4.a f249440m;

    /* renamed from: n, reason: collision with root package name */
    public static final lt4.a f249441n;

    /* renamed from: o, reason: collision with root package name */
    public static final lt4.a f249442o;

    /* renamed from: p, reason: collision with root package name */
    public static final lt4.a f249443p;

    /* renamed from: q, reason: collision with root package name */
    public static final lt4.a f249444q;

    /* renamed from: r, reason: collision with root package name */
    public static final String[] f249445r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f249446s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f249447t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f249448u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f249449v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f249450w;

    /* renamed from: x, reason: collision with root package name */
    public static final int f249451x;

    /* renamed from: y, reason: collision with root package name */
    public static final ht4.e0 f249452y;

    /* renamed from: z, reason: collision with root package name */
    public static final kt4.e f249453z;
    public long field_createTime;
    public String field_digest;
    public int field_is_special_talker;
    public long field_msgId;
    public String field_talker;

    /* renamed from: d, reason: collision with root package name */
    public boolean f249454d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f249455e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f249456f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f249457g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f249458h = true;

    static {
        lt4.i0 i0Var = new lt4.i0("NotifyMessageRecord");
        f249439i = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f249440m = new lt4.a("msgId", "long", tableName, "");
        f249441n = new lt4.a("talker", "string", tableName, "");
        f249442o = new lt4.a("createTime", "long", tableName, "");
        f249443p = new lt4.a("digest", "string", tableName, "");
        f249444q = new lt4.a("is_special_talker", "int", tableName, "");
        f249445r = new String[]{"CREATE INDEX IF NOT EXISTS notifymessagerecordTalkerIndex ON NotifyMessageRecord(talker)"};
        f249446s = 104191100;
        f249447t = -881080743;
        f249448u = 1369213417;
        f249449v = -1331913276;
        f249450w = -804054956;
        f249451x = 108705909;
        f249452y = initAutoDBInfo(f8.class);
        f249453z = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[5];
        String[] strArr = new String[6];
        e0Var.f264827c = strArr;
        strArr[0] = "msgId";
        e0Var.f264828d.put("msgId", "LONG PRIMARY KEY ");
        e0Var.f264826b = "msgId";
        e0Var.f264827c[1] = "talker";
        e0Var.f264828d.put("talker", "TEXT");
        e0Var.f264827c[2] = "createTime";
        e0Var.f264828d.put("createTime", "LONG");
        e0Var.f264827c[3] = "digest";
        e0Var.f264828d.put("digest", "TEXT");
        e0Var.f264827c[4] = "is_special_talker";
        e0Var.f264828d.put("is_special_talker", "INTEGER");
        e0Var.f264827c[5] = "rowid";
        e0Var.f264829e = " msgId LONG PRIMARY KEY ,  talker TEXT,  createTime LONG,  digest TEXT,  is_special_talker INTEGER";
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
            if (f249446s == iHashCode) {
                try {
                    this.field_msgId = cursor.getLong(i16);
                    this.f249454d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseNotifyMessageRecord", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249447t == iHashCode) {
                try {
                    this.field_talker = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseNotifyMessageRecord", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249448u == iHashCode) {
                try {
                    this.field_createTime = cursor.getLong(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseNotifyMessageRecord", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249449v == iHashCode) {
                try {
                    this.field_digest = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseNotifyMessageRecord", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249450w == iHashCode) {
                try {
                    this.field_is_special_talker = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseNotifyMessageRecord", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249451x == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f249454d) {
            contentValues.put("msgId", Long.valueOf(this.field_msgId));
        }
        if (this.f249455e) {
            contentValues.put("talker", this.field_talker);
        }
        if (this.f249456f) {
            contentValues.put("createTime", Long.valueOf(this.field_createTime));
        }
        if (this.f249457g) {
            contentValues.put("digest", this.field_digest);
        }
        if (this.f249458h) {
            contentValues.put("is_special_talker", Integer.valueOf(this.field_is_special_talker));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseNotifyMessageRecord", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS NotifyMessageRecord ( ");
        ht4.e0 e0Var = f249452y;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f249445r) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseNotifyMessageRecord", "createTableSql %s", str2);
            i0Var.i("NotifyMessageRecord", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "NotifyMessageRecord", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseNotifyMessageRecord", "updateTableSql %s", str3);
            i0Var.i("NotifyMessageRecord", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseNotifyMessageRecord", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f249452y;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f249453z;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.field_msgId);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f249439i;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f249439i.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("msgId")) {
            this.field_msgId = contentValues.getAsLong("msgId").longValue();
            if (z16) {
                this.f249454d = true;
            }
        }
        if (contentValues.containsKey("talker")) {
            this.field_talker = contentValues.getAsString("talker");
            if (z16) {
                this.f249455e = true;
            }
        }
        if (contentValues.containsKey("createTime")) {
            this.field_createTime = contentValues.getAsLong("createTime").longValue();
            if (z16) {
                this.f249456f = true;
            }
        }
        if (contentValues.containsKey("digest")) {
            this.field_digest = contentValues.getAsString("digest");
            if (z16) {
                this.f249457g = true;
            }
        }
        if (contentValues.containsKey("is_special_talker")) {
            this.field_is_special_talker = contentValues.getAsInteger("is_special_talker").intValue();
            if (z16) {
                this.f249458h = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
