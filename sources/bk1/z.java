package bk1;

import bu0.h2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import ph5.n0;
import wq4.ai;
import wq4.z8;
import wq4.zh;

/* loaded from: classes6.dex */
public final class z {

    /* renamed from: d */
    public static long f16663d;

    /* renamed from: a */
    public static final z f16660a = new z();

    /* renamed from: b */
    public static final ConcurrentHashMap f16661b = new ConcurrentHashMap();

    /* renamed from: c */
    public static final h2 f16662c = new h2(300000);

    /* renamed from: e */
    public static final Queue f16664e = new LinkedList();

    public final void a(LinkedList items, int i16) {
        ConcurrentHashMap concurrentHashMap;
        kotlin.jvm.internal.o.g(items, "items");
        if (x8.L0(items)) {
            return;
        }
        zh zhVar = new zh();
        int iMin = Math.min(r4.H("MicroMsg.MPDataLogic").n("BizAppMsgRelatedInfoRefreshIntervalSec", 300), 86400);
        int i17 = iMin > 0 ? iMin : 300;
        h2 h2Var = f16662c;
        h2Var.f17856a = i17 * 1000;
        ArrayList arrayList = new ArrayList();
        Iterator it = items.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            concurrentHashMap = f16661b;
            if (!zHasNext) {
                break;
            }
            Object next = it.next();
            if (!concurrentHashMap.contains(((z8) next).f415816d)) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            Object next2 = it5.next();
            String str = ((z8) next2).f415816d;
            kotlin.jvm.internal.o.d(str);
            if (true ^ h2Var.b(str)) {
                arrayList2.add(next2);
            }
        }
        List listI0 = n0.I0(arrayList2, Math.max(r4.H("MicroMsg.MPDataLogic").n("BizAppMsgRelatedInfoMaxUrlCount", 10), 2));
        LinkedList<z8> linkedList = zhVar.f416014d;
        linkedList.addAll(listI0);
        if (x8.L0(linkedList)) {
            return;
        }
        m2.j("MicroMsg.MPDataLogic", "getAppMsgRelatedInfo size=" + linkedList.size(), null);
        zhVar.f416015e = i16;
        for (z8 z8Var : linkedList) {
            concurrentHashMap.put(z8Var.f415816d, 1);
            String ClientId = z8Var.f415816d;
            kotlin.jvm.internal.o.f(ClientId, "ClientId");
            h2Var.a(ClientId);
            m2.g();
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = zhVar;
        lVar.f66575b = new ai();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/timeline/bizappmsgrelatedinfo";
        lVar.f66577d = 2864;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(lVar.a(), new y(zhVar, i16));
    }

    public final String b(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        return "_mpdata_" + com.tencent.mm.plugin.brandservice.ui.timeline.preload.d.n(url);
    }

    public final boolean c(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        String[] strArr = {"__biz", "mid", "idx"};
        for (int i16 = 0; i16 < 3; i16++) {
            if (vk4.i.f(url, strArr[i16]) == null) {
                return true;
            }
        }
        return false;
    }
}
