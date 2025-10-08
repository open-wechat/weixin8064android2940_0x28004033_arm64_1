package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.LbsInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.TagInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.UserRole;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class c5 extends ht4.f0 {
    public static final int A;
    public static final int B;
    public static final int C;
    public static final int D;
    public static final int E;
    public static final int F;
    public static final int G;
    public static final int H;
    public static final int I;

    /* renamed from: J, reason: collision with root package name */
    public static final int f248683J;
    public static final int K;
    public static final int L;
    public static final int M;
    public static final int N;
    public static final int P;
    public static final int Q;
    public static final int R;
    public static final int S;
    public static final int T;
    public static final ht4.e0 U;
    public static final kt4.e V;

    /* renamed from: y, reason: collision with root package name */
    public static final lt4.i0 f248684y;

    /* renamed from: z, reason: collision with root package name */
    public static final String[] f248685z;
    public String field_avatarURL;
    public boolean field_canAtAll;
    public boolean field_canBeAt;
    public boolean field_canBeKicked;
    public boolean field_canKickMember;
    public boolean field_isAuthorized;
    public boolean field_isRobot;
    public JumpInfo field_jumpInfo;
    public LbsInfo field_lbsInfo;
    public String field_nickName;
    public byte[] field_rawPbData;
    public int field_role;
    public String field_roomName;
    public int field_sex;
    public TagInfo field_tagInfo;
    public long field_updateTime;
    public String field_userName;
    public UserRole field_userRole;

    /* renamed from: d, reason: collision with root package name */
    public boolean f248686d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f248687e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f248688f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f248689g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f248690h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f248691i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f248692m = true;

    /* renamed from: n, reason: collision with root package name */
    public boolean f248693n = true;

    /* renamed from: o, reason: collision with root package name */
    public boolean f248694o = true;

    /* renamed from: p, reason: collision with root package name */
    public boolean f248695p = true;

    /* renamed from: q, reason: collision with root package name */
    public boolean f248696q = true;

    /* renamed from: r, reason: collision with root package name */
    public boolean f248697r = true;

    /* renamed from: s, reason: collision with root package name */
    public boolean f248698s = true;

    /* renamed from: t, reason: collision with root package name */
    public boolean f248699t = true;

    /* renamed from: u, reason: collision with root package name */
    public boolean f248700u = true;

    /* renamed from: v, reason: collision with root package name */
    public boolean f248701v = true;

    /* renamed from: w, reason: collision with root package name */
    public boolean f248702w = true;

    /* renamed from: x, reason: collision with root package name */
    public boolean f248703x = true;

    static {
        lt4.i0 i0Var = new lt4.i0("GameChatRoomContact");
        f248684y = i0Var;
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
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f248685z = new String[0];
        A = -266666762;
        B = -173503994;
        C = 69737614;
        D = -428647082;
        E = 113766;
        F = -255654404;
        G = 670560869;
        H = -1549321368;
        I = -19704821;
        f248683J = 3506294;
        K = 549231558;
        L = 2070091616;
        M = 1414282352;
        N = -266534175;
        P = 109140856;
        Q = -154167682;
        R = -2015752444;
        S = -295931082;
        T = 108705909;
        U = initAutoDBInfo(c5.class);
        V = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[18];
        String[] strArr = new String[19];
        e0Var.f264827c = strArr;
        strArr[0] = "userName";
        e0Var.f264828d.put("userName", "TEXT default ''  PRIMARY KEY ");
        e0Var.f264826b = "userName";
        e0Var.f264827c[1] = "roomName";
        e0Var.f264828d.put("roomName", "TEXT default '' ");
        e0Var.f264827c[2] = "nickName";
        e0Var.f264828d.put("nickName", "TEXT default '' ");
        e0Var.f264827c[3] = "avatarURL";
        e0Var.f264828d.put("avatarURL", "TEXT default '' ");
        e0Var.f264827c[4] = "sex";
        e0Var.f264828d.put("sex", "INTEGER default '0' ");
        e0Var.f264827c[5] = "jumpInfo";
        e0Var.f264828d.put("jumpInfo", "BLOB");
        e0Var.f264827c[6] = "isAuthorized";
        e0Var.f264828d.put("isAuthorized", "INTEGER default 'true' ");
        e0Var.f264827c[7] = "tagInfo";
        e0Var.f264828d.put("tagInfo", "BLOB");
        e0Var.f264827c[8] = "lbsInfo";
        e0Var.f264828d.put("lbsInfo", "BLOB");
        e0Var.f264827c[9] = "role";
        e0Var.f264828d.put("role", "INTEGER default '0' ");
        e0Var.f264827c[10] = "canBeAt";
        e0Var.f264828d.put("canBeAt", "INTEGER default 'true' ");
        e0Var.f264827c[11] = "isRobot";
        e0Var.f264828d.put("isRobot", "INTEGER default 'false' ");
        e0Var.f264827c[12] = "canKickMember";
        e0Var.f264828d.put("canKickMember", "INTEGER default 'false' ");
        e0Var.f264827c[13] = "userRole";
        e0Var.f264828d.put("userRole", "BLOB");
        e0Var.f264827c[14] = "canBeKicked";
        e0Var.f264828d.put("canBeKicked", "INTEGER default 'true' ");
        e0Var.f264827c[15] = "canAtAll";
        e0Var.f264828d.put("canAtAll", "INTEGER default 'false' ");
        e0Var.f264827c[16] = "rawPbData";
        e0Var.f264828d.put("rawPbData", "BLOB");
        e0Var.f264827c[17] = d4.COL_UPDATETIME;
        e0Var.f264828d.put(d4.COL_UPDATETIME, "LONG");
        e0Var.f264827c[18] = "rowid";
        e0Var.f264829e = " userName TEXT default ''  PRIMARY KEY ,  roomName TEXT default '' ,  nickName TEXT default '' ,  avatarURL TEXT default '' ,  sex INTEGER default '0' ,  jumpInfo BLOB,  isAuthorized INTEGER default 'true' ,  tagInfo BLOB,  lbsInfo BLOB,  role INTEGER default '0' ,  canBeAt INTEGER default 'true' ,  isRobot INTEGER default 'false' ,  canKickMember INTEGER default 'false' ,  userRole BLOB,  canBeKicked INTEGER default 'true' ,  canAtAll INTEGER default 'false' ,  rawPbData BLOB,  updateTime LONG";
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
            if (A == iHashCode) {
                try {
                    this.field_userName = cursor.getString(i16);
                    this.f248686d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameChatRoomContact", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_roomName = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameChatRoomContact", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    this.field_nickName = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameChatRoomContact", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_avatarURL = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameChatRoomContact", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    this.field_sex = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameChatRoomContact", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    byte[] blob = cursor.getBlob(i16);
                    if (blob != null && blob.length > 0) {
                        this.field_jumpInfo = (JumpInfo) new JumpInfo().parseFrom(blob);
                    }
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameChatRoomContact", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_isAuthorized = z16;
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameChatRoomContact", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    byte[] blob2 = cursor.getBlob(i16);
                    if (blob2 != null && blob2.length > 0) {
                        this.field_tagInfo = (TagInfo) new TagInfo().parseFrom(blob2);
                    }
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameChatRoomContact", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I == iHashCode) {
                try {
                    byte[] blob3 = cursor.getBlob(i16);
                    if (blob3 != null && blob3.length > 0) {
                        this.field_lbsInfo = (LbsInfo) new LbsInfo().parseFrom(blob3);
                    }
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameChatRoomContact", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248683J == iHashCode) {
                try {
                    this.field_role = cursor.getInt(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameChatRoomContact", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_canBeAt = z16;
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameChatRoomContact", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (L == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_isRobot = z16;
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameChatRoomContact", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (M == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_canKickMember = z16;
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameChatRoomContact", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (N == iHashCode) {
                try {
                    byte[] blob4 = cursor.getBlob(i16);
                    if (blob4 != null && blob4.length > 0) {
                        this.field_userRole = (UserRole) new UserRole().parseFrom(blob4);
                    }
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameChatRoomContact", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (P == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_canBeKicked = z16;
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameChatRoomContact", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Q == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_canAtAll = z16;
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameChatRoomContact", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (R == iHashCode) {
                try {
                    this.field_rawPbData = cursor.getBlob(i16);
                } catch (Throwable th22) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameChatRoomContact", th22, "convertFrom %s", columnNames[i16]);
                    String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (S == iHashCode) {
                try {
                    this.field_updateTime = cursor.getLong(i16);
                } catch (Throwable th23) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameChatRoomContact", th23, "convertFrom %s", columnNames[i16]);
                    String str18 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (T == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.field_userName == null) {
            this.field_userName = "";
        }
        if (this.f248686d) {
            contentValues.put("userName", this.field_userName);
        }
        if (this.field_roomName == null) {
            this.field_roomName = "";
        }
        if (this.f248687e) {
            contentValues.put("roomName", this.field_roomName);
        }
        if (this.field_nickName == null) {
            this.field_nickName = "";
        }
        if (this.f248688f) {
            contentValues.put("nickName", this.field_nickName);
        }
        if (this.field_avatarURL == null) {
            this.field_avatarURL = "";
        }
        if (this.f248689g) {
            contentValues.put("avatarURL", this.field_avatarURL);
        }
        if (this.f248690h) {
            contentValues.put("sex", Integer.valueOf(this.field_sex));
        }
        if (this.f248691i) {
            JumpInfo jumpInfo = this.field_jumpInfo;
            if (jumpInfo != null) {
                try {
                    contentValues.put("jumpInfo", jumpInfo.toByteArray());
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseGameChatRoomContact", e16.getMessage(), null);
                }
            } else {
                contentValues.put("jumpInfo", (byte[]) null);
            }
        }
        if (this.f248692m) {
            if (this.field_isAuthorized) {
                contentValues.put("isAuthorized", (Integer) 1);
            } else {
                contentValues.put("isAuthorized", (Integer) 0);
            }
        }
        if (this.f248693n) {
            TagInfo tagInfo = this.field_tagInfo;
            if (tagInfo != null) {
                try {
                    contentValues.put("tagInfo", tagInfo.toByteArray());
                } catch (IOException e17) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseGameChatRoomContact", e17.getMessage(), null);
                }
            } else {
                contentValues.put("tagInfo", (byte[]) null);
            }
        }
        if (this.f248694o) {
            LbsInfo lbsInfo = this.field_lbsInfo;
            if (lbsInfo != null) {
                try {
                    contentValues.put("lbsInfo", lbsInfo.toByteArray());
                } catch (IOException e18) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseGameChatRoomContact", e18.getMessage(), null);
                }
            } else {
                contentValues.put("lbsInfo", (byte[]) null);
            }
        }
        if (this.f248695p) {
            contentValues.put("role", Integer.valueOf(this.field_role));
        }
        if (this.f248696q) {
            if (this.field_canBeAt) {
                contentValues.put("canBeAt", (Integer) 1);
            } else {
                contentValues.put("canBeAt", (Integer) 0);
            }
        }
        if (this.f248697r) {
            if (this.field_isRobot) {
                contentValues.put("isRobot", (Integer) 1);
            } else {
                contentValues.put("isRobot", (Integer) 0);
            }
        }
        if (this.f248698s) {
            if (this.field_canKickMember) {
                contentValues.put("canKickMember", (Integer) 1);
            } else {
                contentValues.put("canKickMember", (Integer) 0);
            }
        }
        if (this.f248699t) {
            UserRole userRole = this.field_userRole;
            if (userRole != null) {
                try {
                    contentValues.put("userRole", userRole.toByteArray());
                } catch (IOException e19) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseGameChatRoomContact", e19.getMessage(), null);
                }
            } else {
                contentValues.put("userRole", (byte[]) null);
            }
        }
        if (this.f248700u) {
            if (this.field_canBeKicked) {
                contentValues.put("canBeKicked", (Integer) 1);
            } else {
                contentValues.put("canBeKicked", (Integer) 0);
            }
        }
        if (this.f248701v) {
            if (this.field_canAtAll) {
                contentValues.put("canAtAll", (Integer) 1);
            } else {
                contentValues.put("canAtAll", (Integer) 0);
            }
        }
        if (this.f248702w) {
            contentValues.put("rawPbData", this.field_rawPbData);
        }
        if (this.f248703x) {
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseGameChatRoomContact", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS GameChatRoomContact ( ");
        ht4.e0 e0Var = U;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f248685z) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGameChatRoomContact", "createTableSql %s", str2);
            i0Var.i("GameChatRoomContact", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "GameChatRoomContact", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGameChatRoomContact", "updateTableSql %s", str3);
            i0Var.i("GameChatRoomContact", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGameChatRoomContact", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return U;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return V;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_userName;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f248684y;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f248684y.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("userName")) {
            this.field_userName = contentValues.getAsString("userName");
            if (z16) {
                this.f248686d = true;
            }
        }
        if (contentValues.containsKey("roomName")) {
            this.field_roomName = contentValues.getAsString("roomName");
            if (z16) {
                this.f248687e = true;
            }
        }
        if (contentValues.containsKey("nickName")) {
            this.field_nickName = contentValues.getAsString("nickName");
            if (z16) {
                this.f248688f = true;
            }
        }
        if (contentValues.containsKey("avatarURL")) {
            this.field_avatarURL = contentValues.getAsString("avatarURL");
            if (z16) {
                this.f248689g = true;
            }
        }
        if (contentValues.containsKey("sex")) {
            this.field_sex = contentValues.getAsInteger("sex").intValue();
            if (z16) {
                this.f248690h = true;
            }
        }
        if (contentValues.containsKey("jumpInfo")) {
            try {
                byte[] asByteArray = contentValues.getAsByteArray("jumpInfo");
                if (asByteArray != null && asByteArray.length > 0) {
                    this.field_jumpInfo = (JumpInfo) new JumpInfo().parseFrom(asByteArray);
                    if (z16) {
                        this.f248691i = true;
                    }
                }
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseGameChatRoomContact", e16.getMessage(), null);
            }
        }
        if (contentValues.containsKey("isAuthorized")) {
            this.field_isAuthorized = contentValues.getAsInteger("isAuthorized").intValue() != 0;
            if (z16) {
                this.f248692m = true;
            }
        }
        if (contentValues.containsKey("tagInfo")) {
            try {
                byte[] asByteArray2 = contentValues.getAsByteArray("tagInfo");
                if (asByteArray2 != null && asByteArray2.length > 0) {
                    this.field_tagInfo = (TagInfo) new TagInfo().parseFrom(asByteArray2);
                    if (z16) {
                        this.f248693n = true;
                    }
                }
            } catch (IOException e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseGameChatRoomContact", e17.getMessage(), null);
            }
        }
        if (contentValues.containsKey("lbsInfo")) {
            try {
                byte[] asByteArray3 = contentValues.getAsByteArray("lbsInfo");
                if (asByteArray3 != null && asByteArray3.length > 0) {
                    this.field_lbsInfo = (LbsInfo) new LbsInfo().parseFrom(asByteArray3);
                    if (z16) {
                        this.f248694o = true;
                    }
                }
            } catch (IOException e18) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseGameChatRoomContact", e18.getMessage(), null);
            }
        }
        if (contentValues.containsKey("role")) {
            this.field_role = contentValues.getAsInteger("role").intValue();
            if (z16) {
                this.f248695p = true;
            }
        }
        if (contentValues.containsKey("canBeAt")) {
            this.field_canBeAt = contentValues.getAsInteger("canBeAt").intValue() != 0;
            if (z16) {
                this.f248696q = true;
            }
        }
        if (contentValues.containsKey("isRobot")) {
            this.field_isRobot = contentValues.getAsInteger("isRobot").intValue() != 0;
            if (z16) {
                this.f248697r = true;
            }
        }
        if (contentValues.containsKey("canKickMember")) {
            this.field_canKickMember = contentValues.getAsInteger("canKickMember").intValue() != 0;
            if (z16) {
                this.f248698s = true;
            }
        }
        if (contentValues.containsKey("userRole")) {
            try {
                byte[] asByteArray4 = contentValues.getAsByteArray("userRole");
                if (asByteArray4 != null && asByteArray4.length > 0) {
                    this.field_userRole = (UserRole) new UserRole().parseFrom(asByteArray4);
                    if (z16) {
                        this.f248699t = true;
                    }
                }
            } catch (IOException e19) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseGameChatRoomContact", e19.getMessage(), null);
            }
        }
        if (contentValues.containsKey("canBeKicked")) {
            this.field_canBeKicked = contentValues.getAsInteger("canBeKicked").intValue() != 0;
            if (z16) {
                this.f248700u = true;
            }
        }
        if (contentValues.containsKey("canAtAll")) {
            this.field_canAtAll = contentValues.getAsInteger("canAtAll").intValue() != 0;
            if (z16) {
                this.f248701v = true;
            }
        }
        if (contentValues.containsKey("rawPbData")) {
            this.field_rawPbData = contentValues.getAsByteArray("rawPbData");
            if (z16) {
                this.f248702w = true;
            }
        }
        if (contentValues.containsKey(d4.COL_UPDATETIME)) {
            this.field_updateTime = contentValues.getAsLong(d4.COL_UPDATETIME).longValue();
            if (z16) {
                this.f248703x = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
