package q25;

import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.repairer.config.chatting.mvvmitem.RepairerConfigChatroomRecentAt;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.e2;
import com.tencent.mm.storage.f2;
import d90.s0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import nt0.s1;
import ph5.d0;
import ph5.e1;
import ph5.p0;
import rg0.j1;

/* loaded from: classes.dex */
public final class f extends qb3.a {

    /* renamed from: d, reason: collision with root package name */
    public final AppCompatActivity f332749d;

    /* renamed from: e, reason: collision with root package name */
    public final String f332750e;

    /* renamed from: f, reason: collision with root package name */
    public final String f332751f;

    /* renamed from: g, reason: collision with root package name */
    public e2 f332752g;

    /* renamed from: h, reason: collision with root package name */
    public LinkedList f332753h;

    public f(AppCompatActivity activity, String chatroom, String recentAtDisplay) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(chatroom, "chatroom");
        kotlin.jvm.internal.o.g(recentAtDisplay, "recentAtDisplay");
        this.f332749d = activity;
        this.f332750e = chatroom;
        this.f332751f = recentAtDisplay;
        this.f332753h = new LinkedList();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0123  */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.coroutines.Continuation, kotlinx.coroutines.z0] */
    @Override // qb3.a, qb3.f
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public kotlinx.coroutines.flow.j a(us4.i r32, qb3.c r33) {
        /*
            Method dump skipped, instructions count: 442
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: q25.f.a(us4.i, qb3.c):kotlinx.coroutines.flow.j");
    }

    @Override // qb3.f
    public int getPriority() {
        return -2;
    }

    @Override // qb3.f
    public void onCreate() {
        f2 f2VarA = ((zn1.a) ((ao1.f) j1.s(ao1.f.class))).a();
        String str = this.f332750e;
        this.f332752g = f2VarA.G0(str);
        ((c90.d) ((s0) n0.c(s0.class))).getClass();
        boolean z16 = str == null || wk5.n0.K(str);
        Collection collectionI0 = p0.f327427d;
        if (!z16) {
            boolean z17 = qy1.d.g().c(new RepairerConfigChatroomRecentAt()) == 1;
            m2.j("MicroMsg.AtSomeoneRecentFeatureService", "chatroomRecentAtSwitch " + z17, null);
            if (z17) {
                ln4.a aVarA = l73.c.f296390a.a(str);
                if (aVarA == null) {
                    aVarA = new ln4.a();
                }
                LinkedList linkedListO = aVarA.o();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                kotlin.jvm.internal.o.g(linkedListO, "<this>");
                Collections.reverse(linkedListO);
                Iterator it = linkedListO.iterator();
                while (it.hasNext()) {
                    Iterator it5 = ((ln4.b) it.next()).k().iterator();
                    while (it5.hasNext()) {
                        String str2 = (String) it5.next();
                        kotlin.jvm.internal.o.d(str2);
                        Integer num = (Integer) linkedHashMap.get(str2);
                        linkedHashMap.put(str2, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
                    }
                }
                List listT = e1.t(linkedHashMap);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listT) {
                    if (1 <= ((Number) ((oh5.l) obj).f319908e).intValue()) {
                        arrayList.add(obj);
                    }
                }
                List listD0 = ph5.n0.D0(arrayList, new c90.b());
                ArrayList arrayList2 = new ArrayList(d0.q(listD0, 10));
                Iterator it6 = listD0.iterator();
                while (it6.hasNext()) {
                    arrayList2.add((String) ((oh5.l) it6.next()).f319907d);
                }
                collectionI0 = ph5.n0.I0(arrayList2, 3);
                m2.j("MicroMsg.AtSomeoneRecentFeatureService", "getAtSomeoneRecent: ".concat(ph5.n0.e0(collectionI0, ", ", null, null, 0, null, null, 62, null)), null);
            }
        }
        this.f332753h = new LinkedList(collectionI0);
        ArrayList arrayList3 = new ArrayList(this.f332753h);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        this.f332753h.clear();
        List<String> listM = s1.m(str);
        if (listM != null) {
            for (String str3 : listM) {
                Iterator it7 = arrayList3.iterator();
                while (it7.hasNext()) {
                    String str4 = (String) it7.next();
                    if (kotlin.jvm.internal.o.b(str3, str4)) {
                        kotlin.jvm.internal.o.d(str4);
                        linkedHashMap2.put(str4, Boolean.TRUE);
                    }
                }
            }
        }
        Iterator it8 = arrayList3.iterator();
        while (it8.hasNext()) {
            String str5 = (String) it8.next();
            if (linkedHashMap2.get(str5) != null) {
                Object obj2 = linkedHashMap2.get(str5);
                kotlin.jvm.internal.o.d(obj2);
                if (((Boolean) obj2).booleanValue()) {
                    this.f332753h.add(str5);
                }
            }
        }
    }
}
