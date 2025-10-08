package x52;

import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class el extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final el f420194d = new el();

    public el() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = true;
        String strFa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.c0.clicfg_mmpagview_rfx_switch_live_disable_scene, "", true);
        HashSet hashSet = new HashSet();
        if (strFa != null && strFa.length() != 0) {
            z16 = false;
        }
        if (!z16) {
            kotlin.jvm.internal.o.d(strFa);
            Iterator it = wk5.n0.b0(strFa, new String[]{","}, false, 0, 6, null).iterator();
            while (it.hasNext()) {
                hashSet.add(Integer.valueOf(com.tencent.mm.sdk.platformtools.d8.a((String) it.next())));
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveConfig", "clicfg_mmpagview_rfx_switch_live_disable_scene: " + strFa, null);
        return hashSet;
    }
}
