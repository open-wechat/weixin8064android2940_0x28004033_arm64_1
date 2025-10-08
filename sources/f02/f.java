package f02;

import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wcdb.base.Value;
import com.tencent.wcdb.chaincall.Select;
import com.tencent.wcdb.core.Database;
import com.tencent.wcdb.core.Handle;
import com.tencent.wcdb.core.PreparedStatement;
import com.tencent.wcdb.core.Table;
import com.tencent.wcdb.core.Transaction;
import com.tencent.wcdb.orm.Field;
import com.tencent.wcdb.winq.Column;
import com.tencent.wcdb.winq.Expression;
import com.tencent.wcdb.winq.Order;
import com.tencent.wcdb.winq.OrderingTerm;
import da5.q;
import gl.j3;
import ht4.i0;
import ht4.q0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import vz1.d2;
import vz1.l2;
import vz1.o1;
import vz1.p3;
import vz1.q3;
import vz1.r3;
import wq4.bm0;
import wq4.jm0;
import wq4.tl0;
import wq4.zk0;
import xu4.r;
import xu4.w;
import xu4.z;

/* loaded from: classes10.dex */
public class f extends q0 implements r3 {

    /* renamed from: d, reason: collision with root package name */
    public final Database f224798d;

    /* renamed from: e, reason: collision with root package name */
    public final i0 f224799e;

    /* renamed from: f, reason: collision with root package name */
    public final Table f224800f;

    public f(Database database) {
        this.f224798d = database;
        w wVar = r.f427841a;
        this.f224799e = new z(database, true);
        this.f224800f = database.getTable("FavItemInfo", da5.f.f209618b);
    }

    public static q e0(d2 d2Var) {
        if (d2Var == null) {
            return null;
        }
        q qVar = new q();
        qVar.f209706a = d2Var.field_localId;
        qVar.f209707b = d2Var.field_id;
        qVar.f209708c = d2Var.field_type;
        qVar.f209709d = d2Var.field_localSeq;
        qVar.f209710e = d2Var.field_updateSeq;
        qVar.f209711f = d2Var.field_flag;
        qVar.f209712g = d2Var.field_sourceId;
        qVar.f209713h = d2Var.field_itemStatus;
        qVar.f209714i = d2Var.field_sourceType;
        qVar.f209715j = d2Var.field_sourceCreateTime;
        qVar.f209716k = d2Var.field_updateTime;
        qVar.f209717l = d2Var.field_fromUser;
        qVar.f209718m = d2Var.field_toUser;
        qVar.f209719n = d2Var.field_realChatName;
        qVar.f209720o = ca5.a.f(d2Var.field_favProto);
        qVar.f209721p = d2Var.field_xml;
        qVar.f209722q = d2Var.field_ext;
        qVar.f209723r = d2Var.field_edittime;
        qVar.f209724s = ca5.a.f(d2Var.field_tagProto);
        qVar.f209725t = d2Var.field_sessionId;
        qVar.f209726u = d2Var.field_datatotalsize;
        qVar.f209727v = d2Var.field_transferCtx;
        qVar.f209728w = d2Var.field_targetID;
        qVar.f209729x = d2Var.field_subType;
        return qVar;
    }

    public static List q0(Iterable iterable) {
        if (iterable == null) {
            return null;
        }
        ArrayList arrayList = iterable instanceof Collection ? new ArrayList(((Collection) iterable).size()) : new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(s0((q) it.next()));
        }
        return arrayList;
    }

    public static d2 s0(q qVar) {
        if (qVar == null) {
            return null;
        }
        d2 d2Var = new d2();
        d2Var.field_localId = qVar.f209706a;
        d2Var.field_id = qVar.f209707b;
        d2Var.field_type = qVar.f209708c;
        d2Var.field_localSeq = qVar.f209709d;
        d2Var.field_updateSeq = qVar.f209710e;
        d2Var.field_flag = qVar.f209711f;
        d2Var.field_sourceId = qVar.f209712g;
        d2Var.field_itemStatus = qVar.f209713h;
        d2Var.field_sourceType = qVar.f209714i;
        d2Var.field_sourceCreateTime = qVar.f209715j;
        d2Var.field_updateTime = qVar.f209716k;
        d2Var.field_fromUser = qVar.f209717l;
        d2Var.field_toUser = qVar.f209718m;
        d2Var.field_realChatName = qVar.f209719n;
        d2Var.field_favProto = (tl0) ca5.a.e(qVar.f209720o, tl0.class);
        d2Var.field_xml = qVar.f209721p;
        d2Var.field_ext = qVar.f209722q;
        d2Var.field_edittime = qVar.f209723r;
        d2Var.field_tagProto = (jm0) ca5.a.e(qVar.f209724s, jm0.class);
        d2Var.field_sessionId = qVar.f209725t;
        d2Var.field_datatotalsize = qVar.f209726u;
        d2Var.field_transferCtx = qVar.f209727v;
        d2Var.field_targetID = qVar.f209728w;
        d2Var.field_subType = qVar.f209729x;
        return d2Var;
    }

    @Override // vz1.r3
    public boolean B4(d2 d2Var) {
        if (m2.k()) {
            boolean z16 = x8.f182599a;
            c4.b(true);
            long j16 = d2Var.field_localId;
        }
        nh5.a.g(null, d2Var.field_localId > 0);
        bm0 bm0Var = d2Var.field_favProto.f410836d;
        if (bm0Var != null) {
            int i16 = bm0Var.f395703d;
            if (i16 <= 0) {
                m2.s("MicroMsg.Fav.FavItemInfoStorage", "insert::favid %d favlocalid %d type %d, sourceTypeError %d", Integer.valueOf(d2Var.field_id), Long.valueOf(d2Var.field_localId), Integer.valueOf(d2Var.field_type), Integer.valueOf(bm0Var.f395703d));
                bm0Var.g(1);
            } else {
                bm0Var.g(i16);
            }
        }
        o1.c(d2Var);
        try {
            this.f224800f.insertObject(e0(d2Var));
            doNotify(Long.toString(d2Var.field_localId), 2, Long.valueOf(d2Var.field_localId));
            return true;
        } catch (Throwable th6) {
            m2.e("MicroMsg.Fav.FavItemInfoStorage", "Operation failed: " + th6.getMessage(), null);
            return false;
        }
    }

    @Override // vz1.r3
    public void F2(int i16, long j16) {
        m2.j("MicroMsg.Fav.FavItemInfoStorage", "setStatus status:%d localId:%d", Integer.valueOf(i16), Long.valueOf(j16));
        try {
            this.f224800f.updateValue(i16, (Column) da5.f.f209626j, da5.f.f209619c.eq(j16));
            doNotify(j16 + "");
        } catch (Throwable th6) {
            m2.e("MicroMsg.Fav.FavItemInfoStorage", "Operation failed: " + th6.getMessage(), null);
        }
    }

    @Override // vz1.r3
    public long G(long j16, int i16, int i17) {
        Database database = this.f224798d;
        if (database == null) {
            m2.e("MicroMsg.Fav.FavItemInfoStorage", "getNextUpdateTime, but db is null, return", null);
            return 0L;
        }
        Expression expressionGt = da5.f.f209626j.gt(0);
        if (j16 > 0) {
            expressionGt = expressionGt.and(da5.f.f209629m.lt(j16));
        }
        if (i17 != -1) {
            expressionGt = expressionGt.and(da5.f.f209621e.eq(i17));
        }
        Select<T> selectPrepareSelect = this.f224800f.prepareSelect();
        Field field = da5.f.f209629m;
        try {
            ca5.f fVarC = ca5.a.c(database, selectPrepareSelect.select(field).where(expressionGt).orderBy(field.order(Order.Desc)).limit(i16).getStatement(), null, null, new f$$a());
            try {
                Iterator it = fVarC.iterator();
                long jLongValue = j16;
                while (true) {
                    ca5.d dVar = (ca5.d) it;
                    if (!dVar.hasNext()) {
                        fVarC.close();
                        return jLongValue;
                    }
                    jLongValue = ((Long) dVar.next()).longValue();
                }
            } finally {
            }
        } catch (Throwable th6) {
            m2.e("MicroMsg.Fav.FavItemInfoStorage", "Operation failed: " + th6.getMessage(), null);
            return j16;
        }
    }

    @Override // vz1.r3
    public boolean G2(q3 q3Var) {
        boolean[] zArr = {false};
        try {
            this.f224798d.runTransaction(new g(this, zArr, q3Var));
            return zArr[0];
        } catch (Throwable th6) {
            m2.s("MicroMsg.Fav.FavItemInfoStorage", "runTransaction failed with exception: " + th6.getMessage() + "thread id:" + Thread.currentThread().getId(), null);
            return false;
        }
    }

    @Override // vz1.r3
    public boolean H(d2 d2Var, String... strArr) {
        bm0 bm0Var;
        tl0 tl0Var = d2Var.field_favProto;
        if (tl0Var != null && (bm0Var = tl0Var.f410836d) != null) {
            int i16 = bm0Var.f395703d;
            if (i16 <= 0) {
                m2.s("MicroMsg.Fav.FavItemInfoStorage", "update::favid %d favlocalid %d type %d, sourceTypeError %d", Integer.valueOf(d2Var.field_id), Long.valueOf(d2Var.field_localId), Integer.valueOf(d2Var.field_type), Integer.valueOf(bm0Var.f395703d));
                bm0Var.g(1);
            } else {
                bm0Var.g(i16);
            }
        }
        try {
            o1.c(d2Var);
            ca5.a.g(e0(d2Var), this.f224800f, strArr);
            doNotify(Long.toString(d2Var.field_localId), 3, Long.valueOf(d2Var.field_localId));
            c4.b(true);
            m2.j("MicroMsg.Fav.FavItemInfoStorage", "update favItem localId:%s favId:%s update time:%s xml:%s ret:%s", Long.valueOf(d2Var.field_localId), Integer.valueOf(d2Var.field_id), Long.valueOf(d2Var.field_updateTime), d2Var.field_xml, Boolean.TRUE);
            return true;
        } catch (Throwable th6) {
            m2.e("MicroMsg.Fav.FavItemInfoStorage", "Operation failed: " + th6.getMessage(), null);
            return false;
        }
    }

    @Override // vz1.r3
    public List I6(int i16, int i17) {
        try {
            return q0(this.f224800f.getAllObjects(da5.f.f209626j.gt(0).and(da5.f.f209621e.in(8, 14, 18)), da5.f.f209629m.order(Order.Desc), i17, i16));
        } catch (Throwable th6) {
            m2.e("MicroMsg.Fav.FavItemInfoStorage", "Operation failed: " + th6.getMessage(), null);
            return Collections.emptyList();
        }
    }

    @Override // vz1.r3
    public List L() {
        try {
            return this.f224800f.getOneColumnLong(da5.f.f209619c, da5.f.f209629m.order(Order.Desc));
        } catch (Throwable th6) {
            m2.e("MicroMsg.Fav.FavItemInfoStorage", "Operation failed: " + th6.getMessage(), null);
            return Collections.emptyList();
        }
    }

    @Override // vz1.r3
    public List N() {
        try {
            return q0(this.f224800f.getAllObjects(da5.f.f209624h.eq(-1).and(da5.f.f209626j.eq(0))));
        } catch (Throwable th6) {
            m2.e("MicroMsg.Fav.FavItemInfoStorage", "Operation failed: " + th6.getMessage(), null);
            return null;
        }
    }

    @Override // vz1.r3
    public List N4(int i16, int i17, List list, Set set, p3 p3Var) {
        if (i17 == 0) {
            return null;
        }
        if (set != null && set.contains(Integer.valueOf(i16))) {
            m2.s("MicroMsg.Fav.FavItemInfoStorage", "getFirstPageList::block set contains target type, error, do return null", null);
            return null;
        }
        Expression expressionGt = da5.f.f209626j.gt(0);
        if (i16 != -1) {
            expressionGt = expressionGt.and(da5.f.f209621e.eq(i16));
        } else if (set != null) {
            expressionGt = expressionGt.and(da5.f.f209621e.notIn(set));
        }
        try {
            List<T> allObjects = this.f224800f.getAllObjects(expressionGt, da5.f.f209629m.order(Order.Desc), i17);
            ArrayList arrayList = new ArrayList();
            Iterator it = allObjects.iterator();
            while (it.hasNext()) {
                d2 d2VarS0 = s0((q) it.next());
                if (p3Var == null || !((l2) p3Var).c(d2VarS0)) {
                    m2.s("MicroMsg.Fav.FavItemInfoStorage", "[getFirstPageList] id[%d] type[%d] match filter", Integer.valueOf(d2VarS0.field_id), Integer.valueOf(d2VarS0.field_type));
                    arrayList.add(d2VarS0);
                } else {
                    m2.s("MicroMsg.Fav.FavItemInfoStorage", "id[%d] type[%d] match filter", Integer.valueOf(d2VarS0.field_id), Integer.valueOf(d2VarS0.field_type));
                }
            }
            return arrayList;
        } catch (Throwable th6) {
            m2.e("MicroMsg.Fav.FavItemInfoStorage", "Operation failed: " + th6.getMessage(), null);
            return Collections.emptyList();
        }
    }

    @Override // vz1.r3
    public void N9() {
        final List<T> allObjects;
        m2.j("MicroMsg.Fav.FavItemInfoStorage", "calDataBaseDataTotalLength", null);
        try {
            Field field = da5.f.f209626j;
            allObjects = this.f224800f.getAllObjects(new Field[]{da5.f.f209619c, field, da5.f.f209633q, da5.f.f209639w}, field.in(vz1.a.f387280b).and(da5.f.f209621e.in(vz1.a.f387279a)));
            m2.j("MicroMsg.Fav.FavItemInfoStorage", "calDataBaseDataTotalLength cu.getCount() = " + allObjects.size(), null);
        } catch (Throwable th6) {
            m2.e("MicroMsg.Fav.FavItemInfoStorage", "Operation failed: " + th6.getMessage(), null);
        }
        if (allObjects.isEmpty()) {
            return;
        }
        this.f224798d.runTransaction(new Transaction() { // from class: f02.f$$b
            @Override // com.tencent.wcdb.core.Transaction
            public final boolean insideTransaction(Handle handle) throws Throwable {
                Table table = handle.getTable("FavItemInfo", da5.f.f209618b);
                Iterator it = allObjects.iterator();
                while (true) {
                    boolean z16 = true;
                    if (!it.hasNext()) {
                        return true;
                    }
                    q qVar = (q) it.next();
                    int i16 = qVar.f209713h;
                    int[] iArr = vz1.a.f387280b;
                    int i17 = 0;
                    while (true) {
                        if (i17 >= 3) {
                            z16 = false;
                            break;
                        }
                        if (iArr[i17] == i16) {
                            break;
                        }
                        i17++;
                    }
                    if (z16) {
                        tl0 tl0Var = (tl0) ca5.a.e(qVar.f209720o, tl0.class);
                        long j16 = 0;
                        if (tl0Var != null) {
                            Iterator it5 = tl0Var.f410838f.iterator();
                            while (it5.hasNext()) {
                                j16 += ((zk0) it5.next()).R;
                            }
                        }
                        table.updateValue(j16, (Column) da5.f.f209639w, da5.f.f209619c.eq(qVar.f209706a));
                    }
                }
            }
        });
        m2.j("MicroMsg.Fav.FavItemInfoStorage", "calDataBaseDataTotalLength end", null);
    }

    @Override // vz1.r3
    public List O(int i16) {
        Select selectWhere = this.f224800f.prepareSelect().select(da5.f.a()).where(da5.f.f209626j.eq(1));
        if (i16 > 0) {
            selectWhere.limit(i16);
        }
        try {
            return q0(selectWhere.allObjects());
        } catch (Throwable th6) {
            m2.e("MicroMsg.Fav.FavItemInfoStorage", "Operation failed: " + th6.getMessage(), null);
            return Collections.emptyList();
        }
    }

    @Override // vz1.r3
    public boolean V5(d2 d2Var, String... strArr) {
        bm0 bm0Var = d2Var.field_favProto.f410836d;
        if (bm0Var != null) {
            int i16 = bm0Var.f395703d;
            if (i16 <= 0) {
                m2.s("MicroMsg.Fav.FavItemInfoStorage", "update::favid %d favlocalid %d type %d, sourceTypeError %d", Integer.valueOf(d2Var.field_id), Long.valueOf(d2Var.field_localId), Integer.valueOf(d2Var.field_type), Integer.valueOf(bm0Var.f395703d));
                bm0Var.g(1);
            } else {
                bm0Var.g(i16);
            }
        }
        try {
            ca5.a.g(e0(d2Var), this.f224800f, strArr);
            return true;
        } catch (Exception e16) {
            m2.e("MicroMsg.WCDBHelper", "Operation failed: " + e16.getMessage(), null);
            return false;
        }
    }

    @Override // vz1.r3
    public i0 Y0() {
        return this.f224799e;
    }

    @Override // vz1.r3
    public List Y2() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Expression expressionIn = da5.f.f209626j.in(vz1.a.f387280b);
        Field field = da5.f.f209639w;
        try {
            List<Long> oneColumnLong = this.f224800f.getOneColumnLong(da5.f.f209619c, expressionIn.and(field.gt(0)).and(da5.f.f209621e.in(vz1.a.f387279a)), field.order(Order.Desc));
            m2.j("MicroMsg.Fav.FavItemInfoStorage", "getCleanList cu.getCount() = %d,used %dms", Integer.valueOf(oneColumnLong.size()), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            return oneColumnLong;
        } catch (Throwable th6) {
            m2.e("MicroMsg.Fav.FavItemInfoStorage", "Operation failed: " + th6.getMessage(), null);
            return null;
        }
    }

    @Override // vz1.r3
    public boolean Z0(long j16, int i16, List list, Set set, p3 p3Var) {
        if (set != null && set.contains(Integer.valueOf(i16))) {
            m2.s("MicroMsg.Fav.FavItemInfoStorage", "hasShowAllValidItem::block set contains target type, error, do return true", null);
            return true;
        }
        Field field = da5.f.f209629m;
        Expression expressionLt = field.lt(j16);
        if (i16 != -1) {
            expressionLt = expressionLt.and(da5.f.f209621e.eq(i16));
        } else if (set != null) {
            expressionLt = expressionLt.and(da5.f.f209621e.notIn(set));
        }
        try {
            return this.f224800f.getValue(field.count(), expressionLt.and(da5.f.f209626j.gt(0))).getInt() == 0;
        } catch (Throwable th6) {
            m2.e("MicroMsg.Fav.FavItemInfoStorage", "Operation failed: " + th6.getMessage(), null);
            return true;
        }
    }

    @Override // vz1.r3
    public ArrayList Z7(List list, List list2, Set set, p3 p3Var, boolean z16) {
        OrderingTerm orderingTermOrder;
        if (list == null || list.size() == 0 || list.size() > 20) {
            return null;
        }
        Field field = da5.f.f209619c;
        Expression expressionIn = field.in(list);
        if (set != null && set.size() > 0) {
            expressionIn = expressionIn.and(da5.f.f209621e.notIn(set));
        }
        if (z16) {
            Expression expressionCase_ = Expression.case_(field);
            for (int i16 = 0; i16 < list.size(); i16++) {
                expressionCase_.when(((Long) list.get(i16)).longValue()).then(i16);
            }
            orderingTermOrder = new OrderingTerm(expressionCase_);
        } else {
            orderingTermOrder = da5.f.f209629m.order(Order.Desc);
        }
        Select selectOrderBy = this.f224800f.prepareSelect().select(da5.f.a()).where(expressionIn).orderBy(orderingTermOrder);
        m2.j("MicroMsg.Fav.FavItemInfoStorage", "[getListByIdList] id cnt: " + list.size() + "stmt = " + selectOrderBy.getStatement().getDescription(), null);
        ArrayList arrayList = new ArrayList();
        try {
            ca5.f fVarC = ca5.a.c(this.f224798d, selectOrderBy.getStatement(), null, null, ca5.a.f21469a);
            try {
                Iterator it = fVarC.iterator();
                while (true) {
                    ca5.d dVar = (ca5.d) it;
                    if (!dVar.hasNext()) {
                        fVarC.close();
                        return arrayList;
                    }
                    try {
                        d2 d2VarS0 = s0(da5.f.f209618b.extractObject(da5.f.a(), (PreparedStatement) dVar.next(), q.class));
                        if (p3Var == null || !((l2) p3Var).c(d2VarS0)) {
                            arrayList.add(d2VarS0);
                        } else {
                            m2.s("MicroMsg.Fav.FavItemInfoStorage", "id[%d] type[%d] match filter", Integer.valueOf(d2VarS0.field_id), Integer.valueOf(d2VarS0.field_type));
                        }
                    } catch (Throwable th6) {
                        m2.e("MicroMsg.Fav.FavItemInfoStorage", "Cannot get FavItemInfo: " + th6.getMessage(), null);
                        fVarC.close();
                        return arrayList;
                    }
                }
            } finally {
            }
        } catch (Throwable th7) {
            m2.e("MicroMsg.Fav.FavItemInfoStorage", "Operation failed: " + th7.getMessage(), null);
            return arrayList;
        }
    }

    @Override // vz1.r3
    public void c1(j3 j3Var) {
        m2.j("MicroMsg.Fav.FavItemInfoStorage", "deleteItem itemLocalId:%s itemFavId:%s", Long.valueOf(j3Var.field_localId), Integer.valueOf(j3Var.field_id));
        try {
            this.f224800f.deleteObjects(da5.f.f209619c.eq(j3Var.field_localId));
            doNotify(j3Var.field_localId + "", 5, Long.valueOf(j3Var.field_localId));
        } catch (Throwable th6) {
            m2.e("MicroMsg.Fav.FavItemInfoStorage", "Operation failed: " + th6.getMessage(), null);
        }
    }

    @Override // vz1.r3
    public long f0(long j16, int i16, int i17) {
        if (this.f224798d == null) {
            m2.e("MicroMsg.Fav.FavItemInfoStorage", "getMinBatchGetUpdateTime, but db is null, return", null);
            return 0L;
        }
        if (j16 <= 0) {
            j16 = Database.DictDefaultMatchValue;
        }
        Field field = da5.f.f209629m;
        Expression expressionAnd = field.lt(j16).and(da5.f.f209623g.gt(da5.f.f209622f));
        if (i17 != -1) {
            expressionAnd = expressionAnd.and(da5.f.f209621e.eq(i17));
        }
        try {
            Value value = this.f224800f.getValue(field, expressionAnd, field.order(Order.Asc));
            if (value == null) {
                return 0L;
            }
            return value.getLong();
        } catch (Throwable th6) {
            m2.e("MicroMsg.Fav.FavItemInfoStorage", "Operation failed: " + th6.getMessage(), null);
            return 0L;
        }
    }

    @Override // vz1.r3
    public int getCount() {
        try {
            return this.f224800f.getValue(Column.all().count()).getInt();
        } catch (Throwable th6) {
            m2.n("MicroMsg.Fav.FavItemInfoStorage", th6, "Cannot get count", new Object[0]);
            return 0;
        }
    }

    @Override // vz1.r3
    public List j9() {
        try {
            return q0(this.f224800f.getAllObjects(da5.f.f209626j.eq(17)));
        } catch (Throwable th6) {
            m2.e("MicroMsg.Fav.FavItemInfoStorage", "Operation failed: " + th6.getMessage(), null);
            return Collections.emptyList();
        }
    }

    @Override // vz1.r3
    public boolean l1(long j16, int i16) {
        Field field = da5.f.f209629m;
        Expression expressionLt = field.lt(j16);
        if (i16 != -1) {
            expressionLt = expressionLt.and(da5.f.f209621e.eq(i16));
        }
        try {
            return this.f224800f.getValue(field.count(), expressionLt).getInt() == 0;
        } catch (Throwable th6) {
            m2.e("MicroMsg.Fav.FavItemInfoStorage", "Operation failed: " + th6.getMessage(), null);
            return true;
        }
    }

    @Override // vz1.r3
    public List l5(long j16, int i16, List list, Set set, p3 p3Var) {
        if (set != null && set.contains(Integer.valueOf(i16))) {
            m2.s("MicroMsg.Fav.FavItemInfoStorage", "getList::block set contains target type, error, do return null", null);
            return null;
        }
        Field field = da5.f.f209629m;
        Expression expressionGe = field.ge(j16);
        if (i16 != -1) {
            expressionGe = expressionGe.and(da5.f.f209621e.eq(i16));
        } else if (set != null && !set.isEmpty()) {
            expressionGe = expressionGe.and(da5.f.f209621e.notIn(set));
        }
        Select selectOrderBy = this.f224800f.prepareSelect().select(da5.f.a()).where(expressionGe.and(da5.f.f209626j.gt(0))).orderBy(field.order(Order.Desc));
        m2.j("MicroMsg.Fav.FavItemInfoStorage", "[getList] updateTime = " + j16 + ", stmt = " + selectOrderBy.getStatement().getDescription(), null);
        try {
            ca5.f fVarC = ca5.a.c(this.f224798d, selectOrderBy.getStatement(), null, null, ca5.a.f21469a);
            try {
                ArrayList arrayList = new ArrayList();
                Iterator it = fVarC.iterator();
                while (true) {
                    ca5.d dVar = (ca5.d) it;
                    if (!dVar.hasNext()) {
                        break;
                    }
                    try {
                        d2 d2VarS0 = s0(da5.f.f209618b.extractObject(da5.f.a(), (PreparedStatement) dVar.next(), q.class));
                        if (p3Var == null || !((l2) p3Var).c(d2VarS0)) {
                            arrayList.add(d2VarS0);
                        }
                    } catch (Throwable th6) {
                        m2.e("MicroMsg.Fav.FavItemInfoStorage", "Cannot get FavItemInfo: " + th6.getMessage(), null);
                    }
                }
                fVarC.close();
                return arrayList;
            } finally {
            }
        } catch (Throwable th7) {
            m2.e("MicroMsg.Fav.FavItemInfoStorage", "Operation failed: " + th7.getMessage(), null);
            return Collections.emptyList();
        }
    }

    @Override // vz1.r3
    public LinkedList m9(long j16, int i16) {
        Field field = da5.f.f209629m;
        Expression expressionGt = field.gt(j16);
        if (i16 != -1) {
            expressionGt = expressionGt.and(da5.f.f209621e.eq(i16));
        }
        try {
            return new LinkedList(this.f224800f.getOneColumnInt(da5.f.f209620d, expressionGt.and(da5.f.f209623g.gt(da5.f.f209622f)), field.order(Order.Desc)));
        } catch (Throwable th6) {
            m2.e("MicroMsg.Fav.FavItemInfoStorage", "Operation failed: " + th6.getMessage(), null);
            return null;
        }
    }

    @Override // vz1.r3
    public List n2() {
        try {
            return q0(this.f224800f.getAllObjects(da5.f.f209626j.in(3, 6, 11, 14, 16, 18)));
        } catch (Throwable th6) {
            m2.e("MicroMsg.Fav.FavItemInfoStorage", "Operation failed: " + th6.getMessage(), null);
            return new ArrayList();
        }
    }

    @Override // vz1.r3
    public int t9(int i16) {
        try {
            return this.f224800f.getValue(Column.all().count(), da5.f.f209620d.gt(i16)).getInt();
        } catch (Throwable th6) {
            m2.s("MicroMsg.Fav.FavItemInfoStorage", "getFavHomePosition failed with exception: " + th6.getMessage(), null);
            return -1;
        }
    }

    @Override // vz1.r3
    public List u7() {
        try {
            Table table = this.f224800f;
            Field field = da5.f.f209626j;
            return q0(table.getAllObjects(field.eq(9).or(field.eq(12))));
        } catch (Throwable th6) {
            m2.e("MicroMsg.Fav.FavItemInfoStorage", "Operation failed: " + th6.getMessage(), null);
            return Collections.emptyList();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vz1.r3
    public d2 v(long j16) {
        try {
            return s0((q) this.f224800f.getFirstObject(da5.f.f209619c.eq(j16)));
        } catch (Throwable th6) {
            m2.e("MicroMsg.Fav.FavItemInfoStorage", "Operation failed: " + th6.getMessage(), null);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vz1.r3
    public d2 w6(String str) {
        try {
            return s0((q) this.f224800f.getFirstObject(da5.f.f209625i.eq(str)));
        } catch (Throwable th6) {
            m2.e("MicroMsg.Fav.FavItemInfoStorage", "Operation failed: " + th6.getMessage(), null);
            return null;
        }
    }

    @Override // vz1.r3
    public Long x3() {
        try {
            return Long.valueOf(this.f224800f.getValue(da5.f.f209619c.max()).getLong());
        } catch (Throwable th6) {
            m2.s("MicroMsg.Fav.FavItemInfoStorage", "getMaxLocalId failed with exception: " + th6.getMessage(), null);
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vz1.r3
    public d2 z7(long j16) {
        try {
            return s0((q) this.f224800f.getFirstObject(da5.f.f209620d.eq(j16)));
        } catch (Throwable th6) {
            m2.e("MicroMsg.Fav.FavItemInfoStorage", "Operation failed: " + th6.getMessage(), null);
            return null;
        }
    }
}
