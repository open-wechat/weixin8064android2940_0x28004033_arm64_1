package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class j6 extends ht4.f0 {

    /* renamed from: n, reason: collision with root package name */
    public static final lt4.i0 f250338n;

    /* renamed from: o, reason: collision with root package name */
    public static final String[] f250339o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f250340p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f250341q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f250342r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f250343s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f250344t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f250345u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f250346v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f250347w;

    /* renamed from: x, reason: collision with root package name */
    public static final ht4.e0 f250348x;

    /* renamed from: y, reason: collision with root package name */
    public static final kt4.e f250349y;
    public String field_content;
    public String field_descUrl;
    public short field_isRead;
    public int field_msgType;
    public long field_pushTime;
    public long field_svrId;
    public String field_title;

    /* renamed from: d, reason: collision with root package name */
    public boolean f250350d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f250351e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f250352f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f250353g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f250354h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f250355i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f250356m = true;

    static {
        lt4.i0 i0Var = new lt4.i0("IPCallMsg");
        f250338n = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f250339o = new String[0];
        f250340p = 109832170;
        f250341q = -1180158496;
        f250342r = 110371416;
        f250343s = 951530617;
        f250344t = 1775982855;
        f250345u = 1343750747;
        f250346v = 1556838686;
        f250347w = 108705909;
        f250348x = initAutoDBInfo(j6.class);
        f250349y = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[7];
        String[] strArr = new String[8];
        e0Var.f264827c = strArr;
        strArr[0] = "svrId";
        e0Var.f264828d.put("svrId", "LONG PRIMARY KEY ");
        e0Var.f264826b = "svrId";
        e0Var.f264827c[1] = "isRead";
        e0Var.f264828d.put("isRead", "SHORT default '0' ");
        e0Var.f264827c[2] = FFmpegMetadataRetriever.METADATA_KEY_TITLE;
        e0Var.f264828d.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "TEXT");
        e0Var.f264827c[3] = "content";
        e0Var.f264828d.put("content", "TEXT");
        e0Var.f264827c[4] = "pushTime";
        e0Var.f264828d.put("pushTime", "LONG");
        e0Var.f264827c[5] = "msgType";
        e0Var.f264828d.put("msgType", "INTEGER");
        e0Var.f264827c[6] = "descUrl";
        e0Var.f264828d.put("descUrl", "TEXT");
        e0Var.f264827c[7] = "rowid";
        e0Var.f264829e = " svrId LONG PRIMARY KEY ,  isRead SHORT default '0' ,  title TEXT,  content TEXT,  pushTime LONG,  msgType INTEGER,  descUrl TEXT";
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
            if (f250340p == iHashCode) {
                try {
                    this.field_svrId = cursor.getLong(i16);
                    this.f250350d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseIPCallMsg", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250341q == iHashCode) {
                try {
                    this.field_isRead = cursor.getShort(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseIPCallMsg", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250342r == iHashCode) {
                try {
                    this.field_title = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseIPCallMsg", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250343s == iHashCode) {
                try {
                    this.field_content = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseIPCallMsg", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250344t == iHashCode) {
                try {
                    this.field_pushTime = cursor.getLong(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseIPCallMsg", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250345u == iHashCode) {
                try {
                    this.field_msgType = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseIPCallMsg", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250346v == iHashCode) {
                try {
                    this.field_descUrl = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseIPCallMsg", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250347w == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f250350d) {
            contentValues.put("svrId", Long.valueOf(this.field_svrId));
        }
        if (this.f250351e) {
            contentValues.put("isRead", Short.valueOf(this.field_isRead));
        }
        if (this.f250352f) {
            contentValues.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, this.field_title);
        }
        if (this.f250353g) {
            contentValues.put("content", this.field_content);
        }
        if (this.f250354h) {
            contentValues.put("pushTime", Long.valueOf(this.field_pushTime));
        }
        if (this.f250355i) {
            contentValues.put("msgType", Integer.valueOf(this.field_msgType));
        }
        if (this.f250356m) {
            contentValues.put("descUrl", this.field_descUrl);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseIPCallMsg", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS IPCallMsg ( ");
        ht4.e0 e0Var = f250348x;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f250339o) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseIPCallMsg", "createTableSql %s", str2);
            i0Var.i("IPCallMsg", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "IPCallMsg", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseIPCallMsg", "updateTableSql %s", str3);
            i0Var.i("IPCallMsg", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseIPCallMsg", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f250348x;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f250349y;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.field_svrId);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f250338n;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f250338n.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("svrId")) {
            this.field_svrId = contentValues.getAsLong("svrId").longValue();
            if (z16) {
                this.f250350d = true;
            }
        }
        if (contentValues.containsKey("isRead")) {
            this.field_isRead = contentValues.getAsShort("isRead").shortValue();
            if (z16) {
                this.f250351e = true;
            }
        }
        if (contentValues.containsKey(FFmpegMetadataRetriever.METADATA_KEY_TITLE)) {
            this.field_title = contentValues.getAsString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            if (z16) {
                this.f250352f = true;
            }
        }
        if (contentValues.containsKey("content")) {
            this.field_content = contentValues.getAsString("content");
            if (z16) {
                this.f250353g = true;
            }
        }
        if (contentValues.containsKey("pushTime")) {
            this.field_pushTime = contentValues.getAsLong("pushTime").longValue();
            if (z16) {
                this.f250354h = true;
            }
        }
        if (contentValues.containsKey("msgType")) {
            this.field_msgType = contentValues.getAsInteger("msgType").intValue();
            if (z16) {
                this.f250355i = true;
            }
        }
        if (contentValues.containsKey("descUrl")) {
            this.field_descUrl = contentValues.getAsString("descUrl");
            if (z16) {
                this.f250356m = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
