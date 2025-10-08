package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public class g1 extends ht4.f0 {

    /* renamed from: m */
    public static final lt4.i0 f249582m;

    /* renamed from: n */
    public static final String[] f249583n;

    /* renamed from: o */
    public static final int f249584o;

    /* renamed from: p */
    public static final int f249585p;

    /* renamed from: q */
    public static final int f249586q;

    /* renamed from: r */
    public static final int f249587r;

    /* renamed from: s */
    public static final int f249588s;

    /* renamed from: t */
    public static final int f249589t;

    /* renamed from: u */
    public static final int f249590u;

    /* renamed from: v */
    public static final ht4.e0 f249591v;

    /* renamed from: w */
    public static final kt4.e f249592w;
    public String field_brandUsername;
    public String field_headImgUrl;
    public int field_kfType;
    public String field_nickname;
    public String field_openId;
    public long field_updateTime;

    /* renamed from: d */
    public boolean f249593d = true;

    /* renamed from: e */
    public boolean f249594e = true;

    /* renamed from: f */
    public boolean f249595f = true;

    /* renamed from: g */
    public boolean f249596g = true;

    /* renamed from: h */
    public boolean f249597h = true;

    /* renamed from: i */
    public boolean f249598i = true;

    static {
        lt4.i0 i0Var = new lt4.i0("BizKF");
        f249582m = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f249583n = new String[0];
        f249584o = -1010580219;
        f249585p = -63323779;
        f249586q = 1171836076;
        f249587r = 70690926;
        f249588s = -1134826699;
        f249589t = -295931082;
        f249590u = 108705909;
        f249591v = initAutoDBInfo(g1.class);
        f249592w = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[6];
        String[] strArr = new String[7];
        e0Var.f264827c = strArr;
        strArr[0] = "openId";
        e0Var.f264828d.put("openId", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "openId";
        e0Var.f264827c[1] = "brandUsername";
        e0Var.f264828d.put("brandUsername", "TEXT default '' ");
        e0Var.f264827c[2] = "headImgUrl";
        e0Var.f264828d.put("headImgUrl", "TEXT");
        e0Var.f264827c[3] = "nickname";
        e0Var.f264828d.put("nickname", "TEXT");
        e0Var.f264827c[4] = "kfType";
        e0Var.f264828d.put("kfType", "INTEGER");
        e0Var.f264827c[5] = d4.COL_UPDATETIME;
        e0Var.f264828d.put(d4.COL_UPDATETIME, "LONG");
        e0Var.f264827c[6] = "rowid";
        e0Var.f264829e = " openId TEXT PRIMARY KEY ,  brandUsername TEXT default '' ,  headImgUrl TEXT,  nickname TEXT,  kfType INTEGER,  updateTime LONG";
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
            if (f249584o == iHashCode) {
                try {
                    this.field_openId = cursor.getString(i16);
                    this.f249593d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizKF", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249585p == iHashCode) {
                try {
                    this.field_brandUsername = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizKF", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249586q == iHashCode) {
                try {
                    this.field_headImgUrl = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizKF", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249587r == iHashCode) {
                try {
                    this.field_nickname = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizKF", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249588s == iHashCode) {
                try {
                    this.field_kfType = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizKF", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249589t == iHashCode) {
                try {
                    this.field_updateTime = cursor.getLong(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizKF", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249590u == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f249593d) {
            contentValues.put("openId", this.field_openId);
        }
        if (this.field_brandUsername == null) {
            this.field_brandUsername = "";
        }
        if (this.f249594e) {
            contentValues.put("brandUsername", this.field_brandUsername);
        }
        if (this.f249595f) {
            contentValues.put("headImgUrl", this.field_headImgUrl);
        }
        if (this.f249596g) {
            contentValues.put("nickname", this.field_nickname);
        }
        if (this.f249597h) {
            contentValues.put("kfType", Integer.valueOf(this.field_kfType));
        }
        if (this.f249598i) {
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
        if (i0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseBizKF", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS BizKF ( ");
        ht4.e0 e0Var = f249591v;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f249583n) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBizKF", "createTableSql %s", str2);
            i0Var.i("BizKF", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "BizKF", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBizKF", "updateTableSql %s", str3);
            i0Var.i("BizKF", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBizKF", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f249591v;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f249592w;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_openId;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f249582m;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f249582m.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("openId")) {
            this.field_openId = contentValues.getAsString("openId");
            if (z16) {
                this.f249593d = true;
            }
        }
        if (contentValues.containsKey("brandUsername")) {
            this.field_brandUsername = contentValues.getAsString("brandUsername");
            if (z16) {
                this.f249594e = true;
            }
        }
        if (contentValues.containsKey("headImgUrl")) {
            this.field_headImgUrl = contentValues.getAsString("headImgUrl");
            if (z16) {
                this.f249595f = true;
            }
        }
        if (contentValues.containsKey("nickname")) {
            this.field_nickname = contentValues.getAsString("nickname");
            if (z16) {
                this.f249596g = true;
            }
        }
        if (contentValues.containsKey("kfType")) {
            this.field_kfType = contentValues.getAsInteger("kfType").intValue();
            if (z16) {
                this.f249597h = true;
            }
        }
        if (contentValues.containsKey(d4.COL_UPDATETIME)) {
            this.field_updateTime = contentValues.getAsLong(d4.COL_UPDATETIME).longValue();
            if (z16) {
                this.f249598i = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
