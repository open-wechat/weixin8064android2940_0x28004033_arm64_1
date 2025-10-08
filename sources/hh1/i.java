package hh1;

import android.content.Context;
import android.database.Cursor;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.p3;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import nt0.b2;
import nt0.x1;
import p53.u0;
import ph5.b0;
import ph5.d0;
import ph5.n0;
import ph5.p0;
import r53.i3;
import rg0.j1;
import x90.x;

/* loaded from: classes7.dex */
public final class i {

    /* renamed from: a */
    public static final i f261624a = new i();

    public final Collection a() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        HashMap map = new HashMap();
        Cursor cursorY = ((u1) ((i3) j1.s(i3.class))).fa().y("@all.contact.android", null, n0.Q0(b2.g()), null, true, false);
        while (cursorY.moveToNext()) {
            try {
                d3 d3Var = new d3();
                d3Var.convertFrom(cursorY);
                String strH1 = d3Var.h1();
                kotlin.jvm.internal.o.f(strH1, "getUsername(...)");
                map.put(strH1, d3Var);
            } finally {
            }
        }
        ai5.b.a(cursorY, null);
        vc5.g.c("ConversationQueryHelper", "contact map size = " + map.size());
        ArrayList arrayList = new ArrayList();
        Cursor cursorS = ((u1) ((i3) j1.s(i3.class))).ga().s(1, zf1.l.t(), "*", -1);
        while (cursorS.moveToNext()) {
            try {
                p3 p3Var = new p3();
                p3Var.convertFrom(cursorS);
                String strL1 = p3Var.l1();
                kotlin.jvm.internal.o.f(strL1, "getUsername(...)");
                d3 d3Var2 = (d3) map.get(p3Var.l1());
                Boolean bool = wk5.n0.y(strL1, ",", false) ? Boolean.FALSE : ((d3Var2 == null || !d3.C3(d3Var2.l1())) && !d3.Q3(strL1)) ? Boolean.TRUE : Boolean.FALSE;
                if (bool.booleanValue()) {
                    arrayList.add(p3Var);
                }
            } finally {
            }
        }
        ai5.b.a(cursorS, null);
        vc5.g.c("ConversationQueryHelper", "Size of allConvList is " + arrayList.size());
        return arrayList;
    }

    public final List b() {
        Collection collectionA = a();
        ArrayList arrayList = new ArrayList(d0.q(collectionA, 10));
        Iterator it = collectionA.iterator();
        while (it.hasNext()) {
            arrayList.add(((p3) it.next()).l1());
        }
        return arrayList;
    }

    public final CharSequence c(Context ctx, String username) {
        kotlin.jvm.internal.o.g(ctx, "ctx");
        kotlin.jvm.internal.o.g(username, "username");
        return (CharSequence) d(ctx, b0.c(username)).get(0);
    }

    public final List d(Context ctx, List usernames) {
        String strC;
        kotlin.jvm.internal.o.g(ctx, "ctx");
        kotlin.jvm.internal.o.g(usernames, "usernames");
        if (usernames.isEmpty()) {
            return p0.f327427d;
        }
        u0 u0Var = (u0) bv4.n0.c(u0.class);
        x xVar = (x) bv4.n0.c(x.class);
        ArrayList arrayList = new ArrayList(d0.q(usernames, 10));
        Iterator it = usernames.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (d3.E4(str)) {
                ((o53.a) u0Var).getClass();
                strC = x1.d(str, str);
            } else {
                ((o53.a) u0Var).getClass();
                strC = x1.c(str);
            }
            ((w90.e) xVar).getClass();
            arrayList.add(a0.i(ctx, strC));
        }
        return arrayList;
    }
}
