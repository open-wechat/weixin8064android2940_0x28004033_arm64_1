package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.LinkedList;
import wq4.s85;

/* loaded from: classes2.dex */
public class d0 extends ht4.f0 {

    /* renamed from: f, reason: collision with root package name */
    public static final lt4.i0 f248833f;

    /* renamed from: g, reason: collision with root package name */
    public static final String[] f248834g;

    /* renamed from: h, reason: collision with root package name */
    public static final int f248835h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f248836i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f248837m;

    /* renamed from: n, reason: collision with root package name */
    public static final ht4.e0 f248838n;

    /* renamed from: o, reason: collision with root package name */
    public static final kt4.e f248839o;

    /* renamed from: d, reason: collision with root package name */
    public boolean f248840d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f248841e = true;
    public String field_appId;
    public s85 field_recommendCard;

    static {
        lt4.i0 i0Var = new lt4.i0("AppBrandRecommendCard");
        f248833f = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f248834g = new String[0];
        f248835h = 93028124;
        f248836i = -1142472212;
        f248837m = 108705909;
        f248838n = initAutoDBInfo(d0.class);
        f248839o = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[2];
        String[] strArr = new String[3];
        e0Var.f264827c = strArr;
        strArr[0] = "appId";
        e0Var.f264828d.put("appId", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "appId";
        e0Var.f264827c[1] = "recommendCard";
        e0Var.f264828d.put("recommendCard", "BLOB");
        e0Var.f264827c[2] = "rowid";
        e0Var.f264829e = " appId TEXT PRIMARY KEY ,  recommendCard BLOB";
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
            if (f248835h == iHashCode) {
                try {
                    this.field_appId = cursor.getString(i16);
                    this.f248840d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandRecommendCard", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248836i == iHashCode) {
                try {
                    byte[] blob = cursor.getBlob(i16);
                    if (blob != null && blob.length > 0) {
                        this.field_recommendCard = (s85) new s85().parseFrom(blob);
                    }
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandRecommendCard", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248837m == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f248840d) {
            contentValues.put("appId", this.field_appId);
        }
        if (this.f248841e) {
            s85 s85Var = this.field_recommendCard;
            if (s85Var != null) {
                try {
                    contentValues.put("recommendCard", s85Var.toByteArray());
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseAppBrandRecommendCard", e16.getMessage(), null);
                }
            } else {
                contentValues.put("recommendCard", (byte[]) null);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseAppBrandRecommendCard", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS AppBrandRecommendCard ( ");
        ht4.e0 e0Var = f248838n;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f248834g) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppBrandRecommendCard", "createTableSql %s", str2);
            i0Var.i("AppBrandRecommendCard", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "AppBrandRecommendCard", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppBrandRecommendCard", "updateTableSql %s", str3);
            i0Var.i("AppBrandRecommendCard", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppBrandRecommendCard", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f248838n;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f248839o;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_appId;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f248833f;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f248833f.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("appId")) {
            this.field_appId = contentValues.getAsString("appId");
            if (z16) {
                this.f248840d = true;
            }
        }
        if (contentValues.containsKey("recommendCard")) {
            try {
                byte[] asByteArray = contentValues.getAsByteArray("recommendCard");
                if (asByteArray != null && asByteArray.length > 0) {
                    this.field_recommendCard = (s85) new s85().parseFrom(asByteArray);
                    if (z16) {
                        this.f248841e = true;
                    }
                }
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseAppBrandRecommendCard", e16.getMessage(), null);
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
