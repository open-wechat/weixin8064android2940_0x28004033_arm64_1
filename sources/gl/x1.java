package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class x1 extends ht4.f0 {

    /* renamed from: i */
    public static final lt4.i0 f253458i;

    /* renamed from: m */
    public static final lt4.a f253459m;

    /* renamed from: n */
    public static final lt4.a f253460n;

    /* renamed from: o */
    public static final String[] f253461o;

    /* renamed from: p */
    public static final int f253462p;

    /* renamed from: q */
    public static final int f253463q;

    /* renamed from: r */
    public static final int f253464r;

    /* renamed from: s */
    public static final int f253465s;

    /* renamed from: t */
    public static final int f253466t;

    /* renamed from: u */
    public static final int f253467u;

    /* renamed from: v */
    public static final ht4.e0 f253468v;

    /* renamed from: w */
    public static final kt4.e f253469w;
    public String field_dataId;
    public String field_dataPath;
    public long field_msgId;
    public long field_size;
    public String field_thumbPath;

    /* renamed from: d */
    public boolean f253470d = true;

    /* renamed from: e */
    public boolean f253471e = true;

    /* renamed from: f */
    public boolean f253472f = true;

    /* renamed from: g */
    public boolean f253473g = true;

    /* renamed from: h */
    public boolean f253474h = true;

    static {
        lt4.i0 i0Var = new lt4.i0("ChatroomNoticeAttachIndex");
        f253458i = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f253459m = new lt4.a("msgId", "long", tableName, "");
        f253460n = new lt4.a("dataId", "string", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f253461o = new String[0];
        f253462p = 104191100;
        f253463q = -1338919323;
        f253464r = 1788928751;
        f253465s = 1329639195;
        f253466t = 3530753;
        f253467u = 108705909;
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[5];
        String[] strArr = new String[6];
        e0Var.f264827c = strArr;
        strArr[0] = "msgId";
        e0Var.f264828d.put("msgId", "LONG");
        e0Var.f264827c[1] = "dataId";
        e0Var.f264828d.put("dataId", "TEXT");
        e0Var.f264827c[2] = "dataPath";
        e0Var.f264828d.put("dataPath", "TEXT");
        e0Var.f264827c[3] = "thumbPath";
        e0Var.f264828d.put("thumbPath", "TEXT");
        e0Var.f264827c[4] = "size";
        e0Var.f264828d.put("size", "LONG");
        e0Var.f264827c[5] = "rowid";
        e0Var.f264829e = " msgId LONG,  dataId TEXT,  dataPath TEXT,  thumbPath TEXT,  size LONG";
        if (e0Var.f264826b == null) {
            e0Var.f264826b = "rowid";
        }
        f253468v = e0Var;
        f253469w = new kt4.e();
    }

    public static void createTable(ht4.i0 i0Var) {
        if (i0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseChatroomNoticeAttachIndex", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS ChatroomNoticeAttachIndex ( ");
        ht4.e0 e0Var = f253468v;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f253461o) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseChatroomNoticeAttachIndex", "createTableSql %s", str2);
            i0Var.i("ChatroomNoticeAttachIndex", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "ChatroomNoticeAttachIndex", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseChatroomNoticeAttachIndex", "updateTableSql %s", str3);
            i0Var.i("ChatroomNoticeAttachIndex", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseChatroomNoticeAttachIndex", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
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
            if (f253462p == iHashCode) {
                try {
                    this.field_msgId = cursor.getLong(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChatroomNoticeAttachIndex", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253463q == iHashCode) {
                try {
                    this.field_dataId = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChatroomNoticeAttachIndex", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253464r == iHashCode) {
                try {
                    this.field_dataPath = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChatroomNoticeAttachIndex", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253465s == iHashCode) {
                try {
                    this.field_thumbPath = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChatroomNoticeAttachIndex", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253466t == iHashCode) {
                try {
                    this.field_size = cursor.getLong(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChatroomNoticeAttachIndex", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253467u == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f253470d) {
            contentValues.put("msgId", Long.valueOf(this.field_msgId));
        }
        if (this.f253471e) {
            contentValues.put("dataId", this.field_dataId);
        }
        if (this.f253472f) {
            contentValues.put("dataPath", this.field_dataPath);
        }
        if (this.f253473g) {
            contentValues.put("thumbPath", this.field_thumbPath);
        }
        if (this.f253474h) {
            contentValues.put("size", Long.valueOf(this.field_size));
        }
        long j16 = this.systemRowid;
        if (j16 > 0) {
            contentValues.put("rowid", Long.valueOf(j16));
        }
        return contentValues;
    }

    @Override // ht4.f0
    public void createMyTable(ht4.i0 i0Var) {
        createTable(i0Var);
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f253468v;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f253469w;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f253458i;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f253458i.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("msgId")) {
            this.field_msgId = contentValues.getAsLong("msgId").longValue();
            if (z16) {
                this.f253470d = true;
            }
        }
        if (contentValues.containsKey("dataId")) {
            this.field_dataId = contentValues.getAsString("dataId");
            if (z16) {
                this.f253471e = true;
            }
        }
        if (contentValues.containsKey("dataPath")) {
            this.field_dataPath = contentValues.getAsString("dataPath");
            if (z16) {
                this.f253472f = true;
            }
        }
        if (contentValues.containsKey("thumbPath")) {
            this.field_thumbPath = contentValues.getAsString("thumbPath");
            if (z16) {
                this.f253473g = true;
            }
        }
        if (contentValues.containsKey("size")) {
            this.field_size = contentValues.getAsLong("size").longValue();
            if (z16) {
                this.f253474h = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
