package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class r7 extends ht4.f0 {

    /* renamed from: f */
    public static final lt4.i0 f252253f;

    /* renamed from: g */
    public static final String[] f252254g;

    /* renamed from: h */
    public static final int f252255h;

    /* renamed from: i */
    public static final int f252256i;

    /* renamed from: m */
    public static final int f252257m;

    /* renamed from: n */
    public static final ht4.e0 f252258n;

    /* renamed from: o */
    public static final kt4.e f252259o;

    /* renamed from: d */
    public boolean f252260d = true;

    /* renamed from: e */
    public boolean f252261e = true;
    public int field_count;
    public String field_date;

    static {
        lt4.i0 i0Var = new lt4.i0("MMStoryHistoryItem");
        f252253f = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f252254g = new String[0];
        f252255h = 3076014;
        f252256i = 94851343;
        f252257m = 108705909;
        f252258n = initAutoDBInfo(r7.class);
        f252259o = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[2];
        String[] strArr = new String[3];
        e0Var.f264827c = strArr;
        strArr[0] = FFmpegMetadataRetriever.METADATA_KEY_DATE;
        e0Var.f264828d.put(FFmpegMetadataRetriever.METADATA_KEY_DATE, "TEXT");
        e0Var.f264827c[1] = "count";
        e0Var.f264828d.put("count", "INTEGER");
        e0Var.f264827c[2] = "rowid";
        e0Var.f264829e = " date TEXT,  count INTEGER";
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
            if (f252255h == iHashCode) {
                try {
                    this.field_date = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMMStoryHistoryItem", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252256i == iHashCode) {
                try {
                    this.field_count = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMMStoryHistoryItem", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252257m == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f252260d) {
            contentValues.put(FFmpegMetadataRetriever.METADATA_KEY_DATE, this.field_date);
        }
        if (this.f252261e) {
            contentValues.put("count", Integer.valueOf(this.field_count));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseMMStoryHistoryItem", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS MMStoryHistoryItem ( ");
        ht4.e0 e0Var = f252258n;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f252254g) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseMMStoryHistoryItem", "createTableSql %s", str2);
            i0Var.i("MMStoryHistoryItem", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "MMStoryHistoryItem", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseMMStoryHistoryItem", "updateTableSql %s", str3);
            i0Var.i("MMStoryHistoryItem", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseMMStoryHistoryItem", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f252258n;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f252259o;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f252253f;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f252253f.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey(FFmpegMetadataRetriever.METADATA_KEY_DATE)) {
            this.field_date = contentValues.getAsString(FFmpegMetadataRetriever.METADATA_KEY_DATE);
            if (z16) {
                this.f252260d = true;
            }
        }
        if (contentValues.containsKey("count")) {
            this.field_count = contentValues.getAsInteger("count").intValue();
            if (z16) {
                this.f252261e = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
