package h82;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.y0;
import ph5.c0;
import wq4.qv1;
import wq4.rk1;
import wq4.sk1;

/* loaded from: classes.dex */
public final class a0 {

    /* renamed from: a, reason: collision with root package name */
    public static final a0 f259810a = new a0();

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f259811b = oh5.h.a(y.f259888d);

    /* renamed from: c, reason: collision with root package name */
    public static final List f259812c = new ArrayList();

    public final rk1 a(int i16) {
        Object next;
        Iterator it = f259812c.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            boolean z16 = false;
            if (((rk1) next).getInteger(0) == i16) {
                z16 = true;
            }
            if (z16) {
                break;
            }
        }
        return (rk1) next;
    }

    public final void b(List list, boolean z16) {
        StringBuilder sb6 = new StringBuilder("#update newGestures.size=");
        Continuation continuation = null;
        sb6.append(list != null ? Integer.valueOf(list.size()) : null);
        m2.j("FinderGesturesResManager", sb6.toString(), null);
        List list2 = f259812c;
        ((ArrayList) list2).clear();
        if (list == null) {
            return;
        }
        int i16 = 0;
        for (Object obj : list) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            rk1 rk1Var = (rk1) obj;
            StringBuilder sb7 = new StringBuilder("#update index=");
            sb7.append(i16);
            sb7.append(" gid=");
            sb7.append(rk1Var.getInteger(0));
            sb7.append(" name=");
            sb7.append(rk1Var.getString(1));
            sb7.append(" gestureIconUrl=");
            sb7.append(rk1Var.getString(2));
            sb7.append(" anchorUrl=");
            sb7.append(rk1Var.getString(3));
            sb7.append(" tipsName=");
            sb7.append(rk1Var.getString(4));
            sb7.append(" tipsIconUrl=");
            sb7.append(rk1Var.getString(5));
            sb7.append(" resourceUrl=");
            sb7.append(rk1Var.getString(6));
            sb7.append(" delete_flag=");
            sb7.append(rk1Var.getInteger(10));
            sb7.append(" support_sdk_min_version=");
            sb7.append(rk1Var.getLong(11));
            sb7.append(" support_sdk_max_version=");
            sb7.append(rk1Var.getLong(12));
            sb7.append(" rc=");
            sk1 sk1Var = (sk1) rk1Var.getCustom(7);
            sb7.append(sk1Var != null ? Integer.valueOf(sk1Var.getInteger(0)) : continuation);
            sb7.append(',');
            sk1 sk1Var2 = (sk1) rk1Var.getCustom(7);
            sb7.append(sk1Var2 != null ? Float.valueOf(sk1Var2.getFloat(1)) : null);
            sb7.append(',');
            sk1 sk1Var3 = (sk1) rk1Var.getCustom(7);
            sb7.append(sk1Var3 != null ? Float.valueOf(sk1Var3.getFloat(2)) : null);
            sb7.append(" nrc=");
            qv1 qv1Var = (qv1) rk1Var.getCustom(8);
            sb7.append(qv1Var != null ? Integer.valueOf(qv1Var.getInteger(0)) : null);
            sb7.append(',');
            qv1 qv1Var2 = (qv1) rk1Var.getCustom(8);
            sb7.append(qv1Var2 != null ? qv1Var2.getString(1) : null);
            sb7.append(',');
            qv1 qv1Var3 = (qv1) rk1Var.getCustom(8);
            sb7.append(qv1Var3 != null ? Float.valueOf(qv1Var3.getFloat(2)) : null);
            sb7.append(',');
            qv1 qv1Var4 = (qv1) rk1Var.getCustom(8);
            sb7.append(qv1Var4 != null ? Float.valueOf(qv1Var4.getFloat(3)) : null);
            sb7.append(',');
            qv1 qv1Var5 = (qv1) rk1Var.getCustom(8);
            sb7.append(qv1Var5 != null ? Float.valueOf(qv1Var5.getFloat(4)) : null);
            sb7.append(',');
            qv1 qv1Var6 = (qv1) rk1Var.getCustom(8);
            sb7.append(qv1Var6 != null ? Float.valueOf(qv1Var6.getFloat(5)) : null);
            sb7.append(',');
            qv1 qv1Var7 = (qv1) rk1Var.getCustom(8);
            sb7.append(qv1Var7 != null ? qv1Var7.getString(6) : null);
            m2.j("FinderGesturesResManager", sb7.toString(), null);
            if (rk1Var.getInteger(10) != 1) {
                ((ArrayList) list2).add(rk1Var);
            }
            i16 = i17;
            continuation = null;
        }
        kotlinx.coroutines.l.d(y0.b(), null, null, new z(z16, continuation), 3, null);
    }
}
