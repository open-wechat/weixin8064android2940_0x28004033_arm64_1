package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes13.dex */
public class p1 extends ht4.f0 {
    public static final lt4.i0 C;
    public static final String[] D;
    public static final int E;
    public static final int F;
    public static final int G;
    public static final int H;
    public static final int I;

    /* renamed from: J */
    public static final int f251656J;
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

    /* renamed from: l1 */
    public static final kt4.e f251657l1;

    /* renamed from: p0 */
    public static final int f251658p0;

    /* renamed from: x0 */
    public static final int f251659x0;

    /* renamed from: y0 */
    public static final ht4.e0 f251660y0;
    public String field_accept_buttons;
    public boolean field_all_unavailable;
    public byte[] field_buttonData;
    public String field_card_id;
    public String field_card_tp_id;
    public int field_card_type;
    public String field_consumed_box_id;
    public String field_description;
    public String field_jump_buttons;
    public int field_jump_type;
    public String field_logo_color;
    public String field_logo_url;
    public String field_msg_id;
    public int field_msg_type;
    public boolean field_need_pull_card_entrance;
    public byte[] field_operData;
    public int field_read_state;
    public int field_report_scene;
    public int field_time;
    public String field_title;
    public String field_unavailable_qr_code_list;
    public String field_url;

    /* renamed from: d */
    public boolean f251661d = true;

    /* renamed from: e */
    public boolean f251662e = true;

    /* renamed from: f */
    public boolean f251663f = true;

    /* renamed from: g */
    public boolean f251664g = true;

    /* renamed from: h */
    public boolean f251665h = true;

    /* renamed from: i */
    public boolean f251666i = true;

    /* renamed from: m */
    public boolean f251667m = true;

    /* renamed from: n */
    public boolean f251668n = true;

    /* renamed from: o */
    public boolean f251669o = true;

    /* renamed from: p */
    public boolean f251670p = true;

    /* renamed from: q */
    public boolean f251671q = true;

    /* renamed from: r */
    public boolean f251672r = true;

    /* renamed from: s */
    public boolean f251673s = true;

    /* renamed from: t */
    public boolean f251674t = true;

    /* renamed from: u */
    public boolean f251675u = true;

    /* renamed from: v */
    public boolean f251676v = true;

    /* renamed from: w */
    public boolean f251677w = true;

    /* renamed from: x */
    public boolean f251678x = true;

    /* renamed from: y */
    public boolean f251679y = true;

    /* renamed from: z */
    public boolean f251680z = true;
    public boolean A = true;
    public boolean B = true;

    static {
        lt4.i0 i0Var = new lt4.i0("CardMsgInfo");
        C = i0Var;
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
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        D = new String[0];
        E = -245025015;
        F = 110371416;
        G = -1724546052;
        H = 2027875547;
        I = 3560141;
        f251656J = 553933994;
        K = 993874895;
        L = -1065021799;
        M = -1283380936;
        N = 685162667;
        P = 116079;
        Q = 358064636;
        R = -501435624;
        S = 945560001;
        T = -157517656;
        U = 867734346;
        V = 299753542;
        W = -1204007824;
        X = -1143460913;
        Y = 1797885601;
        Z = -1472379214;
        f251658p0 = -456281900;
        f251659x0 = 108705909;
        f251660y0 = initAutoDBInfo(p1.class);
        f251657l1 = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[22];
        String[] strArr = new String[23];
        e0Var.f264827c = strArr;
        strArr[0] = "card_type";
        e0Var.f264828d.put("card_type", "INTEGER");
        e0Var.f264827c[1] = FFmpegMetadataRetriever.METADATA_KEY_TITLE;
        e0Var.f264828d.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "TEXT");
        e0Var.f264827c[2] = "description";
        e0Var.f264828d.put("description", "TEXT");
        e0Var.f264827c[3] = "logo_url";
        e0Var.f264828d.put("logo_url", "TEXT");
        e0Var.f264827c[4] = "time";
        e0Var.f264828d.put("time", "INTEGER");
        e0Var.f264827c[5] = "card_id";
        e0Var.f264828d.put("card_id", "TEXT");
        e0Var.f264827c[6] = "card_tp_id";
        e0Var.f264828d.put("card_tp_id", "TEXT");
        e0Var.f264827c[7] = "msg_id";
        e0Var.f264828d.put("msg_id", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "msg_id";
        e0Var.f264827c[8] = "msg_type";
        e0Var.f264828d.put("msg_type", "INTEGER");
        e0Var.f264827c[9] = "jump_type";
        e0Var.f264828d.put("jump_type", "INTEGER");
        e0Var.f264827c[10] = "url";
        e0Var.f264828d.put("url", "TEXT");
        e0Var.f264827c[11] = "buttonData";
        e0Var.f264828d.put("buttonData", "BLOB");
        e0Var.f264827c[12] = "operData";
        e0Var.f264828d.put("operData", "BLOB");
        e0Var.f264827c[13] = "report_scene";
        e0Var.f264828d.put("report_scene", "INTEGER");
        e0Var.f264827c[14] = "read_state";
        e0Var.f264828d.put("read_state", "INTEGER default '0' ");
        e0Var.f264827c[15] = "accept_buttons";
        e0Var.f264828d.put("accept_buttons", "TEXT");
        e0Var.f264827c[16] = "consumed_box_id";
        e0Var.f264828d.put("consumed_box_id", "TEXT");
        e0Var.f264827c[17] = "jump_buttons";
        e0Var.f264828d.put("jump_buttons", "TEXT");
        e0Var.f264827c[18] = "logo_color";
        e0Var.f264828d.put("logo_color", "TEXT");
        e0Var.f264827c[19] = "unavailable_qr_code_list";
        e0Var.f264828d.put("unavailable_qr_code_list", "TEXT");
        e0Var.f264827c[20] = "all_unavailable";
        e0Var.f264828d.put("all_unavailable", "INTEGER default 'false' ");
        e0Var.f264827c[21] = "need_pull_card_entrance";
        e0Var.f264828d.put("need_pull_card_entrance", "INTEGER default 'false' ");
        e0Var.f264827c[22] = "rowid";
        e0Var.f264829e = " card_type INTEGER,  title TEXT,  description TEXT,  logo_url TEXT,  time INTEGER,  card_id TEXT,  card_tp_id TEXT,  msg_id TEXT PRIMARY KEY ,  msg_type INTEGER,  jump_type INTEGER,  url TEXT,  buttonData BLOB,  operData BLOB,  report_scene INTEGER,  read_state INTEGER default '0' ,  accept_buttons TEXT,  consumed_box_id TEXT,  jump_buttons TEXT,  logo_color TEXT,  unavailable_qr_code_list TEXT,  all_unavailable INTEGER default 'false' ,  need_pull_card_entrance INTEGER default 'false' ";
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
            if (E == iHashCode) {
                try {
                    this.field_card_type = cursor.getInt(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCardMsgInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_title = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCardMsgInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    this.field_description = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCardMsgInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_logo_url = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCardMsgInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I == iHashCode) {
                try {
                    this.field_time = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCardMsgInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251656J == iHashCode) {
                try {
                    this.field_card_id = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCardMsgInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K == iHashCode) {
                try {
                    this.field_card_tp_id = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCardMsgInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else {
                boolean z16 = true;
                if (L == iHashCode) {
                    try {
                        this.field_msg_id = cursor.getString(i16);
                        this.f251668n = true;
                    } catch (Throwable th13) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCardMsgInfo", th13, "convertFrom %s", columnNames[i16]);
                        String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (M == iHashCode) {
                    try {
                        this.field_msg_type = cursor.getInt(i16);
                    } catch (Throwable th14) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCardMsgInfo", th14, "convertFrom %s", columnNames[i16]);
                        String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (N == iHashCode) {
                    try {
                        this.field_jump_type = cursor.getInt(i16);
                    } catch (Throwable th15) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCardMsgInfo", th15, "convertFrom %s", columnNames[i16]);
                        String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (P == iHashCode) {
                    try {
                        this.field_url = cursor.getString(i16);
                    } catch (Throwable th16) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCardMsgInfo", th16, "convertFrom %s", columnNames[i16]);
                        String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (Q == iHashCode) {
                    try {
                        this.field_buttonData = cursor.getBlob(i16);
                    } catch (Throwable th17) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCardMsgInfo", th17, "convertFrom %s", columnNames[i16]);
                        String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (R == iHashCode) {
                    try {
                        this.field_operData = cursor.getBlob(i16);
                    } catch (Throwable th18) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCardMsgInfo", th18, "convertFrom %s", columnNames[i16]);
                        String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (S == iHashCode) {
                    try {
                        this.field_report_scene = cursor.getInt(i16);
                    } catch (Throwable th19) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCardMsgInfo", th19, "convertFrom %s", columnNames[i16]);
                        String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (T == iHashCode) {
                    try {
                        this.field_read_state = cursor.getInt(i16);
                    } catch (Throwable th20) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCardMsgInfo", th20, "convertFrom %s", columnNames[i16]);
                        String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (U == iHashCode) {
                    try {
                        this.field_accept_buttons = cursor.getString(i16);
                    } catch (Throwable th21) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCardMsgInfo", th21, "convertFrom %s", columnNames[i16]);
                        String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (V == iHashCode) {
                    try {
                        this.field_consumed_box_id = cursor.getString(i16);
                    } catch (Throwable th22) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCardMsgInfo", th22, "convertFrom %s", columnNames[i16]);
                        String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (W == iHashCode) {
                    try {
                        this.field_jump_buttons = cursor.getString(i16);
                    } catch (Throwable th23) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCardMsgInfo", th23, "convertFrom %s", columnNames[i16]);
                        String str18 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (X == iHashCode) {
                    try {
                        this.field_logo_color = cursor.getString(i16);
                    } catch (Throwable th24) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCardMsgInfo", th24, "convertFrom %s", columnNames[i16]);
                        String str19 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (Y == iHashCode) {
                    try {
                        this.field_unavailable_qr_code_list = cursor.getString(i16);
                    } catch (Throwable th25) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCardMsgInfo", th25, "convertFrom %s", columnNames[i16]);
                        String str20 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (Z == iHashCode) {
                    try {
                        if (cursor.getInt(i16) == 0) {
                            z16 = false;
                        }
                        this.field_all_unavailable = z16;
                    } catch (Throwable th26) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCardMsgInfo", th26, "convertFrom %s", columnNames[i16]);
                        String str21 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (f251658p0 == iHashCode) {
                    try {
                        if (cursor.getInt(i16) == 0) {
                            z16 = false;
                        }
                        this.field_need_pull_card_entrance = z16;
                    } catch (Throwable th27) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCardMsgInfo", th27, "convertFrom %s", columnNames[i16]);
                        String str22 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (f251659x0 == iHashCode) {
                    this.systemRowid = cursor.getLong(i16);
                }
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f251661d) {
            contentValues.put("card_type", Integer.valueOf(this.field_card_type));
        }
        if (this.f251662e) {
            contentValues.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, this.field_title);
        }
        if (this.f251663f) {
            contentValues.put("description", this.field_description);
        }
        if (this.f251664g) {
            contentValues.put("logo_url", this.field_logo_url);
        }
        if (this.f251665h) {
            contentValues.put("time", Integer.valueOf(this.field_time));
        }
        if (this.f251666i) {
            contentValues.put("card_id", this.field_card_id);
        }
        if (this.f251667m) {
            contentValues.put("card_tp_id", this.field_card_tp_id);
        }
        if (this.f251668n) {
            contentValues.put("msg_id", this.field_msg_id);
        }
        if (this.f251669o) {
            contentValues.put("msg_type", Integer.valueOf(this.field_msg_type));
        }
        if (this.f251670p) {
            contentValues.put("jump_type", Integer.valueOf(this.field_jump_type));
        }
        if (this.f251671q) {
            contentValues.put("url", this.field_url);
        }
        if (this.f251672r) {
            contentValues.put("buttonData", this.field_buttonData);
        }
        if (this.f251673s) {
            contentValues.put("operData", this.field_operData);
        }
        if (this.f251674t) {
            contentValues.put("report_scene", Integer.valueOf(this.field_report_scene));
        }
        if (this.f251675u) {
            contentValues.put("read_state", Integer.valueOf(this.field_read_state));
        }
        if (this.f251676v) {
            contentValues.put("accept_buttons", this.field_accept_buttons);
        }
        if (this.f251677w) {
            contentValues.put("consumed_box_id", this.field_consumed_box_id);
        }
        if (this.f251678x) {
            contentValues.put("jump_buttons", this.field_jump_buttons);
        }
        if (this.f251679y) {
            contentValues.put("logo_color", this.field_logo_color);
        }
        if (this.f251680z) {
            contentValues.put("unavailable_qr_code_list", this.field_unavailable_qr_code_list);
        }
        if (this.A) {
            if (this.field_all_unavailable) {
                contentValues.put("all_unavailable", (Integer) 1);
            } else {
                contentValues.put("all_unavailable", (Integer) 0);
            }
        }
        if (this.B) {
            if (this.field_need_pull_card_entrance) {
                contentValues.put("need_pull_card_entrance", (Integer) 1);
            } else {
                contentValues.put("need_pull_card_entrance", (Integer) 0);
            }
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseCardMsgInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS CardMsgInfo ( ");
        ht4.e0 e0Var = f251660y0;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : D) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseCardMsgInfo", "createTableSql %s", str2);
            i0Var.i("CardMsgInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "CardMsgInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseCardMsgInfo", "updateTableSql %s", str3);
            i0Var.i("CardMsgInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseCardMsgInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f251660y0;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f251657l1;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_msg_id;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return C;
    }

    @Override // ht4.f0
    public String getTableName() {
        return C.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("card_type")) {
            this.field_card_type = contentValues.getAsInteger("card_type").intValue();
            if (z16) {
                this.f251661d = true;
            }
        }
        if (contentValues.containsKey(FFmpegMetadataRetriever.METADATA_KEY_TITLE)) {
            this.field_title = contentValues.getAsString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            if (z16) {
                this.f251662e = true;
            }
        }
        if (contentValues.containsKey("description")) {
            this.field_description = contentValues.getAsString("description");
            if (z16) {
                this.f251663f = true;
            }
        }
        if (contentValues.containsKey("logo_url")) {
            this.field_logo_url = contentValues.getAsString("logo_url");
            if (z16) {
                this.f251664g = true;
            }
        }
        if (contentValues.containsKey("time")) {
            this.field_time = contentValues.getAsInteger("time").intValue();
            if (z16) {
                this.f251665h = true;
            }
        }
        if (contentValues.containsKey("card_id")) {
            this.field_card_id = contentValues.getAsString("card_id");
            if (z16) {
                this.f251666i = true;
            }
        }
        if (contentValues.containsKey("card_tp_id")) {
            this.field_card_tp_id = contentValues.getAsString("card_tp_id");
            if (z16) {
                this.f251667m = true;
            }
        }
        if (contentValues.containsKey("msg_id")) {
            this.field_msg_id = contentValues.getAsString("msg_id");
            if (z16) {
                this.f251668n = true;
            }
        }
        if (contentValues.containsKey("msg_type")) {
            this.field_msg_type = contentValues.getAsInteger("msg_type").intValue();
            if (z16) {
                this.f251669o = true;
            }
        }
        if (contentValues.containsKey("jump_type")) {
            this.field_jump_type = contentValues.getAsInteger("jump_type").intValue();
            if (z16) {
                this.f251670p = true;
            }
        }
        if (contentValues.containsKey("url")) {
            this.field_url = contentValues.getAsString("url");
            if (z16) {
                this.f251671q = true;
            }
        }
        if (contentValues.containsKey("buttonData")) {
            this.field_buttonData = contentValues.getAsByteArray("buttonData");
            if (z16) {
                this.f251672r = true;
            }
        }
        if (contentValues.containsKey("operData")) {
            this.field_operData = contentValues.getAsByteArray("operData");
            if (z16) {
                this.f251673s = true;
            }
        }
        if (contentValues.containsKey("report_scene")) {
            this.field_report_scene = contentValues.getAsInteger("report_scene").intValue();
            if (z16) {
                this.f251674t = true;
            }
        }
        if (contentValues.containsKey("read_state")) {
            this.field_read_state = contentValues.getAsInteger("read_state").intValue();
            if (z16) {
                this.f251675u = true;
            }
        }
        if (contentValues.containsKey("accept_buttons")) {
            this.field_accept_buttons = contentValues.getAsString("accept_buttons");
            if (z16) {
                this.f251676v = true;
            }
        }
        if (contentValues.containsKey("consumed_box_id")) {
            this.field_consumed_box_id = contentValues.getAsString("consumed_box_id");
            if (z16) {
                this.f251677w = true;
            }
        }
        if (contentValues.containsKey("jump_buttons")) {
            this.field_jump_buttons = contentValues.getAsString("jump_buttons");
            if (z16) {
                this.f251678x = true;
            }
        }
        if (contentValues.containsKey("logo_color")) {
            this.field_logo_color = contentValues.getAsString("logo_color");
            if (z16) {
                this.f251679y = true;
            }
        }
        if (contentValues.containsKey("unavailable_qr_code_list")) {
            this.field_unavailable_qr_code_list = contentValues.getAsString("unavailable_qr_code_list");
            if (z16) {
                this.f251680z = true;
            }
        }
        if (contentValues.containsKey("all_unavailable")) {
            this.field_all_unavailable = contentValues.getAsInteger("all_unavailable").intValue() != 0;
            if (z16) {
                this.A = true;
            }
        }
        if (contentValues.containsKey("need_pull_card_entrance")) {
            this.field_need_pull_card_entrance = contentValues.getAsInteger("need_pull_card_entrance").intValue() != 0;
            if (z16) {
                this.B = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
