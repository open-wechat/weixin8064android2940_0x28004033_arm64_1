package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class l5 extends ht4.f0 {

    /* renamed from: f */
    public static final lt4.i0 f250757f;

    /* renamed from: g */
    public static final String[] f250758g;

    /* renamed from: h */
    public static final int f250759h;

    /* renamed from: i */
    public static final int f250760i;

    /* renamed from: m */
    public static final int f250761m;

    /* renamed from: n */
    public static final ht4.e0 f250762n;

    /* renamed from: o */
    public static final kt4.e f250763o;

    /* renamed from: d */
    public boolean f250764d = true;

    /* renamed from: e */
    public boolean f250765e = true;
    public long field_consumeMsgId;
    public String field_contentId;

    static {
        lt4.i0 i0Var = new lt4.i0("GameMsgRelativeContent");
        f250757f = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f250758g = new String[0];
        f250759h = -407108748;
        f250760i = -874117664;
        f250761m = 108705909;
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[2];
        String[] strArr = new String[3];
        e0Var.f264827c = strArr;
        strArr[0] = "contentId";
        e0Var.f264828d.put("contentId", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "contentId";
        e0Var.f264827c[1] = "consumeMsgId";
        e0Var.f264828d.put("consumeMsgId", "LONG default '0' ");
        e0Var.f264827c[2] = "rowid";
        e0Var.f264829e = " contentId TEXT PRIMARY KEY ,  consumeMsgId LONG default '0' ";
        if (e0Var.f264826b == null) {
            e0Var.f264826b = "rowid";
        }
        f250762n = e0Var;
        f250763o = new kt4.e();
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
            if (f250759h == iHashCode) {
                try {
                    this.field_contentId = cursor.getString(i16);
                    this.f250764d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameMsgRelativeContent", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250760i == iHashCode) {
                try {
                    this.field_consumeMsgId = cursor.getLong(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameMsgRelativeContent", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250761m == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f250764d) {
            contentValues.put("contentId", this.field_contentId);
        }
        if (this.f250765e) {
            contentValues.put("consumeMsgId", Long.valueOf(this.field_consumeMsgId));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseGameMsgRelativeContent", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS GameMsgRelativeContent ( ");
        ht4.e0 e0Var = f250762n;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f250758g) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGameMsgRelativeContent", "createTableSql %s", str2);
            i0Var.i("GameMsgRelativeContent", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "GameMsgRelativeContent", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGameMsgRelativeContent", "updateTableSql %s", str3);
            i0Var.i("GameMsgRelativeContent", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGameMsgRelativeContent", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f250762n;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f250763o;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_contentId;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f250757f;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f250757f.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("contentId")) {
            this.field_contentId = contentValues.getAsString("contentId");
            if (z16) {
                this.f250764d = true;
            }
        }
        if (contentValues.containsKey("consumeMsgId")) {
            this.field_consumeMsgId = contentValues.getAsLong("consumeMsgId").longValue();
            if (z16) {
                this.f250765e = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
