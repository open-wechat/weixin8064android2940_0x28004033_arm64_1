package dq3;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import gl.d4;
import ht4.e0;
import ht4.f0;
import ht4.l0;
import java.lang.reflect.Field;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import kt4.e;
import lt4.i0;

/* loaded from: classes2.dex */
public class b extends f0 {

    /* renamed from: g, reason: collision with root package name */
    public static final i0 f215524g;

    /* renamed from: h, reason: collision with root package name */
    public static final String[] f215525h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f215526i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f215527m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f215528n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f215529o;

    /* renamed from: p, reason: collision with root package name */
    public static final e0 f215530p;

    /* renamed from: q, reason: collision with root package name */
    public static final e f215531q;

    /* renamed from: d, reason: collision with root package name */
    public boolean f215532d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f215533e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f215534f = true;
    public boolean field_isshowed;
    public int field_lastshaketime;
    public String field_username;

    static {
        i0 i0Var = new i0("ShakeNewYearFriendInfo");
        f215524g = i0Var;
        String tableName = i0Var.f300486a;
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        f215525h = new String[0];
        f215526i = -265713450;
        f215527m = -1284856579;
        f215528n = 687022598;
        f215529o = 108705909;
        f215530p = initAutoDBInfo(b.class);
        f215531q = new e();
    }

    public static e0 initAutoDBInfo(Class cls) {
        e0 e0Var = new e0();
        e0Var.f264825a = new Field[3];
        String[] strArr = new String[4];
        e0Var.f264827c = strArr;
        strArr[0] = d4.COL_USERNAME;
        e0Var.f264828d.put(d4.COL_USERNAME, "TEXT default ''  PRIMARY KEY ");
        e0Var.f264826b = d4.COL_USERNAME;
        e0Var.f264827c[1] = "lastshaketime";
        e0Var.f264828d.put("lastshaketime", "INTEGER default '0' ");
        e0Var.f264827c[2] = "isshowed";
        e0Var.f264828d.put("isshowed", "INTEGER default 'false' ");
        e0Var.f264827c[3] = "rowid";
        e0Var.f264829e = " username TEXT default ''  PRIMARY KEY ,  lastshaketime INTEGER default '0' ,  isshowed INTEGER default 'false' ";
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
            if (f215526i == iHashCode) {
                try {
                    this.field_username = cursor.getString(i16);
                    this.f215532d = true;
                } catch (Throwable th6) {
                    m2.n("MicroMsg.SDK.BaseShakeNewYearFriendInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = z.f182616a;
                }
            } else if (f215527m == iHashCode) {
                try {
                    this.field_lastshaketime = cursor.getInt(i16);
                } catch (Throwable th7) {
                    m2.n("MicroMsg.SDK.BaseShakeNewYearFriendInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = z.f182616a;
                }
            } else if (f215528n == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_isshowed = z16;
                } catch (Throwable th8) {
                    m2.n("MicroMsg.SDK.BaseShakeNewYearFriendInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = z.f182616a;
                }
            } else if (f215529o == iHashCode) {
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
        if (this.f215532d) {
            contentValues.put(d4.COL_USERNAME, this.field_username);
        }
        if (this.f215533e) {
            contentValues.put("lastshaketime", Integer.valueOf(this.field_lastshaketime));
        }
        if (this.f215534f) {
            if (this.field_isshowed) {
                contentValues.put("isshowed", (Integer) 1);
            } else {
                contentValues.put("isshowed", (Integer) 0);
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
            m2.e("MicroMsg.SDK.BaseShakeNewYearFriendInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS ShakeNewYearFriendInfo ( ");
        e0 e0Var = f215530p;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f215525h) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            m2.j("MicroMsg.SDK.BaseShakeNewYearFriendInfo", "createTableSql %s", str2);
            i0Var.i("ShakeNewYearFriendInfo", str2);
        }
        for (String str3 : l0.getUpdateSQLs(e0Var, "ShakeNewYearFriendInfo", i0Var)) {
            m2.j("MicroMsg.SDK.BaseShakeNewYearFriendInfo", "updateTableSql %s", str3);
            i0Var.i("ShakeNewYearFriendInfo", str3);
        }
        m2.j("MicroMsg.SDK.BaseShakeNewYearFriendInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public e0 getDBInfo() {
        return f215530p;
    }

    @Override // ht4.f0
    public e getObserverOwner() {
        return f215531q;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_username;
    }

    @Override // ht4.f0
    public i0 getTable() {
        return f215524g;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f215524g.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey(d4.COL_USERNAME)) {
            this.field_username = contentValues.getAsString(d4.COL_USERNAME);
            if (z16) {
                this.f215532d = true;
            }
        }
        if (contentValues.containsKey("lastshaketime")) {
            this.field_lastshaketime = contentValues.getAsInteger("lastshaketime").intValue();
            if (z16) {
                this.f215533e = true;
            }
        }
        if (contentValues.containsKey("isshowed")) {
            this.field_isshowed = contentValues.getAsInteger("isshowed").intValue() != 0;
            if (z16) {
                this.f215534f = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
