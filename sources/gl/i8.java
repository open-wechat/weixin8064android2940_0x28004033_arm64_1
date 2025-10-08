package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class i8 extends ht4.f0 {
    public static final int A;
    public static final ht4.e0 B;
    public static final kt4.e C;

    /* renamed from: p */
    public static final lt4.i0 f250115p;

    /* renamed from: q */
    public static final String[] f250116q;

    /* renamed from: r */
    public static final int f250117r;

    /* renamed from: s */
    public static final int f250118s;

    /* renamed from: t */
    public static final int f250119t;

    /* renamed from: u */
    public static final int f250120u;

    /* renamed from: v */
    public static final int f250121v;

    /* renamed from: w */
    public static final int f250122w;

    /* renamed from: x */
    public static final int f250123x;

    /* renamed from: y */
    public static final int f250124y;

    /* renamed from: z */
    public static final int f250125z;
    public int field_addState;
    public String field_encryptUsername;
    public String field_nickname;
    public String field_oldUsername;
    public String field_pinyinName;
    public int field_seq;
    public int field_showHead;
    public String field_ticket;
    public String field_username;

    /* renamed from: d */
    public boolean f250126d = true;

    /* renamed from: e */
    public boolean f250127e = true;

    /* renamed from: f */
    public boolean f250128f = true;

    /* renamed from: g */
    public boolean f250129g = true;

    /* renamed from: h */
    public boolean f250130h = true;

    /* renamed from: i */
    public boolean f250131i = true;

    /* renamed from: m */
    public boolean f250132m = true;

    /* renamed from: n */
    public boolean f250133n = true;

    /* renamed from: o */
    public boolean f250134o = true;

    static {
        lt4.i0 i0Var = new lt4.i0("OldAccountFriend");
        f250115p = i0Var;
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
        f250116q = new String[0];
        f250117r = -1914377637;
        f250118s = 2095350813;
        f250119t = -873960692;
        f250120u = 70690926;
        f250121v = -1246914448;
        f250122w = -339192195;
        f250123x = 220606420;
        f250124y = -265713450;
        f250125z = 113759;
        A = 108705909;
        B = initAutoDBInfo(i8.class);
        C = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[9];
        String[] strArr = new String[10];
        e0Var.f264827c = strArr;
        strArr[0] = "encryptUsername";
        e0Var.f264828d.put("encryptUsername", "TEXT");
        e0Var.f264827c[1] = "oldUsername";
        e0Var.f264828d.put("oldUsername", "TEXT");
        e0Var.f264827c[2] = "ticket";
        e0Var.f264828d.put("ticket", "TEXT");
        e0Var.f264827c[3] = "nickname";
        e0Var.f264828d.put("nickname", "TEXT");
        e0Var.f264827c[4] = "addState";
        e0Var.f264828d.put("addState", "INTEGER");
        e0Var.f264827c[5] = "showHead";
        e0Var.f264828d.put("showHead", "INTEGER");
        e0Var.f264827c[6] = "pinyinName";
        e0Var.f264828d.put("pinyinName", "TEXT");
        e0Var.f264827c[7] = d4.COL_USERNAME;
        e0Var.f264828d.put(d4.COL_USERNAME, "TEXT");
        e0Var.f264827c[8] = TPReportKeys.Common.COMMON_SEQ;
        e0Var.f264828d.put(TPReportKeys.Common.COMMON_SEQ, "INTEGER");
        e0Var.f264827c[9] = "rowid";
        e0Var.f264829e = " encryptUsername TEXT,  oldUsername TEXT,  ticket TEXT,  nickname TEXT,  addState INTEGER,  showHead INTEGER,  pinyinName TEXT,  username TEXT,  seq INTEGER";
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
            if (f250117r == iHashCode) {
                try {
                    this.field_encryptUsername = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOldAccountFriend", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250118s == iHashCode) {
                try {
                    this.field_oldUsername = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOldAccountFriend", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250119t == iHashCode) {
                try {
                    this.field_ticket = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOldAccountFriend", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250120u == iHashCode) {
                try {
                    this.field_nickname = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOldAccountFriend", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250121v == iHashCode) {
                try {
                    this.field_addState = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOldAccountFriend", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250122w == iHashCode) {
                try {
                    this.field_showHead = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOldAccountFriend", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250123x == iHashCode) {
                try {
                    this.field_pinyinName = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOldAccountFriend", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250124y == iHashCode) {
                try {
                    this.field_username = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOldAccountFriend", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250125z == iHashCode) {
                try {
                    this.field_seq = cursor.getInt(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOldAccountFriend", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f250126d) {
            contentValues.put("encryptUsername", this.field_encryptUsername);
        }
        if (this.f250127e) {
            contentValues.put("oldUsername", this.field_oldUsername);
        }
        if (this.f250128f) {
            contentValues.put("ticket", this.field_ticket);
        }
        if (this.f250129g) {
            contentValues.put("nickname", this.field_nickname);
        }
        if (this.f250130h) {
            contentValues.put("addState", Integer.valueOf(this.field_addState));
        }
        if (this.f250131i) {
            contentValues.put("showHead", Integer.valueOf(this.field_showHead));
        }
        if (this.f250132m) {
            contentValues.put("pinyinName", this.field_pinyinName);
        }
        if (this.f250133n) {
            contentValues.put(d4.COL_USERNAME, this.field_username);
        }
        if (this.f250134o) {
            contentValues.put(TPReportKeys.Common.COMMON_SEQ, Integer.valueOf(this.field_seq));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseOldAccountFriend", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS OldAccountFriend ( ");
        ht4.e0 e0Var = B;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f250116q) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseOldAccountFriend", "createTableSql %s", str2);
            i0Var.i("OldAccountFriend", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "OldAccountFriend", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseOldAccountFriend", "updateTableSql %s", str3);
            i0Var.i("OldAccountFriend", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseOldAccountFriend", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return B;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return C;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f250115p;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f250115p.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("encryptUsername")) {
            this.field_encryptUsername = contentValues.getAsString("encryptUsername");
            if (z16) {
                this.f250126d = true;
            }
        }
        if (contentValues.containsKey("oldUsername")) {
            this.field_oldUsername = contentValues.getAsString("oldUsername");
            if (z16) {
                this.f250127e = true;
            }
        }
        if (contentValues.containsKey("ticket")) {
            this.field_ticket = contentValues.getAsString("ticket");
            if (z16) {
                this.f250128f = true;
            }
        }
        if (contentValues.containsKey("nickname")) {
            this.field_nickname = contentValues.getAsString("nickname");
            if (z16) {
                this.f250129g = true;
            }
        }
        if (contentValues.containsKey("addState")) {
            this.field_addState = contentValues.getAsInteger("addState").intValue();
            if (z16) {
                this.f250130h = true;
            }
        }
        if (contentValues.containsKey("showHead")) {
            this.field_showHead = contentValues.getAsInteger("showHead").intValue();
            if (z16) {
                this.f250131i = true;
            }
        }
        if (contentValues.containsKey("pinyinName")) {
            this.field_pinyinName = contentValues.getAsString("pinyinName");
            if (z16) {
                this.f250132m = true;
            }
        }
        if (contentValues.containsKey(d4.COL_USERNAME)) {
            this.field_username = contentValues.getAsString(d4.COL_USERNAME);
            if (z16) {
                this.f250133n = true;
            }
        }
        if (contentValues.containsKey(TPReportKeys.Common.COMMON_SEQ)) {
            this.field_seq = contentValues.getAsInteger(TPReportKeys.Common.COMMON_SEQ).intValue();
            if (z16) {
                this.f250134o = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
