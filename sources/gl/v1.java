package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.LinkedList;
import org.json.JSONObject;
import wq4.f04;

/* loaded from: classes7.dex */
public class v1 extends ht4.f0 {
    public static final int A1;
    public static final int B1;
    public static final int C1;
    public static final int D1;
    public static final int E1;
    public static final int F1;
    public static final int G1;
    public static final int H1;
    public static final int I1;
    public static final int J1;
    public static final int K1;
    public static final int L1;
    public static final lt4.i0 M;
    public static final int M1;
    public static final lt4.a N;
    public static final int N1;
    public static final ht4.e0 O1;
    public static final lt4.a P;
    public static final ug0.l P1;
    public static final lt4.a Q;
    public static final kt4.e Q1;
    public static final lt4.a R;
    public static final lt4.a S;
    public static final lt4.a T;
    public static final lt4.a U;
    public static final String[] V;
    public static final int W;
    public static final int X;
    public static final int Y;
    public static final int Z;

    /* renamed from: l1 */
    public static final int f253022l1;

    /* renamed from: p0 */
    public static final int f253023p0;

    /* renamed from: p1 */
    public static final int f253024p1;

    /* renamed from: q1 */
    public static final int f253025q1;

    /* renamed from: r1 */
    public static final int f253026r1;

    /* renamed from: s1 */
    public static final int f253027s1;

    /* renamed from: t1 */
    public static final int f253028t1;

    /* renamed from: u1 */
    public static final int f253029u1;

    /* renamed from: v1 */
    public static final int f253030v1;

    /* renamed from: w1 */
    public static final int f253031w1;

    /* renamed from: x0 */
    public static final int f253032x0;

    /* renamed from: x1 */
    public static final int f253033x1;

    /* renamed from: y0 */
    public static final int f253034y0;

    /* renamed from: y1 */
    public static final int f253035y1;

    /* renamed from: z1 */
    public static final int f253036z1;
    public long field_addtime;
    public String field_associateOpenIMRoomName;
    public long field_chatroomLocalVersion;
    public int field_chatroomNoticeNew;
    public int field_chatroomStatus;
    public int field_chatroomVersion;
    public int field_chatroomdataflag;
    public long field_chatroomfamilystatusmodifytime;
    public String field_chatroomname;
    public String field_chatroomnick;
    public String field_chatroomnotice;
    public String field_chatroomnoticeEditor;
    public long field_chatroomnoticePublishTime;
    public long field_compactFlag;
    public String field_displayname;
    public String field_handleByteVersion;
    public int field_isShowname;
    public f04 field_localChatRoomWatchMembers;
    public int field_memberCount;
    public String field_memberlist;
    public long field_modifytime;
    public int field_oldChatroomVersion;
    public int field_openIMRoomMigrateStatus;
    public byte[] field_roomInfoDetailResByte;
    public byte[] field_roomdata;
    public int field_roomflag;
    public String field_roomowner;
    public String field_saveByteVersion;
    public String field_selfDisplayName;
    public int field_spamStatus;
    public int field_style;
    public String field_xmlChatroomnotice;

    /* renamed from: d */
    public boolean f253038d = true;

    /* renamed from: e */
    public boolean f253039e = true;

    /* renamed from: f */
    public boolean f253040f = true;

    /* renamed from: g */
    public boolean f253041g = true;

    /* renamed from: h */
    public boolean f253042h = true;

    /* renamed from: i */
    public boolean f253043i = true;

    /* renamed from: m */
    public boolean f253044m = true;

    /* renamed from: n */
    public boolean f253045n = true;

    /* renamed from: o */
    public boolean f253046o = true;

    /* renamed from: p */
    public boolean f253047p = true;

    /* renamed from: q */
    public boolean f253048q = true;

    /* renamed from: r */
    public boolean f253049r = true;

    /* renamed from: s */
    public boolean f253050s = true;

    /* renamed from: t */
    public boolean f253051t = true;

    /* renamed from: u */
    public boolean f253052u = true;

    /* renamed from: v */
    public boolean f253053v = true;

    /* renamed from: w */
    public boolean f253054w = true;

    /* renamed from: x */
    public boolean f253055x = true;

    /* renamed from: y */
    public boolean f253056y = true;

    /* renamed from: z */
    public boolean f253057z = true;
    public boolean A = true;
    public boolean B = true;
    public boolean C = true;
    public boolean D = true;
    public boolean E = true;
    public boolean F = true;
    public boolean G = true;
    public boolean H = true;
    public boolean I = true;

    /* renamed from: J */
    public boolean f253037J = true;
    public boolean K = true;
    public boolean L = true;

    static {
        lt4.i0 i0Var = new lt4.i0("chatroom");
        M = i0Var;
        String tableName = i0Var.f300486a;
        N = new lt4.a("rowid", "long", tableName, "");
        P = new lt4.a("chatroomname", "string", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        Q = new lt4.a("memberlist", "string", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        R = new lt4.a("roomowner", "string", tableName, "");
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
        S = new lt4.a("chatroomStatus", "int", tableName, "");
        T = new lt4.a("memberCount", "int", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        U = new lt4.a("spamStatus", "int", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        V = new String[0];
        W = 724095294;
        X = -1147628818;
        Y = -1340449224;
        Z = 1715102285;
        f253023p0 = 724102678;
        f253032x0 = -172778809;
        f253034y0 = -1052523848;
        f253022l1 = -172848379;
        f253024p1 = -1131334062;
        f253025q1 = -206215295;
        f253026r1 = 109780401;
        f253027s1 = -656421047;
        f253028t1 = 1212341895;
        f253029u1 = 84020427;
        f253030v1 = -1936378686;
        f253031w1 = -1803420379;
        f253033x1 = -196405736;
        f253035y1 = -769424719;
        f253036z1 = 1090653365;
        A1 = -662634816;
        B1 = -684903931;
        C1 = 1358063253;
        D1 = 236333904;
        E1 = 1353249746;
        F1 = 1519633684;
        G1 = 1757978867;
        H1 = 960621416;
        I1 = 1190229646;
        J1 = -1191570434;
        K1 = -887611064;
        L1 = 293230747;
        M1 = -828349137;
        N1 = 108705909;
        O1 = initAutoDBInfo(v1.class);
        P1 = new ug0.l();
        Q1 = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[32];
        String[] strArr = new String[33];
        e0Var.f264827c = strArr;
        strArr[0] = "chatroomname";
        e0Var.f264828d.put("chatroomname", "TEXT default ''  PRIMARY KEY ");
        e0Var.f264826b = "chatroomname";
        e0Var.f264827c[1] = "addtime";
        e0Var.f264828d.put("addtime", "LONG");
        e0Var.f264827c[2] = "memberlist";
        e0Var.f264828d.put("memberlist", "TEXT");
        e0Var.f264827c[3] = "displayname";
        e0Var.f264828d.put("displayname", "TEXT");
        e0Var.f264827c[4] = "chatroomnick";
        e0Var.f264828d.put("chatroomnick", "TEXT");
        e0Var.f264827c[5] = "roomflag";
        e0Var.f264828d.put("roomflag", "INTEGER");
        e0Var.f264827c[6] = "roomowner";
        e0Var.f264828d.put("roomowner", "TEXT");
        e0Var.f264827c[7] = "roomdata";
        e0Var.f264828d.put("roomdata", "BLOB");
        e0Var.f264827c[8] = "isShowname";
        e0Var.f264828d.put("isShowname", "INTEGER");
        e0Var.f264827c[9] = "selfDisplayName";
        e0Var.f264828d.put("selfDisplayName", "TEXT");
        e0Var.f264827c[10] = "style";
        e0Var.f264828d.put("style", "INTEGER");
        e0Var.f264827c[11] = "chatroomdataflag";
        e0Var.f264828d.put("chatroomdataflag", "INTEGER");
        e0Var.f264827c[12] = "modifytime";
        e0Var.f264828d.put("modifytime", "LONG");
        e0Var.f264827c[13] = "chatroomnotice";
        e0Var.f264828d.put("chatroomnotice", "TEXT");
        e0Var.f264827c[14] = "xmlChatroomnotice";
        e0Var.f264828d.put("xmlChatroomnotice", "TEXT");
        e0Var.f264827c[15] = "chatroomVersion";
        e0Var.f264828d.put("chatroomVersion", "INTEGER");
        e0Var.f264827c[16] = "chatroomnoticeEditor";
        e0Var.f264828d.put("chatroomnoticeEditor", "TEXT");
        e0Var.f264827c[17] = "chatroomnoticePublishTime";
        e0Var.f264828d.put("chatroomnoticePublishTime", "LONG");
        e0Var.f264827c[18] = "chatroomNoticeNew";
        e0Var.f264828d.put("chatroomNoticeNew", "INTEGER");
        e0Var.f264827c[19] = "chatroomLocalVersion";
        e0Var.f264828d.put("chatroomLocalVersion", "LONG");
        e0Var.f264827c[20] = "chatroomStatus";
        e0Var.f264828d.put("chatroomStatus", "INTEGER default '0' ");
        e0Var.f264827c[21] = "memberCount";
        e0Var.f264828d.put("memberCount", "INTEGER default '-1' ");
        e0Var.f264827c[22] = "chatroomfamilystatusmodifytime";
        e0Var.f264828d.put("chatroomfamilystatusmodifytime", "LONG default '0' ");
        e0Var.f264827c[23] = "associateOpenIMRoomName";
        e0Var.f264828d.put("associateOpenIMRoomName", "TEXT");
        e0Var.f264827c[24] = "openIMRoomMigrateStatus";
        e0Var.f264828d.put("openIMRoomMigrateStatus", "INTEGER default '0' ");
        e0Var.f264827c[25] = "saveByteVersion";
        e0Var.f264828d.put("saveByteVersion", "TEXT");
        e0Var.f264827c[26] = "handleByteVersion";
        e0Var.f264828d.put("handleByteVersion", "TEXT");
        e0Var.f264827c[27] = "roomInfoDetailResByte";
        e0Var.f264828d.put("roomInfoDetailResByte", "BLOB");
        e0Var.f264827c[28] = "oldChatroomVersion";
        e0Var.f264828d.put("oldChatroomVersion", "INTEGER");
        e0Var.f264827c[29] = "localChatRoomWatchMembers";
        e0Var.f264828d.put("localChatRoomWatchMembers", "BLOB");
        e0Var.f264827c[30] = "spamStatus";
        e0Var.f264828d.put("spamStatus", "INTEGER default '0' ");
        e0Var.f264827c[31] = "compactFlag";
        e0Var.f264828d.put("compactFlag", "LONG default '0' ");
        e0Var.f264827c[32] = "rowid";
        e0Var.f264829e = " chatroomname TEXT default ''  PRIMARY KEY ,  addtime LONG,  memberlist TEXT,  displayname TEXT,  chatroomnick TEXT,  roomflag INTEGER,  roomowner TEXT,  roomdata BLOB,  isShowname INTEGER,  selfDisplayName TEXT,  style INTEGER,  chatroomdataflag INTEGER,  modifytime LONG,  chatroomnotice TEXT,  xmlChatroomnotice TEXT,  chatroomVersion INTEGER,  chatroomnoticeEditor TEXT,  chatroomnoticePublishTime LONG,  chatroomNoticeNew INTEGER,  chatroomLocalVersion LONG,  chatroomStatus INTEGER default '0' ,  memberCount INTEGER default '-1' ,  chatroomfamilystatusmodifytime LONG default '0' ,  associateOpenIMRoomName TEXT,  openIMRoomMigrateStatus INTEGER default '0' ,  saveByteVersion TEXT,  handleByteVersion TEXT,  roomInfoDetailResByte BLOB,  oldChatroomVersion INTEGER,  localChatRoomWatchMembers BLOB,  spamStatus INTEGER default '0' ,  compactFlag LONG default '0' ";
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
            if (W == iHashCode) {
                try {
                    this.field_chatroomname = cursor.getString(i16);
                    this.f253038d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChatRoomMember", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (X == iHashCode) {
                try {
                    this.field_addtime = cursor.getLong(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChatRoomMember", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Y == iHashCode) {
                try {
                    this.field_memberlist = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChatRoomMember", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Z == iHashCode) {
                try {
                    this.field_displayname = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChatRoomMember", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253023p0 == iHashCode) {
                try {
                    this.field_chatroomnick = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChatRoomMember", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253032x0 == iHashCode) {
                try {
                    this.field_roomflag = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChatRoomMember", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253034y0 == iHashCode) {
                try {
                    this.field_roomowner = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChatRoomMember", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253022l1 == iHashCode) {
                try {
                    this.field_roomdata = cursor.getBlob(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChatRoomMember", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253024p1 == iHashCode) {
                try {
                    this.field_isShowname = cursor.getInt(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChatRoomMember", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253025q1 == iHashCode) {
                try {
                    this.field_selfDisplayName = cursor.getString(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChatRoomMember", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253026r1 == iHashCode) {
                try {
                    this.field_style = cursor.getInt(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChatRoomMember", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253027s1 == iHashCode) {
                try {
                    this.field_chatroomdataflag = cursor.getInt(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChatRoomMember", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253028t1 == iHashCode) {
                try {
                    this.field_modifytime = cursor.getLong(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChatRoomMember", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253029u1 == iHashCode) {
                try {
                    this.field_chatroomnotice = cursor.getString(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChatRoomMember", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253030v1 == iHashCode) {
                try {
                    this.field_xmlChatroomnotice = cursor.getString(i16);
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChatRoomMember", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253031w1 == iHashCode) {
                try {
                    this.field_chatroomVersion = cursor.getInt(i16);
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChatRoomMember", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253033x1 == iHashCode) {
                try {
                    this.field_chatroomnoticeEditor = cursor.getString(i16);
                } catch (Throwable th22) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChatRoomMember", th22, "convertFrom %s", columnNames[i16]);
                    String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253035y1 == iHashCode) {
                try {
                    this.field_chatroomnoticePublishTime = cursor.getLong(i16);
                } catch (Throwable th23) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChatRoomMember", th23, "convertFrom %s", columnNames[i16]);
                    String str18 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253036z1 == iHashCode) {
                try {
                    this.field_chatroomNoticeNew = cursor.getInt(i16);
                } catch (Throwable th24) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChatRoomMember", th24, "convertFrom %s", columnNames[i16]);
                    String str19 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A1 == iHashCode) {
                try {
                    this.field_chatroomLocalVersion = cursor.getLong(i16);
                } catch (Throwable th25) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChatRoomMember", th25, "convertFrom %s", columnNames[i16]);
                    String str20 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B1 == iHashCode) {
                try {
                    this.field_chatroomStatus = cursor.getInt(i16);
                } catch (Throwable th26) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChatRoomMember", th26, "convertFrom %s", columnNames[i16]);
                    String str21 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C1 == iHashCode) {
                try {
                    this.field_memberCount = cursor.getInt(i16);
                } catch (Throwable th27) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChatRoomMember", th27, "convertFrom %s", columnNames[i16]);
                    String str22 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D1 == iHashCode) {
                try {
                    this.field_chatroomfamilystatusmodifytime = cursor.getLong(i16);
                } catch (Throwable th28) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChatRoomMember", th28, "convertFrom %s", columnNames[i16]);
                    String str23 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E1 == iHashCode) {
                try {
                    this.field_associateOpenIMRoomName = cursor.getString(i16);
                } catch (Throwable th29) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChatRoomMember", th29, "convertFrom %s", columnNames[i16]);
                    String str24 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F1 == iHashCode) {
                try {
                    this.field_openIMRoomMigrateStatus = cursor.getInt(i16);
                } catch (Throwable th30) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChatRoomMember", th30, "convertFrom %s", columnNames[i16]);
                    String str25 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G1 == iHashCode) {
                try {
                    this.field_saveByteVersion = cursor.getString(i16);
                } catch (Throwable th31) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChatRoomMember", th31, "convertFrom %s", columnNames[i16]);
                    String str26 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H1 == iHashCode) {
                try {
                    this.field_handleByteVersion = cursor.getString(i16);
                } catch (Throwable th32) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChatRoomMember", th32, "convertFrom %s", columnNames[i16]);
                    String str27 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I1 == iHashCode) {
                try {
                    this.field_roomInfoDetailResByte = cursor.getBlob(i16);
                } catch (Throwable th33) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChatRoomMember", th33, "convertFrom %s", columnNames[i16]);
                    String str28 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (J1 == iHashCode) {
                try {
                    this.field_oldChatroomVersion = cursor.getInt(i16);
                } catch (Throwable th34) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChatRoomMember", th34, "convertFrom %s", columnNames[i16]);
                    String str29 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K1 == iHashCode) {
                try {
                    byte[] blob = cursor.getBlob(i16);
                    if (blob != null && blob.length > 0) {
                        this.field_localChatRoomWatchMembers = (f04) new f04().parseFrom(blob);
                    }
                } catch (Throwable th35) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChatRoomMember", th35, "convertFrom %s", columnNames[i16]);
                    String str30 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (L1 == iHashCode) {
                try {
                    this.field_spamStatus = cursor.getInt(i16);
                } catch (Throwable th36) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChatRoomMember", th36, "convertFrom %s", columnNames[i16]);
                    String str31 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (M1 == iHashCode) {
                try {
                    this.field_compactFlag = cursor.getLong(i16);
                } catch (Throwable th37) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChatRoomMember", th37, "convertFrom %s", columnNames[i16]);
                    String str32 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (N1 == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.field_chatroomname == null) {
            this.field_chatroomname = "";
        }
        if (this.f253038d) {
            contentValues.put("chatroomname", this.field_chatroomname);
        }
        if (this.f253039e) {
            contentValues.put("addtime", Long.valueOf(this.field_addtime));
        }
        if (this.f253040f) {
            contentValues.put("memberlist", this.field_memberlist);
        }
        if (this.f253041g) {
            contentValues.put("displayname", this.field_displayname);
        }
        if (this.f253042h) {
            contentValues.put("chatroomnick", this.field_chatroomnick);
        }
        if (this.f253043i) {
            contentValues.put("roomflag", Integer.valueOf(this.field_roomflag));
        }
        if (this.f253044m) {
            contentValues.put("roomowner", this.field_roomowner);
        }
        if (this.f253045n) {
            contentValues.put("roomdata", this.field_roomdata);
        }
        if (this.f253046o) {
            contentValues.put("isShowname", Integer.valueOf(this.field_isShowname));
        }
        if (this.f253047p) {
            contentValues.put("selfDisplayName", this.field_selfDisplayName);
        }
        if (this.f253048q) {
            contentValues.put("style", Integer.valueOf(this.field_style));
        }
        if (this.f253049r) {
            contentValues.put("chatroomdataflag", Integer.valueOf(this.field_chatroomdataflag));
        }
        if (this.f253050s) {
            contentValues.put("modifytime", Long.valueOf(this.field_modifytime));
        }
        if (this.f253051t) {
            contentValues.put("chatroomnotice", this.field_chatroomnotice);
        }
        if (this.f253052u) {
            contentValues.put("xmlChatroomnotice", this.field_xmlChatroomnotice);
        }
        if (this.f253053v) {
            contentValues.put("chatroomVersion", Integer.valueOf(this.field_chatroomVersion));
        }
        if (this.f253054w) {
            contentValues.put("chatroomnoticeEditor", this.field_chatroomnoticeEditor);
        }
        if (this.f253055x) {
            contentValues.put("chatroomnoticePublishTime", Long.valueOf(this.field_chatroomnoticePublishTime));
        }
        if (this.f253056y) {
            contentValues.put("chatroomNoticeNew", Integer.valueOf(this.field_chatroomNoticeNew));
        }
        if (this.f253057z) {
            contentValues.put("chatroomLocalVersion", Long.valueOf(this.field_chatroomLocalVersion));
        }
        if (this.A) {
            contentValues.put("chatroomStatus", Integer.valueOf(this.field_chatroomStatus));
        }
        if (this.B) {
            contentValues.put("memberCount", Integer.valueOf(this.field_memberCount));
        }
        if (this.C) {
            contentValues.put("chatroomfamilystatusmodifytime", Long.valueOf(this.field_chatroomfamilystatusmodifytime));
        }
        if (this.D) {
            contentValues.put("associateOpenIMRoomName", this.field_associateOpenIMRoomName);
        }
        if (this.E) {
            contentValues.put("openIMRoomMigrateStatus", Integer.valueOf(this.field_openIMRoomMigrateStatus));
        }
        if (this.F) {
            contentValues.put("saveByteVersion", this.field_saveByteVersion);
        }
        if (this.G) {
            contentValues.put("handleByteVersion", this.field_handleByteVersion);
        }
        if (this.H) {
            contentValues.put("roomInfoDetailResByte", this.field_roomInfoDetailResByte);
        }
        if (this.I) {
            contentValues.put("oldChatroomVersion", Integer.valueOf(this.field_oldChatroomVersion));
        }
        if (this.f253037J) {
            f04 f04Var = this.field_localChatRoomWatchMembers;
            if (f04Var != null) {
                try {
                    contentValues.put("localChatRoomWatchMembers", f04Var.toByteArray());
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseChatRoomMember", e16.getMessage(), null);
                }
            } else {
                contentValues.put("localChatRoomWatchMembers", (byte[]) null);
            }
        }
        if (this.K) {
            contentValues.put("spamStatus", Integer.valueOf(this.field_spamStatus));
        }
        if (this.L) {
            contentValues.put("compactFlag", Long.valueOf(this.field_compactFlag));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseChatRoomMember", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS chatroom ( ");
        ht4.e0 e0Var = O1;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : V) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseChatRoomMember", "createTableSql %s", str2);
            i0Var.i("chatroom", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "chatroom", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseChatRoomMember", "updateTableSql %s", str3);
            i0Var.i("chatroom", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseChatRoomMember", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return O1;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return Q1;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_chatroomname;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return M;
    }

    @Override // ht4.f0
    public String getTableName() {
        return M.f300486a;
    }

    @Override // ht4.f0
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            oy0.f.b(jSONObject, "chatroomname", this.field_chatroomname);
            oy0.f.b(jSONObject, "addtime", Long.valueOf(this.field_addtime));
            oy0.f.b(jSONObject, "memberlist", this.field_memberlist);
            oy0.f.b(jSONObject, "displayname", this.field_displayname);
            oy0.f.b(jSONObject, "chatroomnick", this.field_chatroomnick);
            oy0.f.b(jSONObject, "roomflag", Integer.valueOf(this.field_roomflag));
            oy0.f.b(jSONObject, "roomowner", this.field_roomowner);
            oy0.f.b(jSONObject, "roomdata", this.field_roomdata);
            oy0.f.b(jSONObject, "isShowname", Integer.valueOf(this.field_isShowname));
            oy0.f.b(jSONObject, "selfDisplayName", this.field_selfDisplayName);
            oy0.f.b(jSONObject, "style", Integer.valueOf(this.field_style));
            oy0.f.b(jSONObject, "chatroomdataflag", Integer.valueOf(this.field_chatroomdataflag));
            oy0.f.b(jSONObject, "modifytime", Long.valueOf(this.field_modifytime));
            oy0.f.b(jSONObject, "chatroomnotice", this.field_chatroomnotice);
            oy0.f.b(jSONObject, "xmlChatroomnotice", this.field_xmlChatroomnotice);
            oy0.f.b(jSONObject, "chatroomVersion", Integer.valueOf(this.field_chatroomVersion));
            oy0.f.b(jSONObject, "chatroomnoticeEditor", this.field_chatroomnoticeEditor);
            oy0.f.b(jSONObject, "chatroomnoticePublishTime", Long.valueOf(this.field_chatroomnoticePublishTime));
            oy0.f.b(jSONObject, "chatroomNoticeNew", Integer.valueOf(this.field_chatroomNoticeNew));
            oy0.f.b(jSONObject, "chatroomLocalVersion", Long.valueOf(this.field_chatroomLocalVersion));
            oy0.f.b(jSONObject, "chatroomStatus", Integer.valueOf(this.field_chatroomStatus));
            oy0.f.b(jSONObject, "memberCount", Integer.valueOf(this.field_memberCount));
            oy0.f.b(jSONObject, "chatroomfamilystatusmodifytime", Long.valueOf(this.field_chatroomfamilystatusmodifytime));
            oy0.f.b(jSONObject, "associateOpenIMRoomName", this.field_associateOpenIMRoomName);
            oy0.f.b(jSONObject, "openIMRoomMigrateStatus", Integer.valueOf(this.field_openIMRoomMigrateStatus));
            oy0.f.b(jSONObject, "saveByteVersion", this.field_saveByteVersion);
            oy0.f.b(jSONObject, "handleByteVersion", this.field_handleByteVersion);
            oy0.f.b(jSONObject, "roomInfoDetailResByte", this.field_roomInfoDetailResByte);
            oy0.f.b(jSONObject, "oldChatroomVersion", Integer.valueOf(this.field_oldChatroomVersion));
            oy0.f.b(jSONObject, "localChatRoomWatchMembers", this.field_localChatRoomWatchMembers);
            oy0.f.b(jSONObject, "spamStatus", Integer.valueOf(this.field_spamStatus));
            oy0.f.b(jSONObject, "compactFlag", Long.valueOf(this.field_compactFlag));
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("chatroomname")) {
            this.field_chatroomname = contentValues.getAsString("chatroomname");
            if (z16) {
                this.f253038d = true;
            }
        }
        if (contentValues.containsKey("addtime")) {
            this.field_addtime = contentValues.getAsLong("addtime").longValue();
            if (z16) {
                this.f253039e = true;
            }
        }
        if (contentValues.containsKey("memberlist")) {
            this.field_memberlist = contentValues.getAsString("memberlist");
            if (z16) {
                this.f253040f = true;
            }
        }
        if (contentValues.containsKey("displayname")) {
            this.field_displayname = contentValues.getAsString("displayname");
            if (z16) {
                this.f253041g = true;
            }
        }
        if (contentValues.containsKey("chatroomnick")) {
            this.field_chatroomnick = contentValues.getAsString("chatroomnick");
            if (z16) {
                this.f253042h = true;
            }
        }
        if (contentValues.containsKey("roomflag")) {
            this.field_roomflag = contentValues.getAsInteger("roomflag").intValue();
            if (z16) {
                this.f253043i = true;
            }
        }
        if (contentValues.containsKey("roomowner")) {
            this.field_roomowner = contentValues.getAsString("roomowner");
            if (z16) {
                this.f253044m = true;
            }
        }
        if (contentValues.containsKey("roomdata")) {
            this.field_roomdata = contentValues.getAsByteArray("roomdata");
            if (z16) {
                this.f253045n = true;
            }
        }
        if (contentValues.containsKey("isShowname")) {
            this.field_isShowname = contentValues.getAsInteger("isShowname").intValue();
            if (z16) {
                this.f253046o = true;
            }
        }
        if (contentValues.containsKey("selfDisplayName")) {
            this.field_selfDisplayName = contentValues.getAsString("selfDisplayName");
            if (z16) {
                this.f253047p = true;
            }
        }
        if (contentValues.containsKey("style")) {
            this.field_style = contentValues.getAsInteger("style").intValue();
            if (z16) {
                this.f253048q = true;
            }
        }
        if (contentValues.containsKey("chatroomdataflag")) {
            this.field_chatroomdataflag = contentValues.getAsInteger("chatroomdataflag").intValue();
            if (z16) {
                this.f253049r = true;
            }
        }
        if (contentValues.containsKey("modifytime")) {
            this.field_modifytime = contentValues.getAsLong("modifytime").longValue();
            if (z16) {
                this.f253050s = true;
            }
        }
        if (contentValues.containsKey("chatroomnotice")) {
            this.field_chatroomnotice = contentValues.getAsString("chatroomnotice");
            if (z16) {
                this.f253051t = true;
            }
        }
        if (contentValues.containsKey("xmlChatroomnotice")) {
            this.field_xmlChatroomnotice = contentValues.getAsString("xmlChatroomnotice");
            if (z16) {
                this.f253052u = true;
            }
        }
        if (contentValues.containsKey("chatroomVersion")) {
            this.field_chatroomVersion = contentValues.getAsInteger("chatroomVersion").intValue();
            if (z16) {
                this.f253053v = true;
            }
        }
        if (contentValues.containsKey("chatroomnoticeEditor")) {
            this.field_chatroomnoticeEditor = contentValues.getAsString("chatroomnoticeEditor");
            if (z16) {
                this.f253054w = true;
            }
        }
        if (contentValues.containsKey("chatroomnoticePublishTime")) {
            this.field_chatroomnoticePublishTime = contentValues.getAsLong("chatroomnoticePublishTime").longValue();
            if (z16) {
                this.f253055x = true;
            }
        }
        if (contentValues.containsKey("chatroomNoticeNew")) {
            this.field_chatroomNoticeNew = contentValues.getAsInteger("chatroomNoticeNew").intValue();
            if (z16) {
                this.f253056y = true;
            }
        }
        if (contentValues.containsKey("chatroomLocalVersion")) {
            this.field_chatroomLocalVersion = contentValues.getAsLong("chatroomLocalVersion").longValue();
            if (z16) {
                this.f253057z = true;
            }
        }
        if (contentValues.containsKey("chatroomStatus")) {
            this.field_chatroomStatus = contentValues.getAsInteger("chatroomStatus").intValue();
            if (z16) {
                this.A = true;
            }
        }
        if (contentValues.containsKey("memberCount")) {
            this.field_memberCount = contentValues.getAsInteger("memberCount").intValue();
            if (z16) {
                this.B = true;
            }
        }
        if (contentValues.containsKey("chatroomfamilystatusmodifytime")) {
            this.field_chatroomfamilystatusmodifytime = contentValues.getAsLong("chatroomfamilystatusmodifytime").longValue();
            if (z16) {
                this.C = true;
            }
        }
        if (contentValues.containsKey("associateOpenIMRoomName")) {
            this.field_associateOpenIMRoomName = contentValues.getAsString("associateOpenIMRoomName");
            if (z16) {
                this.D = true;
            }
        }
        if (contentValues.containsKey("openIMRoomMigrateStatus")) {
            this.field_openIMRoomMigrateStatus = contentValues.getAsInteger("openIMRoomMigrateStatus").intValue();
            if (z16) {
                this.E = true;
            }
        }
        if (contentValues.containsKey("saveByteVersion")) {
            this.field_saveByteVersion = contentValues.getAsString("saveByteVersion");
            if (z16) {
                this.F = true;
            }
        }
        if (contentValues.containsKey("handleByteVersion")) {
            this.field_handleByteVersion = contentValues.getAsString("handleByteVersion");
            if (z16) {
                this.G = true;
            }
        }
        if (contentValues.containsKey("roomInfoDetailResByte")) {
            this.field_roomInfoDetailResByte = contentValues.getAsByteArray("roomInfoDetailResByte");
            if (z16) {
                this.H = true;
            }
        }
        if (contentValues.containsKey("oldChatroomVersion")) {
            this.field_oldChatroomVersion = contentValues.getAsInteger("oldChatroomVersion").intValue();
            if (z16) {
                this.I = true;
            }
        }
        if (contentValues.containsKey("localChatRoomWatchMembers")) {
            try {
                byte[] asByteArray = contentValues.getAsByteArray("localChatRoomWatchMembers");
                if (asByteArray != null && asByteArray.length > 0) {
                    this.field_localChatRoomWatchMembers = (f04) new f04().parseFrom(asByteArray);
                    if (z16) {
                        this.f253037J = true;
                    }
                }
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseChatRoomMember", e16.getMessage(), null);
            }
        }
        if (contentValues.containsKey("spamStatus")) {
            this.field_spamStatus = contentValues.getAsInteger("spamStatus").intValue();
            if (z16) {
                this.K = true;
            }
        }
        if (contentValues.containsKey("compactFlag")) {
            this.field_compactFlag = contentValues.getAsLong("compactFlag").longValue();
            if (z16) {
                this.L = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
