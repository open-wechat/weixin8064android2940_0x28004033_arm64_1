package g64;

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

/* loaded from: classes8.dex */
public class f extends f0 {
    public static final int A;
    public static final e0 B;
    public static final kt4.e C;

    /* renamed from: p */
    public static final i0 f236370p;

    /* renamed from: q */
    public static final String[] f236371q;

    /* renamed from: r */
    public static final int f236372r;

    /* renamed from: s */
    public static final int f236373s;

    /* renamed from: t */
    public static final int f236374t;

    /* renamed from: u */
    public static final int f236375u;

    /* renamed from: v */
    public static final int f236376v;

    /* renamed from: w */
    public static final int f236377w;

    /* renamed from: x */
    public static final int f236378x;

    /* renamed from: y */
    public static final int f236379y;

    /* renamed from: z */
    public static final int f236380z;
    public int field_CreateTime;
    public int field_DeleteInMsgList;
    public String field_Description;
    public int field_Read;
    public int field_ShowType;
    public String field_TextStatusId;
    public byte[] field_TopicInfo;
    public String field_UserName;
    public String field_thumbUrl;

    /* renamed from: d */
    public boolean f236381d = true;

    /* renamed from: e */
    public boolean f236382e = true;

    /* renamed from: f */
    public boolean f236383f = true;

    /* renamed from: g */
    public boolean f236384g = true;

    /* renamed from: h */
    public boolean f236385h = true;

    /* renamed from: i */
    public boolean f236386i = true;

    /* renamed from: m */
    public boolean f236387m = true;

    /* renamed from: n */
    public boolean f236388n = true;

    /* renamed from: o */
    public boolean f236389o = true;

    static {
        i0 i0Var = new i0("TextStatusReference");
        f236370p = i0Var;
        String tableName = i0Var.f300486a;
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        f236371q = new String[]{"CREATE INDEX IF NOT EXISTS TextStatusReference_TextStatusId_index ON TextStatusReference(TextStatusId)"};
        f236372r = 1214784794;
        f236373s = -202022634;
        f236374t = -932289015;
        f236375u = 1566917561;
        f236376v = 2543030;
        f236377w = -1902930339;
        f236378x = 424807759;
        f236379y = -274170889;
        f236380z = -56677412;
        A = 108705909;
        B = initAutoDBInfo(f.class);
        C = new kt4.e();
    }

    public static e0 initAutoDBInfo(Class cls) {
        e0 e0Var = new e0();
        e0Var.f264825a = new Field[9];
        String[] strArr = new String[10];
        e0Var.f264827c = strArr;
        strArr[0] = "TextStatusId";
        e0Var.f264828d.put("TextStatusId", "TEXT");
        e0Var.f264827c[1] = "UserName";
        e0Var.f264828d.put("UserName", "TEXT");
        e0Var.f264827c[2] = "CreateTime";
        e0Var.f264828d.put("CreateTime", "INTEGER");
        e0Var.f264827c[3] = "thumbUrl";
        e0Var.f264828d.put("thumbUrl", "TEXT");
        e0Var.f264827c[4] = "Read";
        e0Var.f264828d.put("Read", "INTEGER");
        e0Var.f264827c[5] = "TopicInfo";
        e0Var.f264828d.put("TopicInfo", "BLOB");
        e0Var.f264827c[6] = "DeleteInMsgList";
        e0Var.f264828d.put("DeleteInMsgList", "INTEGER");
        e0Var.f264827c[7] = "ShowType";
        e0Var.f264828d.put("ShowType", "INTEGER");
        e0Var.f264827c[8] = "Description";
        e0Var.f264828d.put("Description", "TEXT");
        e0Var.f264827c[9] = "rowid";
        e0Var.f264829e = " TextStatusId TEXT,  UserName TEXT,  CreateTime INTEGER,  thumbUrl TEXT,  Read INTEGER,  TopicInfo BLOB,  DeleteInMsgList INTEGER,  ShowType INTEGER,  Description TEXT";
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
            if (f236372r == iHashCode) {
                try {
                    this.field_TextStatusId = cursor.getString(i16);
                } catch (Throwable th6) {
                    m2.n("MicroMsg.SDK.BaseTextStatusReference", th6, "convertFrom %s", columnNames[i16]);
                    String str = z.f182616a;
                }
            } else if (f236373s == iHashCode) {
                try {
                    this.field_UserName = cursor.getString(i16);
                } catch (Throwable th7) {
                    m2.n("MicroMsg.SDK.BaseTextStatusReference", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = z.f182616a;
                }
            } else if (f236374t == iHashCode) {
                try {
                    this.field_CreateTime = cursor.getInt(i16);
                } catch (Throwable th8) {
                    m2.n("MicroMsg.SDK.BaseTextStatusReference", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = z.f182616a;
                }
            } else if (f236375u == iHashCode) {
                try {
                    this.field_thumbUrl = cursor.getString(i16);
                } catch (Throwable th9) {
                    m2.n("MicroMsg.SDK.BaseTextStatusReference", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = z.f182616a;
                }
            } else if (f236376v == iHashCode) {
                try {
                    this.field_Read = cursor.getInt(i16);
                } catch (Throwable th10) {
                    m2.n("MicroMsg.SDK.BaseTextStatusReference", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = z.f182616a;
                }
            } else if (f236377w == iHashCode) {
                try {
                    this.field_TopicInfo = cursor.getBlob(i16);
                } catch (Throwable th11) {
                    m2.n("MicroMsg.SDK.BaseTextStatusReference", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = z.f182616a;
                }
            } else if (f236378x == iHashCode) {
                try {
                    this.field_DeleteInMsgList = cursor.getInt(i16);
                } catch (Throwable th12) {
                    m2.n("MicroMsg.SDK.BaseTextStatusReference", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = z.f182616a;
                }
            } else if (f236379y == iHashCode) {
                try {
                    this.field_ShowType = cursor.getInt(i16);
                } catch (Throwable th13) {
                    m2.n("MicroMsg.SDK.BaseTextStatusReference", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = z.f182616a;
                }
            } else if (f236380z == iHashCode) {
                try {
                    this.field_Description = cursor.getString(i16);
                } catch (Throwable th14) {
                    m2.n("MicroMsg.SDK.BaseTextStatusReference", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = z.f182616a;
                }
            } else if (A == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f236381d) {
            contentValues.put("TextStatusId", this.field_TextStatusId);
        }
        if (this.f236382e) {
            contentValues.put("UserName", this.field_UserName);
        }
        if (this.f236383f) {
            contentValues.put("CreateTime", Integer.valueOf(this.field_CreateTime));
        }
        if (this.f236384g) {
            contentValues.put("thumbUrl", this.field_thumbUrl);
        }
        if (this.f236385h) {
            contentValues.put("Read", Integer.valueOf(this.field_Read));
        }
        if (this.f236386i) {
            contentValues.put("TopicInfo", this.field_TopicInfo);
        }
        if (this.f236387m) {
            contentValues.put("DeleteInMsgList", Integer.valueOf(this.field_DeleteInMsgList));
        }
        if (this.f236388n) {
            contentValues.put("ShowType", Integer.valueOf(this.field_ShowType));
        }
        if (this.f236389o) {
            contentValues.put("Description", this.field_Description);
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
            m2.e("MicroMsg.SDK.BaseTextStatusReference", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS TextStatusReference ( ");
        e0 e0Var = B;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f236371q) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            m2.j("MicroMsg.SDK.BaseTextStatusReference", "createTableSql %s", str2);
            i0Var.i("TextStatusReference", str2);
        }
        for (String str3 : l0.getUpdateSQLs(e0Var, "TextStatusReference", i0Var)) {
            m2.j("MicroMsg.SDK.BaseTextStatusReference", "updateTableSql %s", str3);
            i0Var.i("TextStatusReference", str3);
        }
        m2.j("MicroMsg.SDK.BaseTextStatusReference", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public e0 getDBInfo() {
        return B;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return C;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public i0 getTable() {
        return f236370p;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f236370p.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("TextStatusId")) {
            this.field_TextStatusId = contentValues.getAsString("TextStatusId");
            if (z16) {
                this.f236381d = true;
            }
        }
        if (contentValues.containsKey("UserName")) {
            this.field_UserName = contentValues.getAsString("UserName");
            if (z16) {
                this.f236382e = true;
            }
        }
        if (contentValues.containsKey("CreateTime")) {
            this.field_CreateTime = contentValues.getAsInteger("CreateTime").intValue();
            if (z16) {
                this.f236383f = true;
            }
        }
        if (contentValues.containsKey("thumbUrl")) {
            this.field_thumbUrl = contentValues.getAsString("thumbUrl");
            if (z16) {
                this.f236384g = true;
            }
        }
        if (contentValues.containsKey("Read")) {
            this.field_Read = contentValues.getAsInteger("Read").intValue();
            if (z16) {
                this.f236385h = true;
            }
        }
        if (contentValues.containsKey("TopicInfo")) {
            this.field_TopicInfo = contentValues.getAsByteArray("TopicInfo");
            if (z16) {
                this.f236386i = true;
            }
        }
        if (contentValues.containsKey("DeleteInMsgList")) {
            this.field_DeleteInMsgList = contentValues.getAsInteger("DeleteInMsgList").intValue();
            if (z16) {
                this.f236387m = true;
            }
        }
        if (contentValues.containsKey("ShowType")) {
            this.field_ShowType = contentValues.getAsInteger("ShowType").intValue();
            if (z16) {
                this.f236388n = true;
            }
        }
        if (contentValues.containsKey("Description")) {
            this.field_Description = contentValues.getAsString("Description");
            if (z16) {
                this.f236389o = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
