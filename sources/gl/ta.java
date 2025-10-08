package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ta extends ht4.f0 {

    /* renamed from: m */
    public static final lt4.i0 f252693m;

    /* renamed from: n */
    public static final String[] f252694n;

    /* renamed from: o */
    public static final int f252695o;

    /* renamed from: p */
    public static final int f252696p;

    /* renamed from: q */
    public static final int f252697q;

    /* renamed from: r */
    public static final int f252698r;

    /* renamed from: s */
    public static final int f252699s;

    /* renamed from: t */
    public static final int f252700t;

    /* renamed from: u */
    public static final int f252701u;

    /* renamed from: v */
    public static final ht4.e0 f252702v;

    /* renamed from: w */
    public static final kt4.e f252703w;
    public int field_commentFlag;
    public int field_readCommentId;
    public int field_readCommentTime;
    public long field_storyId;
    public int field_syncCommentId;
    public int field_syncCommentTime;

    /* renamed from: d */
    public boolean f252704d = true;

    /* renamed from: e */
    public boolean f252705e = true;

    /* renamed from: f */
    public boolean f252706f = true;

    /* renamed from: g */
    public boolean f252707g = true;

    /* renamed from: h */
    public boolean f252708h = true;

    /* renamed from: i */
    public boolean f252709i = true;

    static {
        lt4.i0 i0Var = new lt4.i0("StoryCommentSync");
        f252693m = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f252694n = new String[0];
        f252695o = -1884251920;
        f252696p = 891095780;
        f252697q = 1490329471;
        f252698r = 1644888662;
        f252699s = 1982848049;
        f252700t = 2103122539;
        f252701u = 108705909;
        f252702v = initAutoDBInfo(ta.class);
        f252703w = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[6];
        String[] strArr = new String[7];
        e0Var.f264827c = strArr;
        strArr[0] = "storyId";
        e0Var.f264828d.put("storyId", "LONG PRIMARY KEY ");
        e0Var.f264826b = "storyId";
        e0Var.f264827c[1] = "readCommentId";
        e0Var.f264828d.put("readCommentId", "INTEGER");
        e0Var.f264827c[2] = "syncCommentId";
        e0Var.f264828d.put("syncCommentId", "INTEGER");
        e0Var.f264827c[3] = "readCommentTime";
        e0Var.f264828d.put("readCommentTime", "INTEGER");
        e0Var.f264827c[4] = "syncCommentTime";
        e0Var.f264828d.put("syncCommentTime", "INTEGER");
        e0Var.f264827c[5] = "commentFlag";
        e0Var.f264828d.put("commentFlag", "INTEGER");
        e0Var.f264827c[6] = "rowid";
        e0Var.f264829e = " storyId LONG PRIMARY KEY ,  readCommentId INTEGER,  syncCommentId INTEGER,  readCommentTime INTEGER,  syncCommentTime INTEGER,  commentFlag INTEGER";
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
            if (f252695o == iHashCode) {
                try {
                    this.field_storyId = cursor.getLong(i16);
                    this.f252704d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStoryCommentSync", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252696p == iHashCode) {
                try {
                    this.field_readCommentId = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStoryCommentSync", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252697q == iHashCode) {
                try {
                    this.field_syncCommentId = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStoryCommentSync", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252698r == iHashCode) {
                try {
                    this.field_readCommentTime = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStoryCommentSync", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252699s == iHashCode) {
                try {
                    this.field_syncCommentTime = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStoryCommentSync", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252700t == iHashCode) {
                try {
                    this.field_commentFlag = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStoryCommentSync", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252701u == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f252704d) {
            contentValues.put("storyId", Long.valueOf(this.field_storyId));
        }
        if (this.f252705e) {
            contentValues.put("readCommentId", Integer.valueOf(this.field_readCommentId));
        }
        if (this.f252706f) {
            contentValues.put("syncCommentId", Integer.valueOf(this.field_syncCommentId));
        }
        if (this.f252707g) {
            contentValues.put("readCommentTime", Integer.valueOf(this.field_readCommentTime));
        }
        if (this.f252708h) {
            contentValues.put("syncCommentTime", Integer.valueOf(this.field_syncCommentTime));
        }
        if (this.f252709i) {
            contentValues.put("commentFlag", Integer.valueOf(this.field_commentFlag));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseStoryCommentSync", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS StoryCommentSync ( ");
        ht4.e0 e0Var = f252702v;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f252694n) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseStoryCommentSync", "createTableSql %s", str2);
            i0Var.i("StoryCommentSync", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "StoryCommentSync", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseStoryCommentSync", "updateTableSql %s", str3);
            i0Var.i("StoryCommentSync", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseStoryCommentSync", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f252702v;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f252703w;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.field_storyId);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f252693m;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f252693m.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("storyId")) {
            this.field_storyId = contentValues.getAsLong("storyId").longValue();
            if (z16) {
                this.f252704d = true;
            }
        }
        if (contentValues.containsKey("readCommentId")) {
            this.field_readCommentId = contentValues.getAsInteger("readCommentId").intValue();
            if (z16) {
                this.f252705e = true;
            }
        }
        if (contentValues.containsKey("syncCommentId")) {
            this.field_syncCommentId = contentValues.getAsInteger("syncCommentId").intValue();
            if (z16) {
                this.f252706f = true;
            }
        }
        if (contentValues.containsKey("readCommentTime")) {
            this.field_readCommentTime = contentValues.getAsInteger("readCommentTime").intValue();
            if (z16) {
                this.f252707g = true;
            }
        }
        if (contentValues.containsKey("syncCommentTime")) {
            this.field_syncCommentTime = contentValues.getAsInteger("syncCommentTime").intValue();
            if (z16) {
                this.f252708h = true;
            }
        }
        if (contentValues.containsKey("commentFlag")) {
            this.field_commentFlag = contentValues.getAsInteger("commentFlag").intValue();
            if (z16) {
                this.f252709i = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
