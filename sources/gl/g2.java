package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class g2 extends ht4.f0 {

    /* renamed from: h, reason: collision with root package name */
    public static final lt4.i0 f249599h;

    /* renamed from: i, reason: collision with root package name */
    public static final String[] f249600i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f249601m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f249602n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f249603o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f249604p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f249605q;

    /* renamed from: r, reason: collision with root package name */
    public static final ht4.e0 f249606r;

    /* renamed from: s, reason: collision with root package name */
    public static final kt4.e f249607s;
    public String field_chat_room_id;
    public String field_crop_image_path;
    public String field_label_id;
    public String field_origin_image_path;

    /* renamed from: d, reason: collision with root package name */
    public boolean f249608d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f249609e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f249610f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f249611g = true;

    static {
        lt4.i0 i0Var = new lt4.i0("CropCenterLabelInfo");
        f249599h = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f249600i = new String[]{"CREATE INDEX IF NOT EXISTS CropCenterLabelInfo_Room_Id ON CropCenterLabelInfo(chat_room_id)"};
        f249601m = 339796248;
        f249602n = -1959256506;
        f249603o = 134444440;
        f249604p = 885450562;
        f249605q = 108705909;
        f249606r = initAutoDBInfo(g2.class);
        f249607s = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[4];
        String[] strArr = new String[5];
        e0Var.f264827c = strArr;
        strArr[0] = "chat_room_id";
        e0Var.f264828d.put("chat_room_id", "TEXT");
        e0Var.f264827c[1] = "label_id";
        e0Var.f264828d.put("label_id", "TEXT");
        e0Var.f264827c[2] = "crop_image_path";
        e0Var.f264828d.put("crop_image_path", "TEXT");
        e0Var.f264827c[3] = "origin_image_path";
        e0Var.f264828d.put("origin_image_path", "TEXT");
        e0Var.f264827c[4] = "rowid";
        e0Var.f264829e = " chat_room_id TEXT,  label_id TEXT,  crop_image_path TEXT,  origin_image_path TEXT";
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
            if (f249601m == iHashCode) {
                try {
                    this.field_chat_room_id = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCropCenterLabelInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249602n == iHashCode) {
                try {
                    this.field_label_id = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCropCenterLabelInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249603o == iHashCode) {
                try {
                    this.field_crop_image_path = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCropCenterLabelInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249604p == iHashCode) {
                try {
                    this.field_origin_image_path = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCropCenterLabelInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249605q == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f249608d) {
            contentValues.put("chat_room_id", this.field_chat_room_id);
        }
        if (this.f249609e) {
            contentValues.put("label_id", this.field_label_id);
        }
        if (this.f249610f) {
            contentValues.put("crop_image_path", this.field_crop_image_path);
        }
        if (this.f249611g) {
            contentValues.put("origin_image_path", this.field_origin_image_path);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseCropCenterLabelInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS CropCenterLabelInfo ( ");
        ht4.e0 e0Var = f249606r;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f249600i) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseCropCenterLabelInfo", "createTableSql %s", str2);
            i0Var.i("CropCenterLabelInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "CropCenterLabelInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseCropCenterLabelInfo", "updateTableSql %s", str3);
            i0Var.i("CropCenterLabelInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseCropCenterLabelInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f249606r;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f249607s;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f249599h;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f249599h.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("chat_room_id")) {
            this.field_chat_room_id = contentValues.getAsString("chat_room_id");
            if (z16) {
                this.f249608d = true;
            }
        }
        if (contentValues.containsKey("label_id")) {
            this.field_label_id = contentValues.getAsString("label_id");
            if (z16) {
                this.f249609e = true;
            }
        }
        if (contentValues.containsKey("crop_image_path")) {
            this.field_crop_image_path = contentValues.getAsString("crop_image_path");
            if (z16) {
                this.f249610f = true;
            }
        }
        if (contentValues.containsKey("origin_image_path")) {
            this.field_origin_image_path = contentValues.getAsString("origin_image_path");
            if (z16) {
                this.f249611g = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
