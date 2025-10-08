package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class n0 extends ht4.f0 {
    public static final int A;
    public static final int B;
    public static final ht4.e0 C;
    public static final kt4.e D;

    /* renamed from: p */
    public static final lt4.i0 f251104p;

    /* renamed from: q */
    public static final lt4.a f251105q;

    /* renamed from: r */
    public static final String[] f251106r;

    /* renamed from: s */
    public static final int f251107s;

    /* renamed from: t */
    public static final int f251108t;

    /* renamed from: u */
    public static final int f251109u;

    /* renamed from: v */
    public static final int f251110v;

    /* renamed from: w */
    public static final int f251111w;

    /* renamed from: x */
    public static final int f251112x;

    /* renamed from: y */
    public static final int f251113y;

    /* renamed from: z */
    public static final int f251114z;
    public String field_appId;
    public String field_description;
    public long field_msgId;
    public long field_msgSvrId;
    public String field_msgTalker;
    public String field_source;
    public String field_title;
    public int field_type;
    public String field_xml;

    /* renamed from: d */
    public boolean f251115d = true;

    /* renamed from: e */
    public boolean f251116e = true;

    /* renamed from: f */
    public boolean f251117f = true;

    /* renamed from: g */
    public boolean f251118g = true;

    /* renamed from: h */
    public boolean f251119h = true;

    /* renamed from: i */
    public boolean f251120i = true;

    /* renamed from: m */
    public boolean f251121m = true;

    /* renamed from: n */
    public boolean f251122n = true;

    /* renamed from: o */
    public boolean f251123o = true;

    static {
        lt4.i0 i0Var = new lt4.i0("AppMessage");
        f251104p = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f251105q = new lt4.a("msgId", "long", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f251106r = new String[0];
        f251107s = 104191100;
        f251108t = 118807;
        f251109u = 93028124;
        f251110v = 110371416;
        f251111w = -1724546052;
        f251112x = -896505829;
        f251113y = 3575610;
        f251114z = -1294411543;
        A = -1462962886;
        B = 108705909;
        C = initAutoDBInfo(n0.class);
        D = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[9];
        String[] strArr = new String[10];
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
        e0Var.f264827c[7] = "msgSvrId";
        e0Var.f264828d.put("msgSvrId", "LONG");
        e0Var.f264827c[8] = "msgTalker";
        e0Var.f264828d.put("msgTalker", "TEXT");
        e0Var.f264827c[9] = "rowid";
        e0Var.f264829e = " msgId LONG default '0'  PRIMARY KEY ,  xml TEXT,  appId TEXT,  title TEXT,  description TEXT,  source TEXT,  type INTEGER,  msgSvrId LONG,  msgTalker TEXT";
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
            if (f251107s == iHashCode) {
                try {
                    this.field_msgId = cursor.getLong(i16);
                    this.f251115d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppMessage", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251108t == iHashCode) {
                try {
                    this.field_xml = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppMessage", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251109u == iHashCode) {
                try {
                    this.field_appId = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppMessage", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251110v == iHashCode) {
                try {
                    this.field_title = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppMessage", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251111w == iHashCode) {
                try {
                    this.field_description = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppMessage", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251112x == iHashCode) {
                try {
                    this.field_source = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppMessage", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251113y == iHashCode) {
                try {
                    this.field_type = cursor.getInt(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppMessage", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251114z == iHashCode) {
                try {
                    this.field_msgSvrId = cursor.getLong(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppMessage", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_msgTalker = cursor.getString(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppMessage", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f251115d) {
            contentValues.put("msgId", Long.valueOf(this.field_msgId));
        }
        if (this.f251116e) {
            contentValues.put("xml", this.field_xml);
        }
        if (this.f251117f) {
            contentValues.put("appId", this.field_appId);
        }
        if (this.f251118g) {
            contentValues.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, this.field_title);
        }
        if (this.f251119h) {
            contentValues.put("description", this.field_description);
        }
        if (this.f251120i) {
            contentValues.put(oa.b.SOURCE, this.field_source);
        }
        if (this.f251121m) {
            contentValues.put("type", Integer.valueOf(this.field_type));
        }
        if (this.f251122n) {
            contentValues.put("msgSvrId", Long.valueOf(this.field_msgSvrId));
        }
        if (this.f251123o) {
            contentValues.put("msgTalker", this.field_msgTalker);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseAppMessage", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS AppMessage ( ");
        ht4.e0 e0Var = C;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f251106r) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppMessage", "createTableSql %s", str2);
            i0Var.i("AppMessage", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "AppMessage", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppMessage", "updateTableSql %s", str3);
            i0Var.i("AppMessage", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppMessage", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return C;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return D;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.field_msgId);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f251104p;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f251104p.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("msgId")) {
            this.field_msgId = contentValues.getAsLong("msgId").longValue();
            if (z16) {
                this.f251115d = true;
            }
        }
        if (contentValues.containsKey("xml")) {
            this.field_xml = contentValues.getAsString("xml");
            if (z16) {
                this.f251116e = true;
            }
        }
        if (contentValues.containsKey("appId")) {
            this.field_appId = contentValues.getAsString("appId");
            if (z16) {
                this.f251117f = true;
            }
        }
        if (contentValues.containsKey(FFmpegMetadataRetriever.METADATA_KEY_TITLE)) {
            this.field_title = contentValues.getAsString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            if (z16) {
                this.f251118g = true;
            }
        }
        if (contentValues.containsKey("description")) {
            this.field_description = contentValues.getAsString("description");
            if (z16) {
                this.f251119h = true;
            }
        }
        if (contentValues.containsKey(oa.b.SOURCE)) {
            this.field_source = contentValues.getAsString(oa.b.SOURCE);
            if (z16) {
                this.f251120i = true;
            }
        }
        if (contentValues.containsKey("type")) {
            this.field_type = contentValues.getAsInteger("type").intValue();
            if (z16) {
                this.f251121m = true;
            }
        }
        if (contentValues.containsKey("msgSvrId")) {
            this.field_msgSvrId = contentValues.getAsLong("msgSvrId").longValue();
            if (z16) {
                this.f251122n = true;
            }
        }
        if (contentValues.containsKey("msgTalker")) {
            this.field_msgTalker = contentValues.getAsString("msgTalker");
            if (z16) {
                this.f251123o = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
