package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public class x8 extends ht4.f0 {

    /* renamed from: n, reason: collision with root package name */
    public static final lt4.i0 f253603n;

    /* renamed from: o, reason: collision with root package name */
    public static final String[] f253604o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f253605p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f253606q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f253607r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f253608s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f253609t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f253610u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f253611v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f253612w;

    /* renamed from: x, reason: collision with root package name */
    public static final ht4.e0 f253613x;

    /* renamed from: y, reason: collision with root package name */
    public static final kt4.e f253614y;
    public int field_fileCacheComplete;
    public String field_fileName;
    public byte[] field_indexBitData;
    public String field_musicId;
    public String field_musicUrl;
    public String field_pieceFileMIMEType;
    public int field_removeDirtyBit;

    /* renamed from: d, reason: collision with root package name */
    public boolean f253615d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f253616e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f253617f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f253618g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f253619h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f253620i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f253621m = true;

    static {
        lt4.i0 i0Var = new lt4.i0("PieceMusicInfo");
        f253603n = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f253604o = new String[0];
        f253605p = 1412694560;
        f253606q = 843870474;
        f253607r = -735721945;
        f253608s = 476696869;
        f253609t = 898934463;
        f253610u = 1262717208;
        f253611v = -1333948289;
        f253612w = 108705909;
        f253613x = initAutoDBInfo(x8.class);
        f253614y = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[7];
        String[] strArr = new String[8];
        e0Var.f264827c = strArr;
        strArr[0] = "musicId";
        e0Var.f264828d.put("musicId", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "musicId";
        e0Var.f264827c[1] = "musicUrl";
        e0Var.f264828d.put("musicUrl", "TEXT");
        e0Var.f264827c[2] = DownloadInfo.FILENAME;
        e0Var.f264828d.put(DownloadInfo.FILENAME, "TEXT");
        e0Var.f264827c[3] = "indexBitData";
        e0Var.f264828d.put("indexBitData", "BLOB");
        e0Var.f264827c[4] = "fileCacheComplete";
        e0Var.f264828d.put("fileCacheComplete", "INTEGER");
        e0Var.f264827c[5] = "pieceFileMIMEType";
        e0Var.f264828d.put("pieceFileMIMEType", "TEXT");
        e0Var.f264827c[6] = "removeDirtyBit";
        e0Var.f264828d.put("removeDirtyBit", "INTEGER");
        e0Var.f264827c[7] = "rowid";
        e0Var.f264829e = " musicId TEXT PRIMARY KEY ,  musicUrl TEXT,  fileName TEXT,  indexBitData BLOB,  fileCacheComplete INTEGER,  pieceFileMIMEType TEXT,  removeDirtyBit INTEGER";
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
            if (f253605p == iHashCode) {
                try {
                    this.field_musicId = cursor.getString(i16);
                    this.f253615d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BasePieceMusicInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253606q == iHashCode) {
                try {
                    this.field_musicUrl = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BasePieceMusicInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253607r == iHashCode) {
                try {
                    this.field_fileName = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BasePieceMusicInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253608s == iHashCode) {
                try {
                    this.field_indexBitData = cursor.getBlob(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BasePieceMusicInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253609t == iHashCode) {
                try {
                    this.field_fileCacheComplete = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BasePieceMusicInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253610u == iHashCode) {
                try {
                    this.field_pieceFileMIMEType = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BasePieceMusicInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253611v == iHashCode) {
                try {
                    this.field_removeDirtyBit = cursor.getInt(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BasePieceMusicInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253612w == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f253615d) {
            contentValues.put("musicId", this.field_musicId);
        }
        if (this.f253616e) {
            contentValues.put("musicUrl", this.field_musicUrl);
        }
        if (this.f253617f) {
            contentValues.put(DownloadInfo.FILENAME, this.field_fileName);
        }
        if (this.f253618g) {
            contentValues.put("indexBitData", this.field_indexBitData);
        }
        if (this.f253619h) {
            contentValues.put("fileCacheComplete", Integer.valueOf(this.field_fileCacheComplete));
        }
        if (this.f253620i) {
            contentValues.put("pieceFileMIMEType", this.field_pieceFileMIMEType);
        }
        if (this.f253621m) {
            contentValues.put("removeDirtyBit", Integer.valueOf(this.field_removeDirtyBit));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BasePieceMusicInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS PieceMusicInfo ( ");
        ht4.e0 e0Var = f253613x;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f253604o) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BasePieceMusicInfo", "createTableSql %s", str2);
            i0Var.i("PieceMusicInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "PieceMusicInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BasePieceMusicInfo", "updateTableSql %s", str3);
            i0Var.i("PieceMusicInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BasePieceMusicInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f253613x;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f253614y;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_musicId;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f253603n;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f253603n.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("musicId")) {
            this.field_musicId = contentValues.getAsString("musicId");
            if (z16) {
                this.f253615d = true;
            }
        }
        if (contentValues.containsKey("musicUrl")) {
            this.field_musicUrl = contentValues.getAsString("musicUrl");
            if (z16) {
                this.f253616e = true;
            }
        }
        if (contentValues.containsKey(DownloadInfo.FILENAME)) {
            this.field_fileName = contentValues.getAsString(DownloadInfo.FILENAME);
            if (z16) {
                this.f253617f = true;
            }
        }
        if (contentValues.containsKey("indexBitData")) {
            this.field_indexBitData = contentValues.getAsByteArray("indexBitData");
            if (z16) {
                this.f253618g = true;
            }
        }
        if (contentValues.containsKey("fileCacheComplete")) {
            this.field_fileCacheComplete = contentValues.getAsInteger("fileCacheComplete").intValue();
            if (z16) {
                this.f253619h = true;
            }
        }
        if (contentValues.containsKey("pieceFileMIMEType")) {
            this.field_pieceFileMIMEType = contentValues.getAsString("pieceFileMIMEType");
            if (z16) {
                this.f253620i = true;
            }
        }
        if (contentValues.containsKey("removeDirtyBit")) {
            this.field_removeDirtyBit = contentValues.getAsInteger("removeDirtyBit").intValue();
            if (z16) {
                this.f253621m = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
