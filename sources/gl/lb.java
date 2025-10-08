package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class lb extends ht4.f0 {

    /* renamed from: g, reason: collision with root package name */
    public static final lt4.i0 f250832g;

    /* renamed from: h, reason: collision with root package name */
    public static final String[] f250833h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f250834i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f250835m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f250836n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f250837o;

    /* renamed from: p, reason: collision with root package name */
    public static final ht4.e0 f250838p;

    /* renamed from: q, reason: collision with root package name */
    public static final kt4.e f250839q;

    /* renamed from: d, reason: collision with root package name */
    public boolean f250840d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f250841e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f250842f = true;
    public String field_cmsgId;
    public String field_content;
    public long field_msgId;

    static {
        lt4.i0 i0Var = new lt4.i0("VoiceTransText");
        f250832g = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f250833h = new String[0];
        f250834i = 104191100;
        f250835m = -1356490247;
        f250836n = 951530617;
        f250837o = 108705909;
        f250838p = initAutoDBInfo(lb.class);
        f250839q = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[3];
        String[] strArr = new String[4];
        e0Var.f264827c = strArr;
        strArr[0] = "msgId";
        e0Var.f264828d.put("msgId", "LONG PRIMARY KEY ");
        e0Var.f264826b = "msgId";
        e0Var.f264827c[1] = "cmsgId";
        e0Var.f264828d.put("cmsgId", "TEXT");
        e0Var.f264827c[2] = "content";
        e0Var.f264828d.put("content", "TEXT default '' ");
        e0Var.f264827c[3] = "rowid";
        e0Var.f264829e = " msgId LONG PRIMARY KEY ,  cmsgId TEXT,  content TEXT default '' ";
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
            if (f250834i == iHashCode) {
                try {
                    this.field_msgId = cursor.getLong(i16);
                    this.f250840d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVoiceTransText", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250835m == iHashCode) {
                try {
                    this.field_cmsgId = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVoiceTransText", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250836n == iHashCode) {
                try {
                    this.field_content = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVoiceTransText", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250837o == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f250840d) {
            contentValues.put("msgId", Long.valueOf(this.field_msgId));
        }
        if (this.f250841e) {
            contentValues.put("cmsgId", this.field_cmsgId);
        }
        if (this.field_content == null) {
            this.field_content = "";
        }
        if (this.f250842f) {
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseVoiceTransText", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS VoiceTransText ( ");
        ht4.e0 e0Var = f250838p;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f250833h) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseVoiceTransText", "createTableSql %s", str2);
            i0Var.i("VoiceTransText", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "VoiceTransText", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseVoiceTransText", "updateTableSql %s", str3);
            i0Var.i("VoiceTransText", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseVoiceTransText", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f250838p;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f250839q;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.field_msgId);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f250832g;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f250832g.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("msgId")) {
            this.field_msgId = contentValues.getAsLong("msgId").longValue();
            if (z16) {
                this.f250840d = true;
            }
        }
        if (contentValues.containsKey("cmsgId")) {
            this.field_cmsgId = contentValues.getAsString("cmsgId");
            if (z16) {
                this.f250841e = true;
            }
        }
        if (contentValues.containsKey("content")) {
            this.field_content = contentValues.getAsString("content");
            if (z16) {
                this.f250842f = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
