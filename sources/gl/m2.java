package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class m2 extends ht4.f0 {

    /* renamed from: m */
    public static final lt4.i0 f250865m;

    /* renamed from: n */
    public static final String[] f250866n;

    /* renamed from: o */
    public static final int f250867o;

    /* renamed from: p */
    public static final int f250868p;

    /* renamed from: q */
    public static final int f250869q;

    /* renamed from: r */
    public static final int f250870r;

    /* renamed from: s */
    public static final int f250871s;

    /* renamed from: t */
    public static final int f250872t;

    /* renamed from: u */
    public static final int f250873u;

    /* renamed from: v */
    public static final ht4.e0 f250874v;

    /* renamed from: w */
    public static final kt4.e f250875w;
    public String field_appMsgSign;
    public String field_giftMsgId;
    public boolean field_hasMsgClicked;
    public long field_msgLocalId;
    public String field_talkerUserName;
    public String field_userName;

    /* renamed from: d */
    public boolean f250876d = true;

    /* renamed from: e */
    public boolean f250877e = true;

    /* renamed from: f */
    public boolean f250878f = true;

    /* renamed from: g */
    public boolean f250879g = true;

    /* renamed from: h */
    public boolean f250880h = true;

    /* renamed from: i */
    public boolean f250881i = true;

    static {
        lt4.i0 i0Var = new lt4.i0("EcsGiftMsgRecord");
        f250865m = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f250866n = new String[0];
        f250867o = 553957676;
        f250868p = -520067291;
        f250869q = -266666762;
        f250870r = 691516320;
        f250871s = -1911177617;
        f250872t = -1818757251;
        f250873u = 108705909;
        f250874v = initAutoDBInfo(m2.class);
        f250875w = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[6];
        String[] strArr = new String[7];
        e0Var.f264827c = strArr;
        strArr[0] = "giftMsgId";
        e0Var.f264828d.put("giftMsgId", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "giftMsgId";
        e0Var.f264827c[1] = "msgLocalId";
        e0Var.f264828d.put("msgLocalId", "LONG");
        e0Var.f264827c[2] = "userName";
        e0Var.f264828d.put("userName", "TEXT");
        e0Var.f264827c[3] = "hasMsgClicked";
        e0Var.f264828d.put("hasMsgClicked", "INTEGER");
        e0Var.f264827c[4] = "talkerUserName";
        e0Var.f264828d.put("talkerUserName", "TEXT default '' ");
        e0Var.f264827c[5] = "appMsgSign";
        e0Var.f264828d.put("appMsgSign", "TEXT default '' ");
        e0Var.f264827c[6] = "rowid";
        e0Var.f264829e = " giftMsgId TEXT PRIMARY KEY ,  msgLocalId LONG,  userName TEXT,  hasMsgClicked INTEGER,  talkerUserName TEXT default '' ,  appMsgSign TEXT default '' ";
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
            if (f250867o == iHashCode) {
                try {
                    this.field_giftMsgId = cursor.getString(i16);
                    this.f250876d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEcsGiftMsgRecord", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250868p == iHashCode) {
                try {
                    this.field_msgLocalId = cursor.getLong(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEcsGiftMsgRecord", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250869q == iHashCode) {
                try {
                    this.field_userName = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEcsGiftMsgRecord", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250870r == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_hasMsgClicked = z16;
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEcsGiftMsgRecord", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250871s == iHashCode) {
                try {
                    this.field_talkerUserName = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEcsGiftMsgRecord", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250872t == iHashCode) {
                try {
                    this.field_appMsgSign = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEcsGiftMsgRecord", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250873u == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f250876d) {
            contentValues.put("giftMsgId", this.field_giftMsgId);
        }
        if (this.f250877e) {
            contentValues.put("msgLocalId", Long.valueOf(this.field_msgLocalId));
        }
        if (this.f250878f) {
            contentValues.put("userName", this.field_userName);
        }
        if (this.f250879g) {
            if (this.field_hasMsgClicked) {
                contentValues.put("hasMsgClicked", (Integer) 1);
            } else {
                contentValues.put("hasMsgClicked", (Integer) 0);
            }
        }
        if (this.field_talkerUserName == null) {
            this.field_talkerUserName = "";
        }
        if (this.f250880h) {
            contentValues.put("talkerUserName", this.field_talkerUserName);
        }
        if (this.field_appMsgSign == null) {
            this.field_appMsgSign = "";
        }
        if (this.f250881i) {
            contentValues.put("appMsgSign", this.field_appMsgSign);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseEcsGiftMsgRecord", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS EcsGiftMsgRecord ( ");
        ht4.e0 e0Var = f250874v;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f250866n) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseEcsGiftMsgRecord", "createTableSql %s", str2);
            i0Var.i("EcsGiftMsgRecord", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "EcsGiftMsgRecord", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseEcsGiftMsgRecord", "updateTableSql %s", str3);
            i0Var.i("EcsGiftMsgRecord", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseEcsGiftMsgRecord", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f250874v;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f250875w;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_giftMsgId;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f250865m;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f250865m.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("giftMsgId")) {
            this.field_giftMsgId = contentValues.getAsString("giftMsgId");
            if (z16) {
                this.f250876d = true;
            }
        }
        if (contentValues.containsKey("msgLocalId")) {
            this.field_msgLocalId = contentValues.getAsLong("msgLocalId").longValue();
            if (z16) {
                this.f250877e = true;
            }
        }
        if (contentValues.containsKey("userName")) {
            this.field_userName = contentValues.getAsString("userName");
            if (z16) {
                this.f250878f = true;
            }
        }
        if (contentValues.containsKey("hasMsgClicked")) {
            this.field_hasMsgClicked = contentValues.getAsInteger("hasMsgClicked").intValue() != 0;
            if (z16) {
                this.f250879g = true;
            }
        }
        if (contentValues.containsKey("talkerUserName")) {
            this.field_talkerUserName = contentValues.getAsString("talkerUserName");
            if (z16) {
                this.f250880h = true;
            }
        }
        if (contentValues.containsKey("appMsgSign")) {
            this.field_appMsgSign = contentValues.getAsString("appMsgSign");
            if (z16) {
                this.f250881i = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
