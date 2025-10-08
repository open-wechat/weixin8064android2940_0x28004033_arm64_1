package g64;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gl.d4;
import ht4.e0;
import ht4.f0;
import ht4.l0;
import java.lang.reflect.Field;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import lt4.i0;

/* loaded from: classes9.dex */
public class c extends f0 {
    public static final i0 B;
    public static final String[] C;
    public static final int D;
    public static final int E;
    public static final int F;
    public static final int G;
    public static final int H;
    public static final int I;

    /* renamed from: J */
    public static final int f236305J;
    public static final int K;
    public static final int L;
    public static final int M;
    public static final int N;
    public static final int P;
    public static final int Q;
    public static final int R;
    public static final int S;
    public static final int T;
    public static final int U;
    public static final int V;
    public static final int W;
    public static final int X;
    public static final int Y;
    public static final int Z;

    /* renamed from: p0 */
    public static final e0 f236306p0;

    /* renamed from: x0 */
    public static final kt4.e f236307x0;
    public int field_actionPermission;
    public String field_content;
    public String field_digest;
    public String field_digestType;
    public String field_digestUser;
    public String field_editingMsg;
    public int field_isRedDot;
    public int field_isSend;
    public long field_lastMsgID;
    public long field_placedFlag;
    public int field_readStatus;
    public int field_scene;
    public int field_senderRoleType;
    public String field_senderUserName;
    public int field_senderUserNameVersion;
    public String field_sessionId;
    public int field_status;
    public String field_talker;
    public int field_type;
    public int field_unReadCount;
    public long field_updateTime;

    /* renamed from: d */
    public boolean f236308d = true;

    /* renamed from: e */
    public boolean f236309e = true;

    /* renamed from: f */
    public boolean f236310f = true;

    /* renamed from: g */
    public boolean f236311g = true;

    /* renamed from: h */
    public boolean f236312h = true;

    /* renamed from: i */
    public boolean f236313i = true;

    /* renamed from: m */
    public boolean f236314m = true;

    /* renamed from: n */
    public boolean f236315n = true;

    /* renamed from: o */
    public boolean f236316o = true;

    /* renamed from: p */
    public boolean f236317p = true;

    /* renamed from: q */
    public boolean f236318q = true;

    /* renamed from: r */
    public boolean f236319r = true;

    /* renamed from: s */
    public boolean f236320s = true;

    /* renamed from: t */
    public boolean f236321t = true;

    /* renamed from: u */
    public boolean f236322u = true;

    /* renamed from: v */
    public boolean f236323v = true;

    /* renamed from: w */
    public boolean f236324w = true;

    /* renamed from: x */
    public boolean f236325x = true;

    /* renamed from: y */
    public boolean f236326y = true;

    /* renamed from: z */
    public boolean f236327z = true;
    public boolean A = true;

    static {
        i0 i0Var = new i0("TextStatusConversation");
        B = i0Var;
        String tableName = i0Var.f300486a;
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        C = new String[]{"CREATE INDEX IF NOT EXISTS TextStatus_sessionId_index ON TextStatusConversation(sessionId)", "CREATE INDEX IF NOT EXISTS TextStatusConversation_talker_index ON TextStatusConversation(talker)", "CREATE INDEX IF NOT EXISTS TextStatusConversation_username_status ON TextStatusConversation(status)", "CREATE INDEX IF NOT EXISTS TextStatusConversation_updateTime_index ON TextStatusConversation(updateTime)", "CREATE INDEX IF NOT EXISTS TextStatusConversation_type_index ON TextStatusConversation(type)", "CREATE INDEX IF NOT EXISTS TextStatusConversation_scene_index ON TextStatusConversation(scene)", "CREATE INDEX IF NOT EXISTS TextStatusConversation_readStatus_index ON TextStatusConversation(readStatus)", "CREATE INDEX IF NOT EXISTS TextStatusConversation_senderUserName_index ON TextStatusConversation(senderUserName)", "CREATE INDEX IF NOT EXISTS TextStatusConversation_senderUserNameVersion_index ON TextStatusConversation(senderUserNameVersion)"};
        D = 607796817;
        E = -881080743;
        F = 932971136;
        G = -892481550;
        H = -295931082;
        I = -1331913276;
        f236305J = -1309115473;
        K = -1309139170;
        L = 1996652390;
        M = 951530617;
        N = -1180128302;
        P = -262711991;
        Q = -1731317047;
        R = 3575610;
        S = 211768485;
        T = 109254796;
        U = -500691672;
        V = 1667659339;
        W = 1667748389;
        X = -810638323;
        Y = -260886334;
        Z = 108705909;
        f236306p0 = initAutoDBInfo(c.class);
        f236307x0 = new kt4.e();
    }

    public static e0 initAutoDBInfo(Class cls) {
        e0 e0Var = new e0();
        e0Var.f264825a = new Field[21];
        String[] strArr = new String[22];
        e0Var.f264827c = strArr;
        strArr[0] = "sessionId";
        e0Var.f264828d.put("sessionId", "TEXT default ''  PRIMARY KEY ");
        e0Var.f264826b = "sessionId";
        e0Var.f264827c[1] = "talker";
        e0Var.f264828d.put("talker", "TEXT default '' ");
        e0Var.f264827c[2] = "unReadCount";
        e0Var.f264828d.put("unReadCount", "INTEGER default '0' ");
        e0Var.f264827c[3] = "status";
        e0Var.f264828d.put("status", "INTEGER default '0' ");
        e0Var.f264827c[4] = d4.COL_UPDATETIME;
        e0Var.f264828d.put(d4.COL_UPDATETIME, "LONG default '0' ");
        e0Var.f264827c[5] = "digest";
        e0Var.f264828d.put("digest", "TEXT default '' ");
        e0Var.f264827c[6] = "digestUser";
        e0Var.f264828d.put("digestUser", "TEXT default '' ");
        e0Var.f264827c[7] = "digestType";
        e0Var.f264828d.put("digestType", "TEXT default '' ");
        e0Var.f264827c[8] = "lastMsgID";
        e0Var.f264828d.put("lastMsgID", "LONG");
        e0Var.f264827c[9] = "content";
        e0Var.f264828d.put("content", "TEXT");
        e0Var.f264827c[10] = "isSend";
        e0Var.f264828d.put("isSend", "INTEGER");
        e0Var.f264827c[11] = "placedFlag";
        e0Var.f264828d.put("placedFlag", "LONG default '0' ");
        e0Var.f264827c[12] = "editingMsg";
        e0Var.f264828d.put("editingMsg", "TEXT");
        e0Var.f264827c[13] = "type";
        e0Var.f264828d.put("type", "INTEGER");
        e0Var.f264827c[14] = "actionPermission";
        e0Var.f264828d.put("actionPermission", "INTEGER");
        e0Var.f264827c[15] = TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE;
        e0Var.f264828d.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "INTEGER");
        e0Var.f264827c[16] = "readStatus";
        e0Var.f264828d.put("readStatus", "INTEGER");
        e0Var.f264827c[17] = "senderUserName";
        e0Var.f264828d.put("senderUserName", "TEXT default '' ");
        e0Var.f264827c[18] = "senderRoleType";
        e0Var.f264828d.put("senderRoleType", "INTEGER default '0' ");
        e0Var.f264827c[19] = "senderUserNameVersion";
        e0Var.f264828d.put("senderUserNameVersion", "INTEGER default '0' ");
        e0Var.f264827c[20] = "isRedDot";
        e0Var.f264828d.put("isRedDot", "INTEGER default '0' ");
        e0Var.f264827c[21] = "rowid";
        e0Var.f264829e = " sessionId TEXT default ''  PRIMARY KEY ,  talker TEXT default '' ,  unReadCount INTEGER default '0' ,  status INTEGER default '0' ,  updateTime LONG default '0' ,  digest TEXT default '' ,  digestUser TEXT default '' ,  digestType TEXT default '' ,  lastMsgID LONG,  content TEXT,  isSend INTEGER,  placedFlag LONG default '0' ,  editingMsg TEXT,  type INTEGER,  actionPermission INTEGER,  scene INTEGER,  readStatus INTEGER,  senderUserName TEXT default '' ,  senderRoleType INTEGER default '0' ,  senderUserNameVersion INTEGER default '0' ,  isRedDot INTEGER default '0' ";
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
            if (D == iHashCode) {
                try {
                    this.field_sessionId = cursor.getString(i16);
                    this.f236308d = true;
                } catch (Throwable th6) {
                    m2.n("MicroMsg.SDK.BaseTextStatusConversation", th6, "convertFrom %s", columnNames[i16]);
                    String str = z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    this.field_talker = cursor.getString(i16);
                } catch (Throwable th7) {
                    m2.n("MicroMsg.SDK.BaseTextStatusConversation", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_unReadCount = cursor.getInt(i16);
                } catch (Throwable th8) {
                    m2.n("MicroMsg.SDK.BaseTextStatusConversation", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    this.field_status = cursor.getInt(i16);
                } catch (Throwable th9) {
                    m2.n("MicroMsg.SDK.BaseTextStatusConversation", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_updateTime = cursor.getLong(i16);
                } catch (Throwable th10) {
                    m2.n("MicroMsg.SDK.BaseTextStatusConversation", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = z.f182616a;
                }
            } else if (I == iHashCode) {
                try {
                    this.field_digest = cursor.getString(i16);
                } catch (Throwable th11) {
                    m2.n("MicroMsg.SDK.BaseTextStatusConversation", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = z.f182616a;
                }
            } else if (f236305J == iHashCode) {
                try {
                    this.field_digestUser = cursor.getString(i16);
                } catch (Throwable th12) {
                    m2.n("MicroMsg.SDK.BaseTextStatusConversation", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = z.f182616a;
                }
            } else if (K == iHashCode) {
                try {
                    this.field_digestType = cursor.getString(i16);
                } catch (Throwable th13) {
                    m2.n("MicroMsg.SDK.BaseTextStatusConversation", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = z.f182616a;
                }
            } else if (L == iHashCode) {
                try {
                    this.field_lastMsgID = cursor.getLong(i16);
                } catch (Throwable th14) {
                    m2.n("MicroMsg.SDK.BaseTextStatusConversation", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = z.f182616a;
                }
            } else if (M == iHashCode) {
                try {
                    this.field_content = cursor.getString(i16);
                } catch (Throwable th15) {
                    m2.n("MicroMsg.SDK.BaseTextStatusConversation", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = z.f182616a;
                }
            } else if (N == iHashCode) {
                try {
                    this.field_isSend = cursor.getInt(i16);
                } catch (Throwable th16) {
                    m2.n("MicroMsg.SDK.BaseTextStatusConversation", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = z.f182616a;
                }
            } else if (P == iHashCode) {
                try {
                    this.field_placedFlag = cursor.getLong(i16);
                } catch (Throwable th17) {
                    m2.n("MicroMsg.SDK.BaseTextStatusConversation", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = z.f182616a;
                }
            } else if (Q == iHashCode) {
                try {
                    this.field_editingMsg = cursor.getString(i16);
                } catch (Throwable th18) {
                    m2.n("MicroMsg.SDK.BaseTextStatusConversation", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = z.f182616a;
                }
            } else if (R == iHashCode) {
                try {
                    this.field_type = cursor.getInt(i16);
                } catch (Throwable th19) {
                    m2.n("MicroMsg.SDK.BaseTextStatusConversation", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = z.f182616a;
                }
            } else if (S == iHashCode) {
                try {
                    this.field_actionPermission = cursor.getInt(i16);
                } catch (Throwable th20) {
                    m2.n("MicroMsg.SDK.BaseTextStatusConversation", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = z.f182616a;
                }
            } else if (T == iHashCode) {
                try {
                    this.field_scene = cursor.getInt(i16);
                } catch (Throwable th21) {
                    m2.n("MicroMsg.SDK.BaseTextStatusConversation", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = z.f182616a;
                }
            } else if (U == iHashCode) {
                try {
                    this.field_readStatus = cursor.getInt(i16);
                } catch (Throwable th22) {
                    m2.n("MicroMsg.SDK.BaseTextStatusConversation", th22, "convertFrom %s", columnNames[i16]);
                    String str17 = z.f182616a;
                }
            } else if (V == iHashCode) {
                try {
                    this.field_senderUserName = cursor.getString(i16);
                } catch (Throwable th23) {
                    m2.n("MicroMsg.SDK.BaseTextStatusConversation", th23, "convertFrom %s", columnNames[i16]);
                    String str18 = z.f182616a;
                }
            } else if (W == iHashCode) {
                try {
                    this.field_senderRoleType = cursor.getInt(i16);
                } catch (Throwable th24) {
                    m2.n("MicroMsg.SDK.BaseTextStatusConversation", th24, "convertFrom %s", columnNames[i16]);
                    String str19 = z.f182616a;
                }
            } else if (X == iHashCode) {
                try {
                    this.field_senderUserNameVersion = cursor.getInt(i16);
                } catch (Throwable th25) {
                    m2.n("MicroMsg.SDK.BaseTextStatusConversation", th25, "convertFrom %s", columnNames[i16]);
                    String str20 = z.f182616a;
                }
            } else if (Y == iHashCode) {
                try {
                    this.field_isRedDot = cursor.getInt(i16);
                } catch (Throwable th26) {
                    m2.n("MicroMsg.SDK.BaseTextStatusConversation", th26, "convertFrom %s", columnNames[i16]);
                    String str21 = z.f182616a;
                }
            } else if (Z == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.field_sessionId == null) {
            this.field_sessionId = "";
        }
        if (this.f236308d) {
            contentValues.put("sessionId", this.field_sessionId);
        }
        if (this.field_talker == null) {
            this.field_talker = "";
        }
        if (this.f236309e) {
            contentValues.put("talker", this.field_talker);
        }
        if (this.f236310f) {
            contentValues.put("unReadCount", Integer.valueOf(this.field_unReadCount));
        }
        if (this.f236311g) {
            contentValues.put("status", Integer.valueOf(this.field_status));
        }
        if (this.f236312h) {
            contentValues.put(d4.COL_UPDATETIME, Long.valueOf(this.field_updateTime));
        }
        if (this.field_digest == null) {
            this.field_digest = "";
        }
        if (this.f236313i) {
            contentValues.put("digest", this.field_digest);
        }
        if (this.field_digestUser == null) {
            this.field_digestUser = "";
        }
        if (this.f236314m) {
            contentValues.put("digestUser", this.field_digestUser);
        }
        if (this.field_digestType == null) {
            this.field_digestType = "";
        }
        if (this.f236315n) {
            contentValues.put("digestType", this.field_digestType);
        }
        if (this.f236316o) {
            contentValues.put("lastMsgID", Long.valueOf(this.field_lastMsgID));
        }
        if (this.f236317p) {
            contentValues.put("content", this.field_content);
        }
        if (this.f236318q) {
            contentValues.put("isSend", Integer.valueOf(this.field_isSend));
        }
        if (this.f236319r) {
            contentValues.put("placedFlag", Long.valueOf(this.field_placedFlag));
        }
        if (this.f236320s) {
            contentValues.put("editingMsg", this.field_editingMsg);
        }
        if (this.f236321t) {
            contentValues.put("type", Integer.valueOf(this.field_type));
        }
        if (this.f236322u) {
            contentValues.put("actionPermission", Integer.valueOf(this.field_actionPermission));
        }
        if (this.f236323v) {
            contentValues.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, Integer.valueOf(this.field_scene));
        }
        if (this.f236324w) {
            contentValues.put("readStatus", Integer.valueOf(this.field_readStatus));
        }
        if (this.field_senderUserName == null) {
            this.field_senderUserName = "";
        }
        if (this.f236325x) {
            contentValues.put("senderUserName", this.field_senderUserName);
        }
        if (this.f236326y) {
            contentValues.put("senderRoleType", Integer.valueOf(this.field_senderRoleType));
        }
        if (this.f236327z) {
            contentValues.put("senderUserNameVersion", Integer.valueOf(this.field_senderUserNameVersion));
        }
        if (this.A) {
            contentValues.put("isRedDot", Integer.valueOf(this.field_isRedDot));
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
            m2.e("MicroMsg.SDK.BaseTextStatusConversation", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS TextStatusConversation ( ");
        e0 e0Var = f236306p0;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : C) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            m2.j("MicroMsg.SDK.BaseTextStatusConversation", "createTableSql %s", str2);
            i0Var.i("TextStatusConversation", str2);
        }
        for (String str3 : l0.getUpdateSQLs(e0Var, "TextStatusConversation", i0Var)) {
            m2.j("MicroMsg.SDK.BaseTextStatusConversation", "updateTableSql %s", str3);
            i0Var.i("TextStatusConversation", str3);
        }
        m2.j("MicroMsg.SDK.BaseTextStatusConversation", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public e0 getDBInfo() {
        return f236306p0;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f236307x0;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_sessionId;
    }

    @Override // ht4.f0
    public i0 getTable() {
        return B;
    }

    @Override // ht4.f0
    public String getTableName() {
        return B.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("sessionId")) {
            this.field_sessionId = contentValues.getAsString("sessionId");
            if (z16) {
                this.f236308d = true;
            }
        }
        if (contentValues.containsKey("talker")) {
            this.field_talker = contentValues.getAsString("talker");
            if (z16) {
                this.f236309e = true;
            }
        }
        if (contentValues.containsKey("unReadCount")) {
            this.field_unReadCount = contentValues.getAsInteger("unReadCount").intValue();
            if (z16) {
                this.f236310f = true;
            }
        }
        if (contentValues.containsKey("status")) {
            this.field_status = contentValues.getAsInteger("status").intValue();
            if (z16) {
                this.f236311g = true;
            }
        }
        if (contentValues.containsKey(d4.COL_UPDATETIME)) {
            this.field_updateTime = contentValues.getAsLong(d4.COL_UPDATETIME).longValue();
            if (z16) {
                this.f236312h = true;
            }
        }
        if (contentValues.containsKey("digest")) {
            this.field_digest = contentValues.getAsString("digest");
            if (z16) {
                this.f236313i = true;
            }
        }
        if (contentValues.containsKey("digestUser")) {
            this.field_digestUser = contentValues.getAsString("digestUser");
            if (z16) {
                this.f236314m = true;
            }
        }
        if (contentValues.containsKey("digestType")) {
            this.field_digestType = contentValues.getAsString("digestType");
            if (z16) {
                this.f236315n = true;
            }
        }
        if (contentValues.containsKey("lastMsgID")) {
            this.field_lastMsgID = contentValues.getAsLong("lastMsgID").longValue();
            if (z16) {
                this.f236316o = true;
            }
        }
        if (contentValues.containsKey("content")) {
            this.field_content = contentValues.getAsString("content");
            if (z16) {
                this.f236317p = true;
            }
        }
        if (contentValues.containsKey("isSend")) {
            this.field_isSend = contentValues.getAsInteger("isSend").intValue();
            if (z16) {
                this.f236318q = true;
            }
        }
        if (contentValues.containsKey("placedFlag")) {
            this.field_placedFlag = contentValues.getAsLong("placedFlag").longValue();
            if (z16) {
                this.f236319r = true;
            }
        }
        if (contentValues.containsKey("editingMsg")) {
            this.field_editingMsg = contentValues.getAsString("editingMsg");
            if (z16) {
                this.f236320s = true;
            }
        }
        if (contentValues.containsKey("type")) {
            this.field_type = contentValues.getAsInteger("type").intValue();
            if (z16) {
                this.f236321t = true;
            }
        }
        if (contentValues.containsKey("actionPermission")) {
            this.field_actionPermission = contentValues.getAsInteger("actionPermission").intValue();
            if (z16) {
                this.f236322u = true;
            }
        }
        if (contentValues.containsKey(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE)) {
            this.field_scene = contentValues.getAsInteger(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE).intValue();
            if (z16) {
                this.f236323v = true;
            }
        }
        if (contentValues.containsKey("readStatus")) {
            this.field_readStatus = contentValues.getAsInteger("readStatus").intValue();
            if (z16) {
                this.f236324w = true;
            }
        }
        if (contentValues.containsKey("senderUserName")) {
            this.field_senderUserName = contentValues.getAsString("senderUserName");
            if (z16) {
                this.f236325x = true;
            }
        }
        if (contentValues.containsKey("senderRoleType")) {
            this.field_senderRoleType = contentValues.getAsInteger("senderRoleType").intValue();
            if (z16) {
                this.f236326y = true;
            }
        }
        if (contentValues.containsKey("senderUserNameVersion")) {
            this.field_senderUserNameVersion = contentValues.getAsInteger("senderUserNameVersion").intValue();
            if (z16) {
                this.f236327z = true;
            }
        }
        if (contentValues.containsKey("isRedDot")) {
            this.field_isRedDot = contentValues.getAsInteger("isRedDot").intValue();
            if (z16) {
                this.A = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
