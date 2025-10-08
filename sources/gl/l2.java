package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class l2 extends ht4.f0 {

    /* renamed from: h */
    public static final lt4.i0 f250706h;

    /* renamed from: i */
    public static final String[] f250707i;

    /* renamed from: m */
    public static final int f250708m;

    /* renamed from: n */
    public static final int f250709n;

    /* renamed from: o */
    public static final int f250710o;

    /* renamed from: p */
    public static final int f250711p;

    /* renamed from: q */
    public static final int f250712q;

    /* renamed from: r */
    public static final ht4.e0 f250713r;

    /* renamed from: s */
    public static final kt4.e f250714s;
    public int field_ecsGiftRedLabelType;
    public int field_ecsUnhandledGiftCount;
    public long field_lastHandleEcsGiftTimeStampMs;
    public String field_talker;

    /* renamed from: d */
    public boolean f250715d = true;

    /* renamed from: e */
    public boolean f250716e = true;

    /* renamed from: f */
    public boolean f250717f = true;

    /* renamed from: g */
    public boolean f250718g = true;

    static {
        lt4.i0 i0Var = new lt4.i0("EcsConversationRecord");
        f250706h = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f250707i = new String[0];
        f250708m = -881080743;
        f250709n = -963934479;
        f250710o = -701703742;
        f250711p = 1336850069;
        f250712q = 108705909;
        f250713r = initAutoDBInfo(l2.class);
        f250714s = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[4];
        String[] strArr = new String[5];
        e0Var.f264827c = strArr;
        strArr[0] = "talker";
        e0Var.f264828d.put("talker", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "talker";
        e0Var.f264827c[1] = "ecsUnhandledGiftCount";
        e0Var.f264828d.put("ecsUnhandledGiftCount", "INTEGER");
        e0Var.f264827c[2] = "ecsGiftRedLabelType";
        e0Var.f264828d.put("ecsGiftRedLabelType", "INTEGER");
        e0Var.f264827c[3] = "lastHandleEcsGiftTimeStampMs";
        e0Var.f264828d.put("lastHandleEcsGiftTimeStampMs", "LONG");
        e0Var.f264827c[4] = "rowid";
        e0Var.f264829e = " talker TEXT PRIMARY KEY ,  ecsUnhandledGiftCount INTEGER,  ecsGiftRedLabelType INTEGER,  lastHandleEcsGiftTimeStampMs LONG";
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
            if (f250708m == iHashCode) {
                try {
                    this.field_talker = cursor.getString(i16);
                    this.f250715d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEcsConversationRecord", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250709n == iHashCode) {
                try {
                    this.field_ecsUnhandledGiftCount = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEcsConversationRecord", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250710o == iHashCode) {
                try {
                    this.field_ecsGiftRedLabelType = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEcsConversationRecord", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250711p == iHashCode) {
                try {
                    this.field_lastHandleEcsGiftTimeStampMs = cursor.getLong(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEcsConversationRecord", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250712q == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f250715d) {
            contentValues.put("talker", this.field_talker);
        }
        if (this.f250716e) {
            contentValues.put("ecsUnhandledGiftCount", Integer.valueOf(this.field_ecsUnhandledGiftCount));
        }
        if (this.f250717f) {
            contentValues.put("ecsGiftRedLabelType", Integer.valueOf(this.field_ecsGiftRedLabelType));
        }
        if (this.f250718g) {
            contentValues.put("lastHandleEcsGiftTimeStampMs", Long.valueOf(this.field_lastHandleEcsGiftTimeStampMs));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseEcsConversationRecord", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS EcsConversationRecord ( ");
        ht4.e0 e0Var = f250713r;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f250707i) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseEcsConversationRecord", "createTableSql %s", str2);
            i0Var.i("EcsConversationRecord", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "EcsConversationRecord", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseEcsConversationRecord", "updateTableSql %s", str3);
            i0Var.i("EcsConversationRecord", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseEcsConversationRecord", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f250713r;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f250714s;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_talker;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f250706h;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f250706h.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("talker")) {
            this.field_talker = contentValues.getAsString("talker");
            if (z16) {
                this.f250715d = true;
            }
        }
        if (contentValues.containsKey("ecsUnhandledGiftCount")) {
            this.field_ecsUnhandledGiftCount = contentValues.getAsInteger("ecsUnhandledGiftCount").intValue();
            if (z16) {
                this.f250716e = true;
            }
        }
        if (contentValues.containsKey("ecsGiftRedLabelType")) {
            this.field_ecsGiftRedLabelType = contentValues.getAsInteger("ecsGiftRedLabelType").intValue();
            if (z16) {
                this.f250717f = true;
            }
        }
        if (contentValues.containsKey("lastHandleEcsGiftTimeStampMs")) {
            this.field_lastHandleEcsGiftTimeStampMs = contentValues.getAsLong("lastHandleEcsGiftTimeStampMs").longValue();
            if (z16) {
                this.f250718g = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
