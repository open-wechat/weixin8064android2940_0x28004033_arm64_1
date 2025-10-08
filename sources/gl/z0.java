package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class z0 extends ht4.f0 {
    public static final int A;
    public static final int B;
    public static final int C;
    public static final ht4.e0 D;
    public static final kt4.e E;

    /* renamed from: q */
    public static final lt4.i0 f253902q;

    /* renamed from: r */
    public static final String[] f253903r;

    /* renamed from: s */
    public static final int f253904s;

    /* renamed from: t */
    public static final int f253905t;

    /* renamed from: u */
    public static final int f253906u;

    /* renamed from: v */
    public static final int f253907v;

    /* renamed from: w */
    public static final int f253908w;

    /* renamed from: x */
    public static final int f253909x;

    /* renamed from: y */
    public static final int f253910y;

    /* renamed from: z */
    public static final int f253911z;
    public int field_UserVersion;
    public String field_addMemberUrl;
    public int field_bitFlag;
    public String field_brandUserName;
    public String field_headImageUrl;
    public boolean field_needToUpdate;
    public String field_profileUrl;
    public String field_userId;
    public String field_userName;
    public String field_userNamePY;

    /* renamed from: d */
    public boolean f253912d = true;

    /* renamed from: e */
    public boolean f253913e = true;

    /* renamed from: f */
    public boolean f253914f = true;

    /* renamed from: g */
    public boolean f253915g = true;

    /* renamed from: h */
    public boolean f253916h = true;

    /* renamed from: i */
    public boolean f253917i = true;

    /* renamed from: m */
    public boolean f253918m = true;

    /* renamed from: n */
    public boolean f253919n = true;

    /* renamed from: o */
    public boolean f253920o = true;

    /* renamed from: p */
    public boolean f253921p = true;

    static {
        lt4.i0 i0Var = new lt4.i0("BizChatUserInfo");
        f253902q = i0Var;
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
        f253903r = new String[0];
        f253904s = -836030906;
        f253905t = -266666762;
        f253906u = 1431282047;
        f253907v = -64277091;
        f253908w = 1717610093;
        f253909x = -178249254;
        f253910y = 697480212;
        f253911z = -1102645498;
        A = -103570919;
        B = 1204310228;
        C = 108705909;
        D = initAutoDBInfo(z0.class);
        E = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[10];
        String[] strArr = new String[11];
        e0Var.f264827c = strArr;
        strArr[0] = "userId";
        e0Var.f264828d.put("userId", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "userId";
        e0Var.f264827c[1] = "userName";
        e0Var.f264828d.put("userName", "TEXT default '' ");
        e0Var.f264827c[2] = "userNamePY";
        e0Var.f264828d.put("userNamePY", "TEXT default '' ");
        e0Var.f264827c[3] = "brandUserName";
        e0Var.f264828d.put("brandUserName", "TEXT default '' ");
        e0Var.f264827c[4] = "UserVersion";
        e0Var.f264828d.put("UserVersion", "INTEGER default '-1' ");
        e0Var.f264827c[5] = "needToUpdate";
        e0Var.f264828d.put("needToUpdate", "INTEGER default 'true' ");
        e0Var.f264827c[6] = "headImageUrl";
        e0Var.f264828d.put("headImageUrl", "TEXT");
        e0Var.f264827c[7] = "profileUrl";
        e0Var.f264828d.put("profileUrl", "TEXT");
        e0Var.f264827c[8] = "bitFlag";
        e0Var.f264828d.put("bitFlag", "INTEGER default '0' ");
        e0Var.f264827c[9] = "addMemberUrl";
        e0Var.f264828d.put("addMemberUrl", "TEXT");
        e0Var.f264827c[10] = "rowid";
        e0Var.f264829e = " userId TEXT PRIMARY KEY ,  userName TEXT default '' ,  userNamePY TEXT default '' ,  brandUserName TEXT default '' ,  UserVersion INTEGER default '-1' ,  needToUpdate INTEGER default 'true' ,  headImageUrl TEXT,  profileUrl TEXT,  bitFlag INTEGER default '0' ,  addMemberUrl TEXT";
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
            if (f253904s == iHashCode) {
                try {
                    this.field_userId = cursor.getString(i16);
                    this.f253912d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizChatUserInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253905t == iHashCode) {
                try {
                    this.field_userName = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizChatUserInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253906u == iHashCode) {
                try {
                    this.field_userNamePY = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizChatUserInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253907v == iHashCode) {
                try {
                    this.field_brandUserName = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizChatUserInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253908w == iHashCode) {
                try {
                    this.field_UserVersion = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizChatUserInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253909x == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_needToUpdate = z16;
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizChatUserInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253910y == iHashCode) {
                try {
                    this.field_headImageUrl = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizChatUserInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253911z == iHashCode) {
                try {
                    this.field_profileUrl = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizChatUserInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_bitFlag = cursor.getInt(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizChatUserInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_addMemberUrl = cursor.getString(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizChatUserInfo", th15, "convertFrom %s", columnNames[i16]);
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
        if (this.f253912d) {
            contentValues.put("userId", this.field_userId);
        }
        if (this.field_userName == null) {
            this.field_userName = "";
        }
        if (this.f253913e) {
            contentValues.put("userName", this.field_userName);
        }
        if (this.field_userNamePY == null) {
            this.field_userNamePY = "";
        }
        if (this.f253914f) {
            contentValues.put("userNamePY", this.field_userNamePY);
        }
        if (this.field_brandUserName == null) {
            this.field_brandUserName = "";
        }
        if (this.f253915g) {
            contentValues.put("brandUserName", this.field_brandUserName);
        }
        if (this.f253916h) {
            contentValues.put("UserVersion", Integer.valueOf(this.field_UserVersion));
        }
        if (this.f253917i) {
            if (this.field_needToUpdate) {
                contentValues.put("needToUpdate", (Integer) 1);
            } else {
                contentValues.put("needToUpdate", (Integer) 0);
            }
        }
        if (this.f253918m) {
            contentValues.put("headImageUrl", this.field_headImageUrl);
        }
        if (this.f253919n) {
            contentValues.put("profileUrl", this.field_profileUrl);
        }
        if (this.f253920o) {
            contentValues.put("bitFlag", Integer.valueOf(this.field_bitFlag));
        }
        if (this.f253921p) {
            contentValues.put("addMemberUrl", this.field_addMemberUrl);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseBizChatUserInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS BizChatUserInfo ( ");
        ht4.e0 e0Var = D;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f253903r) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBizChatUserInfo", "createTableSql %s", str2);
            i0Var.i("BizChatUserInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "BizChatUserInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBizChatUserInfo", "updateTableSql %s", str3);
            i0Var.i("BizChatUserInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBizChatUserInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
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
        return this.field_userId;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f253902q;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f253902q.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("userId")) {
            this.field_userId = contentValues.getAsString("userId");
            if (z16) {
                this.f253912d = true;
            }
        }
        if (contentValues.containsKey("userName")) {
            this.field_userName = contentValues.getAsString("userName");
            if (z16) {
                this.f253913e = true;
            }
        }
        if (contentValues.containsKey("userNamePY")) {
            this.field_userNamePY = contentValues.getAsString("userNamePY");
            if (z16) {
                this.f253914f = true;
            }
        }
        if (contentValues.containsKey("brandUserName")) {
            this.field_brandUserName = contentValues.getAsString("brandUserName");
            if (z16) {
                this.f253915g = true;
            }
        }
        if (contentValues.containsKey("UserVersion")) {
            this.field_UserVersion = contentValues.getAsInteger("UserVersion").intValue();
            if (z16) {
                this.f253916h = true;
            }
        }
        if (contentValues.containsKey("needToUpdate")) {
            this.field_needToUpdate = contentValues.getAsInteger("needToUpdate").intValue() != 0;
            if (z16) {
                this.f253917i = true;
            }
        }
        if (contentValues.containsKey("headImageUrl")) {
            this.field_headImageUrl = contentValues.getAsString("headImageUrl");
            if (z16) {
                this.f253918m = true;
            }
        }
        if (contentValues.containsKey("profileUrl")) {
            this.field_profileUrl = contentValues.getAsString("profileUrl");
            if (z16) {
                this.f253919n = true;
            }
        }
        if (contentValues.containsKey("bitFlag")) {
            this.field_bitFlag = contentValues.getAsInteger("bitFlag").intValue();
            if (z16) {
                this.f253920o = true;
            }
        }
        if (contentValues.containsKey("addMemberUrl")) {
            this.field_addMemberUrl = contentValues.getAsString("addMemberUrl");
            if (z16) {
                this.f253921p = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
