package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class j7 extends ht4.f0 {

    /* renamed from: n, reason: collision with root package name */
    public static final lt4.i0 f250357n;

    /* renamed from: o, reason: collision with root package name */
    public static final String[] f250358o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f250359p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f250360q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f250361r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f250362s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f250363t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f250364u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f250365v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f250366w;

    /* renamed from: x, reason: collision with root package name */
    public static final ht4.e0 f250367x;

    /* renamed from: y, reason: collision with root package name */
    public static final kt4.e f250368y;
    public String field_available_otb;
    public int field_is_overdue;
    public int field_is_show_entry;
    public String field_loan_jump_url;
    public int field_red_dot_index;
    public String field_tips;
    public String field_title;

    /* renamed from: d, reason: collision with root package name */
    public boolean f250369d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f250370e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f250371f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f250372g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f250373h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f250374i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f250375m = true;

    static {
        lt4.i0 i0Var = new lt4.i0("LoanEntryInfo");
        f250357n = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f250358o = new String[0];
        f250359p = 110371416;
        f250360q = 1303780429;
        f250361r = -1513215954;
        f250362s = -876896539;
        f250363t = 3560248;
        f250364u = 409014923;
        f250365v = 1873403047;
        f250366w = 108705909;
        f250367x = initAutoDBInfo(j7.class);
        f250368y = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[7];
        String[] strArr = new String[8];
        e0Var.f264827c = strArr;
        strArr[0] = FFmpegMetadataRetriever.METADATA_KEY_TITLE;
        e0Var.f264828d.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "TEXT PRIMARY KEY ");
        e0Var.f264826b = FFmpegMetadataRetriever.METADATA_KEY_TITLE;
        e0Var.f264827c[1] = "loan_jump_url";
        e0Var.f264828d.put("loan_jump_url", "TEXT");
        e0Var.f264827c[2] = "red_dot_index";
        e0Var.f264828d.put("red_dot_index", "INTEGER");
        e0Var.f264827c[3] = "is_show_entry";
        e0Var.f264828d.put("is_show_entry", "INTEGER");
        e0Var.f264827c[4] = "tips";
        e0Var.f264828d.put("tips", "TEXT");
        e0Var.f264827c[5] = "is_overdue";
        e0Var.f264828d.put("is_overdue", "INTEGER");
        e0Var.f264827c[6] = "available_otb";
        e0Var.f264828d.put("available_otb", "TEXT");
        e0Var.f264827c[7] = "rowid";
        e0Var.f264829e = " title TEXT PRIMARY KEY ,  loan_jump_url TEXT,  red_dot_index INTEGER,  is_show_entry INTEGER,  tips TEXT,  is_overdue INTEGER,  available_otb TEXT";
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
            if (f250359p == iHashCode) {
                try {
                    this.field_title = cursor.getString(i16);
                    this.f250369d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLoanEntryInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250360q == iHashCode) {
                try {
                    this.field_loan_jump_url = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLoanEntryInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250361r == iHashCode) {
                try {
                    this.field_red_dot_index = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLoanEntryInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250362s == iHashCode) {
                try {
                    this.field_is_show_entry = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLoanEntryInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250363t == iHashCode) {
                try {
                    this.field_tips = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLoanEntryInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250364u == iHashCode) {
                try {
                    this.field_is_overdue = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLoanEntryInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250365v == iHashCode) {
                try {
                    this.field_available_otb = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLoanEntryInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250366w == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f250369d) {
            contentValues.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, this.field_title);
        }
        if (this.f250370e) {
            contentValues.put("loan_jump_url", this.field_loan_jump_url);
        }
        if (this.f250371f) {
            contentValues.put("red_dot_index", Integer.valueOf(this.field_red_dot_index));
        }
        if (this.f250372g) {
            contentValues.put("is_show_entry", Integer.valueOf(this.field_is_show_entry));
        }
        if (this.f250373h) {
            contentValues.put("tips", this.field_tips);
        }
        if (this.f250374i) {
            contentValues.put("is_overdue", Integer.valueOf(this.field_is_overdue));
        }
        if (this.f250375m) {
            contentValues.put("available_otb", this.field_available_otb);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseLoanEntryInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS LoanEntryInfo ( ");
        ht4.e0 e0Var = f250367x;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f250358o) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseLoanEntryInfo", "createTableSql %s", str2);
            i0Var.i("LoanEntryInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "LoanEntryInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseLoanEntryInfo", "updateTableSql %s", str3);
            i0Var.i("LoanEntryInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseLoanEntryInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f250367x;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f250368y;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_title;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f250357n;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f250357n.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey(FFmpegMetadataRetriever.METADATA_KEY_TITLE)) {
            this.field_title = contentValues.getAsString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            if (z16) {
                this.f250369d = true;
            }
        }
        if (contentValues.containsKey("loan_jump_url")) {
            this.field_loan_jump_url = contentValues.getAsString("loan_jump_url");
            if (z16) {
                this.f250370e = true;
            }
        }
        if (contentValues.containsKey("red_dot_index")) {
            this.field_red_dot_index = contentValues.getAsInteger("red_dot_index").intValue();
            if (z16) {
                this.f250371f = true;
            }
        }
        if (contentValues.containsKey("is_show_entry")) {
            this.field_is_show_entry = contentValues.getAsInteger("is_show_entry").intValue();
            if (z16) {
                this.f250372g = true;
            }
        }
        if (contentValues.containsKey("tips")) {
            this.field_tips = contentValues.getAsString("tips");
            if (z16) {
                this.f250373h = true;
            }
        }
        if (contentValues.containsKey("is_overdue")) {
            this.field_is_overdue = contentValues.getAsInteger("is_overdue").intValue();
            if (z16) {
                this.f250374i = true;
            }
        }
        if (contentValues.containsKey("available_otb")) {
            this.field_available_otb = contentValues.getAsString("available_otb");
            if (z16) {
                this.f250375m = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
