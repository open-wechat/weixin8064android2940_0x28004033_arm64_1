package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class n extends ht4.f0 {

    /* renamed from: g, reason: collision with root package name */
    public static final lt4.i0 f251093g;

    /* renamed from: h, reason: collision with root package name */
    public static final String[] f251094h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f251095i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f251096m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f251097n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f251098o;

    /* renamed from: p, reason: collision with root package name */
    public static final ht4.e0 f251099p;

    /* renamed from: q, reason: collision with root package name */
    public static final kt4.e f251100q;

    /* renamed from: d, reason: collision with root package name */
    public boolean f251101d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f251102e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f251103f = true;
    public int field_scene;
    public String field_ticket;
    public String field_userName;

    static {
        lt4.i0 i0Var = new lt4.i0("AddContactAntispamTicket");
        f251093g = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f251094h = new String[0];
        f251095i = -266666762;
        f251096m = 109254796;
        f251097n = -873960692;
        f251098o = 108705909;
        f251099p = initAutoDBInfo(n.class);
        f251100q = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[3];
        String[] strArr = new String[4];
        e0Var.f264827c = strArr;
        strArr[0] = "userName";
        e0Var.f264828d.put("userName", "TEXT");
        e0Var.f264827c[1] = TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE;
        e0Var.f264828d.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "INTEGER");
        e0Var.f264827c[2] = "ticket";
        e0Var.f264828d.put("ticket", "TEXT");
        e0Var.f264827c[3] = "rowid";
        e0Var.f264829e = " userName TEXT,  scene INTEGER,  ticket TEXT";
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
            if (f251095i == iHashCode) {
                try {
                    this.field_userName = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAddContactAntispamTicket", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251096m == iHashCode) {
                try {
                    this.field_scene = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAddContactAntispamTicket", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251097n == iHashCode) {
                try {
                    this.field_ticket = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAddContactAntispamTicket", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251098o == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f251101d) {
            contentValues.put("userName", this.field_userName);
        }
        if (this.f251102e) {
            contentValues.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, Integer.valueOf(this.field_scene));
        }
        if (this.f251103f) {
            contentValues.put("ticket", this.field_ticket);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseAddContactAntispamTicket", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS AddContactAntispamTicket ( ");
        ht4.e0 e0Var = f251099p;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f251094h) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAddContactAntispamTicket", "createTableSql %s", str2);
            i0Var.i("AddContactAntispamTicket", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "AddContactAntispamTicket", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAddContactAntispamTicket", "updateTableSql %s", str3);
            i0Var.i("AddContactAntispamTicket", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAddContactAntispamTicket", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f251099p;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f251100q;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f251093g;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f251093g.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("userName")) {
            this.field_userName = contentValues.getAsString("userName");
            if (z16) {
                this.f251101d = true;
            }
        }
        if (contentValues.containsKey(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE)) {
            this.field_scene = contentValues.getAsInteger(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE).intValue();
            if (z16) {
                this.f251102e = true;
            }
        }
        if (contentValues.containsKey("ticket")) {
            this.field_ticket = contentValues.getAsString("ticket");
            if (z16) {
                this.f251103f = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
