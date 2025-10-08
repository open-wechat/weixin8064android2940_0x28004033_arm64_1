package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class x0 extends ht4.f0 {
    public static final int A;
    public static final int B;
    public static final int C;
    public static final int D;
    public static final int E;
    public static final int F;
    public static final int G;
    public static final int H;
    public static final int I;

    /* renamed from: J */
    public static final int f253437J;
    public static final int K;
    public static final int L;
    public static final int M;
    public static final ht4.e0 N;
    public static final kt4.e P;

    /* renamed from: v */
    public static final lt4.i0 f253438v;

    /* renamed from: w */
    public static final String[] f253439w;

    /* renamed from: x */
    public static final int f253440x;

    /* renamed from: y */
    public static final int f253441y;

    /* renamed from: z */
    public static final int f253442z;
    public String field_addMemberUrl;
    public int field_bitFlag;
    public long field_bizChatLocalId;
    public String field_bizChatServId;
    public String field_brandUserName;
    public String field_chatName;
    public String field_chatNamePY;
    public int field_chatType;
    public int field_chatVersion;
    public String field_headImageUrl;
    public int field_maxMemberCnt;
    public boolean field_needToUpdate;
    public String field_ownerUserId;
    public int field_roomflag;
    public String field_userList;

    /* renamed from: d */
    public boolean f253443d = true;

    /* renamed from: e */
    public boolean f253444e = true;

    /* renamed from: f */
    public boolean f253445f = true;

    /* renamed from: g */
    public boolean f253446g = true;

    /* renamed from: h */
    public boolean f253447h = true;

    /* renamed from: i */
    public boolean f253448i = true;

    /* renamed from: m */
    public boolean f253449m = true;

    /* renamed from: n */
    public boolean f253450n = true;

    /* renamed from: o */
    public boolean f253451o = true;

    /* renamed from: p */
    public boolean f253452p = true;

    /* renamed from: q */
    public boolean f253453q = true;

    /* renamed from: r */
    public boolean f253454r = true;

    /* renamed from: s */
    public boolean f253455s = true;

    /* renamed from: t */
    public boolean f253456t = true;

    /* renamed from: u */
    public boolean f253457u = true;

    static {
        lt4.i0 i0Var = new lt4.i0("BizChatInfo");
        f253438v = i0Var;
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
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f253439w = new String[0];
        f253440x = -497476517;
        f253441y = 2115249852;
        f253442z = -64277091;
        A = 1437412018;
        B = 697480212;
        C = 1437210115;
        D = -1820546228;
        E = -1972687264;
        F = -178249254;
        G = -103570919;
        H = -81097877;
        I = -190711079;
        f253437J = -266718455;
        K = 1204310228;
        L = -172778809;
        M = 108705909;
        N = initAutoDBInfo(x0.class);
        P = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[15];
        String[] strArr = new String[16];
        e0Var.f264827c = strArr;
        strArr[0] = "bizChatLocalId";
        e0Var.f264828d.put("bizChatLocalId", "LONG PRIMARY KEY ");
        e0Var.f264826b = "bizChatLocalId";
        e0Var.f264827c[1] = "bizChatServId";
        e0Var.f264828d.put("bizChatServId", "TEXT");
        e0Var.f264827c[2] = "brandUserName";
        e0Var.f264828d.put("brandUserName", "TEXT default '' ");
        e0Var.f264827c[3] = "chatType";
        e0Var.f264828d.put("chatType", "INTEGER");
        e0Var.f264827c[4] = "headImageUrl";
        e0Var.f264828d.put("headImageUrl", "TEXT");
        e0Var.f264827c[5] = "chatName";
        e0Var.f264828d.put("chatName", "TEXT default '' ");
        e0Var.f264827c[6] = "chatNamePY";
        e0Var.f264828d.put("chatNamePY", "TEXT default '' ");
        e0Var.f264827c[7] = "chatVersion";
        e0Var.f264828d.put("chatVersion", "INTEGER default '-1' ");
        e0Var.f264827c[8] = "needToUpdate";
        e0Var.f264828d.put("needToUpdate", "INTEGER default 'true' ");
        e0Var.f264827c[9] = "bitFlag";
        e0Var.f264828d.put("bitFlag", "INTEGER default '0' ");
        e0Var.f264827c[10] = "maxMemberCnt";
        e0Var.f264828d.put("maxMemberCnt", "INTEGER default '0' ");
        e0Var.f264827c[11] = "ownerUserId";
        e0Var.f264828d.put("ownerUserId", "TEXT");
        e0Var.f264827c[12] = "userList";
        e0Var.f264828d.put("userList", "TEXT");
        e0Var.f264827c[13] = "addMemberUrl";
        e0Var.f264828d.put("addMemberUrl", "TEXT");
        e0Var.f264827c[14] = "roomflag";
        e0Var.f264828d.put("roomflag", "INTEGER default '0' ");
        e0Var.f264827c[15] = "rowid";
        e0Var.f264829e = " bizChatLocalId LONG PRIMARY KEY ,  bizChatServId TEXT,  brandUserName TEXT default '' ,  chatType INTEGER,  headImageUrl TEXT,  chatName TEXT default '' ,  chatNamePY TEXT default '' ,  chatVersion INTEGER default '-1' ,  needToUpdate INTEGER default 'true' ,  bitFlag INTEGER default '0' ,  maxMemberCnt INTEGER default '0' ,  ownerUserId TEXT,  userList TEXT,  addMemberUrl TEXT,  roomflag INTEGER default '0' ";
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
            if (f253440x == iHashCode) {
                try {
                    this.field_bizChatLocalId = cursor.getLong(i16);
                    this.f253443d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizChatInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253441y == iHashCode) {
                try {
                    this.field_bizChatServId = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizChatInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253442z == iHashCode) {
                try {
                    this.field_brandUserName = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizChatInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_chatType = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizChatInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_headImageUrl = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizChatInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    this.field_chatName = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizChatInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_chatNamePY = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizChatInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    this.field_chatVersion = cursor.getInt(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizChatInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_needToUpdate = z16;
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizChatInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    this.field_bitFlag = cursor.getInt(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizChatInfo", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_maxMemberCnt = cursor.getInt(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizChatInfo", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I == iHashCode) {
                try {
                    this.field_ownerUserId = cursor.getString(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizChatInfo", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253437J == iHashCode) {
                try {
                    this.field_userList = cursor.getString(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizChatInfo", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K == iHashCode) {
                try {
                    this.field_addMemberUrl = cursor.getString(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizChatInfo", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (L == iHashCode) {
                try {
                    this.field_roomflag = cursor.getInt(i16);
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizChatInfo", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (M == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f253443d) {
            contentValues.put("bizChatLocalId", Long.valueOf(this.field_bizChatLocalId));
        }
        if (this.f253444e) {
            contentValues.put("bizChatServId", this.field_bizChatServId);
        }
        if (this.field_brandUserName == null) {
            this.field_brandUserName = "";
        }
        if (this.f253445f) {
            contentValues.put("brandUserName", this.field_brandUserName);
        }
        if (this.f253446g) {
            contentValues.put("chatType", Integer.valueOf(this.field_chatType));
        }
        if (this.f253447h) {
            contentValues.put("headImageUrl", this.field_headImageUrl);
        }
        if (this.field_chatName == null) {
            this.field_chatName = "";
        }
        if (this.f253448i) {
            contentValues.put("chatName", this.field_chatName);
        }
        if (this.field_chatNamePY == null) {
            this.field_chatNamePY = "";
        }
        if (this.f253449m) {
            contentValues.put("chatNamePY", this.field_chatNamePY);
        }
        if (this.f253450n) {
            contentValues.put("chatVersion", Integer.valueOf(this.field_chatVersion));
        }
        if (this.f253451o) {
            if (this.field_needToUpdate) {
                contentValues.put("needToUpdate", (Integer) 1);
            } else {
                contentValues.put("needToUpdate", (Integer) 0);
            }
        }
        if (this.f253452p) {
            contentValues.put("bitFlag", Integer.valueOf(this.field_bitFlag));
        }
        if (this.f253453q) {
            contentValues.put("maxMemberCnt", Integer.valueOf(this.field_maxMemberCnt));
        }
        if (this.f253454r) {
            contentValues.put("ownerUserId", this.field_ownerUserId);
        }
        if (this.f253455s) {
            contentValues.put("userList", this.field_userList);
        }
        if (this.f253456t) {
            contentValues.put("addMemberUrl", this.field_addMemberUrl);
        }
        if (this.f253457u) {
            contentValues.put("roomflag", Integer.valueOf(this.field_roomflag));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseBizChatInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS BizChatInfo ( ");
        ht4.e0 e0Var = N;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f253439w) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBizChatInfo", "createTableSql %s", str2);
            i0Var.i("BizChatInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "BizChatInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBizChatInfo", "updateTableSql %s", str3);
            i0Var.i("BizChatInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBizChatInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return N;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return P;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.field_bizChatLocalId);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f253438v;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f253438v.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("bizChatLocalId")) {
            this.field_bizChatLocalId = contentValues.getAsLong("bizChatLocalId").longValue();
            if (z16) {
                this.f253443d = true;
            }
        }
        if (contentValues.containsKey("bizChatServId")) {
            this.field_bizChatServId = contentValues.getAsString("bizChatServId");
            if (z16) {
                this.f253444e = true;
            }
        }
        if (contentValues.containsKey("brandUserName")) {
            this.field_brandUserName = contentValues.getAsString("brandUserName");
            if (z16) {
                this.f253445f = true;
            }
        }
        if (contentValues.containsKey("chatType")) {
            this.field_chatType = contentValues.getAsInteger("chatType").intValue();
            if (z16) {
                this.f253446g = true;
            }
        }
        if (contentValues.containsKey("headImageUrl")) {
            this.field_headImageUrl = contentValues.getAsString("headImageUrl");
            if (z16) {
                this.f253447h = true;
            }
        }
        if (contentValues.containsKey("chatName")) {
            this.field_chatName = contentValues.getAsString("chatName");
            if (z16) {
                this.f253448i = true;
            }
        }
        if (contentValues.containsKey("chatNamePY")) {
            this.field_chatNamePY = contentValues.getAsString("chatNamePY");
            if (z16) {
                this.f253449m = true;
            }
        }
        if (contentValues.containsKey("chatVersion")) {
            this.field_chatVersion = contentValues.getAsInteger("chatVersion").intValue();
            if (z16) {
                this.f253450n = true;
            }
        }
        if (contentValues.containsKey("needToUpdate")) {
            this.field_needToUpdate = contentValues.getAsInteger("needToUpdate").intValue() != 0;
            if (z16) {
                this.f253451o = true;
            }
        }
        if (contentValues.containsKey("bitFlag")) {
            this.field_bitFlag = contentValues.getAsInteger("bitFlag").intValue();
            if (z16) {
                this.f253452p = true;
            }
        }
        if (contentValues.containsKey("maxMemberCnt")) {
            this.field_maxMemberCnt = contentValues.getAsInteger("maxMemberCnt").intValue();
            if (z16) {
                this.f253453q = true;
            }
        }
        if (contentValues.containsKey("ownerUserId")) {
            this.field_ownerUserId = contentValues.getAsString("ownerUserId");
            if (z16) {
                this.f253454r = true;
            }
        }
        if (contentValues.containsKey("userList")) {
            this.field_userList = contentValues.getAsString("userList");
            if (z16) {
                this.f253455s = true;
            }
        }
        if (contentValues.containsKey("addMemberUrl")) {
            this.field_addMemberUrl = contentValues.getAsString("addMemberUrl");
            if (z16) {
                this.f253456t = true;
            }
        }
        if (contentValues.containsKey("roomflag")) {
            this.field_roomflag = contentValues.getAsInteger("roomflag").intValue();
            if (z16) {
                this.f253457u = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
