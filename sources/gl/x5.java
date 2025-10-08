package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.shadow.core.common.HostConstants;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class x5 extends ht4.f0 {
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
    public static final int f253565J;
    public static final int K;
    public static final int L;
    public static final int M;
    public static final int N;
    public static final int P;
    public static final ht4.e0 Q;
    public static final kt4.e R;

    /* renamed from: w */
    public static final lt4.i0 f253566w;

    /* renamed from: x */
    public static final String[] f253567x;

    /* renamed from: y */
    public static final int f253568y;

    /* renamed from: z */
    public static final int f253569z;
    public long field_createtime;
    public String field_creator;
    public String field_custominfo;
    public String field_manager;
    public int field_netSceneState;
    public int field_nreply;
    public String field_path;
    public String field_related_msgids;
    public String field_roomname;
    public String field_shareKey;
    public String field_shareName;
    public int field_state;
    public String field_title;
    public String field_todoid;
    public long field_updatetime;
    public String field_username;

    /* renamed from: d */
    public boolean f253570d = true;

    /* renamed from: e */
    public boolean f253571e = true;

    /* renamed from: f */
    public boolean f253572f = true;

    /* renamed from: g */
    public boolean f253573g = true;

    /* renamed from: h */
    public boolean f253574h = true;

    /* renamed from: i */
    public boolean f253575i = true;

    /* renamed from: m */
    public boolean f253576m = true;

    /* renamed from: n */
    public boolean f253577n = true;

    /* renamed from: o */
    public boolean f253578o = true;

    /* renamed from: p */
    public boolean f253579p = true;

    /* renamed from: q */
    public boolean f253580q = true;

    /* renamed from: r */
    public boolean f253581r = true;

    /* renamed from: s */
    public boolean f253582s = true;

    /* renamed from: t */
    public boolean f253583t = true;

    /* renamed from: u */
    public boolean f253584u = true;

    /* renamed from: v */
    public boolean f253585v = true;

    static {
        lt4.i0 i0Var = new lt4.i0("GroupTodo");
        f253566w = i0Var;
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
        f253567x = new String[0];
        f253568y = -868385823;
        f253569z = -172550682;
        A = -265713450;
        B = 3433509;
        C = 1370166729;
        D = -294977770;
        E = -1581068385;
        F = 110371416;
        G = 1028554796;
        H = 2118164011;
        I = 835260333;
        f253565J = -1037359300;
        K = 109757585;
        L = -282060574;
        M = -743778816;
        N = -1582221558;
        P = 108705909;
        Q = initAutoDBInfo(x5.class);
        R = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[16];
        String[] strArr = new String[17];
        e0Var.f264827c = strArr;
        strArr[0] = "todoid";
        e0Var.f264828d.put("todoid", "TEXT");
        e0Var.f264827c[1] = "roomname";
        e0Var.f264828d.put("roomname", "TEXT");
        e0Var.f264827c[2] = d4.COL_USERNAME;
        e0Var.f264828d.put(d4.COL_USERNAME, "TEXT");
        e0Var.f264827c[3] = ConstantsKinda.INTENT_LITEAPP_PATH;
        e0Var.f264828d.put(ConstantsKinda.INTENT_LITEAPP_PATH, "TEXT");
        e0Var.f264827c[4] = "createtime";
        e0Var.f264828d.put("createtime", "LONG");
        e0Var.f264827c[5] = "updatetime";
        e0Var.f264828d.put("updatetime", "LONG");
        e0Var.f264827c[6] = "custominfo";
        e0Var.f264828d.put("custominfo", "TEXT default '' ");
        e0Var.f264827c[7] = FFmpegMetadataRetriever.METADATA_KEY_TITLE;
        e0Var.f264828d.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "TEXT default '' ");
        e0Var.f264827c[8] = "creator";
        e0Var.f264828d.put("creator", "TEXT");
        e0Var.f264827c[9] = "related_msgids";
        e0Var.f264828d.put("related_msgids", "TEXT");
        e0Var.f264827c[10] = HostConstants.MANAGER_APPID;
        e0Var.f264828d.put(HostConstants.MANAGER_APPID, "TEXT");
        e0Var.f264827c[11] = "nreply";
        e0Var.f264828d.put("nreply", "INTEGER");
        e0Var.f264827c[12] = "state";
        e0Var.f264828d.put("state", "INTEGER");
        e0Var.f264827c[13] = "netSceneState";
        e0Var.f264828d.put("netSceneState", "INTEGER");
        e0Var.f264827c[14] = "shareKey";
        e0Var.f264828d.put("shareKey", "TEXT");
        e0Var.f264827c[15] = "shareName";
        e0Var.f264828d.put("shareName", "TEXT");
        e0Var.f264827c[16] = "rowid";
        e0Var.f264829e = " todoid TEXT,  roomname TEXT,  username TEXT,  path TEXT,  createtime LONG,  updatetime LONG,  custominfo TEXT default '' ,  title TEXT default '' ,  creator TEXT,  related_msgids TEXT,  manager TEXT,  nreply INTEGER,  state INTEGER,  netSceneState INTEGER,  shareKey TEXT,  shareName TEXT";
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
            if (f253568y == iHashCode) {
                try {
                    this.field_todoid = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGroupTodo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253569z == iHashCode) {
                try {
                    this.field_roomname = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGroupTodo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_username = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGroupTodo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_path = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGroupTodo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    this.field_createtime = cursor.getLong(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGroupTodo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_updatetime = cursor.getLong(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGroupTodo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    this.field_custominfo = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGroupTodo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_title = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGroupTodo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    this.field_creator = cursor.getString(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGroupTodo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_related_msgids = cursor.getString(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGroupTodo", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I == iHashCode) {
                try {
                    this.field_manager = cursor.getString(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGroupTodo", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253565J == iHashCode) {
                try {
                    this.field_nreply = cursor.getInt(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGroupTodo", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K == iHashCode) {
                try {
                    this.field_state = cursor.getInt(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGroupTodo", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (L == iHashCode) {
                try {
                    this.field_netSceneState = cursor.getInt(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGroupTodo", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (M == iHashCode) {
                try {
                    this.field_shareKey = cursor.getString(i16);
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGroupTodo", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (N == iHashCode) {
                try {
                    this.field_shareName = cursor.getString(i16);
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGroupTodo", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (P == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f253570d) {
            contentValues.put("todoid", this.field_todoid);
        }
        if (this.f253571e) {
            contentValues.put("roomname", this.field_roomname);
        }
        if (this.f253572f) {
            contentValues.put(d4.COL_USERNAME, this.field_username);
        }
        if (this.f253573g) {
            contentValues.put(ConstantsKinda.INTENT_LITEAPP_PATH, this.field_path);
        }
        if (this.f253574h) {
            contentValues.put("createtime", Long.valueOf(this.field_createtime));
        }
        if (this.f253575i) {
            contentValues.put("updatetime", Long.valueOf(this.field_updatetime));
        }
        if (this.field_custominfo == null) {
            this.field_custominfo = "";
        }
        if (this.f253576m) {
            contentValues.put("custominfo", this.field_custominfo);
        }
        if (this.field_title == null) {
            this.field_title = "";
        }
        if (this.f253577n) {
            contentValues.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, this.field_title);
        }
        if (this.f253578o) {
            contentValues.put("creator", this.field_creator);
        }
        if (this.f253579p) {
            contentValues.put("related_msgids", this.field_related_msgids);
        }
        if (this.f253580q) {
            contentValues.put(HostConstants.MANAGER_APPID, this.field_manager);
        }
        if (this.f253581r) {
            contentValues.put("nreply", Integer.valueOf(this.field_nreply));
        }
        if (this.f253582s) {
            contentValues.put("state", Integer.valueOf(this.field_state));
        }
        if (this.f253583t) {
            contentValues.put("netSceneState", Integer.valueOf(this.field_netSceneState));
        }
        if (this.f253584u) {
            contentValues.put("shareKey", this.field_shareKey);
        }
        if (this.f253585v) {
            contentValues.put("shareName", this.field_shareName);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseGroupTodo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS GroupTodo ( ");
        ht4.e0 e0Var = Q;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f253567x) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGroupTodo", "createTableSql %s", str2);
            i0Var.i("GroupTodo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "GroupTodo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGroupTodo", "updateTableSql %s", str3);
            i0Var.i("GroupTodo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGroupTodo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return Q;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return R;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f253566w;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f253566w.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("todoid")) {
            this.field_todoid = contentValues.getAsString("todoid");
            if (z16) {
                this.f253570d = true;
            }
        }
        if (contentValues.containsKey("roomname")) {
            this.field_roomname = contentValues.getAsString("roomname");
            if (z16) {
                this.f253571e = true;
            }
        }
        if (contentValues.containsKey(d4.COL_USERNAME)) {
            this.field_username = contentValues.getAsString(d4.COL_USERNAME);
            if (z16) {
                this.f253572f = true;
            }
        }
        if (contentValues.containsKey(ConstantsKinda.INTENT_LITEAPP_PATH)) {
            this.field_path = contentValues.getAsString(ConstantsKinda.INTENT_LITEAPP_PATH);
            if (z16) {
                this.f253573g = true;
            }
        }
        if (contentValues.containsKey("createtime")) {
            this.field_createtime = contentValues.getAsLong("createtime").longValue();
            if (z16) {
                this.f253574h = true;
            }
        }
        if (contentValues.containsKey("updatetime")) {
            this.field_updatetime = contentValues.getAsLong("updatetime").longValue();
            if (z16) {
                this.f253575i = true;
            }
        }
        if (contentValues.containsKey("custominfo")) {
            this.field_custominfo = contentValues.getAsString("custominfo");
            if (z16) {
                this.f253576m = true;
            }
        }
        if (contentValues.containsKey(FFmpegMetadataRetriever.METADATA_KEY_TITLE)) {
            this.field_title = contentValues.getAsString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            if (z16) {
                this.f253577n = true;
            }
        }
        if (contentValues.containsKey("creator")) {
            this.field_creator = contentValues.getAsString("creator");
            if (z16) {
                this.f253578o = true;
            }
        }
        if (contentValues.containsKey("related_msgids")) {
            this.field_related_msgids = contentValues.getAsString("related_msgids");
            if (z16) {
                this.f253579p = true;
            }
        }
        if (contentValues.containsKey(HostConstants.MANAGER_APPID)) {
            this.field_manager = contentValues.getAsString(HostConstants.MANAGER_APPID);
            if (z16) {
                this.f253580q = true;
            }
        }
        if (contentValues.containsKey("nreply")) {
            this.field_nreply = contentValues.getAsInteger("nreply").intValue();
            if (z16) {
                this.f253581r = true;
            }
        }
        if (contentValues.containsKey("state")) {
            this.field_state = contentValues.getAsInteger("state").intValue();
            if (z16) {
                this.f253582s = true;
            }
        }
        if (contentValues.containsKey("netSceneState")) {
            this.field_netSceneState = contentValues.getAsInteger("netSceneState").intValue();
            if (z16) {
                this.f253583t = true;
            }
        }
        if (contentValues.containsKey("shareKey")) {
            this.field_shareKey = contentValues.getAsString("shareKey");
            if (z16) {
                this.f253584u = true;
            }
        }
        if (contentValues.containsKey("shareName")) {
            this.field_shareName = contentValues.getAsString("shareName");
            if (z16) {
                this.f253585v = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
