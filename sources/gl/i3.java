package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.LinkedList;
import org.json.JSONObject;
import wq4.dl0;

/* loaded from: classes6.dex */
public class i3 extends ht4.f0 {

    /* renamed from: i */
    public static final lt4.i0 f250019i;

    /* renamed from: m */
    public static final String[] f250020m;

    /* renamed from: n */
    public static final int f250021n;

    /* renamed from: o */
    public static final int f250022o;

    /* renamed from: p */
    public static final int f250023p;

    /* renamed from: q */
    public static final int f250024q;

    /* renamed from: r */
    public static final int f250025r;

    /* renamed from: s */
    public static final int f250026s;

    /* renamed from: t */
    public static final ht4.e0 f250027t;

    /* renamed from: u */
    public static final kt4.e f250028u;
    public long field_localId;
    public dl0 field_modItem;
    public int field_scene;
    public long field_time;
    public int field_type;

    /* renamed from: d */
    public boolean f250029d = true;

    /* renamed from: e */
    public boolean f250030e = true;

    /* renamed from: f */
    public boolean f250031f = true;

    /* renamed from: g */
    public boolean f250032g = true;

    /* renamed from: h */
    public boolean f250033h = true;

    static {
        lt4.i0 i0Var = new lt4.i0("FavEditInfo");
        f250019i = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f250020m = new String[]{"CREATE INDEX IF NOT EXISTS FavModInfo_LocalId_Index ON FavEditInfo(localId)"};
        f250021n = 338409958;
        f250022o = 1226130741;
        f250023p = 3560141;
        f250024q = 3575610;
        f250025r = 109254796;
        f250026s = 108705909;
        f250027t = initAutoDBInfo(i3.class);
        f250028u = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[5];
        String[] strArr = new String[6];
        e0Var.f264827c = strArr;
        strArr[0] = d4.COL_LOCALID;
        e0Var.f264828d.put(d4.COL_LOCALID, "LONG");
        e0Var.f264827c[1] = "modItem";
        e0Var.f264828d.put("modItem", "BLOB");
        e0Var.f264827c[2] = "time";
        e0Var.f264828d.put("time", "LONG");
        e0Var.f264827c[3] = "type";
        e0Var.f264828d.put("type", "INTEGER");
        e0Var.f264827c[4] = TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE;
        e0Var.f264828d.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "INTEGER default '1' ");
        e0Var.f264827c[5] = "rowid";
        e0Var.f264829e = " localId LONG,  modItem BLOB,  time LONG,  type INTEGER,  scene INTEGER default '1' ";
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
            if (f250021n == iHashCode) {
                try {
                    this.field_localId = cursor.getLong(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavEditInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250022o == iHashCode) {
                try {
                    byte[] blob = cursor.getBlob(i16);
                    if (blob != null && blob.length > 0) {
                        this.field_modItem = (dl0) new dl0().parseFrom(blob);
                    }
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavEditInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250023p == iHashCode) {
                try {
                    this.field_time = cursor.getLong(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavEditInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250024q == iHashCode) {
                try {
                    this.field_type = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavEditInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250025r == iHashCode) {
                try {
                    this.field_scene = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFavEditInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250026s == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f250029d) {
            contentValues.put(d4.COL_LOCALID, Long.valueOf(this.field_localId));
        }
        if (this.f250030e) {
            dl0 dl0Var = this.field_modItem;
            if (dl0Var != null) {
                try {
                    contentValues.put("modItem", dl0Var.toByteArray());
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFavEditInfo", e16.getMessage(), null);
                }
            } else {
                contentValues.put("modItem", (byte[]) null);
            }
        }
        if (this.f250031f) {
            contentValues.put("time", Long.valueOf(this.field_time));
        }
        if (this.f250032g) {
            contentValues.put("type", Integer.valueOf(this.field_type));
        }
        if (this.f250033h) {
            contentValues.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, Integer.valueOf(this.field_scene));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFavEditInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS FavEditInfo ( ");
        ht4.e0 e0Var = f250027t;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f250020m) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFavEditInfo", "createTableSql %s", str2);
            i0Var.i("FavEditInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "FavEditInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFavEditInfo", "updateTableSql %s", str3);
            i0Var.i("FavEditInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFavEditInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f250027t;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f250028u;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f250019i;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f250019i.f300486a;
    }

    @Override // ht4.f0
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            oy0.f.b(jSONObject, d4.COL_LOCALID, Long.valueOf(this.field_localId));
            oy0.f.b(jSONObject, "modItem", this.field_modItem);
            oy0.f.b(jSONObject, "time", Long.valueOf(this.field_time));
            oy0.f.b(jSONObject, "type", Integer.valueOf(this.field_type));
            oy0.f.b(jSONObject, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, Integer.valueOf(this.field_scene));
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey(d4.COL_LOCALID)) {
            this.field_localId = contentValues.getAsLong(d4.COL_LOCALID).longValue();
            if (z16) {
                this.f250029d = true;
            }
        }
        if (contentValues.containsKey("modItem")) {
            try {
                byte[] asByteArray = contentValues.getAsByteArray("modItem");
                if (asByteArray != null && asByteArray.length > 0) {
                    this.field_modItem = (dl0) new dl0().parseFrom(asByteArray);
                    if (z16) {
                        this.f250030e = true;
                    }
                }
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFavEditInfo", e16.getMessage(), null);
            }
        }
        if (contentValues.containsKey("time")) {
            this.field_time = contentValues.getAsLong("time").longValue();
            if (z16) {
                this.f250031f = true;
            }
        }
        if (contentValues.containsKey("type")) {
            this.field_type = contentValues.getAsInteger("type").intValue();
            if (z16) {
                this.f250032g = true;
            }
        }
        if (contentValues.containsKey(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE)) {
            this.field_scene = contentValues.getAsInteger(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE).intValue();
            if (z16) {
                this.f250033h = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
