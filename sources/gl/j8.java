package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class j8 extends ht4.f0 {

    /* renamed from: h */
    public static final lt4.i0 f250376h;

    /* renamed from: i */
    public static final String[] f250377i;

    /* renamed from: m */
    public static final int f250378m;

    /* renamed from: n */
    public static final int f250379n;

    /* renamed from: o */
    public static final int f250380o;

    /* renamed from: p */
    public static final int f250381p;

    /* renamed from: q */
    public static final int f250382q;

    /* renamed from: r */
    public static final ht4.e0 f250383r;

    /* renamed from: s */
    public static final kt4.e f250384s;
    public wq4.j1 field_accTypeRec;
    public String field_acctTypeId;
    public String field_language;
    public long field_updateTime;

    /* renamed from: d */
    public boolean f250385d = true;

    /* renamed from: e */
    public boolean f250386e = true;

    /* renamed from: f */
    public boolean f250387f = true;

    /* renamed from: g */
    public boolean f250388g = true;

    static {
        lt4.i0 i0Var = new lt4.i0("OpenIMAccTypeInfo");
        f250376h = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f250377i = new String[0];
        f250378m = -1595499544;
        f250379n = -1613589672;
        f250380o = 1119775541;
        f250381p = -295931082;
        f250382q = 108705909;
        f250383r = initAutoDBInfo(j8.class);
        f250384s = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[4];
        String[] strArr = new String[5];
        e0Var.f264827c = strArr;
        strArr[0] = "acctTypeId";
        e0Var.f264828d.put("acctTypeId", "TEXT");
        e0Var.f264827c[1] = FFmpegMetadataRetriever.METADATA_KEY_LANGUAGE;
        e0Var.f264828d.put(FFmpegMetadataRetriever.METADATA_KEY_LANGUAGE, "TEXT");
        e0Var.f264827c[2] = "accTypeRec";
        e0Var.f264828d.put("accTypeRec", "BLOB");
        e0Var.f264827c[3] = d4.COL_UPDATETIME;
        e0Var.f264828d.put(d4.COL_UPDATETIME, "LONG default '0' ");
        e0Var.f264827c[4] = "rowid";
        e0Var.f264829e = " acctTypeId TEXT,  language TEXT,  accTypeRec BLOB,  updateTime LONG default '0' ";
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
            if (f250378m == iHashCode) {
                try {
                    this.field_acctTypeId = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOpenIMAccTypeInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250379n == iHashCode) {
                try {
                    this.field_language = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOpenIMAccTypeInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250380o == iHashCode) {
                try {
                    byte[] blob = cursor.getBlob(i16);
                    if (blob != null && blob.length > 0) {
                        this.field_accTypeRec = (wq4.j1) new wq4.j1().parseFrom(blob);
                    }
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOpenIMAccTypeInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250381p == iHashCode) {
                try {
                    this.field_updateTime = cursor.getLong(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOpenIMAccTypeInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250382q == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f250385d) {
            contentValues.put("acctTypeId", this.field_acctTypeId);
        }
        if (this.f250386e) {
            contentValues.put(FFmpegMetadataRetriever.METADATA_KEY_LANGUAGE, this.field_language);
        }
        if (this.f250387f) {
            wq4.j1 j1Var = this.field_accTypeRec;
            if (j1Var != null) {
                try {
                    contentValues.put("accTypeRec", j1Var.toByteArray());
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseOpenIMAccTypeInfo", e16.getMessage(), null);
                }
            } else {
                contentValues.put("accTypeRec", (byte[]) null);
            }
        }
        if (this.f250388g) {
            contentValues.put(d4.COL_UPDATETIME, Long.valueOf(this.field_updateTime));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseOpenIMAccTypeInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS OpenIMAccTypeInfo ( ");
        ht4.e0 e0Var = f250383r;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f250377i) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseOpenIMAccTypeInfo", "createTableSql %s", str2);
            i0Var.i("OpenIMAccTypeInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "OpenIMAccTypeInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseOpenIMAccTypeInfo", "updateTableSql %s", str3);
            i0Var.i("OpenIMAccTypeInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseOpenIMAccTypeInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f250383r;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f250384s;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f250376h;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f250376h.f300486a;
    }

    @Override // ht4.f0
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            oy0.f.b(jSONObject, "acctTypeId", this.field_acctTypeId);
            oy0.f.b(jSONObject, FFmpegMetadataRetriever.METADATA_KEY_LANGUAGE, this.field_language);
            oy0.f.b(jSONObject, "accTypeRec", this.field_accTypeRec);
            oy0.f.b(jSONObject, d4.COL_UPDATETIME, Long.valueOf(this.field_updateTime));
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("acctTypeId")) {
            this.field_acctTypeId = contentValues.getAsString("acctTypeId");
            if (z16) {
                this.f250385d = true;
            }
        }
        if (contentValues.containsKey(FFmpegMetadataRetriever.METADATA_KEY_LANGUAGE)) {
            this.field_language = contentValues.getAsString(FFmpegMetadataRetriever.METADATA_KEY_LANGUAGE);
            if (z16) {
                this.f250386e = true;
            }
        }
        if (contentValues.containsKey("accTypeRec")) {
            try {
                byte[] asByteArray = contentValues.getAsByteArray("accTypeRec");
                if (asByteArray != null && asByteArray.length > 0) {
                    this.field_accTypeRec = (wq4.j1) new wq4.j1().parseFrom(asByteArray);
                    if (z16) {
                        this.f250387f = true;
                    }
                }
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseOpenIMAccTypeInfo", e16.getMessage(), null);
            }
        }
        if (contentValues.containsKey(d4.COL_UPDATETIME)) {
            this.field_updateTime = contentValues.getAsLong(d4.COL_UPDATETIME).longValue();
            if (z16) {
                this.f250388g = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
