package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class t2 extends ht4.f0 {

    /* renamed from: g */
    public static final lt4.i0 f252581g;

    /* renamed from: h */
    public static final String[] f252582h;

    /* renamed from: i */
    public static final int f252583i;

    /* renamed from: m */
    public static final int f252584m;

    /* renamed from: n */
    public static final int f252585n;

    /* renamed from: o */
    public static final int f252586o;

    /* renamed from: p */
    public static final ht4.e0 f252587p;

    /* renamed from: q */
    public static final kt4.e f252588q;

    /* renamed from: d */
    public boolean f252589d = true;

    /* renamed from: e */
    public boolean f252590e = true;

    /* renamed from: f */
    public boolean f252591f = true;
    public byte[] field_content;
    public String field_desc;
    public int field_updateTime;

    static {
        lt4.i0 i0Var = new lt4.i0("EmojiSuggestCacheInfo");
        f252581g = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f252582h = new String[0];
        f252583i = 3079825;
        f252584m = -295931082;
        f252585n = 951530617;
        f252586o = 108705909;
        f252587p = initAutoDBInfo(t2.class);
        f252588q = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[3];
        String[] strArr = new String[4];
        e0Var.f264827c = strArr;
        strArr[0] = "desc";
        e0Var.f264828d.put("desc", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "desc";
        e0Var.f264827c[1] = d4.COL_UPDATETIME;
        e0Var.f264828d.put(d4.COL_UPDATETIME, "INTEGER");
        e0Var.f264827c[2] = "content";
        e0Var.f264828d.put("content", "BLOB");
        e0Var.f264827c[3] = "rowid";
        e0Var.f264829e = " desc TEXT PRIMARY KEY ,  updateTime INTEGER,  content BLOB";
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
            if (f252583i == iHashCode) {
                try {
                    this.field_desc = cursor.getString(i16);
                    this.f252589d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiSuggestCacheInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252584m == iHashCode) {
                try {
                    this.field_updateTime = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiSuggestCacheInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252585n == iHashCode) {
                try {
                    this.field_content = cursor.getBlob(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiSuggestCacheInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252586o == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f252589d) {
            contentValues.put("desc", this.field_desc);
        }
        if (this.f252590e) {
            contentValues.put(d4.COL_UPDATETIME, Integer.valueOf(this.field_updateTime));
        }
        if (this.f252591f) {
            contentValues.put("content", this.field_content);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseEmojiSuggestCacheInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS EmojiSuggestCacheInfo ( ");
        ht4.e0 e0Var = f252587p;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f252582h) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseEmojiSuggestCacheInfo", "createTableSql %s", str2);
            i0Var.i("EmojiSuggestCacheInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "EmojiSuggestCacheInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseEmojiSuggestCacheInfo", "updateTableSql %s", str3);
            i0Var.i("EmojiSuggestCacheInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseEmojiSuggestCacheInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f252587p;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f252588q;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_desc;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f252581g;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f252581g.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("desc")) {
            this.field_desc = contentValues.getAsString("desc");
            if (z16) {
                this.f252589d = true;
            }
        }
        if (contentValues.containsKey(d4.COL_UPDATETIME)) {
            this.field_updateTime = contentValues.getAsInteger(d4.COL_UPDATETIME).intValue();
            if (z16) {
                this.f252590e = true;
            }
        }
        if (contentValues.containsKey("content")) {
            this.field_content = contentValues.getAsByteArray("content");
            if (z16) {
                this.f252591f = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
