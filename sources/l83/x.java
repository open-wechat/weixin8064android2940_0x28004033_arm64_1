package l83;

import com.tencent.mm.plugin.multitalk.model.e3;
import com.tencent.mm.plugin.multitalk.model.v0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import k83.g3;
import ph5.n0;

/* loaded from: classes12.dex */
public final class x {

    /* renamed from: a */
    public final g3 f296673a;

    /* renamed from: b */
    public di5.a f296674b;

    /* renamed from: c */
    public final List f296675c;

    /* renamed from: d */
    public final List f296676d;

    /* renamed from: e */
    public boolean f296677e;

    /* renamed from: f */
    public boolean f296678f;

    /* renamed from: g */
    public final oh5.g f296679g;

    /* renamed from: h */
    public final List f296680h;

    /* renamed from: i */
    public String f296681i;

    public x(g3 multiTalkNewTalkingUILogic) {
        kotlin.jvm.internal.o.g(multiTalkNewTalkingUILogic, "multiTalkNewTalkingUILogic");
        this.f296673a = multiTalkNewTalkingUILogic;
        this.f296674b = v.f296671d;
        ArrayList arrayList = new ArrayList();
        this.f296675c = arrayList;
        this.f296676d = arrayList;
        this.f296679g = oh5.h.a(w.f296672d);
        this.f296680h = new ArrayList();
    }

    public final void a(Set visibleUser, String str) {
        kotlin.jvm.internal.o.g(visibleUser, "visibleUser");
        List list = this.f296676d;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            com.tencent.mm.plugin.multitalk.ui.t tVar = (com.tencent.mm.plugin.multitalk.ui.t) next;
            if (tVar.f141490d || tVar.a()) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            arrayList2.add(((com.tencent.mm.plugin.multitalk.ui.t) it5.next()).f141488b);
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList2) {
            String str2 = (String) obj;
            if (visibleUser.contains(str2) && !kotlin.jvm.internal.o.b(str2, (String) ((oh5.n) this.f296679g).getValue())) {
                arrayList3.add(obj);
            }
        }
        int size = arrayList3.size();
        List list2 = this.f296680h;
        if (size == ((ArrayList) list2).size() && kotlin.jvm.internal.o.b(str, this.f296681i) && !this.f296678f) {
            boolean z16 = !kotlin.jvm.internal.o.b(str, this.f296681i);
            if (!z16) {
                Iterator it6 = arrayList3.iterator();
                while (it6.hasNext()) {
                    if (!((ArrayList) list2).contains((String) it6.next())) {
                        z16 = true;
                    }
                }
            }
            if (!z16) {
                return;
            }
        }
        this.f296681i = str;
        ((ArrayList) list2).clear();
        ((ArrayList) list2).addAll(arrayList3);
        m2.j("MicroMsg.MT.MultiTalkAvatarLayoutAdapter", "onVisibleUserChanged: visibleUser " + visibleUser + ", videoUser " + arrayList3 + ", " + str + ", forceRefresh " + this.f296678f, null);
        this.f296678f = false;
        if (n0.M(arrayList3, str)) {
            v0 v0VarSa = e3.sa();
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : arrayList3) {
                if (!kotlin.jvm.internal.o.b((String) obj2, str)) {
                    arrayList4.add(obj2);
                }
            }
            v0VarSa.Y(n0.V0(arrayList4), str);
            return;
        }
        v0 v0VarSa2 = e3.sa();
        ArrayList arrayList5 = new ArrayList();
        for (Object obj3 : arrayList3) {
            if (!kotlin.jvm.internal.o.b((String) obj3, str)) {
                arrayList5.add(obj3);
            }
        }
        v0VarSa2.Y(n0.V0(arrayList5), "");
    }
}
