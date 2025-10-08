package v62;

import ah0.b0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import ei0.v0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.p1;
import qb2.nc;
import r62.q;
import wq4.g21;
import wq4.ku1;
import wq4.py3;
import wq4.xa1;
import zd2.a5;
import zd2.w4;
import zd2.x4;
import zd2.y4;

/* loaded from: classes3.dex */
public final class o extends q {

    /* renamed from: a, reason: collision with root package name */
    public final tb2.e f379315a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f379316b;

    public o(tb2.e liveContext) {
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f379315a = liveContext;
    }

    @Override // r62.q
    public boolean b(r62.b respWrapper) {
        Object objB;
        vh0.p pVar;
        kotlin.jvm.internal.o.g(respWrapper, "respWrapper");
        g21 g21Var = respWrapper.f342815a;
        if (g21Var != null) {
            StringBuilder sb6 = new StringBuilder("isHistory:");
            sb6.append(g21Var.getInteger(22));
            sb6.append(", getConfig:");
            py3 py3Var = (py3) g21Var.getCustom(21);
            if (py3Var == null || (objB = b0.b(py3Var)) == null) {
                objB = "";
            }
            sb6.append(objB);
            sb6.append(",msgsize:");
            sb6.append(g21Var.getList(2).size());
            m2.j("LiveMsgRespSpeedInterceptor", sb6.toString(), null);
            a5 a5Var = (a5) this.f379315a.a(a5.class);
            py3 py3Var2 = (py3) g21Var.getCustom(21);
            if (py3Var2 != null) {
                if (!(py3Var2.getInteger(10) >= 0 || py3Var2.getInteger(11) > 0 || py3Var2.getInteger(0) > 0 || py3Var2.getInteger(6) > 0 || py3Var2.getInteger(3) > 0)) {
                    py3Var2 = null;
                }
                if (py3Var2 != null) {
                    py3 other = a5Var.f443571f;
                    kotlin.jvm.internal.o.g(other, "other");
                    boolean z16 = py3Var2.getInteger(10) == other.getInteger(10) && py3Var2.getInteger(11) == other.getInteger(11) && py3Var2.getInteger(0) == other.getInteger(0) && py3Var2.getInteger(12) == other.getInteger(12);
                    m2.j("MMFinder.LiveMsgSpeedControlSlice", "[isSame] " + z16, null);
                    if (!z16) {
                        StringBuilder sb7 = new StringBuilder("[isSame]  ");
                        sb7.append("config = " + b0.b(py3Var2));
                        m2.j("MMFinder.LiveMsgSpeedControlSlice", sb7.toString(), null);
                    }
                    if (!z16) {
                        a5Var.f443571f = py3Var2;
                        a5.f443570o = a5Var.f443571f.getInteger(12);
                    }
                }
            }
            v0 v0Var = nc.f334685c;
            if ((v0Var == null || (pVar = v0Var.D) == null || pVar.f()) ? false : true) {
                a5 a5Var2 = (a5) this.f379315a.a(a5.class);
                LinkedList list = g21Var.getList(2);
                kotlin.jvm.internal.o.f(list, "getMsgList(...)");
                LinkedList list2 = g21Var.getList(14);
                kotlin.jvm.internal.o.f(list2, "getApp_msg_list(...)");
                if (((zd2.v0) a5Var2.business(zd2.v0.class)).f444232v) {
                    if (a5Var2.f443571f.getInteger(10) <= 0) {
                        String str = z.f182616a;
                        vs4.c.a();
                    } else {
                        h0 h0Var = new h0();
                        h0Var.f292782d = new ArrayList();
                        Iterator it = list.iterator();
                        kotlin.jvm.internal.o.f(it, "iterator(...)");
                        while (it.hasNext()) {
                            Object next = it.next();
                            kotlin.jvm.internal.o.f(next, "next(...)");
                            ku1 ku1Var = (ku1) next;
                            if (a5Var2.f443573h.contains(Integer.valueOf(ku1Var.getInteger(3)))) {
                                ((ArrayList) h0Var.f292782d).add(ku1Var);
                                it.remove();
                            }
                        }
                        Iterator it5 = list2.iterator();
                        kotlin.jvm.internal.o.f(it5, "iterator(...)");
                        while (it5.hasNext()) {
                            Object next2 = it5.next();
                            kotlin.jvm.internal.o.f(next2, "next(...)");
                            xa1 xa1Var = (xa1) next2;
                            if (a5Var2.f443573h.contains(Integer.valueOf(xa1Var.getInteger(1)))) {
                                ((ArrayList) h0Var.f292782d).add(xa1Var);
                                it5.remove();
                            }
                        }
                        a5Var2.f443574i.post(new y4(a5Var2, h0Var));
                    }
                } else {
                    m2.j("MMFinder.LiveMsgSpeedControlSlice", "unable LiveRoom Comment,clear cache", null);
                    a5Var2.f443574i.post(new x4(a5Var2));
                }
            }
            if (!this.f379316b) {
                a5 a5Var3 = (a5) this.f379315a.a(a5.class);
                kotlinx.coroutines.l.d(a5Var3.f443727d.f363005i, p1.f293216c, null, new w4(a5Var3, null), 2, null);
                this.f379316b = true;
                return true;
            }
        }
        return true;
    }

    @Override // r62.q
    public void c() {
        this.f379316b = false;
    }
}
