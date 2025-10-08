package x52;

import com.tencent.mars.cdn.CdnLogic;
import java.util.LinkedList;
import wq4.kr2;
import wq4.lk2;

/* loaded from: classes9.dex */
public final class ak extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final ak f420075d = new ak();

    public ak() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        v52.s2 s2Var = (v52.s2) ((zb5.g0) bv4.n0.c(zb5.g0.class));
        s2Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReddotFeature", "generateDebugReddot: " + ((Number) nl.C.p()).intValue(), null);
        if (iIntValue == 0) {
            s2Var.aa(iIntValue, "live.personalcenter.startlive", "live.personalcenter.startlive.live", true);
        } else if (iIntValue == 1) {
            s2Var.aa(iIntValue, "finder.personalcenter.startlive", "finder.personalcenter.startlive.live", true);
        } else if (iIntValue == 2) {
            s2Var.aa(iIntValue, "finderprofile.startlive", "finderprofile.startlive.live", true);
        } else if (iIntValue == 3) {
            s2Var.aa(1, "live.personalcenter.startlive", "live.personalcenter.startlive.live", true);
            s2Var.aa(2, "finder.personalcenter.startlive", "finder.personalcenter.startlive.live", true);
            s2Var.aa(3, "finderprofile.startlive", "finderprofile.startlive.live", true);
            lk2 lk2Var = new lk2();
            lk2Var.f404139i = 3600;
            lk2Var.f404134d = 400000;
            lk2Var.C = -4758357817339078452L;
            lk2Var.f404135e = CdnLogic.PCDNAppID.kStoriesVideo;
            lk2Var.f404142o = true;
            lk2Var.f404148u = "test.group1";
            LinkedList linkedList = lk2Var.f404137g;
            kr2 kr2Var = new kr2();
            kr2Var.f403372d = 1;
            kr2Var.f403385t = 0;
            kr2Var.f403376h = 1;
            kr2Var.f403377i = "startlive.mode.audio";
            linkedList.add(kr2Var);
            LinkedList linkedList2 = lk2Var.f404137g;
            kr2 kr2Var2 = new kr2();
            kr2Var2.f403372d = 1;
            kr2Var2.f403376h = 1;
            kr2Var2.f403385t = 1;
            kr2Var2.f403377i = "startlive.mode.audio.ktv";
            linkedList2.add(kr2Var2);
            lk2Var.f404138h = String.valueOf(1501439274);
            pp2.z8.u0(((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke(), lk2Var, "appendRed", null, true, null, 20, null);
        }
        return oh5.f0.f319900a;
    }
}
