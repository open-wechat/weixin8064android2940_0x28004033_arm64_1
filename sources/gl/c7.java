package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.LinkedList;
import wq4.lv3;

/* loaded from: classes4.dex */
public class c7 extends ht4.f0 {

    /* renamed from: f, reason: collision with root package name */
    public static final lt4.i0 f248715f;

    /* renamed from: g, reason: collision with root package name */
    public static final String[] f248716g;

    /* renamed from: h, reason: collision with root package name */
    public static final int f248717h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f248718i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f248719m;

    /* renamed from: n, reason: collision with root package name */
    public static final ht4.e0 f248720n;

    /* renamed from: o, reason: collision with root package name */
    public static final kt4.e f248721o;

    /* renamed from: d, reason: collision with root package name */
    public boolean f248722d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f248723e = true;
    public String field_appId;
    public lv3 field_launchPB;

    static {
        lt4.i0 i0Var = new lt4.i0("LaunchWxaAppPBTable");
        f248715f = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f248716g = new String[0];
        f248717h = 93028124;
        f248718i = -1407251227;
        f248719m = 108705909;
        f248720n = initAutoDBInfo(c7.class);
        f248721o = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[2];
        String[] strArr = new String[3];
        e0Var.f264827c = strArr;
        strArr[0] = "appId";
        e0Var.f264828d.put("appId", "TEXT");
        e0Var.f264827c[1] = "launchPB";
        e0Var.f264828d.put("launchPB", "BLOB");
        e0Var.f264827c[2] = "rowid";
        e0Var.f264829e = " appId TEXT,  launchPB BLOB";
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
            if (f248717h == iHashCode) {
                try {
                    this.field_appId = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLaunchWxaAppPBTable", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248718i == iHashCode) {
                try {
                    byte[] blob = cursor.getBlob(i16);
                    if (blob != null && blob.length > 0) {
                        this.field_launchPB = (lv3) new lv3().parseFrom(blob);
                    }
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLaunchWxaAppPBTable", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248719m == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f248722d) {
            contentValues.put("appId", this.field_appId);
        }
        if (this.f248723e) {
            lv3 lv3Var = this.field_launchPB;
            if (lv3Var != null) {
                try {
                    contentValues.put("launchPB", lv3Var.toByteArray());
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseLaunchWxaAppPBTable", e16.getMessage(), null);
                }
            } else {
                contentValues.put("launchPB", (byte[]) null);
            }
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseLaunchWxaAppPBTable", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS LaunchWxaAppPBTable ( ");
        ht4.e0 e0Var = f248720n;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f248716g) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseLaunchWxaAppPBTable", "createTableSql %s", str2);
            i0Var.i("LaunchWxaAppPBTable", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "LaunchWxaAppPBTable", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseLaunchWxaAppPBTable", "updateTableSql %s", str3);
            i0Var.i("LaunchWxaAppPBTable", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseLaunchWxaAppPBTable", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f248720n;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f248721o;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f248715f;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f248715f.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("appId")) {
            this.field_appId = contentValues.getAsString("appId");
            if (z16) {
                this.f248722d = true;
            }
        }
        if (contentValues.containsKey("launchPB")) {
            try {
                byte[] asByteArray = contentValues.getAsByteArray("launchPB");
                if (asByteArray != null && asByteArray.length > 0) {
                    this.field_launchPB = (lv3) new lv3().parseFrom(asByteArray);
                    if (z16) {
                        this.f248723e = true;
                    }
                }
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseLaunchWxaAppPBTable", e16.getMessage(), null);
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
