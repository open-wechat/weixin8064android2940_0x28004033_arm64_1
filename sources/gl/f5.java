package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class f5 extends ht4.f0 {

    /* renamed from: n */
    public static final lt4.i0 f249389n;

    /* renamed from: o */
    public static final String[] f249390o;

    /* renamed from: p */
    public static final int f249391p;

    /* renamed from: q */
    public static final int f249392q;

    /* renamed from: r */
    public static final int f249393r;

    /* renamed from: s */
    public static final int f249394s;

    /* renamed from: t */
    public static final int f249395t;

    /* renamed from: u */
    public static final int f249396u;

    /* renamed from: v */
    public static final int f249397v;

    /* renamed from: w */
    public static final int f249398w;

    /* renamed from: x */
    public static final ht4.e0 f249399x;

    /* renamed from: y */
    public static final kt4.e f249400y;
    public String field_appId;
    public String field_description;
    public long field_msgId;
    public String field_source;
    public String field_title;
    public int field_type;
    public String field_xml;

    /* renamed from: d */
    public boolean f249401d = true;

    /* renamed from: e */
    public boolean f249402e = true;

    /* renamed from: f */
    public boolean f249403f = true;

    /* renamed from: g */
    public boolean f249404g = true;

    /* renamed from: h */
    public boolean f249405h = true;

    /* renamed from: i */
    public boolean f249406i = true;

    /* renamed from: m */
    public boolean f249407m = true;

    static {
        lt4.i0 i0Var = new lt4.i0("GameLifeAppMessage");
        f249389n = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f249390o = new String[0];
        f249391p = 104191100;
        f249392q = 118807;
        f249393r = 93028124;
        f249394s = 110371416;
        f249395t = -1724546052;
        f249396u = -896505829;
        f249397v = 3575610;
        f249398w = 108705909;
        f249399x = initAutoDBInfo(f5.class);
        f249400y = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[7];
        String[] strArr = new String[8];
        e0Var.f264827c = strArr;
        strArr[0] = "msgId";
        e0Var.f264828d.put("msgId", "LONG default '0'  PRIMARY KEY ");
        e0Var.f264826b = "msgId";
        e0Var.f264827c[1] = "xml";
        e0Var.f264828d.put("xml", "TEXT");
        e0Var.f264827c[2] = "appId";
        e0Var.f264828d.put("appId", "TEXT");
        e0Var.f264827c[3] = FFmpegMetadataRetriever.METADATA_KEY_TITLE;
        e0Var.f264828d.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "TEXT");
        e0Var.f264827c[4] = "description";
        e0Var.f264828d.put("description", "TEXT");
        e0Var.f264827c[5] = oa.b.SOURCE;
        e0Var.f264828d.put(oa.b.SOURCE, "TEXT");
        e0Var.f264827c[6] = "type";
        e0Var.f264828d.put("type", "INTEGER");
        e0Var.f264827c[7] = "rowid";
        e0Var.f264829e = " msgId LONG default '0'  PRIMARY KEY ,  xml TEXT,  appId TEXT,  title TEXT,  description TEXT,  source TEXT,  type INTEGER";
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
            if (f249391p == iHashCode) {
                try {
                    this.field_msgId = cursor.getLong(i16);
                    this.f249401d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameLifeAppMessage", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249392q == iHashCode) {
                try {
                    this.field_xml = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameLifeAppMessage", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249393r == iHashCode) {
                try {
                    this.field_appId = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameLifeAppMessage", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249394s == iHashCode) {
                try {
                    this.field_title = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameLifeAppMessage", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249395t == iHashCode) {
                try {
                    this.field_description = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameLifeAppMessage", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249396u == iHashCode) {
                try {
                    this.field_source = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameLifeAppMessage", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249397v == iHashCode) {
                try {
                    this.field_type = cursor.getInt(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameLifeAppMessage", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249398w == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f249401d) {
            contentValues.put("msgId", Long.valueOf(this.field_msgId));
        }
        if (this.f249402e) {
            contentValues.put("xml", this.field_xml);
        }
        if (this.f249403f) {
            contentValues.put("appId", this.field_appId);
        }
        if (this.f249404g) {
            contentValues.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, this.field_title);
        }
        if (this.f249405h) {
            contentValues.put("description", this.field_description);
        }
        if (this.f249406i) {
            contentValues.put(oa.b.SOURCE, this.field_source);
        }
        if (this.f249407m) {
            contentValues.put("type", Integer.valueOf(this.field_type));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseGameLifeAppMessage", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS GameLifeAppMessage ( ");
        ht4.e0 e0Var = f249399x;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f249390o) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGameLifeAppMessage", "createTableSql %s", str2);
            i0Var.i("GameLifeAppMessage", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "GameLifeAppMessage", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGameLifeAppMessage", "updateTableSql %s", str3);
            i0Var.i("GameLifeAppMessage", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGameLifeAppMessage", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f249399x;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f249400y;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.field_msgId);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f249389n;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f249389n.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("msgId")) {
            this.field_msgId = contentValues.getAsLong("msgId").longValue();
            if (z16) {
                this.f249401d = true;
            }
        }
        if (contentValues.containsKey("xml")) {
            this.field_xml = contentValues.getAsString("xml");
            if (z16) {
                this.f249402e = true;
            }
        }
        if (contentValues.containsKey("appId")) {
            this.field_appId = contentValues.getAsString("appId");
            if (z16) {
                this.f249403f = true;
            }
        }
        if (contentValues.containsKey(FFmpegMetadataRetriever.METADATA_KEY_TITLE)) {
            this.field_title = contentValues.getAsString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            if (z16) {
                this.f249404g = true;
            }
        }
        if (contentValues.containsKey("description")) {
            this.field_description = contentValues.getAsString("description");
            if (z16) {
                this.f249405h = true;
            }
        }
        if (contentValues.containsKey(oa.b.SOURCE)) {
            this.field_source = contentValues.getAsString(oa.b.SOURCE);
            if (z16) {
                this.f249406i = true;
            }
        }
        if (contentValues.containsKey("type")) {
            this.field_type = contentValues.getAsInteger("type").intValue();
            if (z16) {
                this.f249407m = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
