package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.LinkedList;
import wq4.al2;

/* loaded from: classes2.dex */
public class o4 extends ht4.f0 {

    /* renamed from: m */
    public static final lt4.i0 f251451m;

    /* renamed from: n */
    public static final String[] f251452n;

    /* renamed from: o */
    public static final int f251453o;

    /* renamed from: p */
    public static final int f251454p;

    /* renamed from: q */
    public static final int f251455q;

    /* renamed from: r */
    public static final int f251456r;

    /* renamed from: s */
    public static final int f251457s;

    /* renamed from: t */
    public static final int f251458t;

    /* renamed from: u */
    public static final int f251459u;

    /* renamed from: v */
    public static final ht4.e0 f251460v;

    /* renamed from: w */
    public static final kt4.e f251461w;
    public al2 field_contextObj;
    public boolean field_isPrivate;
    public int field_likeAction;
    public long field_localId;
    public int field_scene;
    public boolean field_showTips;

    /* renamed from: d */
    public boolean f251462d = true;

    /* renamed from: e */
    public boolean f251463e = true;

    /* renamed from: f */
    public boolean f251464f = true;

    /* renamed from: g */
    public boolean f251465g = true;

    /* renamed from: h */
    public boolean f251466h = true;

    /* renamed from: i */
    public boolean f251467i = true;

    static {
        lt4.i0 i0Var = new lt4.i0("FinderLocalOperation");
        f251451m = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f251452n = new String[0];
        f251453o = 338409958;
        f251454p = -1651192659;
        f251455q = 109254796;
        f251456r = -338830379;
        f251457s = 273771720;
        f251458t = -894276359;
        f251459u = 108705909;
        f251460v = initAutoDBInfo(o4.class);
        f251461w = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[6];
        String[] strArr = new String[7];
        e0Var.f264827c = strArr;
        strArr[0] = d4.COL_LOCALID;
        e0Var.f264828d.put(d4.COL_LOCALID, "LONG PRIMARY KEY ");
        e0Var.f264826b = d4.COL_LOCALID;
        e0Var.f264827c[1] = "likeAction";
        e0Var.f264828d.put("likeAction", "INTEGER");
        e0Var.f264827c[2] = TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE;
        e0Var.f264828d.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "INTEGER");
        e0Var.f264827c[3] = "showTips";
        e0Var.f264828d.put("showTips", "INTEGER");
        e0Var.f264827c[4] = "contextObj";
        e0Var.f264828d.put("contextObj", "BLOB");
        e0Var.f264827c[5] = "isPrivate";
        e0Var.f264828d.put("isPrivate", "INTEGER");
        e0Var.f264827c[6] = "rowid";
        e0Var.f264829e = " localId LONG PRIMARY KEY ,  likeAction INTEGER,  scene INTEGER,  showTips INTEGER,  contextObj BLOB,  isPrivate INTEGER";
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
            if (f251453o == iHashCode) {
                try {
                    this.field_localId = cursor.getLong(i16);
                    this.f251462d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLocalOperation", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251454p == iHashCode) {
                try {
                    this.field_likeAction = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLocalOperation", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251455q == iHashCode) {
                try {
                    this.field_scene = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLocalOperation", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251456r == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_showTips = z16;
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLocalOperation", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251457s == iHashCode) {
                try {
                    byte[] blob = cursor.getBlob(i16);
                    if (blob != null && blob.length > 0) {
                        this.field_contextObj = (al2) new al2().parseFrom(blob);
                    }
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLocalOperation", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251458t == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_isPrivate = z16;
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLocalOperation", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251459u == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f251462d) {
            contentValues.put(d4.COL_LOCALID, Long.valueOf(this.field_localId));
        }
        if (this.f251463e) {
            contentValues.put("likeAction", Integer.valueOf(this.field_likeAction));
        }
        if (this.f251464f) {
            contentValues.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, Integer.valueOf(this.field_scene));
        }
        if (this.f251465g) {
            if (this.field_showTips) {
                contentValues.put("showTips", (Integer) 1);
            } else {
                contentValues.put("showTips", (Integer) 0);
            }
        }
        if (this.f251466h) {
            al2 al2Var = this.field_contextObj;
            if (al2Var != null) {
                try {
                    contentValues.put("contextObj", al2Var.toByteArray());
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderLocalOperation", e16.getMessage(), null);
                }
            } else {
                contentValues.put("contextObj", (byte[]) null);
            }
        }
        if (this.f251467i) {
            if (this.field_isPrivate) {
                contentValues.put("isPrivate", (Integer) 1);
            } else {
                contentValues.put("isPrivate", (Integer) 0);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderLocalOperation", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS FinderLocalOperation ( ");
        ht4.e0 e0Var = f251460v;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f251452n) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderLocalOperation", "createTableSql %s", str2);
            i0Var.i("FinderLocalOperation", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "FinderLocalOperation", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderLocalOperation", "updateTableSql %s", str3);
            i0Var.i("FinderLocalOperation", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderLocalOperation", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f251460v;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f251461w;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.field_localId);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f251451m;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f251451m.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey(d4.COL_LOCALID)) {
            this.field_localId = contentValues.getAsLong(d4.COL_LOCALID).longValue();
            if (z16) {
                this.f251462d = true;
            }
        }
        if (contentValues.containsKey("likeAction")) {
            this.field_likeAction = contentValues.getAsInteger("likeAction").intValue();
            if (z16) {
                this.f251463e = true;
            }
        }
        if (contentValues.containsKey(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE)) {
            this.field_scene = contentValues.getAsInteger(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE).intValue();
            if (z16) {
                this.f251464f = true;
            }
        }
        if (contentValues.containsKey("showTips")) {
            this.field_showTips = contentValues.getAsInteger("showTips").intValue() != 0;
            if (z16) {
                this.f251465g = true;
            }
        }
        if (contentValues.containsKey("contextObj")) {
            try {
                byte[] asByteArray = contentValues.getAsByteArray("contextObj");
                if (asByteArray != null && asByteArray.length > 0) {
                    this.field_contextObj = (al2) new al2().parseFrom(asByteArray);
                    if (z16) {
                        this.f251466h = true;
                    }
                }
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderLocalOperation", e16.getMessage(), null);
            }
        }
        if (contentValues.containsKey("isPrivate")) {
            this.field_isPrivate = contentValues.getAsInteger("isPrivate").intValue() != 0;
            if (z16) {
                this.f251467i = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
