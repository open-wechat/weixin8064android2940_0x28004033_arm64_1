package cl2;

import android.util.LongSparseArray;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import nt0.kc;
import wq4.ff2;
import wq4.id2;
import wq4.le2;
import wq4.oe2;
import wq4.qe2;
import wq4.ue2;
import wq4.ve2;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class k {

    /* renamed from: a */
    public static final k f24702a = new k();

    /* renamed from: b */
    public static final com.tencent.mm.sdk.platformtools.c0 f24703b = new com.tencent.mm.sdk.platformtools.c0(200);

    /* renamed from: c */
    public static final HashMap f24704c = new HashMap();

    /* renamed from: d */
    public static final HashMap f24705d = new HashMap();

    public final void a(int i16, List feeds) {
        kotlin.jvm.internal.o.g(feeds, "feeds");
        HashMap map = f24704c;
        synchronized (map) {
            Integer numValueOf = Integer.valueOf(i16);
            Object longSparseArray = map.get(numValueOf);
            if (longSparseArray == null) {
                longSparseArray = new LongSparseArray();
                map.put(numValueOf, longSparseArray);
            }
            LongSparseArray longSparseArray2 = (LongSparseArray) longSparseArray;
            Iterator it = feeds.iterator();
            while (it.hasNext()) {
                longSparseArray2.put(((FinderObject) it.next()).getId(), Long.valueOf(kc.c()));
            }
        }
    }

    public final String b(FinderObject finderObject, oe2 oe2Var, oe2 oe2Var2) {
        FinderObject feedObject;
        FinderItem finderItemH = h(finderObject.getId());
        int commentCount = (finderItemH == null || (feedObject = finderItemH.getFeedObject()) == null) ? -1 : feedObject.getCommentCount();
        StringBuilder sb6 = new StringBuilder("commentCount[local=");
        sb6.append(commentCount);
        sb6.append(" -> yes=");
        sb6.append(oe2Var.getInteger(0));
        sb6.append("](no=");
        sb6.append(oe2Var2 != null ? Integer.valueOf(oe2Var2.getInteger(0)) : null);
        sb6.append(')');
        String string = sb6.toString();
        finderObject.setCommentCount(oe2Var.getInteger(0));
        g(finderObject).set(1, oe2Var);
        return string;
    }

    public final String c(FinderObject finderObject, id2 id2Var, id2 id2Var2) {
        if (qd2.a.f335566a.t(finderObject)) {
            return "live feed cnt not need change by FinderObjectCountInfo";
        }
        FinderItem finderItemH = h(finderObject.getId());
        FinderObject feedObject = finderItemH != null ? finderItemH.getFeedObject() : null;
        StringBuilder sb6 = new StringBuilder("likeCount[local=");
        sb6.append(feedObject != null ? feedObject.getLikeCount() : -1);
        sb6.append(" -> yes=");
        sb6.append(id2Var.getInteger(0));
        sb6.append("](no=");
        sb6.append(id2Var2 != null ? Integer.valueOf(id2Var2.getInteger(0)) : null);
        sb6.append(") forwardCount[local=");
        sb6.append(feedObject != null ? feedObject.getForwardCount() : -1);
        sb6.append(" -> yes=");
        sb6.append(id2Var.getInteger(1));
        sb6.append("](no=");
        sb6.append(id2Var2 != null ? Integer.valueOf(id2Var2.getInteger(1)) : null);
        sb6.append(") readCount[local=");
        sb6.append(feedObject != null ? feedObject.getReadCount() : -1);
        sb6.append(" -> yes=");
        sb6.append(id2Var.getInteger(2));
        sb6.append("](no=");
        sb6.append(id2Var2 != null ? Integer.valueOf(id2Var2.getInteger(2)) : null);
        sb6.append(") favCount[local=");
        sb6.append(feedObject != null ? feedObject.getFavCount() : -1);
        sb6.append(" -> yes=");
        sb6.append(id2Var.getInteger(3));
        sb6.append("](no=");
        sb6.append(id2Var2 != null ? Integer.valueOf(id2Var2.getInteger(3)) : null);
        sb6.append(") ");
        String string = sb6.toString();
        finderObject.setLikeCount(id2Var.getInteger(0));
        finderObject.setForwardCount(id2Var.getInteger(1));
        finderObject.setReadCount(id2Var.getInteger(2));
        finderObject.setFavCount(id2Var.getInteger(3));
        g(finderObject).set(0, id2Var);
        return string;
    }

    public final String d(FinderObject finderObject, qe2 qe2Var, qe2 qe2Var2) {
        le2 le2Var;
        FinderObject feedObject;
        zd2 object_extend;
        le2 le2Var2;
        qe2 qe2Var3;
        FinderItem finderItemH = h(finderObject.getId());
        int integer = (finderItemH == null || (feedObject = finderItemH.getFeedObject()) == null || (object_extend = feedObject.getObject_extend()) == null || (le2Var2 = (le2) object_extend.getCustom(12)) == null || (qe2Var3 = (qe2) le2Var2.getCustom(2)) == null) ? -1 : qe2Var3.getInteger(0);
        StringBuilder sb6 = new StringBuilder("globalFavCount[local=");
        sb6.append(integer);
        sb6.append(" -> yes=");
        sb6.append(qe2Var.getInteger(0));
        sb6.append("](no=");
        qe2 qe2Var4 = null;
        sb6.append(qe2Var2 != null ? Integer.valueOf(qe2Var2.getInteger(0)) : null);
        sb6.append(')');
        String string = sb6.toString();
        zd2 object_extend2 = finderObject.getObject_extend();
        if (object_extend2 != null && (le2Var = (le2) object_extend2.getCustom(12)) != null) {
            qe2Var4 = (qe2) le2Var.getCustom(2);
        }
        if (qe2Var4 != null) {
            qe2Var4.set(0, Integer.valueOf(qe2Var.getInteger(0)));
        }
        g(finderObject).set(2, qe2Var);
        return string;
    }

    public final String e(FinderObject finderObject, ue2 ue2Var, ue2 ue2Var2) {
        le2 le2Var;
        FinderObject feedObject;
        zd2 object_extend;
        le2 le2Var2;
        ue2 ue2Var3;
        FinderItem finderItemH = h(finderObject.getId());
        int integer = (finderItemH == null || (feedObject = finderItemH.getFeedObject()) == null || (object_extend = feedObject.getObject_extend()) == null || (le2Var2 = (le2) object_extend.getCustom(12)) == null || (ue2Var3 = (ue2) le2Var2.getCustom(4)) == null) ? -1 : ue2Var3.getInteger(0);
        StringBuilder sb6 = new StringBuilder("thumbUpCount[local=");
        sb6.append(integer);
        sb6.append(" -> yes=");
        sb6.append(ue2Var.getInteger(0));
        sb6.append("](no=");
        ue2 ue2Var4 = null;
        sb6.append(ue2Var2 != null ? Integer.valueOf(ue2Var2.getInteger(0)) : null);
        sb6.append(')');
        String string = sb6.toString();
        zd2 object_extend2 = finderObject.getObject_extend();
        if (object_extend2 != null && (le2Var = (le2) object_extend2.getCustom(12)) != null) {
            ue2Var4 = (ue2) le2Var.getCustom(4);
        }
        if (ue2Var4 != null) {
            ue2Var4.set(0, Integer.valueOf(ue2Var.getInteger(0)));
        }
        g(finderObject).set(4, ue2Var);
        return string;
    }

    public final String f(FinderObject finderObject, ve2 ve2Var, ve2 ve2Var2) {
        le2 le2Var;
        FinderObject feedObject;
        zd2 object_extend;
        le2 le2Var2;
        ve2 ve2Var3;
        FinderItem finderItemH = h(finderObject.getId());
        int integer = (finderItemH == null || (feedObject = finderItemH.getFeedObject()) == null || (object_extend = feedObject.getObject_extend()) == null || (le2Var2 = (le2) object_extend.getCustom(12)) == null || (ve2Var3 = (ve2) le2Var2.getCustom(5)) == null) ? 0 : ve2Var3.getInteger(0);
        StringBuilder sb6 = new StringBuilder("thumbUpFlag[local=");
        sb6.append(integer);
        sb6.append(" -> yes=");
        sb6.append(ve2Var.getInteger(0));
        sb6.append("](no=");
        ve2 ve2Var4 = null;
        sb6.append(ve2Var2 != null ? Integer.valueOf(ve2Var2.getInteger(0)) : null);
        sb6.append(')');
        String string = sb6.toString();
        zd2 object_extend2 = finderObject.getObject_extend();
        if (object_extend2 != null && (le2Var = (le2) object_extend2.getCustom(12)) != null) {
            ve2Var4 = (ve2) le2Var.getCustom(5);
        }
        if (ve2Var4 != null) {
            ve2Var4.set(0, Integer.valueOf(ve2Var.getInteger(0)));
        }
        g(finderObject).set(5, ve2Var);
        return string;
    }

    public final le2 g(FinderObject finderObject) {
        zd2 object_extend;
        if (finderObject.getObject_extend() == null) {
            finderObject.setObject_extend(new zd2());
        }
        zd2 object_extend2 = finderObject.getObject_extend();
        if ((object_extend2 != null ? (le2) object_extend2.getCustom(12) : null) == null && (object_extend = finderObject.getObject_extend()) != null) {
            object_extend.set(12, new le2());
        }
        zd2 object_extend3 = finderObject.getObject_extend();
        le2 le2Var = object_extend3 != null ? (le2) object_extend3.getCustom(12) : null;
        kotlin.jvm.internal.o.d(le2Var);
        return le2Var;
    }

    public final FinderItem h(long j16) {
        return (FinderItem) f24703b.b(Long.valueOf(j16));
    }

    public final boolean i(int i16, long j16) {
        boolean z16;
        HashMap map = f24705d;
        synchronized (map) {
            Integer numValueOf = Integer.valueOf(i16);
            Object longSparseArray = map.get(numValueOf);
            if (longSparseArray == null) {
                longSparseArray = new LongSparseArray();
                map.put(numValueOf, longSparseArray);
            }
            z16 = ((LongSparseArray) longSparseArray).indexOfKey(j16) >= 0;
        }
        return z16;
    }

    public final boolean j(long j16, j jVar) {
        return j16 != 0 && (jVar instanceof i);
    }

    public final int k(ff2 ff2Var, ff2 ff2Var2) {
        if (ff2Var != null && ff2Var.getBoolean(1)) {
            return 0;
        }
        long j16 = ff2Var != null ? ff2Var.getLong(0) : -1L;
        long j17 = ff2Var2 != null ? ff2Var2.getLong(0) : -1L;
        if (j16 > j17) {
            return 1;
        }
        return j16 == j17 ? -1 : -1000;
    }

    public final boolean l(long j16) {
        f24703b.e(Long.valueOf(j16));
        return true;
    }

    public final String m(int i16) {
        return i16 != -1000 ? i16 != -100 ? i16 != -1 ? i16 != 0 ? "(newVersion>oldVersion)" : "(override)" : "(newVersion=oldVersion)" : "(monotonic_data=null)" : "(newVersion<oldVersion)";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:407:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x00e6  */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Object[], wq4.oe2] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean n(com.tencent.mm.plugin.finder.storage.FinderItem r24, cl2.j r25) {
        /*
            Method dump skipped, instructions count: 2381
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cl2.k.n(com.tencent.mm.plugin.finder.storage.FinderItem, cl2.j):boolean");
    }

    public final boolean o(FinderItem item, j source) {
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(source, "source");
        if (f24703b.b(Long.valueOf(item.field_id)) == null) {
            return n(item, source);
        }
        return false;
    }
}
