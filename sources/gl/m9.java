package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class m9 extends ht4.f0 {
    public static final int A;
    public static final ht4.e0 B;
    public static final kt4.e C;

    /* renamed from: p, reason: collision with root package name */
    public static final lt4.i0 f250990p;

    /* renamed from: q, reason: collision with root package name */
    public static final String[] f250991q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f250992r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f250993s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f250994t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f250995u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f250996v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f250997w;

    /* renamed from: x, reason: collision with root package name */
    public static final int f250998x;

    /* renamed from: y, reason: collision with root package name */
    public static final int f250999y;

    /* renamed from: z, reason: collision with root package name */
    public static final int f251000z;
    public boolean field_hasClicked;
    public long field_invalidtime;
    public boolean field_isSend;
    public long field_locaMsgId;
    public int field_receiveStatus;
    public long field_receiveTime;
    public String field_receiverName;
    public String field_talker;
    public String field_transferId;

    /* renamed from: d, reason: collision with root package name */
    public boolean f251001d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f251002e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f251003f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f251004g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f251005h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f251006i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f251007m = true;

    /* renamed from: n, reason: collision with root package name */
    public boolean f251008n = true;

    /* renamed from: o, reason: collision with root package name */
    public boolean f251009o = true;

    static {
        lt4.i0 i0Var = new lt4.i0("RemittanceRecord");
        f250990p = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f250991q = new String[]{"CREATE INDEX IF NOT EXISTS remittance_record_status_index ON RemittanceRecord(receiveStatus)", "CREATE INDEX IF NOT EXISTS remittance_record_talker_index ON RemittanceRecord(talker)"};
        f250992r = -1727368602;
        f250993s = -1232917541;
        f250994t = 1505638581;
        f250995u = -1180128302;
        f250996v = -881080743;
        f250997w = -952209084;
        f250998x = -755218150;
        f250999y = -1402055635;
        f251000z = -2103439280;
        A = 108705909;
        B = initAutoDBInfo(m9.class);
        C = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[9];
        String[] strArr = new String[10];
        e0Var.f264827c = strArr;
        strArr[0] = "transferId";
        e0Var.f264828d.put("transferId", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "transferId";
        e0Var.f264827c[1] = "locaMsgId";
        e0Var.f264828d.put("locaMsgId", "LONG");
        e0Var.f264827c[2] = "receiveStatus";
        e0Var.f264828d.put("receiveStatus", "INTEGER default '-1' ");
        e0Var.f264827c[3] = "isSend";
        e0Var.f264828d.put("isSend", "INTEGER");
        e0Var.f264827c[4] = "talker";
        e0Var.f264828d.put("talker", "TEXT");
        e0Var.f264827c[5] = "invalidtime";
        e0Var.f264828d.put("invalidtime", "LONG");
        e0Var.f264827c[6] = "receiverName";
        e0Var.f264828d.put("receiverName", "TEXT");
        e0Var.f264827c[7] = "hasClicked";
        e0Var.f264828d.put("hasClicked", "INTEGER");
        e0Var.f264827c[8] = "receiveTime";
        e0Var.f264828d.put("receiveTime", "LONG");
        e0Var.f264827c[9] = "rowid";
        e0Var.f264829e = " transferId TEXT PRIMARY KEY ,  locaMsgId LONG,  receiveStatus INTEGER default '-1' ,  isSend INTEGER,  talker TEXT,  invalidtime LONG,  receiverName TEXT,  hasClicked INTEGER,  receiveTime LONG";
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
            boolean z16 = true;
            if (f250992r == iHashCode) {
                try {
                    this.field_transferId = cursor.getString(i16);
                    this.f251001d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseRemittanceRecord", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250993s == iHashCode) {
                try {
                    this.field_locaMsgId = cursor.getLong(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseRemittanceRecord", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250994t == iHashCode) {
                try {
                    this.field_receiveStatus = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseRemittanceRecord", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250995u == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_isSend = z16;
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseRemittanceRecord", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250996v == iHashCode) {
                try {
                    this.field_talker = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseRemittanceRecord", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250997w == iHashCode) {
                try {
                    this.field_invalidtime = cursor.getLong(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseRemittanceRecord", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250998x == iHashCode) {
                try {
                    this.field_receiverName = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseRemittanceRecord", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250999y == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_hasClicked = z16;
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseRemittanceRecord", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251000z == iHashCode) {
                try {
                    this.field_receiveTime = cursor.getLong(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseRemittanceRecord", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f251001d) {
            contentValues.put("transferId", this.field_transferId);
        }
        if (this.f251002e) {
            contentValues.put("locaMsgId", Long.valueOf(this.field_locaMsgId));
        }
        if (this.f251003f) {
            contentValues.put("receiveStatus", Integer.valueOf(this.field_receiveStatus));
        }
        if (this.f251004g) {
            if (this.field_isSend) {
                contentValues.put("isSend", (Integer) 1);
            } else {
                contentValues.put("isSend", (Integer) 0);
            }
        }
        if (this.f251005h) {
            contentValues.put("talker", this.field_talker);
        }
        if (this.f251006i) {
            contentValues.put("invalidtime", Long.valueOf(this.field_invalidtime));
        }
        if (this.f251007m) {
            contentValues.put("receiverName", this.field_receiverName);
        }
        if (this.f251008n) {
            if (this.field_hasClicked) {
                contentValues.put("hasClicked", (Integer) 1);
            } else {
                contentValues.put("hasClicked", (Integer) 0);
            }
        }
        if (this.f251009o) {
            contentValues.put("receiveTime", Long.valueOf(this.field_receiveTime));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseRemittanceRecord", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS RemittanceRecord ( ");
        ht4.e0 e0Var = B;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f250991q) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseRemittanceRecord", "createTableSql %s", str2);
            i0Var.i("RemittanceRecord", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "RemittanceRecord", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseRemittanceRecord", "updateTableSql %s", str3);
            i0Var.i("RemittanceRecord", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseRemittanceRecord", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return B;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return C;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_transferId;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f250990p;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f250990p.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("transferId")) {
            this.field_transferId = contentValues.getAsString("transferId");
            if (z16) {
                this.f251001d = true;
            }
        }
        if (contentValues.containsKey("locaMsgId")) {
            this.field_locaMsgId = contentValues.getAsLong("locaMsgId").longValue();
            if (z16) {
                this.f251002e = true;
            }
        }
        if (contentValues.containsKey("receiveStatus")) {
            this.field_receiveStatus = contentValues.getAsInteger("receiveStatus").intValue();
            if (z16) {
                this.f251003f = true;
            }
        }
        if (contentValues.containsKey("isSend")) {
            this.field_isSend = contentValues.getAsInteger("isSend").intValue() != 0;
            if (z16) {
                this.f251004g = true;
            }
        }
        if (contentValues.containsKey("talker")) {
            this.field_talker = contentValues.getAsString("talker");
            if (z16) {
                this.f251005h = true;
            }
        }
        if (contentValues.containsKey("invalidtime")) {
            this.field_invalidtime = contentValues.getAsLong("invalidtime").longValue();
            if (z16) {
                this.f251006i = true;
            }
        }
        if (contentValues.containsKey("receiverName")) {
            this.field_receiverName = contentValues.getAsString("receiverName");
            if (z16) {
                this.f251007m = true;
            }
        }
        if (contentValues.containsKey("hasClicked")) {
            this.field_hasClicked = contentValues.getAsInteger("hasClicked").intValue() != 0;
            if (z16) {
                this.f251008n = true;
            }
        }
        if (contentValues.containsKey("receiveTime")) {
            this.field_receiveTime = contentValues.getAsLong("receiveTime").longValue();
            if (z16) {
                this.f251009o = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
