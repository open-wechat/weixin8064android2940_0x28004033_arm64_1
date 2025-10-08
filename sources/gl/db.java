package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class db extends ht4.f0 {

    /* renamed from: i, reason: collision with root package name */
    public static final lt4.i0 f248998i;

    /* renamed from: m, reason: collision with root package name */
    public static final lt4.a f248999m;

    /* renamed from: n, reason: collision with root package name */
    public static final lt4.a f249000n;

    /* renamed from: o, reason: collision with root package name */
    public static final String[] f249001o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f249002p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f249003q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f249004r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f249005s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f249006t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f249007u;

    /* renamed from: v, reason: collision with root package name */
    public static final ht4.e0 f249008v;

    /* renamed from: w, reason: collision with root package name */
    public static final kt4.e f249009w;
    private String field_contentId;
    private String field_id;
    private String field_receiverId;
    private String field_senderId;
    private String field_targetLangCode;

    /* renamed from: d, reason: collision with root package name */
    public boolean f249010d = false;

    /* renamed from: e, reason: collision with root package name */
    public boolean f249011e = false;

    /* renamed from: f, reason: collision with root package name */
    public boolean f249012f = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean f249013g = false;

    /* renamed from: h, reason: collision with root package name */
    public boolean f249014h = false;

    static {
        lt4.i0 i0Var = new lt4.i0("TranslateContext");
        f248998i = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        lt4.a aVar = new lt4.a("contentId", "string", tableName, "");
        f248999m = aVar;
        lt4.a aVar2 = new lt4.a("senderId", "string", tableName, "");
        f249000n = aVar2;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        lt4.r rVarF = i0Var.f("contentIdAndSenderIdIndex");
        rVarF.b(aVar, aVar2);
        f249001o = new String[]{rVarF.a().f300524a};
        f249002p = 3355;
        f249003q = -407108748;
        f249004r = 1247963696;
        f249005s = 209269610;
        f249006t = 1087816108;
        f249007u = 108705909;
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[5];
        String[] strArr = new String[6];
        e0Var.f264827c = strArr;
        strArr[0] = d4.COL_ID;
        e0Var.f264828d.put(d4.COL_ID, "TEXT PRIMARY KEY ");
        e0Var.f264826b = d4.COL_ID;
        e0Var.f264827c[1] = "contentId";
        e0Var.f264828d.put("contentId", "TEXT");
        e0Var.f264827c[2] = "senderId";
        e0Var.f264828d.put("senderId", "TEXT default '' ");
        e0Var.f264827c[3] = "receiverId";
        e0Var.f264828d.put("receiverId", "TEXT default '' ");
        e0Var.f264827c[4] = "targetLangCode";
        e0Var.f264828d.put("targetLangCode", "TEXT default '' ");
        e0Var.f264827c[5] = "rowid";
        e0Var.f264829e = " id TEXT PRIMARY KEY ,  contentId TEXT,  senderId TEXT default '' ,  receiverId TEXT default '' ,  targetLangCode TEXT default '' ";
        if (e0Var.f264826b == null) {
            e0Var.f264826b = "rowid";
        }
        f249008v = e0Var;
        f249009w = new kt4.e();
    }

    public String D0() {
        return this.field_receiverId;
    }

    public String E0() {
        return this.field_senderId;
    }

    public String F0() {
        return this.field_targetLangCode;
    }

    public void G0(String str) {
        this.field_contentId = str;
        this.f249011e = true;
    }

    public void I0(String str) {
        this.field_receiverId = str;
        this.f249013g = true;
    }

    public void J0(String str) {
        this.field_senderId = str;
        this.f249012f = true;
    }

    public void K0(String str) {
        this.field_targetLangCode = str;
        this.f249014h = true;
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
            if (f249002p == iHashCode) {
                try {
                    this.field_id = cursor.getString(i16);
                    this.f249010d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseTranslateContext", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249003q == iHashCode) {
                try {
                    this.field_contentId = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseTranslateContext", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249004r == iHashCode) {
                try {
                    this.field_senderId = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseTranslateContext", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249005s == iHashCode) {
                try {
                    this.field_receiverId = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseTranslateContext", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249006t == iHashCode) {
                try {
                    this.field_targetLangCode = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseTranslateContext", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249007u == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f249010d) {
            contentValues.put(d4.COL_ID, this.field_id);
        }
        if (this.f249011e) {
            contentValues.put("contentId", this.field_contentId);
        }
        if (this.field_senderId == null) {
            this.field_senderId = "";
        }
        if (this.f249012f) {
            contentValues.put("senderId", this.field_senderId);
        }
        if (this.field_receiverId == null) {
            this.field_receiverId = "";
        }
        if (this.f249013g) {
            contentValues.put("receiverId", this.field_receiverId);
        }
        if (this.field_targetLangCode == null) {
            this.field_targetLangCode = "";
        }
        if (this.f249014h) {
            contentValues.put("targetLangCode", this.field_targetLangCode);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseTranslateContext", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS TranslateContext ( ");
        ht4.e0 e0Var = f249008v;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f249001o) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseTranslateContext", "createTableSql %s", str2);
            i0Var.i("TranslateContext", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "TranslateContext", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseTranslateContext", "updateTableSql %s", str3);
            i0Var.i("TranslateContext", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseTranslateContext", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f249008v;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f249009w;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_id;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f248998i;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f248998i.f300486a;
    }

    public long insertToDB(ht4.i0 i0Var, boolean z16) {
        it4.c cVar;
        if (z16) {
            kt4.c cVar2 = new kt4.c(kt4.b.f294020c, String.valueOf(this.field_id), "MicroMsg.SDK.BaseTranslateContext");
            cVar2.f294028d = this;
            cVar = new it4.c(this, true, cVar2, f249009w, "MicroMsg.SDK.BaseTranslateContext");
        } else {
            cVar = new it4.c(this, true, null, null, "MicroMsg.SDK.BaseTranslateContext");
        }
        return cVar.a(i0Var);
    }

    public String y0() {
        return this.field_contentId;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey(d4.COL_ID)) {
            this.field_id = contentValues.getAsString(d4.COL_ID);
            if (z16) {
                this.f249010d = true;
            }
        }
        if (contentValues.containsKey("contentId")) {
            this.field_contentId = contentValues.getAsString("contentId");
            if (z16) {
                this.f249011e = true;
            }
        }
        if (contentValues.containsKey("senderId")) {
            this.field_senderId = contentValues.getAsString("senderId");
            if (z16) {
                this.f249012f = true;
            }
        }
        if (contentValues.containsKey("receiverId")) {
            this.field_receiverId = contentValues.getAsString("receiverId");
            if (z16) {
                this.f249013g = true;
            }
        }
        if (contentValues.containsKey("targetLangCode")) {
            this.field_targetLangCode = contentValues.getAsString("targetLangCode");
            if (z16) {
                this.f249014h = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
