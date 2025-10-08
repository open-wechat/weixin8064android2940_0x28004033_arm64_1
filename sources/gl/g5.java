package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class g5 extends ht4.f0 {
    public static final kt4.e A;

    /* renamed from: o */
    public static final lt4.i0 f249630o;

    /* renamed from: p */
    public static final String[] f249631p;

    /* renamed from: q */
    public static final int f249632q;

    /* renamed from: r */
    public static final int f249633r;

    /* renamed from: s */
    public static final int f249634s;

    /* renamed from: t */
    public static final int f249635t;

    /* renamed from: u */
    public static final int f249636u;

    /* renamed from: v */
    public static final int f249637v;

    /* renamed from: w */
    public static final int f249638w;

    /* renamed from: x */
    public static final int f249639x;

    /* renamed from: y */
    public static final int f249640y;

    /* renamed from: z */
    public static final ht4.e0 f249641z;
    public int field_accountType;
    public String field_avatarURL;
    public ew2.l field_jumpInfo;
    public String field_nickname;
    public int field_sex;
    public String field_tag;
    public long field_updateTime;
    public String field_username;

    /* renamed from: d */
    public boolean f249642d = true;

    /* renamed from: e */
    public boolean f249643e = true;

    /* renamed from: f */
    public boolean f249644f = true;

    /* renamed from: g */
    public boolean f249645g = true;

    /* renamed from: h */
    public boolean f249646h = true;

    /* renamed from: i */
    public boolean f249647i = true;

    /* renamed from: m */
    public boolean f249648m = true;

    /* renamed from: n */
    public boolean f249649n = true;

    static {
        lt4.i0 i0Var = new lt4.i0("GameLifeContact");
        f249630o = i0Var;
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
        f249631p = new String[0];
        f249632q = -265713450;
        f249633r = 866168583;
        f249634s = 70690926;
        f249635t = -428647082;
        f249636u = 113766;
        f249637v = 114586;
        f249638w = -255654404;
        f249639x = -295931082;
        f249640y = 108705909;
        f249641z = initAutoDBInfo(g5.class);
        A = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[8];
        String[] strArr = new String[9];
        e0Var.f264827c = strArr;
        strArr[0] = d4.COL_USERNAME;
        e0Var.f264828d.put(d4.COL_USERNAME, "TEXT default ''  PRIMARY KEY ");
        e0Var.f264826b = d4.COL_USERNAME;
        e0Var.f264827c[1] = "accountType";
        e0Var.f264828d.put("accountType", "INTEGER default '0' ");
        e0Var.f264827c[2] = "nickname";
        e0Var.f264828d.put("nickname", "TEXT default '' ");
        e0Var.f264827c[3] = "avatarURL";
        e0Var.f264828d.put("avatarURL", "TEXT default '' ");
        e0Var.f264827c[4] = "sex";
        e0Var.f264828d.put("sex", "INTEGER default '0' ");
        e0Var.f264827c[5] = "tag";
        e0Var.f264828d.put("tag", "TEXT default '' ");
        e0Var.f264827c[6] = "jumpInfo";
        e0Var.f264828d.put("jumpInfo", "BLOB");
        e0Var.f264827c[7] = d4.COL_UPDATETIME;
        e0Var.f264828d.put(d4.COL_UPDATETIME, "LONG");
        e0Var.f264827c[8] = "rowid";
        e0Var.f264829e = " username TEXT default ''  PRIMARY KEY ,  accountType INTEGER default '0' ,  nickname TEXT default '' ,  avatarURL TEXT default '' ,  sex INTEGER default '0' ,  tag TEXT default '' ,  jumpInfo BLOB,  updateTime LONG";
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
            if (f249632q == iHashCode) {
                try {
                    this.field_username = cursor.getString(i16);
                    this.f249642d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameLifeContact", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249633r == iHashCode) {
                try {
                    this.field_accountType = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameLifeContact", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249634s == iHashCode) {
                try {
                    this.field_nickname = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameLifeContact", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249635t == iHashCode) {
                try {
                    this.field_avatarURL = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameLifeContact", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249636u == iHashCode) {
                try {
                    this.field_sex = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameLifeContact", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249637v == iHashCode) {
                try {
                    this.field_tag = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameLifeContact", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249638w == iHashCode) {
                try {
                    byte[] blob = cursor.getBlob(i16);
                    if (blob != null && blob.length > 0) {
                        this.field_jumpInfo = (ew2.l) new ew2.l().parseFrom(blob);
                    }
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameLifeContact", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249639x == iHashCode) {
                try {
                    this.field_updateTime = cursor.getLong(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameLifeContact", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249640y == iHashCode) {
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
        if (this.f249642d) {
            contentValues.put(d4.COL_USERNAME, this.field_username);
        }
        if (this.f249643e) {
            contentValues.put("accountType", Integer.valueOf(this.field_accountType));
        }
        if (this.field_nickname == null) {
            this.field_nickname = "";
        }
        if (this.f249644f) {
            contentValues.put("nickname", this.field_nickname);
        }
        if (this.field_avatarURL == null) {
            this.field_avatarURL = "";
        }
        if (this.f249645g) {
            contentValues.put("avatarURL", this.field_avatarURL);
        }
        if (this.f249646h) {
            contentValues.put("sex", Integer.valueOf(this.field_sex));
        }
        if (this.field_tag == null) {
            this.field_tag = "";
        }
        if (this.f249647i) {
            contentValues.put("tag", this.field_tag);
        }
        if (this.f249648m) {
            ew2.l lVar = this.field_jumpInfo;
            if (lVar != null) {
                try {
                    contentValues.put("jumpInfo", lVar.toByteArray());
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseGameLifeContact", e16.getMessage(), null);
                }
            } else {
                contentValues.put("jumpInfo", (byte[]) null);
            }
        }
        if (this.f249649n) {
            contentValues.put(d4.COL_UPDATETIME, Long.valueOf(this.field_updateTime));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseGameLifeContact", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS GameLifeContact ( ");
        ht4.e0 e0Var = f249641z;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f249631p) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGameLifeContact", "createTableSql %s", str2);
            i0Var.i("GameLifeContact", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "GameLifeContact", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGameLifeContact", "updateTableSql %s", str3);
            i0Var.i("GameLifeContact", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGameLifeContact", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f249641z;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return A;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_username;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f249630o;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f249630o.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey(d4.COL_USERNAME)) {
            this.field_username = contentValues.getAsString(d4.COL_USERNAME);
            if (z16) {
                this.f249642d = true;
            }
        }
        if (contentValues.containsKey("accountType")) {
            this.field_accountType = contentValues.getAsInteger("accountType").intValue();
            if (z16) {
                this.f249643e = true;
            }
        }
        if (contentValues.containsKey("nickname")) {
            this.field_nickname = contentValues.getAsString("nickname");
            if (z16) {
                this.f249644f = true;
            }
        }
        if (contentValues.containsKey("avatarURL")) {
            this.field_avatarURL = contentValues.getAsString("avatarURL");
            if (z16) {
                this.f249645g = true;
            }
        }
        if (contentValues.containsKey("sex")) {
            this.field_sex = contentValues.getAsInteger("sex").intValue();
            if (z16) {
                this.f249646h = true;
            }
        }
        if (contentValues.containsKey("tag")) {
            this.field_tag = contentValues.getAsString("tag");
            if (z16) {
                this.f249647i = true;
            }
        }
        if (contentValues.containsKey("jumpInfo")) {
            try {
                byte[] asByteArray = contentValues.getAsByteArray("jumpInfo");
                if (asByteArray != null && asByteArray.length > 0) {
                    this.field_jumpInfo = (ew2.l) new ew2.l().parseFrom(asByteArray);
                    if (z16) {
                        this.f249648m = true;
                    }
                }
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseGameLifeContact", e16.getMessage(), null);
            }
        }
        if (contentValues.containsKey(d4.COL_UPDATETIME)) {
            this.field_updateTime = contentValues.getAsLong(d4.COL_UPDATETIME).longValue();
            if (z16) {
                this.f249649n = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
