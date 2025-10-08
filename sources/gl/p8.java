package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.lang.reflect.Field;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class p8 extends ht4.f0 {

    /* renamed from: n */
    public static final lt4.i0 f251819n;

    /* renamed from: o */
    public static final String[] f251820o;

    /* renamed from: p */
    public static final int f251821p;

    /* renamed from: q */
    public static final int f251822q;

    /* renamed from: r */
    public static final int f251823r;

    /* renamed from: s */
    public static final int f251824s;

    /* renamed from: t */
    public static final int f251825t;

    /* renamed from: u */
    public static final int f251826u;

    /* renamed from: v */
    public static final int f251827v;

    /* renamed from: w */
    public static final int f251828w;

    /* renamed from: x */
    public static final ht4.e0 f251829x;

    /* renamed from: y */
    public static final kt4.e f251830y;
    public String field_appid;
    public String field_language;
    public String field_pinyin;
    public String field_quanpin;
    public long field_updateTime;
    public String field_wording;
    public String field_wordingId;

    /* renamed from: d */
    public boolean f251831d = true;

    /* renamed from: e */
    public boolean f251832e = true;

    /* renamed from: f */
    public boolean f251833f = true;

    /* renamed from: g */
    public boolean f251834g = true;

    /* renamed from: h */
    public boolean f251835h = true;

    /* renamed from: i */
    public boolean f251836i = true;

    /* renamed from: m */
    public boolean f251837m = true;

    static {
        lt4.i0 i0Var = new lt4.i0("OpenIMWordingInfo");
        f251819n = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f251820o = new String[0];
        f251821p = 93029116;
        f251822q = 899170259;
        f251823r = -1613589672;
        f251824s = 1524956312;
        f251825t = -988136023;
        f251826u = 651281060;
        f251827v = -295931082;
        f251828w = 108705909;
        f251829x = initAutoDBInfo(p8.class);
        f251830y = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[7];
        String[] strArr = new String[8];
        e0Var.f264827c = strArr;
        strArr[0] = "appid";
        e0Var.f264828d.put("appid", "TEXT");
        e0Var.f264827c[1] = "wordingId";
        e0Var.f264828d.put("wordingId", "TEXT");
        e0Var.f264827c[2] = FFmpegMetadataRetriever.METADATA_KEY_LANGUAGE;
        e0Var.f264828d.put(FFmpegMetadataRetriever.METADATA_KEY_LANGUAGE, "TEXT");
        e0Var.f264827c[3] = "wording";
        e0Var.f264828d.put("wording", "TEXT");
        e0Var.f264827c[4] = "pinyin";
        e0Var.f264828d.put("pinyin", "TEXT");
        e0Var.f264827c[5] = "quanpin";
        e0Var.f264828d.put("quanpin", "TEXT");
        e0Var.f264827c[6] = d4.COL_UPDATETIME;
        e0Var.f264828d.put(d4.COL_UPDATETIME, "LONG default '0' ");
        e0Var.f264827c[7] = "rowid";
        e0Var.f264829e = " appid TEXT,  wordingId TEXT,  language TEXT,  wording TEXT,  pinyin TEXT,  quanpin TEXT,  updateTime LONG default '0' ";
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
            if (f251821p == iHashCode) {
                try {
                    this.field_appid = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOpenIMWordingInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251822q == iHashCode) {
                try {
                    this.field_wordingId = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOpenIMWordingInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251823r == iHashCode) {
                try {
                    this.field_language = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOpenIMWordingInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251824s == iHashCode) {
                try {
                    this.field_wording = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOpenIMWordingInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251825t == iHashCode) {
                try {
                    this.field_pinyin = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOpenIMWordingInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251826u == iHashCode) {
                try {
                    this.field_quanpin = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOpenIMWordingInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251827v == iHashCode) {
                try {
                    this.field_updateTime = cursor.getLong(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOpenIMWordingInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251828w == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f251831d) {
            contentValues.put("appid", this.field_appid);
        }
        if (this.f251832e) {
            contentValues.put("wordingId", this.field_wordingId);
        }
        if (this.f251833f) {
            contentValues.put(FFmpegMetadataRetriever.METADATA_KEY_LANGUAGE, this.field_language);
        }
        if (this.f251834g) {
            contentValues.put("wording", this.field_wording);
        }
        if (this.f251835h) {
            contentValues.put("pinyin", this.field_pinyin);
        }
        if (this.f251836i) {
            contentValues.put("quanpin", this.field_quanpin);
        }
        if (this.f251837m) {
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseOpenIMWordingInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS OpenIMWordingInfo ( ");
        ht4.e0 e0Var = f251829x;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f251820o) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseOpenIMWordingInfo", "createTableSql %s", str2);
            i0Var.i("OpenIMWordingInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "OpenIMWordingInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseOpenIMWordingInfo", "updateTableSql %s", str3);
            i0Var.i("OpenIMWordingInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseOpenIMWordingInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f251829x;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f251830y;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f251819n;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f251819n.f300486a;
    }

    @Override // ht4.f0
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            oy0.f.b(jSONObject, "appid", this.field_appid);
            oy0.f.b(jSONObject, "wordingId", this.field_wordingId);
            oy0.f.b(jSONObject, FFmpegMetadataRetriever.METADATA_KEY_LANGUAGE, this.field_language);
            oy0.f.b(jSONObject, "wording", this.field_wording);
            oy0.f.b(jSONObject, "pinyin", this.field_pinyin);
            oy0.f.b(jSONObject, "quanpin", this.field_quanpin);
            oy0.f.b(jSONObject, d4.COL_UPDATETIME, Long.valueOf(this.field_updateTime));
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("appid")) {
            this.field_appid = contentValues.getAsString("appid");
            if (z16) {
                this.f251831d = true;
            }
        }
        if (contentValues.containsKey("wordingId")) {
            this.field_wordingId = contentValues.getAsString("wordingId");
            if (z16) {
                this.f251832e = true;
            }
        }
        if (contentValues.containsKey(FFmpegMetadataRetriever.METADATA_KEY_LANGUAGE)) {
            this.field_language = contentValues.getAsString(FFmpegMetadataRetriever.METADATA_KEY_LANGUAGE);
            if (z16) {
                this.f251833f = true;
            }
        }
        if (contentValues.containsKey("wording")) {
            this.field_wording = contentValues.getAsString("wording");
            if (z16) {
                this.f251834g = true;
            }
        }
        if (contentValues.containsKey("pinyin")) {
            this.field_pinyin = contentValues.getAsString("pinyin");
            if (z16) {
                this.f251835h = true;
            }
        }
        if (contentValues.containsKey("quanpin")) {
            this.field_quanpin = contentValues.getAsString("quanpin");
            if (z16) {
                this.f251836i = true;
            }
        }
        if (contentValues.containsKey(d4.COL_UPDATETIME)) {
            this.field_updateTime = contentValues.getAsLong(d4.COL_UPDATETIME).longValue();
            if (z16) {
                this.f251837m = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
