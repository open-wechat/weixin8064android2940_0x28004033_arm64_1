package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class v2 extends ht4.f0 {

    /* renamed from: f, reason: collision with root package name */
    public static final lt4.i0 f253058f;

    /* renamed from: g, reason: collision with root package name */
    public static final String[] f253059g;

    /* renamed from: h, reason: collision with root package name */
    public static final int f253060h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f253061i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f253062m;

    /* renamed from: n, reason: collision with root package name */
    public static final ht4.e0 f253063n;

    /* renamed from: o, reason: collision with root package name */
    public static final kt4.e f253064o;

    /* renamed from: d, reason: collision with root package name */
    public boolean f253065d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f253066e = true;
    public byte[] field_content;
    public String field_designerIDAndType;

    static {
        lt4.i0 i0Var = new lt4.i0("EmotionDesignerInfo");
        f253058f = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f253059g = new String[0];
        f253060h = 1569858955;
        f253061i = 951530617;
        f253062m = 108705909;
        f253063n = initAutoDBInfo(v2.class);
        f253064o = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[2];
        String[] strArr = new String[3];
        e0Var.f264827c = strArr;
        strArr[0] = "designerIDAndType";
        e0Var.f264828d.put("designerIDAndType", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "designerIDAndType";
        e0Var.f264827c[1] = "content";
        e0Var.f264828d.put("content", "BLOB default '' ");
        e0Var.f264827c[2] = "rowid";
        e0Var.f264829e = " designerIDAndType TEXT PRIMARY KEY ,  content BLOB default '' ";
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
            if (f253060h == iHashCode) {
                try {
                    this.field_designerIDAndType = cursor.getString(i16);
                    this.f253065d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmotionDesignerInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253061i == iHashCode) {
                try {
                    this.field_content = cursor.getBlob(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmotionDesignerInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253062m == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f253065d) {
            contentValues.put("designerIDAndType", this.field_designerIDAndType);
        }
        if (this.f253066e) {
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseEmotionDesignerInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS EmotionDesignerInfo ( ");
        ht4.e0 e0Var = f253063n;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f253059g) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseEmotionDesignerInfo", "createTableSql %s", str2);
            i0Var.i("EmotionDesignerInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "EmotionDesignerInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseEmotionDesignerInfo", "updateTableSql %s", str3);
            i0Var.i("EmotionDesignerInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseEmotionDesignerInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f253063n;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f253064o;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_designerIDAndType;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f253058f;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f253058f.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("designerIDAndType")) {
            this.field_designerIDAndType = contentValues.getAsString("designerIDAndType");
            if (z16) {
                this.f253065d = true;
            }
        }
        if (contentValues.containsKey("content")) {
            this.field_content = contentValues.getAsByteArray("content");
            if (z16) {
                this.f253066e = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
