package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.LinkedList;
import wq4.mo0;

/* loaded from: classes2.dex */
public class eb extends ht4.f0 {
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
    public static final ht4.e0 f249236J;
    public static final kt4.e K;

    /* renamed from: t */
    public static final lt4.i0 f249237t;

    /* renamed from: u */
    public static final String[] f249238u;

    /* renamed from: v */
    public static final int f249239v;

    /* renamed from: w */
    public static final int f249240w;

    /* renamed from: x */
    public static final int f249241x;

    /* renamed from: y */
    public static final int f249242y;

    /* renamed from: z */
    public static final int f249243z;
    public mo0 field_actionInfo;
    public long field_actionTime;
    public int field_actionType;
    public int field_canRemove;
    public int field_failedFlag;
    public long field_feedId;
    public long field_lastTryTime;
    public long field_localCommentId;
    public String field_objectNonceId;
    public long field_postTime;
    public int field_scene;
    public int field_state;
    public long field_tryCount;

    /* renamed from: d */
    public boolean f249244d = true;

    /* renamed from: e */
    public boolean f249245e = true;

    /* renamed from: f */
    public boolean f249246f = true;

    /* renamed from: g */
    public boolean f249247g = true;

    /* renamed from: h */
    public boolean f249248h = true;

    /* renamed from: i */
    public boolean f249249i = true;

    /* renamed from: m */
    public boolean f249250m = true;

    /* renamed from: n */
    public boolean f249251n = true;

    /* renamed from: o */
    public boolean f249252o = true;

    /* renamed from: p */
    public boolean f249253p = true;

    /* renamed from: q */
    public boolean f249254q = true;

    /* renamed from: r */
    public boolean f249255r = true;

    /* renamed from: s */
    public boolean f249256s = true;

    static {
        lt4.i0 i0Var = new lt4.i0("UniAction");
        f249237t = i0Var;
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
        f249238u = new String[]{"CREATE INDEX IF NOT EXISTS Finder_Local_Comment_Id ON UniAction(localCommentId)", "CREATE INDEX IF NOT EXISTS FinderAction_Feed_Id ON UniAction(feedId)", "CREATE INDEX IF NOT EXISTS Finder_Feed_CreateTime ON UniAction(actionTime)", "CREATE INDEX IF NOT EXISTS Finder_Feed_ActionType ON UniAction(actionType)", "CREATE INDEX IF NOT EXISTS Finder_Reply_state ON UniAction(state)"};
        f249239v = 1175274671;
        f249240w = -1278410919;
        f249241x = 1851865635;
        f249242y = 1851881104;
        f249243z = -1362583253;
        A = 109254796;
        B = 109757585;
        C = 1851542532;
        D = 757010317;
        E = 1928166420;
        F = -10073996;
        G = 838484914;
        H = 564765001;
        I = 108705909;
        f249236J = initAutoDBInfo(eb.class);
        K = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[13];
        String[] strArr = new String[14];
        e0Var.f264827c = strArr;
        strArr[0] = "localCommentId";
        e0Var.f264828d.put("localCommentId", "LONG PRIMARY KEY ");
        e0Var.f264826b = "localCommentId";
        e0Var.f264827c[1] = "feedId";
        e0Var.f264828d.put("feedId", "LONG");
        e0Var.f264827c[2] = "actionTime";
        e0Var.f264828d.put("actionTime", "LONG");
        e0Var.f264827c[3] = "actionType";
        e0Var.f264828d.put("actionType", "INTEGER");
        e0Var.f264827c[4] = "objectNonceId";
        e0Var.f264828d.put("objectNonceId", "TEXT");
        e0Var.f264827c[5] = TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE;
        e0Var.f264828d.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "INTEGER");
        e0Var.f264827c[6] = "state";
        e0Var.f264828d.put("state", "INTEGER");
        e0Var.f264827c[7] = "actionInfo";
        e0Var.f264828d.put("actionInfo", "BLOB");
        e0Var.f264827c[8] = "postTime";
        e0Var.f264828d.put("postTime", "LONG");
        e0Var.f264827c[9] = "tryCount";
        e0Var.f264828d.put("tryCount", "LONG");
        e0Var.f264827c[10] = "canRemove";
        e0Var.f264828d.put("canRemove", "INTEGER");
        e0Var.f264827c[11] = "lastTryTime";
        e0Var.f264828d.put("lastTryTime", "LONG");
        e0Var.f264827c[12] = "failedFlag";
        e0Var.f264828d.put("failedFlag", "INTEGER");
        e0Var.f264827c[13] = "rowid";
        e0Var.f264829e = " localCommentId LONG PRIMARY KEY ,  feedId LONG,  actionTime LONG,  actionType INTEGER,  objectNonceId TEXT,  scene INTEGER,  state INTEGER,  actionInfo BLOB,  postTime LONG,  tryCount LONG,  canRemove INTEGER,  lastTryTime LONG,  failedFlag INTEGER";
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
            if (f249239v == iHashCode) {
                try {
                    this.field_localCommentId = cursor.getLong(i16);
                    this.f249244d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseUniAction", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249240w == iHashCode) {
                try {
                    this.field_feedId = cursor.getLong(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseUniAction", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249241x == iHashCode) {
                try {
                    this.field_actionTime = cursor.getLong(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseUniAction", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249242y == iHashCode) {
                try {
                    this.field_actionType = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseUniAction", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249243z == iHashCode) {
                try {
                    this.field_objectNonceId = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseUniAction", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_scene = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseUniAction", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_state = cursor.getInt(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseUniAction", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    byte[] blob = cursor.getBlob(i16);
                    if (blob != null && blob.length > 0) {
                        this.field_actionInfo = (mo0) new mo0().parseFrom(blob);
                    }
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseUniAction", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_postTime = cursor.getLong(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseUniAction", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    this.field_tryCount = cursor.getLong(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseUniAction", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_canRemove = cursor.getInt(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseUniAction", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    this.field_lastTryTime = cursor.getLong(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseUniAction", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_failedFlag = cursor.getInt(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseUniAction", th18, "convertFrom %s", columnNames[i16]);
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
        if (this.f249244d) {
            contentValues.put("localCommentId", Long.valueOf(this.field_localCommentId));
        }
        if (this.f249245e) {
            contentValues.put("feedId", Long.valueOf(this.field_feedId));
        }
        if (this.f249246f) {
            contentValues.put("actionTime", Long.valueOf(this.field_actionTime));
        }
        if (this.f249247g) {
            contentValues.put("actionType", Integer.valueOf(this.field_actionType));
        }
        if (this.f249248h) {
            contentValues.put("objectNonceId", this.field_objectNonceId);
        }
        if (this.f249249i) {
            contentValues.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, Integer.valueOf(this.field_scene));
        }
        if (this.f249250m) {
            contentValues.put("state", Integer.valueOf(this.field_state));
        }
        if (this.f249251n) {
            mo0 mo0Var = this.field_actionInfo;
            if (mo0Var != null) {
                try {
                    contentValues.put("actionInfo", mo0Var.toByteArray());
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseUniAction", e16.getMessage(), null);
                }
            } else {
                contentValues.put("actionInfo", (byte[]) null);
            }
        }
        if (this.f249252o) {
            contentValues.put("postTime", Long.valueOf(this.field_postTime));
        }
        if (this.f249253p) {
            contentValues.put("tryCount", Long.valueOf(this.field_tryCount));
        }
        if (this.f249254q) {
            contentValues.put("canRemove", Integer.valueOf(this.field_canRemove));
        }
        if (this.f249255r) {
            contentValues.put("lastTryTime", Long.valueOf(this.field_lastTryTime));
        }
        if (this.f249256s) {
            contentValues.put("failedFlag", Integer.valueOf(this.field_failedFlag));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseUniAction", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS UniAction ( ");
        ht4.e0 e0Var = f249236J;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f249238u) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseUniAction", "createTableSql %s", str2);
            i0Var.i("UniAction", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "UniAction", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseUniAction", "updateTableSql %s", str3);
            i0Var.i("UniAction", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseUniAction", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f249236J;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return K;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.field_localCommentId);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f249237t;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f249237t.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("localCommentId")) {
            this.field_localCommentId = contentValues.getAsLong("localCommentId").longValue();
            if (z16) {
                this.f249244d = true;
            }
        }
        if (contentValues.containsKey("feedId")) {
            this.field_feedId = contentValues.getAsLong("feedId").longValue();
            if (z16) {
                this.f249245e = true;
            }
        }
        if (contentValues.containsKey("actionTime")) {
            this.field_actionTime = contentValues.getAsLong("actionTime").longValue();
            if (z16) {
                this.f249246f = true;
            }
        }
        if (contentValues.containsKey("actionType")) {
            this.field_actionType = contentValues.getAsInteger("actionType").intValue();
            if (z16) {
                this.f249247g = true;
            }
        }
        if (contentValues.containsKey("objectNonceId")) {
            this.field_objectNonceId = contentValues.getAsString("objectNonceId");
            if (z16) {
                this.f249248h = true;
            }
        }
        if (contentValues.containsKey(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE)) {
            this.field_scene = contentValues.getAsInteger(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE).intValue();
            if (z16) {
                this.f249249i = true;
            }
        }
        if (contentValues.containsKey("state")) {
            this.field_state = contentValues.getAsInteger("state").intValue();
            if (z16) {
                this.f249250m = true;
            }
        }
        if (contentValues.containsKey("actionInfo")) {
            try {
                byte[] asByteArray = contentValues.getAsByteArray("actionInfo");
                if (asByteArray != null && asByteArray.length > 0) {
                    this.field_actionInfo = (mo0) new mo0().parseFrom(asByteArray);
                    if (z16) {
                        this.f249251n = true;
                    }
                }
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseUniAction", e16.getMessage(), null);
            }
        }
        if (contentValues.containsKey("postTime")) {
            this.field_postTime = contentValues.getAsLong("postTime").longValue();
            if (z16) {
                this.f249252o = true;
            }
        }
        if (contentValues.containsKey("tryCount")) {
            this.field_tryCount = contentValues.getAsLong("tryCount").longValue();
            if (z16) {
                this.f249253p = true;
            }
        }
        if (contentValues.containsKey("canRemove")) {
            this.field_canRemove = contentValues.getAsInteger("canRemove").intValue();
            if (z16) {
                this.f249254q = true;
            }
        }
        if (contentValues.containsKey("lastTryTime")) {
            this.field_lastTryTime = contentValues.getAsLong("lastTryTime").longValue();
            if (z16) {
                this.f249255r = true;
            }
        }
        if (contentValues.containsKey("failedFlag")) {
            this.field_failedFlag = contentValues.getAsInteger("failedFlag").intValue();
            if (z16) {
                this.f249256s = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
