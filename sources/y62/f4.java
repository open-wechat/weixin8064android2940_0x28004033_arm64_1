package y62;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class f4 {
    public f4(kotlin.jvm.internal.i iVar) {
    }

    public final boolean a(tb2.e eVar) {
        boolean z16;
        if (((Number) x52.nl.f420402a.h().p()).intValue() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.GestureEffectAnchorSettingController", "canShowGestureEffect FINDER_LIVE_GESTURE_EFFECT_CONFIG false", null);
            return false;
        }
        boolean zY = ah0.v.y((int) (eVar != null && ((zd2.v0) eVar.a(zd2.v0.class)).P4 ? rg0.j1.u().d().t(com.tencent.mm.storage.y2.USERINFO_FINDER_GAME_LIVE_FUNC_SWITCH_FLAG_LONG_SYNC, 0L) : rg0.j1.u().d().t(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_FUNC_SWITCH_FLAG_LONG_SYNC, 0L)), 4);
        ((kc0.k) ((lc0.a0) bv4.n0.c(lc0.a0.class))).getClass();
        String strF = wm4.a3.f393682a.f("MODEL_HAND");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.GestureEffectAnchorSettingController", "canShowGestureEffect modelHandPath=" + strF, null);
        if (!zY) {
            return false;
        }
        h82.x xVar = h82.x.f259883a;
        Map map = h82.x.f259887e;
        if (map.isEmpty()) {
            z16 = false;
            break;
        }
        Iterator it = ((LinkedHashMap) map).values().iterator();
        while (it.hasNext()) {
            if (!((Boolean) it.next()).booleanValue()) {
                z16 = false;
                break;
            }
        }
        z16 = true;
        if (z16) {
            return !(strF == null || strF.length() == 0);
        }
        return false;
    }

    public final boolean b(tb2.e eVar) {
        boolean zA = a(eVar);
        boolean zO = rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_ANCHOR_HAS_SHOW_GESTURE_EFFECT_BOOLEAN_SYNC, false);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.GestureEffectAnchorSettingController", "canShowRedDot: " + zA + ", " + zO, null);
        return zA && !zO;
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean c(tb2.e r15) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.f4.c(tb2.e):boolean");
    }
}
