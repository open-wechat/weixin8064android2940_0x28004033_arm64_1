package ix4;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* loaded from: classes14.dex */
public final class w implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ x f275047d;

    /* renamed from: e */
    public final /* synthetic */ String f275048e;

    public w(x xVar, String str) {
        this.f275047d = xVar;
        this.f275048e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u uVar = this.f275047d.f275050f;
        String talker = this.f275048e;
        kotlin.jvm.internal.o.f(talker, "$talker");
        uVar.getClass();
        i iVar = uVar.f275037i;
        iVar.getClass();
        ArrayList arrayList = iVar.f275004a;
        ArrayList arrayList2 = new ArrayList(arrayList);
        ArrayList arrayList3 = iVar.f275005b;
        ArrayList arrayList4 = new ArrayList(arrayList3);
        ArrayList arrayList5 = iVar.f275006c;
        i iVar2 = new i(arrayList2, arrayList4, new ArrayList(arrayList5));
        c cVarA = c.a(uVar.f275035g, 0.0f, 0.0f, 0.0f, 0L, 15, null);
        c cVarA2 = c.a(uVar.f275036h, 0.0f, 0.0f, 0.0f, 0L, 15, null);
        HashMap map = uVar.f275038j;
        HashMap map2 = new HashMap(map);
        HashMap map3 = uVar.f275039k;
        HashMap map4 = new HashMap(map3);
        HashMap map5 = uVar.f275040l;
        HashMap map6 = new HashMap(map5);
        HashMap map7 = uVar.f275041m;
        HashMap map8 = new HashMap(map7);
        ArrayList arrayList6 = uVar.f275042n;
        ArrayList arrayList7 = new ArrayList(arrayList6);
        e eVar = uVar.f275044p;
        ah0.v.J(null, new s(map2, map4, map6, map8, arrayList7, iVar2, cVarA, cVarA2, new e(eVar.f274996a), talker, uVar));
        c cVar = uVar.f275035g;
        cVar.f274985a = 0.0f;
        cVar.f274986b = 0.0f;
        cVar.f274988d = 0L;
        cVar.f274987c = 0.0f;
        c cVar2 = uVar.f275036h;
        cVar2.f274985a = 0.0f;
        cVar2.f274986b = 0.0f;
        cVar2.f274988d = 0L;
        cVar2.f274987c = 0.0f;
        arrayList.clear();
        arrayList3.clear();
        arrayList5.clear();
        map.clear();
        map3.clear();
        map5.clear();
        map7.clear();
        arrayList6.clear();
        eVar.f274996a = new LinkedHashMap();
    }
}
