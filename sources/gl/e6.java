package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.LinkedList;
import wq4.c06;

/* loaded from: classes7.dex */
public class e6 extends ht4.f0 {
    public static final kt4.e A;

    /* renamed from: o */
    public static final lt4.i0 f249145o;

    /* renamed from: p */
    public static final String[] f249146p;

    /* renamed from: q */
    public static final int f249147q;

    /* renamed from: r */
    public static final int f249148r;

    /* renamed from: s */
    public static final int f249149s;

    /* renamed from: t */
    public static final int f249150t;

    /* renamed from: u */
    public static final int f249151u;

    /* renamed from: v */
    public static final int f249152v;

    /* renamed from: w */
    public static final int f249153w;

    /* renamed from: x */
    public static final int f249154x;

    /* renamed from: y */
    public static final int f249155y;

    /* renamed from: z */
    public static final ht4.e0 f249156z;
    public String field_appusername;
    public int field_likecount;
    public String field_rankID;
    public int field_ranknum;
    public int field_score;
    public int field_selfLikeState;
    public c06 field_sportRecord;
    public String field_username;

    /* renamed from: d */
    public boolean f249157d = true;

    /* renamed from: e */
    public boolean f249158e = true;

    /* renamed from: f */
    public boolean f249159f = true;

    /* renamed from: g */
    public boolean f249160g = true;

    /* renamed from: h */
    public boolean f249161h = true;

    /* renamed from: i */
    public boolean f249162i = true;

    /* renamed from: m */
    public boolean f249163m = true;

    /* renamed from: n */
    public boolean f249164n = true;

    static {
        lt4.i0 i0Var = new lt4.i0("HardDeviceRankInfo");
        f249145o = i0Var;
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
        f249146p = new String[0];
        f249147q = -938280377;
        f249148r = 417550839;
        f249149s = -265713450;
        f249150t = 978116570;
        f249151u = 109264530;
        f249152v = -160053288;
        f249153w = -1061613234;
        f249154x = -657581851;
        f249155y = 108705909;
        f249156z = initAutoDBInfo(e6.class);
        A = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[8];
        String[] strArr = new String[9];
        e0Var.f264827c = strArr;
        strArr[0] = "rankID";
        e0Var.f264828d.put("rankID", "TEXT");
        e0Var.f264827c[1] = "appusername";
        e0Var.f264828d.put("appusername", "TEXT");
        e0Var.f264827c[2] = d4.COL_USERNAME;
        e0Var.f264828d.put(d4.COL_USERNAME, "TEXT");
        e0Var.f264827c[3] = "ranknum";
        e0Var.f264828d.put("ranknum", "INTEGER");
        e0Var.f264827c[4] = oa.b.SCORE;
        e0Var.f264828d.put(oa.b.SCORE, "INTEGER");
        e0Var.f264827c[5] = "likecount";
        e0Var.f264828d.put("likecount", "INTEGER default '0' ");
        e0Var.f264827c[6] = "selfLikeState";
        e0Var.f264828d.put("selfLikeState", "INTEGER default '3' ");
        e0Var.f264827c[7] = "sportRecord";
        e0Var.f264828d.put("sportRecord", "BLOB");
        e0Var.f264827c[8] = "rowid";
        e0Var.f264829e = " rankID TEXT,  appusername TEXT,  username TEXT,  ranknum INTEGER,  score INTEGER,  likecount INTEGER default '0' ,  selfLikeState INTEGER default '3' ,  sportRecord BLOB";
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
            if (f249147q == iHashCode) {
                try {
                    this.field_rankID = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseHardDeviceRankInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249148r == iHashCode) {
                try {
                    this.field_appusername = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseHardDeviceRankInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249149s == iHashCode) {
                try {
                    this.field_username = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseHardDeviceRankInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249150t == iHashCode) {
                try {
                    this.field_ranknum = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseHardDeviceRankInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249151u == iHashCode) {
                try {
                    this.field_score = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseHardDeviceRankInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249152v == iHashCode) {
                try {
                    this.field_likecount = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseHardDeviceRankInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249153w == iHashCode) {
                try {
                    this.field_selfLikeState = cursor.getInt(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseHardDeviceRankInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249154x == iHashCode) {
                try {
                    byte[] blob = cursor.getBlob(i16);
                    if (blob != null && blob.length > 0) {
                        this.field_sportRecord = (c06) new c06().parseFrom(blob);
                    }
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseHardDeviceRankInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249155y == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f249157d) {
            contentValues.put("rankID", this.field_rankID);
        }
        if (this.f249158e) {
            contentValues.put("appusername", this.field_appusername);
        }
        if (this.f249159f) {
            contentValues.put(d4.COL_USERNAME, this.field_username);
        }
        if (this.f249160g) {
            contentValues.put("ranknum", Integer.valueOf(this.field_ranknum));
        }
        if (this.f249161h) {
            contentValues.put(oa.b.SCORE, Integer.valueOf(this.field_score));
        }
        if (this.f249162i) {
            contentValues.put("likecount", Integer.valueOf(this.field_likecount));
        }
        if (this.f249163m) {
            contentValues.put("selfLikeState", Integer.valueOf(this.field_selfLikeState));
        }
        if (this.f249164n) {
            c06 c06Var = this.field_sportRecord;
            if (c06Var != null) {
                try {
                    contentValues.put("sportRecord", c06Var.toByteArray());
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseHardDeviceRankInfo", e16.getMessage(), null);
                }
            } else {
                contentValues.put("sportRecord", (byte[]) null);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseHardDeviceRankInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS HardDeviceRankInfo ( ");
        ht4.e0 e0Var = f249156z;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f249146p) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseHardDeviceRankInfo", "createTableSql %s", str2);
            i0Var.i("HardDeviceRankInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "HardDeviceRankInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseHardDeviceRankInfo", "updateTableSql %s", str3);
            i0Var.i("HardDeviceRankInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseHardDeviceRankInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f249156z;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return A;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f249145o;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f249145o.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("rankID")) {
            this.field_rankID = contentValues.getAsString("rankID");
            if (z16) {
                this.f249157d = true;
            }
        }
        if (contentValues.containsKey("appusername")) {
            this.field_appusername = contentValues.getAsString("appusername");
            if (z16) {
                this.f249158e = true;
            }
        }
        if (contentValues.containsKey(d4.COL_USERNAME)) {
            this.field_username = contentValues.getAsString(d4.COL_USERNAME);
            if (z16) {
                this.f249159f = true;
            }
        }
        if (contentValues.containsKey("ranknum")) {
            this.field_ranknum = contentValues.getAsInteger("ranknum").intValue();
            if (z16) {
                this.f249160g = true;
            }
        }
        if (contentValues.containsKey(oa.b.SCORE)) {
            this.field_score = contentValues.getAsInteger(oa.b.SCORE).intValue();
            if (z16) {
                this.f249161h = true;
            }
        }
        if (contentValues.containsKey("likecount")) {
            this.field_likecount = contentValues.getAsInteger("likecount").intValue();
            if (z16) {
                this.f249162i = true;
            }
        }
        if (contentValues.containsKey("selfLikeState")) {
            this.field_selfLikeState = contentValues.getAsInteger("selfLikeState").intValue();
            if (z16) {
                this.f249163m = true;
            }
        }
        if (contentValues.containsKey("sportRecord")) {
            try {
                byte[] asByteArray = contentValues.getAsByteArray("sportRecord");
                if (asByteArray != null && asByteArray.length > 0) {
                    this.field_sportRecord = (c06) new c06().parseFrom(asByteArray);
                    if (z16) {
                        this.f249164n = true;
                    }
                }
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseHardDeviceRankInfo", e16.getMessage(), null);
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
