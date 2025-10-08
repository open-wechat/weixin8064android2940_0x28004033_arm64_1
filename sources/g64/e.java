package g64;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import ht4.e0;
import ht4.f0;
import ht4.l0;
import java.lang.reflect.Field;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import lt4.i0;

/* loaded from: classes10.dex */
public class e extends f0 {
    public static final lt4.a A;
    public static final String[] B;
    public static final int C;
    public static final int D;
    public static final int E;
    public static final int F;
    public static final int G;
    public static final int H;
    public static final int I;

    /* renamed from: J */
    public static final int f236349J;
    public static final int K;
    public static final int L;
    public static final int M;
    public static final int N;
    public static final int P;
    public static final int Q;
    public static final int R;
    public static final int S;
    public static final e0 T;
    public static final kt4.e U;

    /* renamed from: v */
    public static final i0 f236350v;

    /* renamed from: w */
    public static final lt4.a f236351w;

    /* renamed from: x */
    public static final lt4.a f236352x;

    /* renamed from: y */
    public static final lt4.a f236353y;

    /* renamed from: z */
    public static final lt4.a f236354z;
    public int field_CreateTime;
    public int field_DeleteInMsgList;
    public String field_Description;
    public String field_DisplayName;
    public String field_HashUserName;
    public String field_HeadImgUrl;
    public String field_LikeId;
    public int field_Notify;
    public long field_Option;
    public int field_Read;
    public String field_TextStatusId;
    public byte[] field_TopicInfo;
    public int field_Type;
    public int field_Version;
    public String field_thumbUrl;

    /* renamed from: d */
    public boolean f236355d = true;

    /* renamed from: e */
    public boolean f236356e = true;

    /* renamed from: f */
    public boolean f236357f = true;

    /* renamed from: g */
    public boolean f236358g = true;

    /* renamed from: h */
    public boolean f236359h = true;

    /* renamed from: i */
    public boolean f236360i = true;

    /* renamed from: m */
    public boolean f236361m = true;

    /* renamed from: n */
    public boolean f236362n = true;

    /* renamed from: o */
    public boolean f236363o = true;

    /* renamed from: p */
    public boolean f236364p = true;

    /* renamed from: q */
    public boolean f236365q = true;

    /* renamed from: r */
    public boolean f236366r = true;

    /* renamed from: s */
    public boolean f236367s = true;

    /* renamed from: t */
    public boolean f236368t = true;

    /* renamed from: u */
    public boolean f236369u = true;

    static {
        i0 i0Var = new i0("TextStatusLike");
        f236350v = i0Var;
        String tableName = i0Var.f300486a;
        o.g(tableName, "tableName");
        f236351w = new lt4.a("TextStatusId", "string", tableName, "");
        f236352x = new lt4.a("HashUserName", "string", tableName, "");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        f236353y = new lt4.a("CreateTime", "int", tableName, "");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        f236354z = new lt4.a("DeleteInMsgList", "int", tableName, "");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        A = new lt4.a("LikeId", "string", tableName, "");
        B = new String[]{"CREATE INDEX IF NOT EXISTS TextStatusLike_TextStatusId_index ON TextStatusLike(TextStatusId)"};
        C = 1214784794;
        D = -2124511164;
        E = -912949683;
        F = -1129666356;
        G = -56677412;
        H = 2622298;
        I = -932289015;
        f236349J = -1955822743;
        K = 2543030;
        L = 1566917561;
        M = -1902930339;
        N = 424807759;
        P = 2016261304;
        Q = -1926269803;
        R = -2018895054;
        S = 108705909;
        T = initAutoDBInfo(e.class);
        U = new kt4.e();
    }

    public static e0 initAutoDBInfo(Class cls) {
        e0 e0Var = new e0();
        e0Var.f264825a = new Field[15];
        String[] strArr = new String[16];
        e0Var.f264827c = strArr;
        strArr[0] = "TextStatusId";
        e0Var.f264828d.put("TextStatusId", "TEXT");
        e0Var.f264827c[1] = "HashUserName";
        e0Var.f264828d.put("HashUserName", "TEXT");
        e0Var.f264827c[2] = "DisplayName";
        e0Var.f264828d.put("DisplayName", "TEXT");
        e0Var.f264827c[3] = "HeadImgUrl";
        e0Var.f264828d.put("HeadImgUrl", "TEXT");
        e0Var.f264827c[4] = "Description";
        e0Var.f264828d.put("Description", "TEXT");
        e0Var.f264827c[5] = "Type";
        e0Var.f264828d.put("Type", "INTEGER");
        e0Var.f264827c[6] = "CreateTime";
        e0Var.f264828d.put("CreateTime", "INTEGER");
        e0Var.f264827c[7] = "Notify";
        e0Var.f264828d.put("Notify", "INTEGER");
        e0Var.f264827c[8] = "Read";
        e0Var.f264828d.put("Read", "INTEGER");
        e0Var.f264827c[9] = "thumbUrl";
        e0Var.f264828d.put("thumbUrl", "TEXT");
        e0Var.f264827c[10] = "TopicInfo";
        e0Var.f264828d.put("TopicInfo", "BLOB");
        e0Var.f264827c[11] = "DeleteInMsgList";
        e0Var.f264828d.put("DeleteInMsgList", "INTEGER");
        e0Var.f264827c[12] = "Version";
        e0Var.f264828d.put("Version", "INTEGER");
        e0Var.f264827c[13] = "Option";
        e0Var.f264828d.put("Option", "LONG");
        e0Var.f264827c[14] = "LikeId";
        e0Var.f264828d.put("LikeId", "TEXT");
        e0Var.f264827c[15] = "rowid";
        e0Var.f264829e = " TextStatusId TEXT,  HashUserName TEXT,  DisplayName TEXT,  HeadImgUrl TEXT,  Description TEXT,  Type INTEGER,  CreateTime INTEGER,  Notify INTEGER,  Read INTEGER,  thumbUrl TEXT,  TopicInfo BLOB,  DeleteInMsgList INTEGER,  Version INTEGER,  Option LONG,  LikeId TEXT";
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
            if (C == iHashCode) {
                try {
                    this.field_TextStatusId = cursor.getString(i16);
                } catch (Throwable th6) {
                    m2.n("MicroMsg.SDK.BaseTextStatusLike", th6, "convertFrom %s", columnNames[i16]);
                    String str = z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_HashUserName = cursor.getString(i16);
                } catch (Throwable th7) {
                    m2.n("MicroMsg.SDK.BaseTextStatusLike", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    this.field_DisplayName = cursor.getString(i16);
                } catch (Throwable th8) {
                    m2.n("MicroMsg.SDK.BaseTextStatusLike", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_HeadImgUrl = cursor.getString(i16);
                } catch (Throwable th9) {
                    m2.n("MicroMsg.SDK.BaseTextStatusLike", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    this.field_Description = cursor.getString(i16);
                } catch (Throwable th10) {
                    m2.n("MicroMsg.SDK.BaseTextStatusLike", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_Type = cursor.getInt(i16);
                } catch (Throwable th11) {
                    m2.n("MicroMsg.SDK.BaseTextStatusLike", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = z.f182616a;
                }
            } else if (I == iHashCode) {
                try {
                    this.field_CreateTime = cursor.getInt(i16);
                } catch (Throwable th12) {
                    m2.n("MicroMsg.SDK.BaseTextStatusLike", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = z.f182616a;
                }
            } else if (f236349J == iHashCode) {
                try {
                    this.field_Notify = cursor.getInt(i16);
                } catch (Throwable th13) {
                    m2.n("MicroMsg.SDK.BaseTextStatusLike", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = z.f182616a;
                }
            } else if (K == iHashCode) {
                try {
                    this.field_Read = cursor.getInt(i16);
                } catch (Throwable th14) {
                    m2.n("MicroMsg.SDK.BaseTextStatusLike", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = z.f182616a;
                }
            } else if (L == iHashCode) {
                try {
                    this.field_thumbUrl = cursor.getString(i16);
                } catch (Throwable th15) {
                    m2.n("MicroMsg.SDK.BaseTextStatusLike", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = z.f182616a;
                }
            } else if (M == iHashCode) {
                try {
                    this.field_TopicInfo = cursor.getBlob(i16);
                } catch (Throwable th16) {
                    m2.n("MicroMsg.SDK.BaseTextStatusLike", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = z.f182616a;
                }
            } else if (N == iHashCode) {
                try {
                    this.field_DeleteInMsgList = cursor.getInt(i16);
                } catch (Throwable th17) {
                    m2.n("MicroMsg.SDK.BaseTextStatusLike", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = z.f182616a;
                }
            } else if (P == iHashCode) {
                try {
                    this.field_Version = cursor.getInt(i16);
                } catch (Throwable th18) {
                    m2.n("MicroMsg.SDK.BaseTextStatusLike", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = z.f182616a;
                }
            } else if (Q == iHashCode) {
                try {
                    this.field_Option = cursor.getLong(i16);
                } catch (Throwable th19) {
                    m2.n("MicroMsg.SDK.BaseTextStatusLike", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = z.f182616a;
                }
            } else if (R == iHashCode) {
                try {
                    this.field_LikeId = cursor.getString(i16);
                } catch (Throwable th20) {
                    m2.n("MicroMsg.SDK.BaseTextStatusLike", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = z.f182616a;
                }
            } else if (S == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f236355d) {
            contentValues.put("TextStatusId", this.field_TextStatusId);
        }
        if (this.f236356e) {
            contentValues.put("HashUserName", this.field_HashUserName);
        }
        if (this.f236357f) {
            contentValues.put("DisplayName", this.field_DisplayName);
        }
        if (this.f236358g) {
            contentValues.put("HeadImgUrl", this.field_HeadImgUrl);
        }
        if (this.f236359h) {
            contentValues.put("Description", this.field_Description);
        }
        if (this.f236360i) {
            contentValues.put("Type", Integer.valueOf(this.field_Type));
        }
        if (this.f236361m) {
            contentValues.put("CreateTime", Integer.valueOf(this.field_CreateTime));
        }
        if (this.f236362n) {
            contentValues.put("Notify", Integer.valueOf(this.field_Notify));
        }
        if (this.f236363o) {
            contentValues.put("Read", Integer.valueOf(this.field_Read));
        }
        if (this.f236364p) {
            contentValues.put("thumbUrl", this.field_thumbUrl);
        }
        if (this.f236365q) {
            contentValues.put("TopicInfo", this.field_TopicInfo);
        }
        if (this.f236366r) {
            contentValues.put("DeleteInMsgList", Integer.valueOf(this.field_DeleteInMsgList));
        }
        if (this.f236367s) {
            contentValues.put("Version", Integer.valueOf(this.field_Version));
        }
        if (this.f236368t) {
            contentValues.put("Option", Long.valueOf(this.field_Option));
        }
        if (this.f236369u) {
            contentValues.put("LikeId", this.field_LikeId);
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
            m2.e("MicroMsg.SDK.BaseTextStatusLike", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS TextStatusLike ( ");
        e0 e0Var = T;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : B) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            m2.j("MicroMsg.SDK.BaseTextStatusLike", "createTableSql %s", str2);
            i0Var.i("TextStatusLike", str2);
        }
        for (String str3 : l0.getUpdateSQLs(e0Var, "TextStatusLike", i0Var)) {
            m2.j("MicroMsg.SDK.BaseTextStatusLike", "updateTableSql %s", str3);
            i0Var.i("TextStatusLike", str3);
        }
        m2.j("MicroMsg.SDK.BaseTextStatusLike", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public e0 getDBInfo() {
        return T;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return U;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public i0 getTable() {
        return f236350v;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f236350v.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("TextStatusId")) {
            this.field_TextStatusId = contentValues.getAsString("TextStatusId");
            if (z16) {
                this.f236355d = true;
            }
        }
        if (contentValues.containsKey("HashUserName")) {
            this.field_HashUserName = contentValues.getAsString("HashUserName");
            if (z16) {
                this.f236356e = true;
            }
        }
        if (contentValues.containsKey("DisplayName")) {
            this.field_DisplayName = contentValues.getAsString("DisplayName");
            if (z16) {
                this.f236357f = true;
            }
        }
        if (contentValues.containsKey("HeadImgUrl")) {
            this.field_HeadImgUrl = contentValues.getAsString("HeadImgUrl");
            if (z16) {
                this.f236358g = true;
            }
        }
        if (contentValues.containsKey("Description")) {
            this.field_Description = contentValues.getAsString("Description");
            if (z16) {
                this.f236359h = true;
            }
        }
        if (contentValues.containsKey("Type")) {
            this.field_Type = contentValues.getAsInteger("Type").intValue();
            if (z16) {
                this.f236360i = true;
            }
        }
        if (contentValues.containsKey("CreateTime")) {
            this.field_CreateTime = contentValues.getAsInteger("CreateTime").intValue();
            if (z16) {
                this.f236361m = true;
            }
        }
        if (contentValues.containsKey("Notify")) {
            this.field_Notify = contentValues.getAsInteger("Notify").intValue();
            if (z16) {
                this.f236362n = true;
            }
        }
        if (contentValues.containsKey("Read")) {
            this.field_Read = contentValues.getAsInteger("Read").intValue();
            if (z16) {
                this.f236363o = true;
            }
        }
        if (contentValues.containsKey("thumbUrl")) {
            this.field_thumbUrl = contentValues.getAsString("thumbUrl");
            if (z16) {
                this.f236364p = true;
            }
        }
        if (contentValues.containsKey("TopicInfo")) {
            this.field_TopicInfo = contentValues.getAsByteArray("TopicInfo");
            if (z16) {
                this.f236365q = true;
            }
        }
        if (contentValues.containsKey("DeleteInMsgList")) {
            this.field_DeleteInMsgList = contentValues.getAsInteger("DeleteInMsgList").intValue();
            if (z16) {
                this.f236366r = true;
            }
        }
        if (contentValues.containsKey("Version")) {
            this.field_Version = contentValues.getAsInteger("Version").intValue();
            if (z16) {
                this.f236367s = true;
            }
        }
        if (contentValues.containsKey("Option")) {
            this.field_Option = contentValues.getAsLong("Option").longValue();
            if (z16) {
                this.f236368t = true;
            }
        }
        if (contentValues.containsKey("LikeId")) {
            this.field_LikeId = contentValues.getAsString("LikeId");
            if (z16) {
                this.f236369u = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
