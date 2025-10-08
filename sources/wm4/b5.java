package wm4;

import java.util.HashSet;

/* loaded from: classes13.dex */
public final class b5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final b5 f393710d = new b5();

    public b5() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        d5.a();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XLabEffectUtil", "start load ".concat(it), null);
        k4.R.a();
        ((kz.a) ((lz.h) bv4.n0.c(lz.h.class))).getClass();
        boolean zG = com.tencent.mm.plugin.expansions.i0.g(it);
        if (!zG) {
            try {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.XLabEffectUtil", "IExpansionsService load " + it + " failed", null);
                eo.d0.n(it);
                zG = true;
            } catch (Error unused) {
                boolean z16 = d5.f393737a;
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.XLabEffectUtil", "LoadLibrary " + it + " fail", null);
            }
        }
        if (zG) {
            d5.f393738b.remove(it);
        } else {
            d5.f393738b.add(it);
        }
        boolean z17 = qa5.k.f334117a;
        HashSet hashSet = d5.f393738b;
        qa5.k.f334117a = hashSet.isEmpty();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XLabEffectUtil", "end load " + it + ", success " + zG + ", list: " + hashSet, null);
        return oh5.f0.f319900a;
    }
}
