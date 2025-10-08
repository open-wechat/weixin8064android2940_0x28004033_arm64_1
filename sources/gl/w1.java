package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class w1 extends ht4.f0 {

    /* renamed from: m, reason: collision with root package name */
    public static final lt4.i0 f253259m;

    /* renamed from: n, reason: collision with root package name */
    public static final String[] f253260n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f253261o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f253262p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f253263q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f253264r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f253265s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f253266t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f253267u;

    /* renamed from: v, reason: collision with root package name */
    public static final ht4.e0 f253268v;

    /* renamed from: w, reason: collision with root package name */
    public static final kt4.e f253269w;
    public long field_lastLocalCreateTime;
    public long field_lastLocalSeq;
    public long field_lastPushCreateTime;
    public long field_lastPushSeq;
    public mn.d field_seqBlockInfo;
    public String field_username;

    /* renamed from: d, reason: collision with root package name */
    public boolean f253270d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f253271e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f253272f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f253273g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f253274h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f253275i = true;

    static {
        lt4.i0 i0Var = new lt4.i0("ChatroomMsgSeq");
        f253259m = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f253260n = new String[0];
        f253261o = -265713450;
        f253262p = 1664358255;
        f253263q = 180332970;
        f253264r = -617571111;
        f253265s = 230826558;
        f253266t = -1293914820;
        f253267u = 108705909;
        f253268v = initAutoDBInfo(w1.class);
        f253269w = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[6];
        String[] strArr = new String[7];
        e0Var.f264827c = strArr;
        strArr[0] = d4.COL_USERNAME;
        e0Var.f264828d.put(d4.COL_USERNAME, "TEXT default ''  PRIMARY KEY ");
        e0Var.f264826b = d4.COL_USERNAME;
        e0Var.f264827c[1] = "lastPushSeq";
        e0Var.f264828d.put("lastPushSeq", "LONG");
        e0Var.f264827c[2] = "lastLocalSeq";
        e0Var.f264828d.put("lastLocalSeq", "LONG");
        e0Var.f264827c[3] = "lastPushCreateTime";
        e0Var.f264828d.put("lastPushCreateTime", "LONG");
        e0Var.f264827c[4] = "lastLocalCreateTime";
        e0Var.f264828d.put("lastLocalCreateTime", "LONG");
        e0Var.f264827c[5] = "seqBlockInfo";
        e0Var.f264828d.put("seqBlockInfo", "BLOB");
        e0Var.f264827c[6] = "rowid";
        e0Var.f264829e = " username TEXT default ''  PRIMARY KEY ,  lastPushSeq LONG,  lastLocalSeq LONG,  lastPushCreateTime LONG,  lastLocalCreateTime LONG,  seqBlockInfo BLOB";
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
            if (f253261o == iHashCode) {
                try {
                    this.field_username = cursor.getString(i16);
                    this.f253270d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChatroomMsgSeq", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253262p == iHashCode) {
                try {
                    this.field_lastPushSeq = cursor.getLong(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChatroomMsgSeq", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253263q == iHashCode) {
                try {
                    this.field_lastLocalSeq = cursor.getLong(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChatroomMsgSeq", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253264r == iHashCode) {
                try {
                    this.field_lastPushCreateTime = cursor.getLong(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChatroomMsgSeq", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253265s == iHashCode) {
                try {
                    this.field_lastLocalCreateTime = cursor.getLong(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChatroomMsgSeq", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253266t == iHashCode) {
                try {
                    byte[] blob = cursor.getBlob(i16);
                    if (blob != null && blob.length > 0) {
                        this.field_seqBlockInfo = (mn.d) new mn.d().parseFrom(blob);
                    }
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseChatroomMsgSeq", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253267u == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.field_username == null) {
            this.field_username = "";
        }
        if (this.f253270d) {
            contentValues.put(d4.COL_USERNAME, this.field_username);
        }
        if (this.f253271e) {
            contentValues.put("lastPushSeq", Long.valueOf(this.field_lastPushSeq));
        }
        if (this.f253272f) {
            contentValues.put("lastLocalSeq", Long.valueOf(this.field_lastLocalSeq));
        }
        if (this.f253273g) {
            contentValues.put("lastPushCreateTime", Long.valueOf(this.field_lastPushCreateTime));
        }
        if (this.f253274h) {
            contentValues.put("lastLocalCreateTime", Long.valueOf(this.field_lastLocalCreateTime));
        }
        if (this.f253275i) {
            mn.d dVar = this.field_seqBlockInfo;
            if (dVar != null) {
                try {
                    contentValues.put("seqBlockInfo", dVar.toByteArray());
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseChatroomMsgSeq", e16.getMessage(), null);
                }
            } else {
                contentValues.put("seqBlockInfo", (byte[]) null);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseChatroomMsgSeq", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS ChatroomMsgSeq ( ");
        ht4.e0 e0Var = f253268v;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f253260n) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseChatroomMsgSeq", "createTableSql %s", str2);
            i0Var.i("ChatroomMsgSeq", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "ChatroomMsgSeq", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseChatroomMsgSeq", "updateTableSql %s", str3);
            i0Var.i("ChatroomMsgSeq", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseChatroomMsgSeq", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f253268v;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f253269w;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_username;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f253259m;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f253259m.f300486a;
    }

    @Override // ht4.f0
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            oy0.f.b(jSONObject, d4.COL_USERNAME, this.field_username);
            oy0.f.b(jSONObject, "lastPushSeq", Long.valueOf(this.field_lastPushSeq));
            oy0.f.b(jSONObject, "lastLocalSeq", Long.valueOf(this.field_lastLocalSeq));
            oy0.f.b(jSONObject, "lastPushCreateTime", Long.valueOf(this.field_lastPushCreateTime));
            oy0.f.b(jSONObject, "lastLocalCreateTime", Long.valueOf(this.field_lastLocalCreateTime));
            oy0.f.b(jSONObject, "seqBlockInfo", this.field_seqBlockInfo);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey(d4.COL_USERNAME)) {
            this.field_username = contentValues.getAsString(d4.COL_USERNAME);
            if (z16) {
                this.f253270d = true;
            }
        }
        if (contentValues.containsKey("lastPushSeq")) {
            this.field_lastPushSeq = contentValues.getAsLong("lastPushSeq").longValue();
            if (z16) {
                this.f253271e = true;
            }
        }
        if (contentValues.containsKey("lastLocalSeq")) {
            this.field_lastLocalSeq = contentValues.getAsLong("lastLocalSeq").longValue();
            if (z16) {
                this.f253272f = true;
            }
        }
        if (contentValues.containsKey("lastPushCreateTime")) {
            this.field_lastPushCreateTime = contentValues.getAsLong("lastPushCreateTime").longValue();
            if (z16) {
                this.f253273g = true;
            }
        }
        if (contentValues.containsKey("lastLocalCreateTime")) {
            this.field_lastLocalCreateTime = contentValues.getAsLong("lastLocalCreateTime").longValue();
            if (z16) {
                this.f253274h = true;
            }
        }
        if (contentValues.containsKey("seqBlockInfo")) {
            try {
                byte[] asByteArray = contentValues.getAsByteArray("seqBlockInfo");
                if (asByteArray != null && asByteArray.length > 0) {
                    this.field_seqBlockInfo = (mn.d) new mn.d().parseFrom(asByteArray);
                    if (z16) {
                        this.f253275i = true;
                    }
                }
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseChatroomMsgSeq", e16.getMessage(), null);
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
