package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class k8 extends ht4.f0 {

    /* renamed from: m */
    public static final lt4.i0 f250579m;

    /* renamed from: n */
    public static final String[] f250580n;

    /* renamed from: o */
    public static final int f250581o;

    /* renamed from: p */
    public static final int f250582p;

    /* renamed from: q */
    public static final int f250583q;

    /* renamed from: r */
    public static final int f250584r;

    /* renamed from: s */
    public static final int f250585s;

    /* renamed from: t */
    public static final int f250586t;

    /* renamed from: u */
    public static final int f250587u;

    /* renamed from: v */
    public static final ht4.e0 f250588v;

    /* renamed from: w */
    public static final kt4.e f250589w;
    public String field_acctTypeId;
    public wq4.c8 field_appRec;
    public String field_appid;
    public String field_language;
    public int field_subType;
    public long field_updateTime;

    /* renamed from: d */
    public boolean f250590d = true;

    /* renamed from: e */
    public boolean f250591e = true;

    /* renamed from: f */
    public boolean f250592f = true;

    /* renamed from: g */
    public boolean f250593g = true;

    /* renamed from: h */
    public boolean f250594h = true;

    /* renamed from: i */
    public boolean f250595i = true;

    static {
        lt4.i0 i0Var = new lt4.i0("OpenIMAppIdInfo");
        f250579m = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f250580n = new String[0];
        f250581o = 93029116;
        f250582p = -1613589672;
        f250583q = -1411086673;
        f250584r = -295931082;
        f250585s = -1595499544;
        f250586t = -1868521062;
        f250587u = 108705909;
        f250588v = initAutoDBInfo(k8.class);
        f250589w = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[6];
        String[] strArr = new String[7];
        e0Var.f264827c = strArr;
        strArr[0] = "appid";
        e0Var.f264828d.put("appid", "TEXT");
        e0Var.f264827c[1] = FFmpegMetadataRetriever.METADATA_KEY_LANGUAGE;
        e0Var.f264828d.put(FFmpegMetadataRetriever.METADATA_KEY_LANGUAGE, "TEXT");
        e0Var.f264827c[2] = "appRec";
        e0Var.f264828d.put("appRec", "BLOB");
        e0Var.f264827c[3] = d4.COL_UPDATETIME;
        e0Var.f264828d.put(d4.COL_UPDATETIME, "LONG default '0' ");
        e0Var.f264827c[4] = "acctTypeId";
        e0Var.f264828d.put("acctTypeId", "TEXT");
        e0Var.f264827c[5] = "subType";
        e0Var.f264828d.put("subType", "INTEGER default '0' ");
        e0Var.f264827c[6] = "rowid";
        e0Var.f264829e = " appid TEXT,  language TEXT,  appRec BLOB,  updateTime LONG default '0' ,  acctTypeId TEXT,  subType INTEGER default '0' ";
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
            if (f250581o == iHashCode) {
                try {
                    this.field_appid = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOpenIMAppIdInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250582p == iHashCode) {
                try {
                    this.field_language = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOpenIMAppIdInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250583q == iHashCode) {
                try {
                    byte[] blob = cursor.getBlob(i16);
                    if (blob != null && blob.length > 0) {
                        this.field_appRec = (wq4.c8) new wq4.c8().parseFrom(blob);
                    }
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOpenIMAppIdInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250584r == iHashCode) {
                try {
                    this.field_updateTime = cursor.getLong(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOpenIMAppIdInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250585s == iHashCode) {
                try {
                    this.field_acctTypeId = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOpenIMAppIdInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250586t == iHashCode) {
                try {
                    this.field_subType = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOpenIMAppIdInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250587u == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f250590d) {
            contentValues.put("appid", this.field_appid);
        }
        if (this.f250591e) {
            contentValues.put(FFmpegMetadataRetriever.METADATA_KEY_LANGUAGE, this.field_language);
        }
        if (this.f250592f) {
            wq4.c8 c8Var = this.field_appRec;
            if (c8Var != null) {
                try {
                    contentValues.put("appRec", c8Var.toByteArray());
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseOpenIMAppIdInfo", e16.getMessage(), null);
                }
            } else {
                contentValues.put("appRec", (byte[]) null);
            }
        }
        if (this.f250593g) {
            contentValues.put(d4.COL_UPDATETIME, Long.valueOf(this.field_updateTime));
        }
        if (this.f250594h) {
            contentValues.put("acctTypeId", this.field_acctTypeId);
        }
        if (this.f250595i) {
            contentValues.put("subType", Integer.valueOf(this.field_subType));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseOpenIMAppIdInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS OpenIMAppIdInfo ( ");
        ht4.e0 e0Var = f250588v;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f250580n) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseOpenIMAppIdInfo", "createTableSql %s", str2);
            i0Var.i("OpenIMAppIdInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "OpenIMAppIdInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseOpenIMAppIdInfo", "updateTableSql %s", str3);
            i0Var.i("OpenIMAppIdInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseOpenIMAppIdInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f250588v;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f250589w;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f250579m;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f250579m.f300486a;
    }

    @Override // ht4.f0
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            oy0.f.b(jSONObject, "appid", this.field_appid);
            oy0.f.b(jSONObject, FFmpegMetadataRetriever.METADATA_KEY_LANGUAGE, this.field_language);
            oy0.f.b(jSONObject, "appRec", this.field_appRec);
            oy0.f.b(jSONObject, d4.COL_UPDATETIME, Long.valueOf(this.field_updateTime));
            oy0.f.b(jSONObject, "acctTypeId", this.field_acctTypeId);
            oy0.f.b(jSONObject, "subType", Integer.valueOf(this.field_subType));
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("appid")) {
            this.field_appid = contentValues.getAsString("appid");
            if (z16) {
                this.f250590d = true;
            }
        }
        if (contentValues.containsKey(FFmpegMetadataRetriever.METADATA_KEY_LANGUAGE)) {
            this.field_language = contentValues.getAsString(FFmpegMetadataRetriever.METADATA_KEY_LANGUAGE);
            if (z16) {
                this.f250591e = true;
            }
        }
        if (contentValues.containsKey("appRec")) {
            try {
                byte[] asByteArray = contentValues.getAsByteArray("appRec");
                if (asByteArray != null && asByteArray.length > 0) {
                    this.field_appRec = (wq4.c8) new wq4.c8().parseFrom(asByteArray);
                    if (z16) {
                        this.f250592f = true;
                    }
                }
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseOpenIMAppIdInfo", e16.getMessage(), null);
            }
        }
        if (contentValues.containsKey(d4.COL_UPDATETIME)) {
            this.field_updateTime = contentValues.getAsLong(d4.COL_UPDATETIME).longValue();
            if (z16) {
                this.f250593g = true;
            }
        }
        if (contentValues.containsKey("acctTypeId")) {
            this.field_acctTypeId = contentValues.getAsString("acctTypeId");
            if (z16) {
                this.f250594h = true;
            }
        }
        if (contentValues.containsKey("subType")) {
            this.field_subType = contentValues.getAsInteger("subType").intValue();
            if (z16) {
                this.f250595i = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
