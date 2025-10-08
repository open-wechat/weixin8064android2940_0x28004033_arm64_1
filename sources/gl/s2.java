package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class s2 extends ht4.f0 {

    /* renamed from: n, reason: collision with root package name */
    public static final lt4.i0 f252375n;

    /* renamed from: o, reason: collision with root package name */
    public static final String[] f252376o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f252377p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f252378q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f252379r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f252380s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f252381t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f252382u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f252383v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f252384w;

    /* renamed from: x, reason: collision with root package name */
    public static final ht4.e0 f252385x;

    /* renamed from: y, reason: collision with root package name */
    public static final kt4.e f252386y;
    public int field_click_flag;
    public String field_desc;
    public int field_download_flag;
    public String field_groupId;
    public String field_lang;
    public String field_md5;
    public String field_md5_lang;

    /* renamed from: d, reason: collision with root package name */
    public boolean f252387d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f252388e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f252389f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f252390g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f252391h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f252392i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f252393m = true;

    static {
        lt4.i0 i0Var = new lt4.i0("EmojiInfoDesc");
        f252375n = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f252376o = new String[0];
        f252377p = 1152214031;
        f252378q = 107902;
        f252379r = 3314158;
        f252380s = 3079825;
        f252381t = 293428218;
        f252382u = -777312317;
        f252383v = 31458499;
        f252384w = 108705909;
        f252385x = initAutoDBInfo(s2.class);
        f252386y = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[7];
        String[] strArr = new String[8];
        e0Var.f264827c = strArr;
        strArr[0] = "md5_lang";
        e0Var.f264828d.put("md5_lang", "TEXT PRIMARY KEY  COLLATE NOCASE ");
        e0Var.f264826b = "md5_lang";
        e0Var.f264827c[1] = "md5";
        e0Var.f264828d.put("md5", "TEXT COLLATE NOCASE ");
        e0Var.f264827c[2] = "lang";
        e0Var.f264828d.put("lang", "TEXT COLLATE NOCASE ");
        e0Var.f264827c[3] = "desc";
        e0Var.f264828d.put("desc", "TEXT");
        e0Var.f264827c[4] = "groupId";
        e0Var.f264828d.put("groupId", "TEXT default '' ");
        e0Var.f264827c[5] = "click_flag";
        e0Var.f264828d.put("click_flag", "INTEGER");
        e0Var.f264827c[6] = "download_flag";
        e0Var.f264828d.put("download_flag", "INTEGER");
        e0Var.f264827c[7] = "rowid";
        e0Var.f264829e = " md5_lang TEXT PRIMARY KEY  COLLATE NOCASE ,  md5 TEXT COLLATE NOCASE ,  lang TEXT COLLATE NOCASE ,  desc TEXT,  groupId TEXT default '' ,  click_flag INTEGER,  download_flag INTEGER";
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
            if (f252377p == iHashCode) {
                try {
                    this.field_md5_lang = cursor.getString(i16);
                    this.f252387d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfoDesc", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252378q == iHashCode) {
                try {
                    this.field_md5 = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfoDesc", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252379r == iHashCode) {
                try {
                    this.field_lang = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfoDesc", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252380s == iHashCode) {
                try {
                    this.field_desc = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfoDesc", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252381t == iHashCode) {
                try {
                    this.field_groupId = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfoDesc", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252382u == iHashCode) {
                try {
                    this.field_click_flag = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfoDesc", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252383v == iHashCode) {
                try {
                    this.field_download_flag = cursor.getInt(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfoDesc", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252384w == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f252387d) {
            contentValues.put("md5_lang", this.field_md5_lang);
        }
        if (this.f252388e) {
            contentValues.put("md5", this.field_md5);
        }
        if (this.f252389f) {
            contentValues.put("lang", this.field_lang);
        }
        if (this.f252390g) {
            contentValues.put("desc", this.field_desc);
        }
        if (this.field_groupId == null) {
            this.field_groupId = "";
        }
        if (this.f252391h) {
            contentValues.put("groupId", this.field_groupId);
        }
        if (this.f252392i) {
            contentValues.put("click_flag", Integer.valueOf(this.field_click_flag));
        }
        if (this.f252393m) {
            contentValues.put("download_flag", Integer.valueOf(this.field_download_flag));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseEmojiInfoDesc", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS EmojiInfoDesc ( ");
        ht4.e0 e0Var = f252385x;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f252376o) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseEmojiInfoDesc", "createTableSql %s", str2);
            i0Var.i("EmojiInfoDesc", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "EmojiInfoDesc", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseEmojiInfoDesc", "updateTableSql %s", str3);
            i0Var.i("EmojiInfoDesc", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseEmojiInfoDesc", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f252385x;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f252386y;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_md5_lang;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f252375n;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f252375n.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("md5_lang")) {
            this.field_md5_lang = contentValues.getAsString("md5_lang");
            if (z16) {
                this.f252387d = true;
            }
        }
        if (contentValues.containsKey("md5")) {
            this.field_md5 = contentValues.getAsString("md5");
            if (z16) {
                this.f252388e = true;
            }
        }
        if (contentValues.containsKey("lang")) {
            this.field_lang = contentValues.getAsString("lang");
            if (z16) {
                this.f252389f = true;
            }
        }
        if (contentValues.containsKey("desc")) {
            this.field_desc = contentValues.getAsString("desc");
            if (z16) {
                this.f252390g = true;
            }
        }
        if (contentValues.containsKey("groupId")) {
            this.field_groupId = contentValues.getAsString("groupId");
            if (z16) {
                this.f252391h = true;
            }
        }
        if (contentValues.containsKey("click_flag")) {
            this.field_click_flag = contentValues.getAsInteger("click_flag").intValue();
            if (z16) {
                this.f252392i = true;
            }
        }
        if (contentValues.containsKey("download_flag")) {
            this.field_download_flag = contentValues.getAsInteger("download_flag").intValue();
            if (z16) {
                this.f252393m = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
