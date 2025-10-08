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
public class b extends f0 {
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
    public static final int f236284J;
    public static final int K;
    public static final int L;
    public static final int M;
    public static final e0 N;
    public static final kt4.e P;

    /* renamed from: v */
    public static final i0 f236285v;

    /* renamed from: w */
    public static final String[] f236286w;

    /* renamed from: x */
    public static final int f236287x;

    /* renamed from: y */
    public static final int f236288y;

    /* renamed from: z */
    public static final int f236289z;
    public String field_CommentContent;
    public int field_CommentCount;
    public String field_CommentId;
    public int field_CreateTime;
    public int field_DeleteInMsgList;
    public String field_Description;
    public String field_FromUserName;
    public int field_HasBeenDeleted;
    public long field_Option;
    public int field_Read;
    public String field_RootCommentId;
    public String field_TextStatusId;
    public String field_TextStatusOwnerUserName;
    public byte[] field_TopicInfo;
    public String field_thumbUrl;

    /* renamed from: d */
    public boolean f236290d = true;

    /* renamed from: e */
    public boolean f236291e = true;

    /* renamed from: f */
    public boolean f236292f = true;

    /* renamed from: g */
    public boolean f236293g = true;

    /* renamed from: h */
    public boolean f236294h = true;

    /* renamed from: i */
    public boolean f236295i = true;

    /* renamed from: m */
    public boolean f236296m = true;

    /* renamed from: n */
    public boolean f236297n = true;

    /* renamed from: o */
    public boolean f236298o = true;

    /* renamed from: p */
    public boolean f236299p = true;

    /* renamed from: q */
    public boolean f236300q = true;

    /* renamed from: r */
    public boolean f236301r = true;

    /* renamed from: s */
    public boolean f236302s = true;

    /* renamed from: t */
    public boolean f236303t = true;

    /* renamed from: u */
    public boolean f236304u = true;

    static {
        i0 i0Var = new i0("TextStatusComment");
        f236285v = i0Var;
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
        f236286w = new String[]{"CREATE INDEX IF NOT EXISTS TextStatusComment_CommentId_index ON TextStatusComment(CommentId)"};
        f236287x = 508951482;
        f236288y = 1767604960;
        f236289z = 1214784794;
        A = 449153272;
        B = -130510534;
        C = 933947920;
        D = -932289015;
        E = -629656726;
        F = 2543030;
        G = 424807759;
        H = 1566917561;
        I = -1902930339;
        f236284J = -56677412;
        K = 2557811;
        L = -1926269803;
        M = 108705909;
        N = initAutoDBInfo(b.class);
        P = new kt4.e();
    }

    public static e0 initAutoDBInfo(Class cls) {
        e0 e0Var = new e0();
        e0Var.f264825a = new Field[15];
        String[] strArr = new String[16];
        e0Var.f264827c = strArr;
        strArr[0] = "CommentId";
        e0Var.f264828d.put("CommentId", "TEXT");
        e0Var.f264827c[1] = "FromUserName";
        e0Var.f264828d.put("FromUserName", "TEXT");
        e0Var.f264827c[2] = "TextStatusId";
        e0Var.f264828d.put("TextStatusId", "TEXT");
        e0Var.f264827c[3] = "RootCommentId";
        e0Var.f264828d.put("RootCommentId", "TEXT");
        e0Var.f264827c[4] = "CommentContent";
        e0Var.f264828d.put("CommentContent", "TEXT");
        e0Var.f264827c[5] = "CommentCount";
        e0Var.f264828d.put("CommentCount", "INTEGER");
        e0Var.f264827c[6] = "CreateTime";
        e0Var.f264828d.put("CreateTime", "INTEGER");
        e0Var.f264827c[7] = "TextStatusOwnerUserName";
        e0Var.f264828d.put("TextStatusOwnerUserName", "TEXT");
        e0Var.f264827c[8] = "Read";
        e0Var.f264828d.put("Read", "INTEGER");
        e0Var.f264827c[9] = "DeleteInMsgList";
        e0Var.f264828d.put("DeleteInMsgList", "INTEGER");
        e0Var.f264827c[10] = "thumbUrl";
        e0Var.f264828d.put("thumbUrl", "TEXT");
        e0Var.f264827c[11] = "TopicInfo";
        e0Var.f264828d.put("TopicInfo", "BLOB");
        e0Var.f264827c[12] = "Description";
        e0Var.f264828d.put("Description", "TEXT");
        e0Var.f264827c[13] = "HasBeenDeleted";
        e0Var.f264828d.put("HasBeenDeleted", "INTEGER");
        e0Var.f264827c[14] = "Option";
        e0Var.f264828d.put("Option", "LONG");
        e0Var.f264827c[15] = "rowid";
        e0Var.f264829e = " CommentId TEXT,  FromUserName TEXT,  TextStatusId TEXT,  RootCommentId TEXT,  CommentContent TEXT,  CommentCount INTEGER,  CreateTime INTEGER,  TextStatusOwnerUserName TEXT,  Read INTEGER,  DeleteInMsgList INTEGER,  thumbUrl TEXT,  TopicInfo BLOB,  Description TEXT,  HasBeenDeleted INTEGER,  Option LONG";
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
            if (f236287x == iHashCode) {
                try {
                    this.field_CommentId = cursor.getString(i16);
                } catch (Throwable th6) {
                    m2.n("MicroMsg.SDK.BaseTextStatusComment", th6, "convertFrom %s", columnNames[i16]);
                    String str = z.f182616a;
                }
            } else if (f236288y == iHashCode) {
                try {
                    this.field_FromUserName = cursor.getString(i16);
                } catch (Throwable th7) {
                    m2.n("MicroMsg.SDK.BaseTextStatusComment", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = z.f182616a;
                }
            } else if (f236289z == iHashCode) {
                try {
                    this.field_TextStatusId = cursor.getString(i16);
                } catch (Throwable th8) {
                    m2.n("MicroMsg.SDK.BaseTextStatusComment", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_RootCommentId = cursor.getString(i16);
                } catch (Throwable th9) {
                    m2.n("MicroMsg.SDK.BaseTextStatusComment", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_CommentContent = cursor.getString(i16);
                } catch (Throwable th10) {
                    m2.n("MicroMsg.SDK.BaseTextStatusComment", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    this.field_CommentCount = cursor.getInt(i16);
                } catch (Throwable th11) {
                    m2.n("MicroMsg.SDK.BaseTextStatusComment", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_CreateTime = cursor.getInt(i16);
                } catch (Throwable th12) {
                    m2.n("MicroMsg.SDK.BaseTextStatusComment", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    this.field_TextStatusOwnerUserName = cursor.getString(i16);
                } catch (Throwable th13) {
                    m2.n("MicroMsg.SDK.BaseTextStatusComment", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_Read = cursor.getInt(i16);
                } catch (Throwable th14) {
                    m2.n("MicroMsg.SDK.BaseTextStatusComment", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    this.field_DeleteInMsgList = cursor.getInt(i16);
                } catch (Throwable th15) {
                    m2.n("MicroMsg.SDK.BaseTextStatusComment", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_thumbUrl = cursor.getString(i16);
                } catch (Throwable th16) {
                    m2.n("MicroMsg.SDK.BaseTextStatusComment", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = z.f182616a;
                }
            } else if (I == iHashCode) {
                try {
                    this.field_TopicInfo = cursor.getBlob(i16);
                } catch (Throwable th17) {
                    m2.n("MicroMsg.SDK.BaseTextStatusComment", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = z.f182616a;
                }
            } else if (f236284J == iHashCode) {
                try {
                    this.field_Description = cursor.getString(i16);
                } catch (Throwable th18) {
                    m2.n("MicroMsg.SDK.BaseTextStatusComment", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = z.f182616a;
                }
            } else if (K == iHashCode) {
                try {
                    this.field_HasBeenDeleted = cursor.getInt(i16);
                } catch (Throwable th19) {
                    m2.n("MicroMsg.SDK.BaseTextStatusComment", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = z.f182616a;
                }
            } else if (L == iHashCode) {
                try {
                    this.field_Option = cursor.getLong(i16);
                } catch (Throwable th20) {
                    m2.n("MicroMsg.SDK.BaseTextStatusComment", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = z.f182616a;
                }
            } else if (M == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f236290d) {
            contentValues.put("CommentId", this.field_CommentId);
        }
        if (this.f236291e) {
            contentValues.put("FromUserName", this.field_FromUserName);
        }
        if (this.f236292f) {
            contentValues.put("TextStatusId", this.field_TextStatusId);
        }
        if (this.f236293g) {
            contentValues.put("RootCommentId", this.field_RootCommentId);
        }
        if (this.f236294h) {
            contentValues.put("CommentContent", this.field_CommentContent);
        }
        if (this.f236295i) {
            contentValues.put("CommentCount", Integer.valueOf(this.field_CommentCount));
        }
        if (this.f236296m) {
            contentValues.put("CreateTime", Integer.valueOf(this.field_CreateTime));
        }
        if (this.f236297n) {
            contentValues.put("TextStatusOwnerUserName", this.field_TextStatusOwnerUserName);
        }
        if (this.f236298o) {
            contentValues.put("Read", Integer.valueOf(this.field_Read));
        }
        if (this.f236299p) {
            contentValues.put("DeleteInMsgList", Integer.valueOf(this.field_DeleteInMsgList));
        }
        if (this.f236300q) {
            contentValues.put("thumbUrl", this.field_thumbUrl);
        }
        if (this.f236301r) {
            contentValues.put("TopicInfo", this.field_TopicInfo);
        }
        if (this.f236302s) {
            contentValues.put("Description", this.field_Description);
        }
        if (this.f236303t) {
            contentValues.put("HasBeenDeleted", Integer.valueOf(this.field_HasBeenDeleted));
        }
        if (this.f236304u) {
            contentValues.put("Option", Long.valueOf(this.field_Option));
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
            m2.e("MicroMsg.SDK.BaseTextStatusComment", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS TextStatusComment ( ");
        e0 e0Var = N;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f236286w) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            m2.j("MicroMsg.SDK.BaseTextStatusComment", "createTableSql %s", str2);
            i0Var.i("TextStatusComment", str2);
        }
        for (String str3 : l0.getUpdateSQLs(e0Var, "TextStatusComment", i0Var)) {
            m2.j("MicroMsg.SDK.BaseTextStatusComment", "updateTableSql %s", str3);
            i0Var.i("TextStatusComment", str3);
        }
        m2.j("MicroMsg.SDK.BaseTextStatusComment", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public e0 getDBInfo() {
        return N;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return P;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public i0 getTable() {
        return f236285v;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f236285v.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("CommentId")) {
            this.field_CommentId = contentValues.getAsString("CommentId");
            if (z16) {
                this.f236290d = true;
            }
        }
        if (contentValues.containsKey("FromUserName")) {
            this.field_FromUserName = contentValues.getAsString("FromUserName");
            if (z16) {
                this.f236291e = true;
            }
        }
        if (contentValues.containsKey("TextStatusId")) {
            this.field_TextStatusId = contentValues.getAsString("TextStatusId");
            if (z16) {
                this.f236292f = true;
            }
        }
        if (contentValues.containsKey("RootCommentId")) {
            this.field_RootCommentId = contentValues.getAsString("RootCommentId");
            if (z16) {
                this.f236293g = true;
            }
        }
        if (contentValues.containsKey("CommentContent")) {
            this.field_CommentContent = contentValues.getAsString("CommentContent");
            if (z16) {
                this.f236294h = true;
            }
        }
        if (contentValues.containsKey("CommentCount")) {
            this.field_CommentCount = contentValues.getAsInteger("CommentCount").intValue();
            if (z16) {
                this.f236295i = true;
            }
        }
        if (contentValues.containsKey("CreateTime")) {
            this.field_CreateTime = contentValues.getAsInteger("CreateTime").intValue();
            if (z16) {
                this.f236296m = true;
            }
        }
        if (contentValues.containsKey("TextStatusOwnerUserName")) {
            this.field_TextStatusOwnerUserName = contentValues.getAsString("TextStatusOwnerUserName");
            if (z16) {
                this.f236297n = true;
            }
        }
        if (contentValues.containsKey("Read")) {
            this.field_Read = contentValues.getAsInteger("Read").intValue();
            if (z16) {
                this.f236298o = true;
            }
        }
        if (contentValues.containsKey("DeleteInMsgList")) {
            this.field_DeleteInMsgList = contentValues.getAsInteger("DeleteInMsgList").intValue();
            if (z16) {
                this.f236299p = true;
            }
        }
        if (contentValues.containsKey("thumbUrl")) {
            this.field_thumbUrl = contentValues.getAsString("thumbUrl");
            if (z16) {
                this.f236300q = true;
            }
        }
        if (contentValues.containsKey("TopicInfo")) {
            this.field_TopicInfo = contentValues.getAsByteArray("TopicInfo");
            if (z16) {
                this.f236301r = true;
            }
        }
        if (contentValues.containsKey("Description")) {
            this.field_Description = contentValues.getAsString("Description");
            if (z16) {
                this.f236302s = true;
            }
        }
        if (contentValues.containsKey("HasBeenDeleted")) {
            this.field_HasBeenDeleted = contentValues.getAsInteger("HasBeenDeleted").intValue();
            if (z16) {
                this.f236303t = true;
            }
        }
        if (contentValues.containsKey("Option")) {
            this.field_Option = contentValues.getAsLong("Option").longValue();
            if (z16) {
                this.f236304u = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
