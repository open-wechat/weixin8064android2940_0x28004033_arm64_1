package i32;

import ah0.v;
import bv4.m;
import bv4.n0;
import com.tencent.mm.plugin.finder.feed.kr;
import com.tencent.mm.plugin.finder.feed.ql;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import dl2.s;
import dl2.t;
import fk2.f3;
import j42.i0;
import j42.y;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.d0;
import sf2.a2;
import sf2.e4;
import sf2.g1;
import sf2.g3;
import sf2.g4;
import sf2.h1;
import sf2.j5;
import wq4.go2;
import wq4.io2;

/* loaded from: classes2.dex */
public abstract class j {
    public static final String a(go2 go2Var) {
        o.g(go2Var, "<this>");
        return v.t(go2Var.getLong(14)) + '_' + go2Var.getLong(0) + '_' + go2Var.getInteger(7) + '_' + go2Var.getList(4).size() + '_' + go2Var.getString(2) + '_' + go2Var.getString(1) + '_' + go2Var.getString(13);
    }

    public static final j5 b(go2 go2Var, int i16) {
        o.g(go2Var, "<this>");
        s sVar = t.f214868a;
        LinkedList list = go2Var.getList(4);
        o.f(list, "getObject(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            FinderObject finderObject = (FinderObject) obj;
            o.d(finderObject);
            if (i0.x(finderObject)) {
                arrayList.add(obj);
            }
        }
        List listJ = sVar.j(arrayList, y.d(i16), null);
        ArrayList arrayList2 = new ArrayList(d0.q(listJ, 10));
        Iterator it = ((ArrayList) listJ).iterator();
        while (it.hasNext()) {
            arrayList2.add(t.f214868a.p((FinderItem) it.next()));
        }
        LinkedList linkedList = new LinkedList(arrayList2);
        if (go2Var.getInteger(7) != 1) {
            m mVarC = n0.c(f3.class);
            o.f(mVarC, "getService(...)");
            ((f3) mVarC).pe(go2Var.getLong(14), y.b(i16), go2Var.getString(15), (24 & 8) != 0 ? 0L : 0L, (24 & 16) != 0 ? null : null);
            return new kr(go2Var, go2Var.getInteger(7), linkedList);
        }
        g1 g1Var = new g1(go2Var);
        for (h1 h1Var : g1Var.f()) {
            m mVarC2 = n0.c(f3.class);
            o.f(mVarC2, "getService(...)");
            ((f3) mVarC2).pe(h1Var.getItemId(), y.b(i16), h1Var.f355383d.getSessionBuffer(), (24 & 8) != 0 ? 0L : 0L, (24 & 16) != 0 ? null : null);
        }
        m2.j("Finder.HandleLayoutInfoInterceptor", "[updateLiveList] tabType:" + i16 + ", live list:" + g1Var, null);
        if (g1Var.f().size() > 0) {
            return g1Var;
        }
        return null;
    }

    public static final j5 c(io2 io2Var) {
        o.g(io2Var, "<this>");
        int integer = io2Var.getInteger(2);
        if (integer == 1 || integer == 2) {
            return new a2(io2Var);
        }
        if (integer == 6) {
            return new e4(io2Var);
        }
        if (integer == 14) {
            return new g3(io2Var);
        }
        switch (integer) {
            case 8:
            case 9:
            case 10:
            case 11:
                return new g4(io2Var);
            default:
                return new ql(io2Var);
        }
    }
}
