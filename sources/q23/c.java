package q23;

import com.tencent.mm.plugin.magicbrush.MBAppBrandAdaptor;
import com.tencent.mm.plugin.magicbrush.MBBuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes8.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f332576d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(b1 b1Var) {
        super(0);
        this.f332576d = b1Var;
    }

    @Override // di5.a
    public Object invoke() {
        b1 b1Var = this.f332576d;
        j23.j jVar = b1Var.f332562m;
        if (jVar == null) {
            kotlin.jvm.internal.o.o("mbAdaptor");
            throw null;
        }
        Map map = (Map) ((oh5.n) ((MBAppBrandAdaptor) jVar).f139125m).getValue();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getValue() instanceof com.tencent.mm.plugin.appbrand.jsapi.f) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add((String) ((Map.Entry) it.next()).getKey());
        }
        MBBuildConfig mBBuildConfig = b1Var.f332561i;
        if (mBBuildConfig == null) {
            kotlin.jvm.internal.o.o("config");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : mBBuildConfig.f139127d) {
            if (!((Boolean) ((oh5.l) obj).f319908e).booleanValue()) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(ph5.d0.q(arrayList2, 10));
        Iterator it5 = arrayList2.iterator();
        while (it5.hasNext()) {
            arrayList3.add((String) ((oh5.l) it5.next()).f319907d);
        }
        List listR0 = ph5.n0.r0(arrayList, arrayList3);
        Map map2 = b1Var.f332555J;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry2 : ((LinkedHashMap) map2).entrySet()) {
            if (!((l23.c0) entry2.getValue()).g()) {
                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
            }
        }
        ArrayList arrayList4 = new ArrayList(linkedHashMap2.size());
        Iterator it6 = linkedHashMap2.entrySet().iterator();
        while (it6.hasNext()) {
            arrayList4.add((String) ((Map.Entry) it6.next()).getKey());
        }
        return (String[]) ((ArrayList) ph5.n0.r0(listR0, arrayList4)).toArray(new String[0]);
    }
}
