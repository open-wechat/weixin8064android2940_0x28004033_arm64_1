package b31;

import android.util.SparseArray;
import com.tencent.mm.plugin.appbrand.jsapi.appdownload.b0;
import com.tencent.mm.plugin.appbrand.jsapi.j0;
import com.tencent.mm.plugin.appbrand.jsapi.o0;
import com.tencent.mm.plugin.appbrand.jsapi.oc;
import com.tencent.mm.plugin.appbrand.jsapi.pc;
import com.tencent.mm.plugin.appbrand.jsapi.webview.c0;
import com.tencent.mm.plugin.appbrand.jsapi.webview.w;
import com.tencent.mm.plugin.appbrand.nf;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes8.dex */
public class e implements di5.a {
    public e(a aVar) {
    }

    @Override // di5.a
    public Object invoke() {
        String[] strArr = h31.i.f258689a;
        o0 o0Var = new o0();
        o0Var.g();
        HashMap map = (HashMap) o0Var.f77579c;
        map.putAll(o0.e());
        HashSet hashSet = new HashSet();
        hashSet.add(new com.tencent.luggage.game.jsapi.keyboard.r());
        hashSet.add(new com.tencent.luggage.game.jsapi.keyboard.t());
        hashSet.add(new com.tencent.luggage.game.jsapi.keyboard.g());
        hashSet.add(new gd.a());
        hashSet.add(new gd.c());
        hashSet.add(new wn0.b());
        hashSet.add(new com.tencent.mm.minigame.r());
        hashSet.add(new com.tencent.mm.minigame.download.mmdownloader.b());
        hashSet.add(new com.tencent.mm.minigame.download.mmdownloader.d());
        hashSet.add(new com.tencent.mm.minigame.download.mmdownloader.g());
        hashSet.add(new com.tencent.mm.minigame.download.mmdownloader.e());
        hashSet.add(new com.tencent.mm.minigame.download.mmdownloader.f());
        hashSet.add(new h31.c());
        SparseArray sparseArray = new SparseArray(1);
        hashSet.add(new h31.g(sparseArray));
        hashSet.add(new h31.j(sparseArray));
        hashSet.add(new h31.k());
        hashSet.add(new gd.g());
        hashSet.add(new gd.h());
        hashSet.add(new id.e());
        hashSet.add(new i31.i());
        hashSet.add(new i31.h());
        hashSet.add(new i31.m());
        hashSet.add(new i31.n());
        hashSet.add(new com.tencent.mm.plugin.appbrand.jsapi.webview.s());
        hashSet.add(new c0());
        hashSet.add(new w());
        hashSet.add(new b0(nf.f81175e));
        hashSet.add(new h31.a());
        hashSet.add(new u51.q(1, nf.f81172b));
        hashSet.add(new j31.e());
        hashSet.add(new w51.e(0, nf.f81173c));
        hashSet.add(new pc());
        hashSet.add(new oc());
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            j0 j0Var = (j0) it.next();
            if (j0Var != null && !x8.K0(j0Var.k())) {
                map.put(j0Var.k(), j0Var);
            }
        }
        for (String str : h31.i.f258689a) {
            map.remove(str);
        }
        return map;
    }
}
