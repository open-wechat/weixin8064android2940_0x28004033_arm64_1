package iw2;

import bv4.n0;
import cw2.m0;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import ph5.c0;
import ph5.p0;

/* loaded from: classes9.dex */
public final class n {
    public n(kotlin.jvm.internal.i iVar) {
    }

    public final void a(i conversation, di5.p callback) {
        kotlin.jvm.internal.o.g(conversation, "conversation");
        kotlin.jvm.internal.o.g(callback, "callback");
        b(ph5.b0.c(conversation), new k(callback));
    }

    public final void b(List conversations, di5.p callback) {
        kotlin.jvm.internal.o.g(conversations, "conversations");
        kotlin.jvm.internal.o.g(callback, "callback");
        if (conversations.isEmpty()) {
            callback.invoke(Boolean.TRUE, p0.f327427d);
            return;
        }
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        Iterator it = conversations.iterator();
        while (it.hasNext()) {
            i iVar = (i) it.next();
            List list = (List) map.get(iVar.field_talker);
            if (list != null) {
                list.add(iVar);
            } else {
                String field_talker = iVar.field_talker;
                kotlin.jvm.internal.o.f(field_talker, "field_talker");
                map.put(field_talker, c0.k(iVar));
            }
            hashSet.add(iVar.field_talker);
            hashSet.add(iVar.field_selfUserName);
        }
        ((hw2.x) ((dw2.y) n0.c(dw2.y.class))).fa(ph5.n0.Q0(hashSet), new l(callback, conversations, map));
    }

    public final void c(int i16, int i17, di5.p callback) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(callback, "callback");
        List<i> listY9 = ((m0) n0.c(m0.class)).ya().y9(i16, i17);
        for (i iVar : listY9) {
            ((com.tencent.mm.feature.avatar.w) ((rt.z) n0.c(rt.z.class))).getClass();
            com.tencent.mm.pluginsdk.ui.u.c().loadBitmap(iVar.field_selfUserName);
        }
        o.f274810a.b(listY9, new m(callback));
    }
}
