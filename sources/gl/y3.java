package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.google.android.gms.dynamite.ProviderConstants;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.LinkedList;
import wq4.f72;
import wq4.s61;

/* loaded from: classes2.dex */
public class y3 extends ht4.f0 {
    public static final int A;
    public static final int B;
    public static final int C;
    public static final int D;
    public static final int E;
    public static final int F;
    public static final int G;
    public static final int H;
    public static final int I;

    /* renamed from: J */
    public static final ht4.e0 f253739J;
    public static final kt4.e K;

    /* renamed from: t */
    public static final lt4.i0 f253740t;

    /* renamed from: u */
    public static final String[] f253741u;

    /* renamed from: v */
    public static final int f253742v;

    /* renamed from: w */
    public static final int f253743w;

    /* renamed from: x */
    public static final int f253744x;

    /* renamed from: y */
    public static final int f253745y;

    /* renamed from: z */
    public static final int f253746z;
    public int field_createTime;
    public int field_dbversion;
    public long field_extraInfoFlag;
    public s61 field_finderItem;
    public int field_localFlag;
    public long field_localId;
    public int field_markDeleted;
    public long field_objectId;
    public int field_objectType;
    public f72 field_originMvInfo;
    public String field_postIntent;
    public int field_version;
    public int field_watermarkFlag;

    /* renamed from: d */
    public boolean f253747d = true;

    /* renamed from: e */
    public boolean f253748e = true;

    /* renamed from: f */
    public boolean f253749f = true;

    /* renamed from: g */
    public boolean f253750g = true;

    /* renamed from: h */
    public boolean f253751h = true;

    /* renamed from: i */
    public boolean f253752i = true;

    /* renamed from: m */
    public boolean f253753m = true;

    /* renamed from: n */
    public boolean f253754n = true;

    /* renamed from: o */
    public boolean f253755o = true;

    /* renamed from: p */
    public boolean f253756p = true;

    /* renamed from: q */
    public boolean f253757q = true;

    /* renamed from: r */
    public boolean f253758r = true;

    /* renamed from: s */
    public boolean f253759s = true;

    static {
        lt4.i0 i0Var = new lt4.i0("FinderDraftItem");
        f253740t = i0Var;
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
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f253741u = new String[]{"CREATE INDEX IF NOT EXISTS FinderDraftItem_local_index ON FinderDraftItem(localId)", "CREATE INDEX IF NOT EXISTS FinderDraftItem_create_time ON FinderDraftItem(createTime)", "CREATE INDEX IF NOT EXISTS FinderDraftItem__Local_Flag ON FinderDraftItem(localFlag)", "CREATE INDEX IF NOT EXISTS FinderDraftItem__Object_Type ON FinderDraftItem(objectType)", "CREATE INDEX IF NOT EXISTS FinderDraftItem_svr_index ON FinderDraftItem(objectId)"};
        f253742v = 338409958;
        f253743w = 1369213417;
        f253744x = -1205623433;
        f253745y = 617079897;
        f253746z = 1066856217;
        A = 1327350620;
        B = 1574310077;
        C = 90495162;
        D = 644739212;
        E = 833206634;
        F = 351608024;
        G = -1008490854;
        H = -1225389584;
        I = 108705909;
        f253739J = initAutoDBInfo(y3.class);
        K = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[13];
        String[] strArr = new String[14];
        e0Var.f264827c = strArr;
        strArr[0] = d4.COL_LOCALID;
        e0Var.f264828d.put(d4.COL_LOCALID, "LONG PRIMARY KEY ");
        e0Var.f264826b = d4.COL_LOCALID;
        e0Var.f264827c[1] = "createTime";
        e0Var.f264828d.put("createTime", "INTEGER");
        e0Var.f264827c[2] = "localFlag";
        e0Var.f264828d.put("localFlag", "INTEGER");
        e0Var.f264827c[3] = "finderItem";
        e0Var.f264828d.put("finderItem", "BLOB");
        e0Var.f264827c[4] = "objectType";
        e0Var.f264828d.put("objectType", "INTEGER");
        e0Var.f264827c[5] = "postIntent";
        e0Var.f264828d.put("postIntent", "TEXT");
        e0Var.f264827c[6] = "originMvInfo";
        e0Var.f264828d.put("originMvInfo", "BLOB");
        e0Var.f264827c[7] = "objectId";
        e0Var.f264828d.put("objectId", "LONG default '0' ");
        e0Var.f264827c[8] = "markDeleted";
        e0Var.f264828d.put("markDeleted", "INTEGER default '0' ");
        e0Var.f264827c[9] = "extraInfoFlag";
        e0Var.f264828d.put("extraInfoFlag", "LONG default '0' ");
        e0Var.f264827c[10] = ProviderConstants.API_COLNAME_FEATURE_VERSION;
        e0Var.f264828d.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, "INTEGER default '0' ");
        e0Var.f264827c[11] = "dbversion";
        e0Var.f264828d.put("dbversion", "INTEGER default '0' ");
        e0Var.f264827c[12] = d4.COL_WATERMARKFLAG;
        e0Var.f264828d.put(d4.COL_WATERMARKFLAG, "INTEGER");
        e0Var.f264827c[13] = "rowid";
        e0Var.f264829e = " localId LONG PRIMARY KEY ,  createTime INTEGER,  localFlag INTEGER,  finderItem BLOB,  objectType INTEGER,  postIntent TEXT,  originMvInfo BLOB,  objectId LONG default '0' ,  markDeleted INTEGER default '0' ,  extraInfoFlag LONG default '0' ,  version INTEGER default '0' ,  dbversion INTEGER default '0' ,  watermarkFlag INTEGER";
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
            if (f253742v == iHashCode) {
                try {
                    this.field_localId = cursor.getLong(i16);
                    this.f253747d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDraftItem", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253743w == iHashCode) {
                try {
                    this.field_createTime = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDraftItem", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253744x == iHashCode) {
                try {
                    this.field_localFlag = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDraftItem", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253745y == iHashCode) {
                try {
                    byte[] blob = cursor.getBlob(i16);
                    if (blob != null && blob.length > 0) {
                        this.field_finderItem = (s61) new s61().parseFrom(blob);
                    }
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDraftItem", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253746z == iHashCode) {
                try {
                    this.field_objectType = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDraftItem", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_postIntent = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDraftItem", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    byte[] blob2 = cursor.getBlob(i16);
                    if (blob2 != null && blob2.length > 0) {
                        this.field_originMvInfo = (f72) new f72().parseFrom(blob2);
                    }
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDraftItem", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    this.field_objectId = cursor.getLong(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDraftItem", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_markDeleted = cursor.getInt(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDraftItem", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    this.field_extraInfoFlag = cursor.getLong(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDraftItem", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_version = cursor.getInt(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDraftItem", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    this.field_dbversion = cursor.getInt(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDraftItem", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_watermarkFlag = cursor.getInt(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDraftItem", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f253747d) {
            contentValues.put(d4.COL_LOCALID, Long.valueOf(this.field_localId));
        }
        if (this.f253748e) {
            contentValues.put("createTime", Integer.valueOf(this.field_createTime));
        }
        if (this.f253749f) {
            contentValues.put("localFlag", Integer.valueOf(this.field_localFlag));
        }
        if (this.f253750g) {
            s61 s61Var = this.field_finderItem;
            if (s61Var != null) {
                try {
                    contentValues.put("finderItem", s61Var.toByteArray());
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderDraftItem", e16.getMessage(), null);
                }
            } else {
                contentValues.put("finderItem", (byte[]) null);
            }
        }
        if (this.f253751h) {
            contentValues.put("objectType", Integer.valueOf(this.field_objectType));
        }
        if (this.f253752i) {
            contentValues.put("postIntent", this.field_postIntent);
        }
        if (this.f253753m) {
            f72 f72Var = this.field_originMvInfo;
            if (f72Var != null) {
                try {
                    contentValues.put("originMvInfo", f72Var.toByteArray());
                } catch (IOException e17) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderDraftItem", e17.getMessage(), null);
                }
            } else {
                contentValues.put("originMvInfo", (byte[]) null);
            }
        }
        if (this.f253754n) {
            contentValues.put("objectId", Long.valueOf(this.field_objectId));
        }
        if (this.f253755o) {
            contentValues.put("markDeleted", Integer.valueOf(this.field_markDeleted));
        }
        if (this.f253756p) {
            contentValues.put("extraInfoFlag", Long.valueOf(this.field_extraInfoFlag));
        }
        if (this.f253757q) {
            contentValues.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, Integer.valueOf(this.field_version));
        }
        if (this.f253758r) {
            contentValues.put("dbversion", Integer.valueOf(this.field_dbversion));
        }
        if (this.f253759s) {
            contentValues.put(d4.COL_WATERMARKFLAG, Integer.valueOf(this.field_watermarkFlag));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderDraftItem", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS FinderDraftItem ( ");
        ht4.e0 e0Var = f253739J;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f253741u) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderDraftItem", "createTableSql %s", str2);
            i0Var.i("FinderDraftItem", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "FinderDraftItem", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderDraftItem", "updateTableSql %s", str3);
            i0Var.i("FinderDraftItem", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderDraftItem", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f253739J;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return K;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.field_localId);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f253740t;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f253740t.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey(d4.COL_LOCALID)) {
            this.field_localId = contentValues.getAsLong(d4.COL_LOCALID).longValue();
            if (z16) {
                this.f253747d = true;
            }
        }
        if (contentValues.containsKey("createTime")) {
            this.field_createTime = contentValues.getAsInteger("createTime").intValue();
            if (z16) {
                this.f253748e = true;
            }
        }
        if (contentValues.containsKey("localFlag")) {
            this.field_localFlag = contentValues.getAsInteger("localFlag").intValue();
            if (z16) {
                this.f253749f = true;
            }
        }
        if (contentValues.containsKey("finderItem")) {
            try {
                byte[] asByteArray = contentValues.getAsByteArray("finderItem");
                if (asByteArray != null && asByteArray.length > 0) {
                    this.field_finderItem = (s61) new s61().parseFrom(asByteArray);
                    if (z16) {
                        this.f253750g = true;
                    }
                }
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderDraftItem", e16.getMessage(), null);
            }
        }
        if (contentValues.containsKey("objectType")) {
            this.field_objectType = contentValues.getAsInteger("objectType").intValue();
            if (z16) {
                this.f253751h = true;
            }
        }
        if (contentValues.containsKey("postIntent")) {
            this.field_postIntent = contentValues.getAsString("postIntent");
            if (z16) {
                this.f253752i = true;
            }
        }
        if (contentValues.containsKey("originMvInfo")) {
            try {
                byte[] asByteArray2 = contentValues.getAsByteArray("originMvInfo");
                if (asByteArray2 != null && asByteArray2.length > 0) {
                    this.field_originMvInfo = (f72) new f72().parseFrom(asByteArray2);
                    if (z16) {
                        this.f253753m = true;
                    }
                }
            } catch (IOException e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderDraftItem", e17.getMessage(), null);
            }
        }
        if (contentValues.containsKey("objectId")) {
            this.field_objectId = contentValues.getAsLong("objectId").longValue();
            if (z16) {
                this.f253754n = true;
            }
        }
        if (contentValues.containsKey("markDeleted")) {
            this.field_markDeleted = contentValues.getAsInteger("markDeleted").intValue();
            if (z16) {
                this.f253755o = true;
            }
        }
        if (contentValues.containsKey("extraInfoFlag")) {
            this.field_extraInfoFlag = contentValues.getAsLong("extraInfoFlag").longValue();
            if (z16) {
                this.f253756p = true;
            }
        }
        if (contentValues.containsKey(ProviderConstants.API_COLNAME_FEATURE_VERSION)) {
            this.field_version = contentValues.getAsInteger(ProviderConstants.API_COLNAME_FEATURE_VERSION).intValue();
            if (z16) {
                this.f253757q = true;
            }
        }
        if (contentValues.containsKey("dbversion")) {
            this.field_dbversion = contentValues.getAsInteger("dbversion").intValue();
            if (z16) {
                this.f253758r = true;
            }
        }
        if (contentValues.containsKey(d4.COL_WATERMARKFLAG)) {
            this.field_watermarkFlag = contentValues.getAsInteger(d4.COL_WATERMARKFLAG).intValue();
            if (z16) {
                this.f253759s = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
