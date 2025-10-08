package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.google.android.gms.measurement.AppMeasurement;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class w7 extends ht4.f0 {

    /* renamed from: h, reason: collision with root package name */
    public static final lt4.i0 f253332h;

    /* renamed from: i, reason: collision with root package name */
    public static final String[] f253333i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f253334m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f253335n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f253336o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f253337p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f253338q;

    /* renamed from: r, reason: collision with root package name */
    public static final ht4.e0 f253339r;

    /* renamed from: s, reason: collision with root package name */
    public static final kt4.e f253340s;
    public String field_chat_room_id;
    public String field_cluster_history_data;
    public String field_last_image_path;
    public long field_timestamp;

    /* renamed from: d, reason: collision with root package name */
    public boolean f253341d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f253342e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f253343f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f253344g = true;

    static {
        lt4.i0 i0Var = new lt4.i0("MsgQueryHistoryInfo");
        f253332h = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f253333i = new String[]{"CREATE INDEX IF NOT EXISTS MsgQueryHistoryInfo_Room_Id ON MsgQueryHistoryInfo(chat_room_id)"};
        f253334m = 339796248;
        f253335n = 164789714;
        f253336o = -1232839014;
        f253337p = 55126294;
        f253338q = 108705909;
        f253339r = initAutoDBInfo(w7.class);
        f253340s = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[4];
        String[] strArr = new String[5];
        e0Var.f264827c = strArr;
        strArr[0] = "chat_room_id";
        e0Var.f264828d.put("chat_room_id", "TEXT");
        e0Var.f264827c[1] = "last_image_path";
        e0Var.f264828d.put("last_image_path", "TEXT");
        e0Var.f264827c[2] = "cluster_history_data";
        e0Var.f264828d.put("cluster_history_data", "TEXT");
        e0Var.f264827c[3] = AppMeasurement.Param.TIMESTAMP;
        e0Var.f264828d.put(AppMeasurement.Param.TIMESTAMP, "LONG");
        e0Var.f264827c[4] = "rowid";
        e0Var.f264829e = " chat_room_id TEXT,  last_image_path TEXT,  cluster_history_data TEXT,  timestamp LONG";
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
            if (f253334m == iHashCode) {
                try {
                    this.field_chat_room_id = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMsgQueryHistoryInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253335n == iHashCode) {
                try {
                    this.field_last_image_path = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMsgQueryHistoryInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253336o == iHashCode) {
                try {
                    this.field_cluster_history_data = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMsgQueryHistoryInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253337p == iHashCode) {
                try {
                    this.field_timestamp = cursor.getLong(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMsgQueryHistoryInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253338q == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f253341d) {
            contentValues.put("chat_room_id", this.field_chat_room_id);
        }
        if (this.f253342e) {
            contentValues.put("last_image_path", this.field_last_image_path);
        }
        if (this.f253343f) {
            contentValues.put("cluster_history_data", this.field_cluster_history_data);
        }
        if (this.f253344g) {
            contentValues.put(AppMeasurement.Param.TIMESTAMP, Long.valueOf(this.field_timestamp));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseMsgQueryHistoryInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS MsgQueryHistoryInfo ( ");
        ht4.e0 e0Var = f253339r;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f253333i) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseMsgQueryHistoryInfo", "createTableSql %s", str2);
            i0Var.i("MsgQueryHistoryInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "MsgQueryHistoryInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseMsgQueryHistoryInfo", "updateTableSql %s", str3);
            i0Var.i("MsgQueryHistoryInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseMsgQueryHistoryInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f253339r;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f253340s;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f253332h;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f253332h.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("chat_room_id")) {
            this.field_chat_room_id = contentValues.getAsString("chat_room_id");
            if (z16) {
                this.f253341d = true;
            }
        }
        if (contentValues.containsKey("last_image_path")) {
            this.field_last_image_path = contentValues.getAsString("last_image_path");
            if (z16) {
                this.f253342e = true;
            }
        }
        if (contentValues.containsKey("cluster_history_data")) {
            this.field_cluster_history_data = contentValues.getAsString("cluster_history_data");
            if (z16) {
                this.f253343f = true;
            }
        }
        if (contentValues.containsKey(AppMeasurement.Param.TIMESTAMP)) {
            this.field_timestamp = contentValues.getAsLong(AppMeasurement.Param.TIMESTAMP).longValue();
            if (z16) {
                this.f253344g = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
