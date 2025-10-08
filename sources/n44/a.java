package n44;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import ht4.e0;
import ht4.f0;
import ht4.l0;
import java.lang.reflect.Field;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import lt4.i0;

/* loaded from: classes6.dex */
public class a extends f0 {

    /* renamed from: m */
    public static final i0 f308689m;

    /* renamed from: n */
    public static final String[] f308690n;

    /* renamed from: o */
    public static final int f308691o;

    /* renamed from: p */
    public static final int f308692p;

    /* renamed from: q */
    public static final int f308693q;

    /* renamed from: r */
    public static final int f308694r;

    /* renamed from: s */
    public static final int f308695s;

    /* renamed from: t */
    public static final int f308696t;

    /* renamed from: u */
    public static final int f308697u;

    /* renamed from: v */
    public static final e0 f308698v;

    /* renamed from: w */
    public static final kt4.e f308699w;
    public String field_businessKey;
    public int field_businessType;
    public String field_guardianUserName;
    public long field_msgSvrId;
    public long field_time;
    public String field_wardUserName;

    /* renamed from: d */
    public boolean f308700d = true;

    /* renamed from: e */
    public boolean f308701e = true;

    /* renamed from: f */
    public boolean f308702f = true;

    /* renamed from: g */
    public boolean f308703g = true;

    /* renamed from: h */
    public boolean f308704h = true;

    /* renamed from: i */
    public boolean f308705i = true;

    static {
        i0 i0Var = new i0("TeenModeAuthorization");
        f308689m = i0Var;
        String tableName = i0Var.f300486a;
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        f308690n = new String[0];
        f308691o = 1225215615;
        f308692p = -672734438;
        f308693q = -356714073;
        f308694r = -1516193902;
        f308695s = -1294411543;
        f308696t = 3560141;
        f308697u = 108705909;
        f308698v = initAutoDBInfo(a.class);
        f308699w = new kt4.e();
    }

    public static e0 initAutoDBInfo(Class cls) {
        e0 e0Var = new e0();
        e0Var.f264825a = new Field[6];
        String[] strArr = new String[7];
        e0Var.f264827c = strArr;
        strArr[0] = "businessKey";
        e0Var.f264828d.put("businessKey", "TEXT");
        e0Var.f264827c[1] = "businessType";
        e0Var.f264828d.put("businessType", "INTEGER");
        e0Var.f264827c[2] = "guardianUserName";
        e0Var.f264828d.put("guardianUserName", "TEXT");
        e0Var.f264827c[3] = "wardUserName";
        e0Var.f264828d.put("wardUserName", "TEXT");
        e0Var.f264827c[4] = "msgSvrId";
        e0Var.f264828d.put("msgSvrId", "LONG");
        e0Var.f264827c[5] = "time";
        e0Var.f264828d.put("time", "LONG");
        e0Var.f264827c[6] = "rowid";
        e0Var.f264829e = " businessKey TEXT,  businessType INTEGER,  guardianUserName TEXT,  wardUserName TEXT,  msgSvrId LONG,  time LONG";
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
            if (f308691o == iHashCode) {
                try {
                    this.field_businessKey = cursor.getString(i16);
                } catch (Throwable th6) {
                    m2.n("MicroMsg.SDK.BaseTeenModeAuthorization", th6, "convertFrom %s", columnNames[i16]);
                    String str = z.f182616a;
                }
            } else if (f308692p == iHashCode) {
                try {
                    this.field_businessType = cursor.getInt(i16);
                } catch (Throwable th7) {
                    m2.n("MicroMsg.SDK.BaseTeenModeAuthorization", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = z.f182616a;
                }
            } else if (f308693q == iHashCode) {
                try {
                    this.field_guardianUserName = cursor.getString(i16);
                } catch (Throwable th8) {
                    m2.n("MicroMsg.SDK.BaseTeenModeAuthorization", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = z.f182616a;
                }
            } else if (f308694r == iHashCode) {
                try {
                    this.field_wardUserName = cursor.getString(i16);
                } catch (Throwable th9) {
                    m2.n("MicroMsg.SDK.BaseTeenModeAuthorization", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = z.f182616a;
                }
            } else if (f308695s == iHashCode) {
                try {
                    this.field_msgSvrId = cursor.getLong(i16);
                } catch (Throwable th10) {
                    m2.n("MicroMsg.SDK.BaseTeenModeAuthorization", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = z.f182616a;
                }
            } else if (f308696t == iHashCode) {
                try {
                    this.field_time = cursor.getLong(i16);
                } catch (Throwable th11) {
                    m2.n("MicroMsg.SDK.BaseTeenModeAuthorization", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = z.f182616a;
                }
            } else if (f308697u == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f308700d) {
            contentValues.put("businessKey", this.field_businessKey);
        }
        if (this.f308701e) {
            contentValues.put("businessType", Integer.valueOf(this.field_businessType));
        }
        if (this.f308702f) {
            contentValues.put("guardianUserName", this.field_guardianUserName);
        }
        if (this.f308703g) {
            contentValues.put("wardUserName", this.field_wardUserName);
        }
        if (this.f308704h) {
            contentValues.put("msgSvrId", Long.valueOf(this.field_msgSvrId));
        }
        if (this.f308705i) {
            contentValues.put("time", Long.valueOf(this.field_time));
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
            m2.e("MicroMsg.SDK.BaseTeenModeAuthorization", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS TeenModeAuthorization ( ");
        e0 e0Var = f308698v;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f308690n) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            m2.j("MicroMsg.SDK.BaseTeenModeAuthorization", "createTableSql %s", str2);
            i0Var.i("TeenModeAuthorization", str2);
        }
        for (String str3 : l0.getUpdateSQLs(e0Var, "TeenModeAuthorization", i0Var)) {
            m2.j("MicroMsg.SDK.BaseTeenModeAuthorization", "updateTableSql %s", str3);
            i0Var.i("TeenModeAuthorization", str3);
        }
        m2.j("MicroMsg.SDK.BaseTeenModeAuthorization", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public e0 getDBInfo() {
        return f308698v;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f308699w;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public i0 getTable() {
        return f308689m;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f308689m.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("businessKey")) {
            this.field_businessKey = contentValues.getAsString("businessKey");
            if (z16) {
                this.f308700d = true;
            }
        }
        if (contentValues.containsKey("businessType")) {
            this.field_businessType = contentValues.getAsInteger("businessType").intValue();
            if (z16) {
                this.f308701e = true;
            }
        }
        if (contentValues.containsKey("guardianUserName")) {
            this.field_guardianUserName = contentValues.getAsString("guardianUserName");
            if (z16) {
                this.f308702f = true;
            }
        }
        if (contentValues.containsKey("wardUserName")) {
            this.field_wardUserName = contentValues.getAsString("wardUserName");
            if (z16) {
                this.f308703g = true;
            }
        }
        if (contentValues.containsKey("msgSvrId")) {
            this.field_msgSvrId = contentValues.getAsLong("msgSvrId").longValue();
            if (z16) {
                this.f308704h = true;
            }
        }
        if (contentValues.containsKey("time")) {
            this.field_time = contentValues.getAsLong("time").longValue();
            if (z16) {
                this.f308705i = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
