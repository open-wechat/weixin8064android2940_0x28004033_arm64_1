package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class v9 extends ht4.f0 {

    /* renamed from: i */
    public static final lt4.i0 f253175i;

    /* renamed from: m */
    public static final lt4.a f253176m;

    /* renamed from: n */
    public static final lt4.a f253177n;

    /* renamed from: o */
    public static final lt4.a f253178o;

    /* renamed from: p */
    public static final String[] f253179p;

    /* renamed from: q */
    public static final int f253180q;

    /* renamed from: r */
    public static final int f253181r;

    /* renamed from: s */
    public static final int f253182s;

    /* renamed from: t */
    public static final int f253183t;

    /* renamed from: u */
    public static final int f253184u;

    /* renamed from: v */
    public static final int f253185v;

    /* renamed from: w */
    public static final ht4.e0 f253186w;

    /* renamed from: x */
    public static final kt4.e f253187x;
    public int field_foldCount;
    public long field_groupId;
    public long field_msgId;
    public int field_showStatus;
    public String field_title;

    /* renamed from: d */
    public boolean f253188d = true;

    /* renamed from: e */
    public boolean f253189e = true;

    /* renamed from: f */
    public boolean f253190f = true;

    /* renamed from: g */
    public boolean f253191g = true;

    /* renamed from: h */
    public boolean f253192h = true;

    static {
        lt4.i0 i0Var = new lt4.i0("ServiceNotifyAggregationMsg");
        f253175i = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f253176m = new lt4.a("msgId", "long", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f253177n = new lt4.a("groupId", "long", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f253178o = new lt4.a("showStatus", "int", tableName, "");
        f253179p = new String[0];
        f253180q = 104191100;
        f253181r = 496020878;
        f253182s = 293428218;
        f253183t = 110371416;
        f253184u = 782607695;
        f253185v = 108705909;
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[5];
        String[] strArr = new String[6];
        e0Var.f264827c = strArr;
        strArr[0] = "msgId";
        e0Var.f264828d.put("msgId", "LONG PRIMARY KEY ");
        e0Var.f264826b = "msgId";
        e0Var.f264827c[1] = "foldCount";
        e0Var.f264828d.put("foldCount", "INTEGER");
        e0Var.f264827c[2] = "groupId";
        e0Var.f264828d.put("groupId", "LONG");
        e0Var.f264827c[3] = FFmpegMetadataRetriever.METADATA_KEY_TITLE;
        e0Var.f264828d.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "TEXT");
        e0Var.f264827c[4] = "showStatus";
        e0Var.f264828d.put("showStatus", "INTEGER");
        e0Var.f264827c[5] = "rowid";
        e0Var.f264829e = " msgId LONG PRIMARY KEY ,  foldCount INTEGER,  groupId LONG,  title TEXT,  showStatus INTEGER";
        if (e0Var.f264826b == null) {
            e0Var.f264826b = "rowid";
        }
        f253186w = e0Var;
        f253187x = new kt4.e();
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
            if (f253180q == iHashCode) {
                try {
                    this.field_msgId = cursor.getLong(i16);
                    this.f253188d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseServiceNotifyAggregationMsg", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253181r == iHashCode) {
                try {
                    this.field_foldCount = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseServiceNotifyAggregationMsg", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253182s == iHashCode) {
                try {
                    this.field_groupId = cursor.getLong(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseServiceNotifyAggregationMsg", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253183t == iHashCode) {
                try {
                    this.field_title = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseServiceNotifyAggregationMsg", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253184u == iHashCode) {
                try {
                    this.field_showStatus = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseServiceNotifyAggregationMsg", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253185v == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f253188d) {
            contentValues.put("msgId", Long.valueOf(this.field_msgId));
        }
        if (this.f253189e) {
            contentValues.put("foldCount", Integer.valueOf(this.field_foldCount));
        }
        if (this.f253190f) {
            contentValues.put("groupId", Long.valueOf(this.field_groupId));
        }
        if (this.f253191g) {
            contentValues.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, this.field_title);
        }
        if (this.f253192h) {
            contentValues.put("showStatus", Integer.valueOf(this.field_showStatus));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseServiceNotifyAggregationMsg", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS ServiceNotifyAggregationMsg ( ");
        ht4.e0 e0Var = f253186w;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f253179p) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseServiceNotifyAggregationMsg", "createTableSql %s", str2);
            i0Var.i("ServiceNotifyAggregationMsg", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "ServiceNotifyAggregationMsg", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseServiceNotifyAggregationMsg", "updateTableSql %s", str3);
            i0Var.i("ServiceNotifyAggregationMsg", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseServiceNotifyAggregationMsg", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f253186w;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f253187x;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.field_msgId);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f253175i;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f253175i.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("msgId")) {
            this.field_msgId = contentValues.getAsLong("msgId").longValue();
            if (z16) {
                this.f253188d = true;
            }
        }
        if (contentValues.containsKey("foldCount")) {
            this.field_foldCount = contentValues.getAsInteger("foldCount").intValue();
            if (z16) {
                this.f253189e = true;
            }
        }
        if (contentValues.containsKey("groupId")) {
            this.field_groupId = contentValues.getAsLong("groupId").longValue();
            if (z16) {
                this.f253190f = true;
            }
        }
        if (contentValues.containsKey(FFmpegMetadataRetriever.METADATA_KEY_TITLE)) {
            this.field_title = contentValues.getAsString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            if (z16) {
                this.f253191g = true;
            }
        }
        if (contentValues.containsKey("showStatus")) {
            this.field_showStatus = contentValues.getAsInteger("showStatus").intValue();
            if (z16) {
                this.f253192h = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
