package vt;

import com.tencent.mm.R;
import com.tencent.mm.plugin.ball.service.j4;
import com.tencent.mm.repairer.config.floatball.RepairerConfigContentBallEducation;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.concurrent.ConcurrentHashMap;
import v55.c1;

@cv4.b
/* loaded from: classes6.dex */
public final class f0 extends bv4.w implements wt.d0 {
    public boolean aa(wt.c0 scene) {
        kotlin.jvm.internal.o.g(scene, "scene");
        j4 j4VarF = j4.f();
        j4VarF.getClass();
        j4VarF.a(a3.m());
        m2.j("MicroMsg.FloatBallStorage", "canShowFloatMenuNewFlag scene: %s, allNotShow: %s", scene, j4.f87765u);
        if (j4VarF.i()) {
            return false;
        }
        if (j4.f87764t.booleanValue()) {
            int iG = j4VarF.g(scene);
            m2.j("MicroMsg.FloatBallStorage", "canShowFloatMenuNewFlag scene: %s, canShowCount: %s", scene, Integer.valueOf(iG));
            if (iG <= 0) {
                return false;
            }
        } else {
            m2.j("MicroMsg.FloatBallStorage", "canShowFloatMenuNewFlag not click and always show", null);
        }
        return true;
    }

    public void da(wt.c0 scene) {
        kotlin.jvm.internal.o.g(scene, "scene");
        j4 j4VarF = j4.f();
        j4VarF.getClass();
        m2.j("MicroMsg.FloatBallStorage", "clickFloatMenu scene: %s", scene);
        if (j4VarF.i()) {
            return;
        }
        r4.H(j4VarF.h()).x(j4VarF.e(scene), 0);
        j4.f87764t = Boolean.TRUE;
        r4.H(j4VarF.h()).C("content_menu_clicked", true);
        if (a3.m()) {
            j4VarF.l(z9.f182649a);
            return;
        }
        j4VarF.l(z9.f182654f);
        j4VarF.l(z9.f182655g);
        j4VarF.l(z9.f182656h);
        j4VarF.l(z9.f182657i);
        j4VarF.l(z9.f182658j);
    }

    public String fa(wt.b0 scene) {
        kotlin.jvm.internal.o.g(scene, "scene");
        int iOrdinal = scene.ordinal();
        if (iOrdinal == 0) {
            String string = a3.f181960a.getString(R.string.nak);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            return string;
        }
        if (iOrdinal == 1) {
            String string2 = a3.f181960a.getString(R.string.nal);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            return string2;
        }
        if (iOrdinal != 2) {
            String string3 = a3.f181960a.getString(R.string.nal);
            kotlin.jvm.internal.o.f(string3, "getString(...)");
            return string3;
        }
        String string4 = a3.f181960a.getString(R.string.naj);
        kotlin.jvm.internal.o.f(string4, "getString(...)");
        return string4;
    }

    public boolean ga(wt.b0 scene) {
        kotlin.jvm.internal.o.g(scene, "scene");
        if (!vs4.c.a()) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        } else if (c1.f378898a.h(new RepairerConfigContentBallEducation(), 0) == 1) {
            m2.j("MicroMsg.FloatBallEducationService", "hasShownEduView scene: " + scene + ", always show for test", null);
            return false;
        }
        j4 j4VarF = j4.f();
        j4VarF.getClass();
        ConcurrentHashMap concurrentHashMap = j4.f87762r;
        int i16 = scene.f416953d;
        Boolean bool = (Boolean) concurrentHashMap.get(Integer.valueOf(i16));
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean zI = r4.H(j4VarF.h()).i("content_edu_" + i16, false);
        m2.j("MicroMsg.FloatBallStorage", "isContentBallEducationViewShown scene: %s, shown: %s", scene, Boolean.valueOf(zI));
        concurrentHashMap.put(Integer.valueOf(i16), Boolean.valueOf(zI));
        return zI;
    }

    public void ma(wt.c0 scene) {
        kotlin.jvm.internal.o.g(scene, "scene");
        j4 j4VarF = j4.f();
        boolean z16 = false;
        j4VarF.a(false);
        if (!j4VarF.i() && j4.f87764t.booleanValue()) {
            ConcurrentHashMap concurrentHashMap = j4.f87763s;
            int i16 = scene.f416960d;
            Integer num = (Integer) concurrentHashMap.get(Integer.valueOf(i16));
            if (num == null) {
                num = 1;
            }
            m2.j("MicroMsg.FloatBallStorage", "decrementMenuNewCanShowCount scene: %s, canShowCount: %s", scene, num);
            Integer numValueOf = Integer.valueOf(Math.max(Integer.valueOf(num.intValue() - 1).intValue(), 0));
            concurrentHashMap.put(Integer.valueOf(i16), numValueOf);
            r4.H(j4VarF.h()).x(j4VarF.e(scene), numValueOf.intValue());
            wt.c0[] c0VarArrValues = wt.c0.values();
            int length = c0VarArrValues.length;
            int i17 = 0;
            while (true) {
                if (i17 >= length) {
                    z16 = true;
                    break;
                } else if (j4VarF.g(c0VarArrValues[i17]) > 0) {
                    break;
                } else {
                    i17++;
                }
            }
            if (z16) {
                m2.j("MicroMsg.FloatBallStorage", "checkBallMenuAllSceneNotShow allNotShow", null);
                j4.f87765u = Boolean.TRUE;
                r4.H(j4VarF.h()).C("content_menu_all_not_show", true);
            }
        }
    }

    public void sa(wt.b0 scene, boolean z16) {
        kotlin.jvm.internal.o.g(scene, "scene");
        j4 j4VarF = j4.f();
        j4VarF.getClass();
        ConcurrentHashMap concurrentHashMap = j4.f87762r;
        int i16 = scene.f416953d;
        concurrentHashMap.put(Integer.valueOf(i16), Boolean.valueOf(z16));
        m2.j("MicroMsg.FloatBallStorage", "saveContentBallEducationViewShown scene: %s, shown: %s", scene, Boolean.valueOf(z16));
        r4.H(j4VarF.h()).C("content_edu_" + i16, z16);
    }
}
