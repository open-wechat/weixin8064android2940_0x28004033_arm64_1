package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.LinkedList;
import wq4.ew0;
import wq4.nu0;

/* loaded from: classes2.dex */
public class w3 extends ht4.f0 {

    /* renamed from: g */
    public static final lt4.i0 f253287g;

    /* renamed from: h */
    public static final lt4.a f253288h;

    /* renamed from: i */
    public static final String[] f253289i;

    /* renamed from: m */
    public static final int f253290m;

    /* renamed from: n */
    public static final int f253291n;

    /* renamed from: o */
    public static final int f253292o;

    /* renamed from: p */
    public static final int f253293p;

    /* renamed from: q */
    public static final ht4.e0 f253294q;

    /* renamed from: r */
    public static final kt4.e f253295r;

    /* renamed from: d */
    public boolean f253296d = true;

    /* renamed from: e */
    public boolean f253297e = true;

    /* renamed from: f */
    public boolean f253298f = true;
    public nu0 field_courseInfo;
    public ew0 field_dramaInfo;
    public long field_topic_id;

    static {
        lt4.i0 i0Var = new lt4.i0("FinderCourseInfo");
        f253287g = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f253288h = new lt4.a("topic_id", "long", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f253289i = new String[]{"CREATE INDEX IF NOT EXISTS FinderCourseInfo_index ON FinderCourseInfo(topic_id)"};
        f253290m = -957291989;
        f253291n = -1804455063;
        f253292o = -138950731;
        f253293p = 108705909;
        f253294q = initAutoDBInfo(w3.class);
        f253295r = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[3];
        String[] strArr = new String[4];
        e0Var.f264827c = strArr;
        strArr[0] = "topic_id";
        e0Var.f264828d.put("topic_id", "LONG PRIMARY KEY ");
        e0Var.f264826b = "topic_id";
        e0Var.f264827c[1] = "courseInfo";
        e0Var.f264828d.put("courseInfo", "BLOB");
        e0Var.f264827c[2] = "dramaInfo";
        e0Var.f264828d.put("dramaInfo", "BLOB");
        e0Var.f264827c[3] = "rowid";
        e0Var.f264829e = " topic_id LONG PRIMARY KEY ,  courseInfo BLOB,  dramaInfo BLOB";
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
            if (f253290m == iHashCode) {
                try {
                    this.field_topic_id = cursor.getLong(i16);
                    this.f253296d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderCourseInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253291n == iHashCode) {
                try {
                    byte[] blob = cursor.getBlob(i16);
                    if (blob != null && blob.length > 0) {
                        this.field_courseInfo = (nu0) new nu0().parseFrom(blob);
                    }
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderCourseInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253292o == iHashCode) {
                try {
                    byte[] blob2 = cursor.getBlob(i16);
                    if (blob2 != null && blob2.length > 0) {
                        this.field_dramaInfo = (ew0) new ew0().parseFrom(blob2);
                    }
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderCourseInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253293p == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f253296d) {
            contentValues.put("topic_id", Long.valueOf(this.field_topic_id));
        }
        if (this.f253297e) {
            nu0 nu0Var = this.field_courseInfo;
            if (nu0Var != null) {
                try {
                    contentValues.put("courseInfo", nu0Var.toByteArray());
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderCourseInfo", e16.getMessage(), null);
                }
            } else {
                contentValues.put("courseInfo", (byte[]) null);
            }
        }
        if (this.f253298f) {
            ew0 ew0Var = this.field_dramaInfo;
            if (ew0Var != null) {
                try {
                    contentValues.put("dramaInfo", ew0Var.toByteArray());
                } catch (IOException e17) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderCourseInfo", e17.getMessage(), null);
                }
            } else {
                contentValues.put("dramaInfo", (byte[]) null);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderCourseInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS FinderCourseInfo ( ");
        ht4.e0 e0Var = f253294q;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f253289i) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderCourseInfo", "createTableSql %s", str2);
            i0Var.i("FinderCourseInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "FinderCourseInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderCourseInfo", "updateTableSql %s", str3);
            i0Var.i("FinderCourseInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderCourseInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f253294q;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f253295r;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.field_topic_id);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f253287g;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f253287g.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("topic_id")) {
            this.field_topic_id = contentValues.getAsLong("topic_id").longValue();
            if (z16) {
                this.f253296d = true;
            }
        }
        if (contentValues.containsKey("courseInfo")) {
            try {
                byte[] asByteArray = contentValues.getAsByteArray("courseInfo");
                if (asByteArray != null && asByteArray.length > 0) {
                    this.field_courseInfo = (nu0) new nu0().parseFrom(asByteArray);
                    if (z16) {
                        this.f253297e = true;
                    }
                }
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderCourseInfo", e16.getMessage(), null);
            }
        }
        if (contentValues.containsKey("dramaInfo")) {
            try {
                byte[] asByteArray2 = contentValues.getAsByteArray("dramaInfo");
                if (asByteArray2 != null && asByteArray2.length > 0) {
                    this.field_dramaInfo = (ew0) new ew0().parseFrom(asByteArray2);
                    if (z16) {
                        this.f253298f = true;
                    }
                }
            } catch (IOException e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderCourseInfo", e17.getMessage(), null);
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
