package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class c6 extends ht4.f0 {

    /* renamed from: g, reason: collision with root package name */
    public static final lt4.i0 f248704g;

    /* renamed from: h, reason: collision with root package name */
    public static final String[] f248705h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f248706i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f248707m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f248708n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f248709o;

    /* renamed from: p, reason: collision with root package name */
    public static final ht4.e0 f248710p;

    /* renamed from: q, reason: collision with root package name */
    public static final kt4.e f248711q;

    /* renamed from: d, reason: collision with root package name */
    public boolean f248712d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f248713e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f248714f = true;
    public String field_appusername;
    public int field_score;
    public String field_title;

    static {
        lt4.i0 i0Var = new lt4.i0("HardDeviceProfileRankDetail");
        f248704g = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f248705h = new String[0];
        f248706i = 417550839;
        f248707m = 110371416;
        f248708n = 109264530;
        f248709o = 108705909;
        f248710p = initAutoDBInfo(c6.class);
        f248711q = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[3];
        String[] strArr = new String[4];
        e0Var.f264827c = strArr;
        strArr[0] = "appusername";
        e0Var.f264828d.put("appusername", "TEXT");
        e0Var.f264827c[1] = FFmpegMetadataRetriever.METADATA_KEY_TITLE;
        e0Var.f264828d.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "TEXT");
        e0Var.f264827c[2] = oa.b.SCORE;
        e0Var.f264828d.put(oa.b.SCORE, "INTEGER");
        e0Var.f264827c[3] = "rowid";
        e0Var.f264829e = " appusername TEXT,  title TEXT,  score INTEGER";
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
            if (f248706i == iHashCode) {
                try {
                    this.field_appusername = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseHardDeviceProfileRankDetail", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248707m == iHashCode) {
                try {
                    this.field_title = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseHardDeviceProfileRankDetail", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248708n == iHashCode) {
                try {
                    this.field_score = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseHardDeviceProfileRankDetail", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248709o == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f248712d) {
            contentValues.put("appusername", this.field_appusername);
        }
        if (this.f248713e) {
            contentValues.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, this.field_title);
        }
        if (this.f248714f) {
            contentValues.put(oa.b.SCORE, Integer.valueOf(this.field_score));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseHardDeviceProfileRankDetail", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS HardDeviceProfileRankDetail ( ");
        ht4.e0 e0Var = f248710p;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f248705h) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseHardDeviceProfileRankDetail", "createTableSql %s", str2);
            i0Var.i("HardDeviceProfileRankDetail", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "HardDeviceProfileRankDetail", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseHardDeviceProfileRankDetail", "updateTableSql %s", str3);
            i0Var.i("HardDeviceProfileRankDetail", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseHardDeviceProfileRankDetail", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f248710p;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f248711q;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f248704g;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f248704g.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("appusername")) {
            this.field_appusername = contentValues.getAsString("appusername");
            if (z16) {
                this.f248712d = true;
            }
        }
        if (contentValues.containsKey(FFmpegMetadataRetriever.METADATA_KEY_TITLE)) {
            this.field_title = contentValues.getAsString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            if (z16) {
                this.f248713e = true;
            }
        }
        if (contentValues.containsKey(oa.b.SCORE)) {
            this.field_score = contentValues.getAsInteger(oa.b.SCORE).intValue();
            if (z16) {
                this.f248714f = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
