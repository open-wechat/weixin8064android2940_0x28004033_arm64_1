package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.lang.reflect.Field;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class x9 extends ht4.f0 {
    public static final int A;
    public static final int B;
    public static final int C;
    public static final int D;
    public static final int E;
    public static final ht4.e0 F;
    public static final kt4.e G;

    /* renamed from: r, reason: collision with root package name */
    public static final lt4.i0 f253622r;

    /* renamed from: s, reason: collision with root package name */
    public static final String[] f253623s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f253624t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f253625u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f253626v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f253627w;

    /* renamed from: x, reason: collision with root package name */
    public static final int f253628x;

    /* renamed from: y, reason: collision with root package name */
    public static final int f253629y;

    /* renamed from: z, reason: collision with root package name */
    public static final int f253630z;
    public String field_content;
    public long field_createtime;
    public String field_imgpath;
    public int field_isSend;
    public String field_sayhicontent;
    public String field_sayhiuser;
    public int field_scene;
    public int field_status;
    public long field_svrid;
    public String field_talker;
    public int field_type;

    /* renamed from: d, reason: collision with root package name */
    public boolean f253631d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f253632e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f253633f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f253634g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f253635h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f253636i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f253637m = true;

    /* renamed from: n, reason: collision with root package name */
    public boolean f253638n = true;

    /* renamed from: o, reason: collision with root package name */
    public boolean f253639o = true;

    /* renamed from: p, reason: collision with root package name */
    public boolean f253640p = true;

    /* renamed from: q, reason: collision with root package name */
    public boolean f253641q = true;

    static {
        lt4.i0 i0Var = new lt4.i0("ShakeVerifyMessage");
        f253622r = i0Var;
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
        f253623s = new String[0];
        f253624t = 109833162;
        f253625u = -892481550;
        f253626v = 3575610;
        f253627w = 109254796;
        f253628x = 1370166729;
        f253629y = -881080743;
        f253630z = 951530617;
        A = -1353158665;
        B = 1712009421;
        C = 1917739624;
        D = -1180128302;
        E = 108705909;
        F = initAutoDBInfo(x9.class);
        G = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[11];
        String[] strArr = new String[12];
        e0Var.f264827c = strArr;
        strArr[0] = "svrid";
        e0Var.f264828d.put("svrid", "LONG default '0'  PRIMARY KEY ");
        e0Var.f264826b = "svrid";
        e0Var.f264827c[1] = "status";
        e0Var.f264828d.put("status", "INTEGER");
        e0Var.f264827c[2] = "type";
        e0Var.f264828d.put("type", "INTEGER");
        e0Var.f264827c[3] = TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE;
        e0Var.f264828d.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "INTEGER");
        e0Var.f264827c[4] = "createtime";
        e0Var.f264828d.put("createtime", "LONG");
        e0Var.f264827c[5] = "talker";
        e0Var.f264828d.put("talker", "TEXT");
        e0Var.f264827c[6] = "content";
        e0Var.f264828d.put("content", "TEXT");
        e0Var.f264827c[7] = "sayhiuser";
        e0Var.f264828d.put("sayhiuser", "TEXT");
        e0Var.f264827c[8] = "sayhicontent";
        e0Var.f264828d.put("sayhicontent", "TEXT");
        e0Var.f264827c[9] = "imgpath";
        e0Var.f264828d.put("imgpath", "TEXT");
        e0Var.f264827c[10] = "isSend";
        e0Var.f264828d.put("isSend", "INTEGER");
        e0Var.f264827c[11] = "rowid";
        e0Var.f264829e = " svrid LONG default '0'  PRIMARY KEY ,  status INTEGER,  type INTEGER,  scene INTEGER,  createtime LONG,  talker TEXT,  content TEXT,  sayhiuser TEXT,  sayhicontent TEXT,  imgpath TEXT,  isSend INTEGER";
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
            if (f253624t == iHashCode) {
                try {
                    this.field_svrid = cursor.getLong(i16);
                    this.f253631d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShakeVerifyMessage", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253625u == iHashCode) {
                try {
                    this.field_status = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShakeVerifyMessage", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253626v == iHashCode) {
                try {
                    this.field_type = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShakeVerifyMessage", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253627w == iHashCode) {
                try {
                    this.field_scene = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShakeVerifyMessage", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253628x == iHashCode) {
                try {
                    this.field_createtime = cursor.getLong(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShakeVerifyMessage", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253629y == iHashCode) {
                try {
                    this.field_talker = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShakeVerifyMessage", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253630z == iHashCode) {
                try {
                    this.field_content = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShakeVerifyMessage", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_sayhiuser = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShakeVerifyMessage", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_sayhicontent = cursor.getString(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShakeVerifyMessage", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    this.field_imgpath = cursor.getString(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShakeVerifyMessage", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_isSend = cursor.getInt(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseShakeVerifyMessage", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f253631d) {
            contentValues.put("svrid", Long.valueOf(this.field_svrid));
        }
        if (this.f253632e) {
            contentValues.put("status", Integer.valueOf(this.field_status));
        }
        if (this.f253633f) {
            contentValues.put("type", Integer.valueOf(this.field_type));
        }
        if (this.f253634g) {
            contentValues.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, Integer.valueOf(this.field_scene));
        }
        if (this.f253635h) {
            contentValues.put("createtime", Long.valueOf(this.field_createtime));
        }
        if (this.f253636i) {
            contentValues.put("talker", this.field_talker);
        }
        if (this.f253637m) {
            contentValues.put("content", this.field_content);
        }
        if (this.f253638n) {
            contentValues.put("sayhiuser", this.field_sayhiuser);
        }
        if (this.f253639o) {
            contentValues.put("sayhicontent", this.field_sayhicontent);
        }
        if (this.f253640p) {
            contentValues.put("imgpath", this.field_imgpath);
        }
        if (this.f253641q) {
            contentValues.put("isSend", Integer.valueOf(this.field_isSend));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseShakeVerifyMessage", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS ShakeVerifyMessage ( ");
        ht4.e0 e0Var = F;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f253623s) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseShakeVerifyMessage", "createTableSql %s", str2);
            i0Var.i("ShakeVerifyMessage", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "ShakeVerifyMessage", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseShakeVerifyMessage", "updateTableSql %s", str3);
            i0Var.i("ShakeVerifyMessage", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseShakeVerifyMessage", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return F;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return G;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.field_svrid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f253622r;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f253622r.f300486a;
    }

    @Override // ht4.f0
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            oy0.f.b(jSONObject, "svrid", Long.valueOf(this.field_svrid));
            oy0.f.b(jSONObject, "status", Integer.valueOf(this.field_status));
            oy0.f.b(jSONObject, "type", Integer.valueOf(this.field_type));
            oy0.f.b(jSONObject, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, Integer.valueOf(this.field_scene));
            oy0.f.b(jSONObject, "createtime", Long.valueOf(this.field_createtime));
            oy0.f.b(jSONObject, "talker", this.field_talker);
            oy0.f.b(jSONObject, "content", this.field_content);
            oy0.f.b(jSONObject, "sayhiuser", this.field_sayhiuser);
            oy0.f.b(jSONObject, "sayhicontent", this.field_sayhicontent);
            oy0.f.b(jSONObject, "imgpath", this.field_imgpath);
            oy0.f.b(jSONObject, "isSend", Integer.valueOf(this.field_isSend));
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("svrid")) {
            this.field_svrid = contentValues.getAsLong("svrid").longValue();
            if (z16) {
                this.f253631d = true;
            }
        }
        if (contentValues.containsKey("status")) {
            this.field_status = contentValues.getAsInteger("status").intValue();
            if (z16) {
                this.f253632e = true;
            }
        }
        if (contentValues.containsKey("type")) {
            this.field_type = contentValues.getAsInteger("type").intValue();
            if (z16) {
                this.f253633f = true;
            }
        }
        if (contentValues.containsKey(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE)) {
            this.field_scene = contentValues.getAsInteger(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE).intValue();
            if (z16) {
                this.f253634g = true;
            }
        }
        if (contentValues.containsKey("createtime")) {
            this.field_createtime = contentValues.getAsLong("createtime").longValue();
            if (z16) {
                this.f253635h = true;
            }
        }
        if (contentValues.containsKey("talker")) {
            this.field_talker = contentValues.getAsString("talker");
            if (z16) {
                this.f253636i = true;
            }
        }
        if (contentValues.containsKey("content")) {
            this.field_content = contentValues.getAsString("content");
            if (z16) {
                this.f253637m = true;
            }
        }
        if (contentValues.containsKey("sayhiuser")) {
            this.field_sayhiuser = contentValues.getAsString("sayhiuser");
            if (z16) {
                this.f253638n = true;
            }
        }
        if (contentValues.containsKey("sayhicontent")) {
            this.field_sayhicontent = contentValues.getAsString("sayhicontent");
            if (z16) {
                this.f253639o = true;
            }
        }
        if (contentValues.containsKey("imgpath")) {
            this.field_imgpath = contentValues.getAsString("imgpath");
            if (z16) {
                this.f253640p = true;
            }
        }
        if (contentValues.containsKey("isSend")) {
            this.field_isSend = contentValues.getAsInteger("isSend").intValue();
            if (z16) {
                this.f253641q = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
