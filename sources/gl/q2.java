package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class q2 extends ht4.f0 {

    /* renamed from: i */
    public static final lt4.i0 f251939i;

    /* renamed from: m */
    public static final String[] f251940m;

    /* renamed from: n */
    public static final int f251941n;

    /* renamed from: o */
    public static final int f251942o;

    /* renamed from: p */
    public static final int f251943p;

    /* renamed from: q */
    public static final int f251944q;

    /* renamed from: r */
    public static final int f251945r;

    /* renamed from: s */
    public static final int f251946s;

    /* renamed from: t */
    public static final ht4.e0 f251947t;

    /* renamed from: u */
    public static final kt4.e f251948u;
    public String field_desc;
    public String field_iconUrl;
    public String field_key;
    public String field_panelUrl;
    public String field_title;

    /* renamed from: d */
    public boolean f251949d = true;

    /* renamed from: e */
    public boolean f251950e = true;

    /* renamed from: f */
    public boolean f251951f = true;

    /* renamed from: g */
    public boolean f251952g = true;

    /* renamed from: h */
    public boolean f251953h = true;

    static {
        lt4.i0 i0Var = new lt4.i0("EmojiIPSetInfo");
        f251939i = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f251940m = new String[0];
        f251941n = 106079;
        f251942o = 110371416;
        f251943p = 3079825;
        f251944q = 1638765110;
        f251945r = 1060558027;
        f251946s = 108705909;
        f251947t = initAutoDBInfo(q2.class);
        f251948u = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[5];
        String[] strArr = new String[6];
        e0Var.f264827c = strArr;
        strArr[0] = "key";
        e0Var.f264828d.put("key", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "key";
        e0Var.f264827c[1] = FFmpegMetadataRetriever.METADATA_KEY_TITLE;
        e0Var.f264828d.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "TEXT");
        e0Var.f264827c[2] = "desc";
        e0Var.f264828d.put("desc", "TEXT");
        e0Var.f264827c[3] = "iconUrl";
        e0Var.f264828d.put("iconUrl", "TEXT");
        e0Var.f264827c[4] = "panelUrl";
        e0Var.f264828d.put("panelUrl", "TEXT");
        e0Var.f264827c[5] = "rowid";
        e0Var.f264829e = " key TEXT PRIMARY KEY ,  title TEXT,  desc TEXT,  iconUrl TEXT,  panelUrl TEXT";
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
            if (f251941n == iHashCode) {
                try {
                    this.field_key = cursor.getString(i16);
                    this.f251949d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiIPSetInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251942o == iHashCode) {
                try {
                    this.field_title = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiIPSetInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251943p == iHashCode) {
                try {
                    this.field_desc = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiIPSetInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251944q == iHashCode) {
                try {
                    this.field_iconUrl = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiIPSetInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251945r == iHashCode) {
                try {
                    this.field_panelUrl = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiIPSetInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251946s == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f251949d) {
            contentValues.put("key", this.field_key);
        }
        if (this.f251950e) {
            contentValues.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, this.field_title);
        }
        if (this.f251951f) {
            contentValues.put("desc", this.field_desc);
        }
        if (this.f251952g) {
            contentValues.put("iconUrl", this.field_iconUrl);
        }
        if (this.f251953h) {
            contentValues.put("panelUrl", this.field_panelUrl);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseEmojiIPSetInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS EmojiIPSetInfo ( ");
        ht4.e0 e0Var = f251947t;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f251940m) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseEmojiIPSetInfo", "createTableSql %s", str2);
            i0Var.i("EmojiIPSetInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "EmojiIPSetInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseEmojiIPSetInfo", "updateTableSql %s", str3);
            i0Var.i("EmojiIPSetInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseEmojiIPSetInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f251947t;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f251948u;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_key;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f251939i;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f251939i.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("key")) {
            this.field_key = contentValues.getAsString("key");
            if (z16) {
                this.f251949d = true;
            }
        }
        if (contentValues.containsKey(FFmpegMetadataRetriever.METADATA_KEY_TITLE)) {
            this.field_title = contentValues.getAsString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            if (z16) {
                this.f251950e = true;
            }
        }
        if (contentValues.containsKey("desc")) {
            this.field_desc = contentValues.getAsString("desc");
            if (z16) {
                this.f251951f = true;
            }
        }
        if (contentValues.containsKey("iconUrl")) {
            this.field_iconUrl = contentValues.getAsString("iconUrl");
            if (z16) {
                this.f251952g = true;
            }
        }
        if (contentValues.containsKey("panelUrl")) {
            this.field_panelUrl = contentValues.getAsString("panelUrl");
            if (z16) {
                this.f251953h = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
