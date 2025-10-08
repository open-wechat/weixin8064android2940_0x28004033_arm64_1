package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.google.android.gms.measurement.AppMeasurement;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class a2 extends ht4.f0 {
    public static final int A;
    public static final int B;
    public static final ht4.e0 C;
    public static final kt4.e D;

    /* renamed from: p, reason: collision with root package name */
    public static final lt4.i0 f248120p;

    /* renamed from: q, reason: collision with root package name */
    public static final lt4.a f248121q;

    /* renamed from: r, reason: collision with root package name */
    public static final String[] f248122r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f248123s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f248124t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f248125u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f248126v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f248127w;

    /* renamed from: x, reason: collision with root package name */
    public static final int f248128x;

    /* renamed from: y, reason: collision with root package name */
    public static final int f248129y;

    /* renamed from: z, reason: collision with root package name */
    public static final int f248130z;
    public String field_chat_room_id;
    public String field_crop_label_id;
    public String field_hd_image_path;
    public String field_is_recognize;
    public String field_label_id;
    public long field_msg_id;
    public String field_ocr_result;
    public String field_origin_image_path;
    public long field_timestamp;

    /* renamed from: d, reason: collision with root package name */
    public boolean f248131d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f248132e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f248133f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f248134g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f248135h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f248136i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f248137m = true;

    /* renamed from: n, reason: collision with root package name */
    public boolean f248138n = true;

    /* renamed from: o, reason: collision with root package name */
    public boolean f248139o = true;

    static {
        lt4.i0 i0Var = new lt4.i0("ClsLabelInfo");
        f248120p = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f248121q = new lt4.a(AppMeasurement.Param.TIMESTAMP, "long", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f248122r = new String[]{"CREATE INDEX IF NOT EXISTS ClsLabelInfo_Room_Id ON ClsLabelInfo(chat_room_id)", "CREATE INDEX IF NOT EXISTS ClsLabelInfo_Is_Rec ON ClsLabelInfo(is_recognize)"};
        f248123s = 339796248;
        f248124t = -1065021799;
        f248125u = -1959256506;
        f248126v = -1448118507;
        f248127w = -296568226;
        f248128x = 55126294;
        f248129y = -780359764;
        f248130z = 885450562;
        A = -327408711;
        B = 108705909;
        C = initAutoDBInfo(a2.class);
        D = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[9];
        String[] strArr = new String[10];
        e0Var.f264827c = strArr;
        strArr[0] = "chat_room_id";
        e0Var.f264828d.put("chat_room_id", "TEXT");
        e0Var.f264827c[1] = "msg_id";
        e0Var.f264828d.put("msg_id", "LONG");
        e0Var.f264827c[2] = "label_id";
        e0Var.f264828d.put("label_id", "TEXT default '' ");
        e0Var.f264827c[3] = "crop_label_id";
        e0Var.f264828d.put("crop_label_id", "TEXT default '' ");
        e0Var.f264827c[4] = "ocr_result";
        e0Var.f264828d.put("ocr_result", "TEXT default '' ");
        e0Var.f264827c[5] = AppMeasurement.Param.TIMESTAMP;
        e0Var.f264828d.put(AppMeasurement.Param.TIMESTAMP, "LONG");
        e0Var.f264827c[6] = "hd_image_path";
        e0Var.f264828d.put("hd_image_path", "TEXT");
        e0Var.f264827c[7] = "origin_image_path";
        e0Var.f264828d.put("origin_image_path", "TEXT default ''  PRIMARY KEY ");
        e0Var.f264826b = "origin_image_path";
        e0Var.f264827c[8] = "is_recognize";
        e0Var.f264828d.put("is_recognize", "TEXT");
        e0Var.f264827c[9] = "rowid";
        e0Var.f264829e = " chat_room_id TEXT,  msg_id LONG,  label_id TEXT default '' ,  crop_label_id TEXT default '' ,  ocr_result TEXT default '' ,  timestamp LONG,  hd_image_path TEXT,  origin_image_path TEXT default ''  PRIMARY KEY ,  is_recognize TEXT";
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
            if (f248123s == iHashCode) {
                try {
                    this.field_chat_room_id = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseClsLabelInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248124t == iHashCode) {
                try {
                    this.field_msg_id = cursor.getLong(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseClsLabelInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248125u == iHashCode) {
                try {
                    this.field_label_id = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseClsLabelInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248126v == iHashCode) {
                try {
                    this.field_crop_label_id = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseClsLabelInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248127w == iHashCode) {
                try {
                    this.field_ocr_result = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseClsLabelInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248128x == iHashCode) {
                try {
                    this.field_timestamp = cursor.getLong(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseClsLabelInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248129y == iHashCode) {
                try {
                    this.field_hd_image_path = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseClsLabelInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248130z == iHashCode) {
                try {
                    this.field_origin_image_path = cursor.getString(i16);
                    this.f248138n = true;
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseClsLabelInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_is_recognize = cursor.getString(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseClsLabelInfo", th14, "convertFrom %s", columnNames[i16]);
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
        if (this.f248131d) {
            contentValues.put("chat_room_id", this.field_chat_room_id);
        }
        if (this.f248132e) {
            contentValues.put("msg_id", Long.valueOf(this.field_msg_id));
        }
        if (this.field_label_id == null) {
            this.field_label_id = "";
        }
        if (this.f248133f) {
            contentValues.put("label_id", this.field_label_id);
        }
        if (this.field_crop_label_id == null) {
            this.field_crop_label_id = "";
        }
        if (this.f248134g) {
            contentValues.put("crop_label_id", this.field_crop_label_id);
        }
        if (this.field_ocr_result == null) {
            this.field_ocr_result = "";
        }
        if (this.f248135h) {
            contentValues.put("ocr_result", this.field_ocr_result);
        }
        if (this.f248136i) {
            contentValues.put(AppMeasurement.Param.TIMESTAMP, Long.valueOf(this.field_timestamp));
        }
        if (this.f248137m) {
            contentValues.put("hd_image_path", this.field_hd_image_path);
        }
        if (this.field_origin_image_path == null) {
            this.field_origin_image_path = "";
        }
        if (this.f248138n) {
            contentValues.put("origin_image_path", this.field_origin_image_path);
        }
        if (this.f248139o) {
            contentValues.put("is_recognize", this.field_is_recognize);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseClsLabelInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS ClsLabelInfo ( ");
        ht4.e0 e0Var = C;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f248122r) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseClsLabelInfo", "createTableSql %s", str2);
            i0Var.i("ClsLabelInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "ClsLabelInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseClsLabelInfo", "updateTableSql %s", str3);
            i0Var.i("ClsLabelInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseClsLabelInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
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
        return this.field_origin_image_path;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f248120p;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f248120p.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("chat_room_id")) {
            this.field_chat_room_id = contentValues.getAsString("chat_room_id");
            if (z16) {
                this.f248131d = true;
            }
        }
        if (contentValues.containsKey("msg_id")) {
            this.field_msg_id = contentValues.getAsLong("msg_id").longValue();
            if (z16) {
                this.f248132e = true;
            }
        }
        if (contentValues.containsKey("label_id")) {
            this.field_label_id = contentValues.getAsString("label_id");
            if (z16) {
                this.f248133f = true;
            }
        }
        if (contentValues.containsKey("crop_label_id")) {
            this.field_crop_label_id = contentValues.getAsString("crop_label_id");
            if (z16) {
                this.f248134g = true;
            }
        }
        if (contentValues.containsKey("ocr_result")) {
            this.field_ocr_result = contentValues.getAsString("ocr_result");
            if (z16) {
                this.f248135h = true;
            }
        }
        if (contentValues.containsKey(AppMeasurement.Param.TIMESTAMP)) {
            this.field_timestamp = contentValues.getAsLong(AppMeasurement.Param.TIMESTAMP).longValue();
            if (z16) {
                this.f248136i = true;
            }
        }
        if (contentValues.containsKey("hd_image_path")) {
            this.field_hd_image_path = contentValues.getAsString("hd_image_path");
            if (z16) {
                this.f248137m = true;
            }
        }
        if (contentValues.containsKey("origin_image_path")) {
            this.field_origin_image_path = contentValues.getAsString("origin_image_path");
            if (z16) {
                this.f248138n = true;
            }
        }
        if (contentValues.containsKey("is_recognize")) {
            this.field_is_recognize = contentValues.getAsString("is_recognize");
            if (z16) {
                this.f248139o = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
