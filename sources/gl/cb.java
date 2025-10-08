package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.LinkedList;
import org.json.JSONObject;
import wq4.s96;

/* loaded from: classes7.dex */
public class cb extends ht4.f0 {

    /* renamed from: h, reason: collision with root package name */
    public static final lt4.i0 f248776h;

    /* renamed from: i, reason: collision with root package name */
    public static final lt4.a f248777i;

    /* renamed from: m, reason: collision with root package name */
    public static final String[] f248778m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f248779n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f248780o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f248781p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f248782q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f248783r;

    /* renamed from: s, reason: collision with root package name */
    public static final ht4.e0 f248784s;

    /* renamed from: t, reason: collision with root package name */
    public static final kt4.e f248785t;
    private String field_chatRoomName;
    private int field_id;
    private boolean field_isCancel;
    private s96 field_topMsgInfoItem;

    /* renamed from: d, reason: collision with root package name */
    public boolean f248786d = false;

    /* renamed from: e, reason: collision with root package name */
    public boolean f248787e = false;

    /* renamed from: f, reason: collision with root package name */
    public boolean f248788f = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean f248789g = false;

    static {
        lt4.i0 i0Var = new lt4.i0("TopMsgInfoRecord");
        f248776h = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f248777i = new lt4.a("chatRoomName", "string", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f248778m = new String[]{"CREATE INDEX IF NOT EXISTS TopMsgInfoRecord_chatRoomName_index ON TopMsgInfoRecord(chatRoomName)", "CREATE INDEX IF NOT EXISTS TopMsgInfoRecord_id_index ON TopMsgInfoRecord(id)"};
        f248779n = 787786110;
        f248780o = 3355;
        f248781p = -693690300;
        f248782q = 1556641517;
        f248783r = 108705909;
        f248784s = initAutoDBInfo(cb.class);
        f248785t = new kt4.e();
    }

    public static void createTable(ht4.i0 i0Var) {
        if (i0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseTopMsgInfoRecord", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS TopMsgInfoRecord ( ");
        ht4.e0 e0Var = f248784s;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f248778m) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseTopMsgInfoRecord", "createTableSql %s", str2);
            i0Var.i("TopMsgInfoRecord", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "TopMsgInfoRecord", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseTopMsgInfoRecord", "updateTableSql %s", str3);
            i0Var.i("TopMsgInfoRecord", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseTopMsgInfoRecord", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[4];
        String[] strArr = new String[5];
        e0Var.f264827c = strArr;
        strArr[0] = "chatRoomName";
        e0Var.f264828d.put("chatRoomName", "TEXT");
        e0Var.f264827c[1] = d4.COL_ID;
        e0Var.f264828d.put(d4.COL_ID, "INTEGER");
        e0Var.f264827c[2] = "isCancel";
        e0Var.f264828d.put("isCancel", "INTEGER default 'false' ");
        e0Var.f264827c[3] = "topMsgInfoItem";
        e0Var.f264828d.put("topMsgInfoItem", "BLOB");
        e0Var.f264827c[4] = "rowid";
        e0Var.f264829e = " chatRoomName TEXT,  id INTEGER,  isCancel INTEGER default 'false' ,  topMsgInfoItem BLOB";
        if (e0Var.f264826b == null) {
            e0Var.f264826b = "rowid";
        }
        return e0Var;
    }

    public int D0() {
        return this.field_id;
    }

    public boolean E0() {
        return this.field_isCancel;
    }

    public final s96 F0() {
        return this.field_topMsgInfoItem;
    }

    public void G0(String str) {
        this.field_chatRoomName = str;
        this.f248786d = true;
    }

    public void I0(int i16) {
        this.field_id = i16;
        this.f248787e = true;
    }

    public void J0(boolean z16) {
        this.field_isCancel = z16;
        this.f248788f = true;
    }

    public final void K0(s96 s96Var) {
        this.field_topMsgInfoItem = s96Var;
        this.f248789g = true;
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
            if (f248779n == iHashCode) {
                try {
                    this.field_chatRoomName = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseTopMsgInfoRecord", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248780o == iHashCode) {
                try {
                    this.field_id = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseTopMsgInfoRecord", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248781p == iHashCode) {
                try {
                    this.field_isCancel = cursor.getInt(i16) != 0;
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseTopMsgInfoRecord", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248782q == iHashCode) {
                try {
                    byte[] blob = cursor.getBlob(i16);
                    if (blob != null && blob.length > 0) {
                        this.field_topMsgInfoItem = (s96) new s96().parseFrom(blob);
                    }
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseTopMsgInfoRecord", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248783r == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f248786d) {
            contentValues.put("chatRoomName", this.field_chatRoomName);
        }
        if (this.f248787e) {
            contentValues.put(d4.COL_ID, Integer.valueOf(this.field_id));
        }
        if (this.f248788f) {
            if (this.field_isCancel) {
                contentValues.put("isCancel", (Integer) 1);
            } else {
                contentValues.put("isCancel", (Integer) 0);
            }
        }
        if (this.f248789g) {
            s96 s96Var = this.field_topMsgInfoItem;
            if (s96Var != null) {
                try {
                    contentValues.put("topMsgInfoItem", s96Var.toByteArray());
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseTopMsgInfoRecord", e16.getMessage(), null);
                }
            } else {
                contentValues.put("topMsgInfoItem", (byte[]) null);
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
        createTable(i0Var);
    }

    public int deleteFromDB(ht4.i0 i0Var, boolean z16) {
        it4.b bVar;
        if (z16) {
            kt4.c cVar = new kt4.c(kt4.b.f294022e, String.valueOf(getPrimaryKeyValue()), "MicroMsg.SDK.BaseTopMsgInfoRecord");
            cVar.f294028d = this;
            bVar = new it4.b(this, cVar, f248785t, "MicroMsg.SDK.BaseTopMsgInfoRecord");
        } else {
            bVar = new it4.b(this, null, null, "MicroMsg.SDK.BaseTopMsgInfoRecord");
        }
        return bVar.a(i0Var);
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f248784s;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f248785t;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f248776h;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f248776h.f300486a;
    }

    @Override // ht4.f0
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            oy0.f.b(jSONObject, "chatRoomName", this.field_chatRoomName);
            oy0.f.b(jSONObject, d4.COL_ID, Integer.valueOf(this.field_id));
            oy0.f.b(jSONObject, "isCancel", Boolean.valueOf(this.field_isCancel));
            oy0.f.b(jSONObject, "topMsgInfoItem", this.field_topMsgInfoItem);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public int updateToDB(ht4.i0 i0Var, boolean z16) {
        it4.e eVar;
        if (z16) {
            kt4.c cVar = new kt4.c(kt4.b.f294021d, String.valueOf(getPrimaryKeyValue()), "MicroMsg.SDK.BaseTopMsgInfoRecord");
            cVar.f294028d = this;
            eVar = new it4.e(this, cVar, f248785t, "MicroMsg.SDK.BaseTopMsgInfoRecord");
        } else {
            eVar = new it4.e(this, null, null, "MicroMsg.SDK.BaseTopMsgInfoRecord");
        }
        return eVar.a(i0Var);
    }

    public String y0() {
        return this.field_chatRoomName;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("chatRoomName")) {
            this.field_chatRoomName = contentValues.getAsString("chatRoomName");
            if (z16) {
                this.f248786d = true;
            }
        }
        if (contentValues.containsKey(d4.COL_ID)) {
            this.field_id = contentValues.getAsInteger(d4.COL_ID).intValue();
            if (z16) {
                this.f248787e = true;
            }
        }
        if (contentValues.containsKey("isCancel")) {
            this.field_isCancel = contentValues.getAsInteger("isCancel").intValue() != 0;
            if (z16) {
                this.f248788f = true;
            }
        }
        if (contentValues.containsKey("topMsgInfoItem")) {
            try {
                byte[] asByteArray = contentValues.getAsByteArray("topMsgInfoItem");
                if (asByteArray != null && asByteArray.length > 0) {
                    this.field_topMsgInfoItem = (s96) new s96().parseFrom(asByteArray);
                    if (z16) {
                        this.f248789g = true;
                    }
                }
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseTopMsgInfoRecord", e16.getMessage(), null);
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
