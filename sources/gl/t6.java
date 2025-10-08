package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes4.dex */
public class t6 extends ht4.f0 {
    public static final String COL_EXPIRE_AT = "expire_at";
    public static final String COL_KEY = "key";
    public static final String COL_VALUE = "value";
    public static final ht4.e0 DB_INFO;
    public static final lt4.a EXPIRE_AT;
    public static final String[] INDEX_CREATE;
    public static final lt4.a KEY;
    public static final kt4.e OBSERVER_OWNER;
    public static final lt4.a ROWID;
    public static final lt4.i0 TABLE;
    public static final String TABLE_NAME = "KindaCacheTable";
    private static final String TAG_ = "MicroMsg.SDK.BaseKindaCacheTable";
    public static final lt4.a VALUE;
    private static final int expire_at_HASHCODE;
    private static final int key_HASHCODE;
    private static final int rowid_HASHCODE;
    private static final int value_HASHCODE;
    public long field_expire_at;
    public String field_key;
    public byte[] field_value;
    private boolean __hadSetkey = true;
    private boolean __hadSetvalue = true;
    private boolean __hadSetexpire_at = true;

    static {
        lt4.i0 i0Var = new lt4.i0("KindaCacheTable");
        TABLE = i0Var;
        String str = i0Var.f300486a;
        ROWID = new lt4.a("rowid", "long", str, "");
        KEY = new lt4.a("key", "string", str, "");
        VALUE = new lt4.a("value", "byte[]", str, "");
        EXPIRE_AT = new lt4.a("expire_at", "long", str, "");
        INDEX_CREATE = new String[0];
        key_HASHCODE = 106079;
        value_HASHCODE = 111972721;
        expire_at_HASHCODE = 250178387;
        rowid_HASHCODE = 108705909;
        DB_INFO = initAutoDBInfo(t6.class);
        OBSERVER_OWNER = new kt4.e();
    }

    public static final it4.a batchInsert(List<t6> list, boolean z16) {
        ArrayList arrayList = new ArrayList();
        for (t6 t6Var : list) {
            if (z16) {
                arrayList.add(new it4.c(t6Var, true, t6Var.createInsertEvent(), OBSERVER_OWNER, TAG_));
            } else {
                arrayList.add(new it4.c(t6Var, true, null, null, TAG_));
            }
        }
        return new it4.a(arrayList);
    }

    public static void createTable(ht4.i0 i0Var) {
        if (i0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e(TAG_, "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        linkedList.add("CREATE TABLE IF NOT EXISTS KindaCacheTable ( " + DB_INFO.f264829e + ");");
        for (String str : INDEX_CREATE) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j(TAG_, "createTableSql %s", str2);
            i0Var.i("KindaCacheTable", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(DB_INFO, "KindaCacheTable", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j(TAG_, "updateTableSql %s", str3);
            i0Var.i("KindaCacheTable", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j(TAG_, "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    public static final p6 cvBuilder() {
        return new p6();
    }

    public static final q6 delete() {
        return new q6();
    }

    public static ht4.e0 initAutoDBInfo(Class<?> cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[3];
        String[] strArr = new String[4];
        e0Var.f264827c = strArr;
        strArr[0] = "key";
        e0Var.f264828d.put("key", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "key";
        e0Var.f264827c[1] = "value";
        e0Var.f264828d.put("value", "BLOB");
        e0Var.f264827c[2] = "expire_at";
        e0Var.f264828d.put("expire_at", "LONG");
        e0Var.f264827c[3] = "rowid";
        e0Var.f264829e = " key TEXT PRIMARY KEY ,  value BLOB,  expire_at LONG";
        if (e0Var.f264826b == null) {
            e0Var.f264826b = "rowid";
        }
        return e0Var;
    }

    public static final it4.c insert(t6 t6Var, boolean z16) {
        return z16 ? new it4.c(t6Var, true, t6Var.createInsertEvent(), OBSERVER_OWNER, TAG_) : new it4.c(t6Var, true, null, null, TAG_);
    }

    public static final it4.c insertOrThrow(t6 t6Var, boolean z16) {
        return z16 ? new it4.c(t6Var, false, t6Var.createInsertEvent(), OBSERVER_OWNER, TAG_) : new it4.c(t6Var, false, null, null, TAG_);
    }

    public static final lt4.g0 isExistByKey(String str) {
        lt4.i0 i0Var = TABLE;
        lt4.a aVar = KEY;
        lt4.d0 d0VarH = i0Var.h(aVar);
        d0VarH.f300465d = aVar.j(str);
        d0VarH.f300464c = TAG_;
        d0VarH.c(1, 0);
        return d0VarH.a();
    }

    public static final void observe(androidx.lifecycle.y yVar, kt4.a aVar) {
        OBSERVER_OWNER.observe(yVar, aVar);
    }

    public static final void removeObserve(kt4.a aVar) {
        OBSERVER_OWNER.removeObserver(aVar);
    }

    public static final it4.d replace(t6 t6Var, boolean z16) {
        return z16 ? new it4.d(t6Var, t6Var.createReplaceEvent(), OBSERVER_OWNER, TAG_) : new it4.d(t6Var, null, null, TAG_);
    }

    public static final r6 select() {
        return new r6();
    }

    public static final lt4.g0 selectByExpire_at(long j16) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = EXPIRE_AT.i(Long.valueOf(j16));
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final lt4.g0 selectByExpire_atList(List<Long> list) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = EXPIRE_AT.k(list);
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final lt4.g0 selectByKey(String str) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = KEY.j(str);
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final lt4.g0 selectByKeyList(List<String> list) {
        lt4.d0 d0VarI = TABLE.i();
        d0VarI.f300465d = KEY.l(list);
        d0VarI.f300464c = TAG_;
        return d0VarI.a();
    }

    public static final lt4.g0 selectExistListByKey(List<String> list) {
        lt4.i0 i0Var = TABLE;
        lt4.a aVar = KEY;
        lt4.d0 d0VarH = i0Var.h(aVar);
        d0VarH.f300465d = aVar.l(list);
        d0VarH.f300464c = TAG_;
        return d0VarH.a();
    }

    public static final long selectExpire_atByKey(ht4.i0 i0Var, String str) {
        r6 r6VarSelect = select();
        ((LinkedList) r6VarSelect.f252249a).add(EXPIRE_AT);
        r6VarSelect.f252250b = KEY.j(str);
        lt4.d0 d0VarG = TABLE.g(r6VarSelect.f252249a);
        d0VarG.f300465d = r6VarSelect.f252250b;
        d0VarG.d(r6VarSelect.f252251c);
        d0VarG.b(r6VarSelect.f252252d);
        t6 t6Var = (t6) d0VarG.a().o(i0Var, t6.class);
        if (t6Var != null) {
            return t6Var.field_expire_at;
        }
        return 0L;
    }

    public static final s6 update() {
        return new s6();
    }

    public boolean compareContent(ht4.f0 f0Var) {
        if (f0Var == null || !(f0Var instanceof t6)) {
            return false;
        }
        t6 t6Var = (t6) f0Var;
        return oy0.f.a(this.field_key, t6Var.field_key) && oy0.f.a(this.field_value, t6Var.field_value) && oy0.f.a(Long.valueOf(this.field_expire_at), Long.valueOf(t6Var.field_expire_at));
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
            if (key_HASHCODE == iHashCode) {
                try {
                    this.field_key = cursor.getString(i16);
                    this.__hadSetkey = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n(TAG_, th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (value_HASHCODE == iHashCode) {
                try {
                    this.field_value = cursor.getBlob(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n(TAG_, th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (expire_at_HASHCODE == iHashCode) {
                try {
                    this.field_expire_at = cursor.getLong(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n(TAG_, th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (rowid_HASHCODE == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.__hadSetkey) {
            contentValues.put("key", this.field_key);
        }
        if (this.__hadSetvalue) {
            contentValues.put("value", this.field_value);
        }
        if (this.__hadSetexpire_at) {
            contentValues.put("expire_at", Long.valueOf(this.field_expire_at));
        }
        long j16 = this.systemRowid;
        if (j16 > 0) {
            contentValues.put("rowid", Long.valueOf(j16));
        }
        return contentValues;
    }

    public kt4.c createDeleteEvent() {
        kt4.c cVar = new kt4.c(kt4.b.f294022e, String.valueOf(getPrimaryKeyValue()), TAG_);
        cVar.f294028d = this;
        return cVar;
    }

    public kt4.c createInsertEvent() {
        kt4.c cVar = new kt4.c(kt4.b.f294020c, String.valueOf(getPrimaryKeyValue()), TAG_);
        cVar.f294028d = this;
        return cVar;
    }

    @Override // ht4.f0
    public void createMyTable(ht4.i0 i0Var) {
        createTable(i0Var);
    }

    public kt4.c createReplaceEvent() {
        kt4.c cVar = new kt4.c(kt4.b.f294021d, String.valueOf(getPrimaryKeyValue()), TAG_);
        cVar.f294028d = this;
        return cVar;
    }

    public kt4.c createUpdateEvent() {
        kt4.c cVar = new kt4.c(kt4.b.f294021d, String.valueOf(getPrimaryKeyValue()), TAG_);
        cVar.f294028d = this;
        return cVar;
    }

    public int deleteFromDB(ht4.i0 i0Var, boolean z16) {
        return delete(this, z16).a(i0Var);
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return DB_INFO;
    }

    public String[] getIndexCreateSQL() {
        return INDEX_CREATE;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return OBSERVER_OWNER;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_key;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return TABLE;
    }

    @Override // ht4.f0
    public String getTableName() {
        return TABLE.f300486a;
    }

    public long insertOrThrowToDB(ht4.i0 i0Var, boolean z16) {
        return insertOrThrow(this, z16).a(i0Var);
    }

    public long insertToDB(ht4.i0 i0Var, boolean z16) {
        return insert(this, z16).a(i0Var);
    }

    public boolean isExistByKeyInDB(ht4.i0 i0Var) {
        return isExistByKey(this.field_key).h(i0Var);
    }

    public long replaceToDB(ht4.i0 i0Var, boolean z16) {
        return replace(this, z16).a(i0Var);
    }

    public void reset() {
    }

    public int updateToDB(ht4.i0 i0Var, boolean z16) {
        return update(this, z16).a(i0Var);
    }

    public static final it4.b delete(t6 t6Var, boolean z16) {
        return z16 ? new it4.b(t6Var, t6Var.createDeleteEvent(), OBSERVER_OWNER, TAG_) : new it4.b(t6Var, null, null, TAG_);
    }

    public static final it4.e update(t6 t6Var, boolean z16) {
        return z16 ? new it4.e(t6Var, t6Var.createUpdateEvent(), OBSERVER_OWNER, TAG_) : new it4.e(t6Var, null, null, TAG_);
    }

    public lt4.g0 selectByExpire_at() {
        return selectByExpire_at(this.field_expire_at);
    }

    public lt4.g0 selectByKey() {
        return selectByKey(this.field_key);
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("key")) {
            this.field_key = contentValues.getAsString("key");
            if (z16) {
                this.__hadSetkey = true;
            }
        }
        if (contentValues.containsKey("value")) {
            this.field_value = contentValues.getAsByteArray("value");
            if (z16) {
                this.__hadSetvalue = true;
            }
        }
        if (contentValues.containsKey("expire_at")) {
            this.field_expire_at = contentValues.getAsLong("expire_at").longValue();
            if (z16) {
                this.__hadSetexpire_at = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
