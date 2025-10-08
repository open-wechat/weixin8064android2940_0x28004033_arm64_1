package com.tencent.mm.ui.chatting.gallery;

import com.tencent.mm.pluginsdk.ui.tools.RedesignVideoPlayerSeekBarWithAnimation;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class n9 implements com.tencent.mm.pluginsdk.ui.tools.r6 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w9 f189199d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RedesignVideoPlayerSeekBarWithAnimation f189200e;

    public n9(w9 w9Var, RedesignVideoPlayerSeekBarWithAnimation redesignVideoPlayerSeekBarWithAnimation) {
        this.f189199d = w9Var;
        this.f189200e = redesignVideoPlayerSeekBarWithAnimation;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r6
    public void a(float f16) throws Throwable {
        d74.d dVar;
        ArrayList arrayList;
        ArrayList arrayList2;
        HashMap map;
        HashMap map2;
        HashMap map3;
        HashMap map4;
        w9 w9Var = this.f189199d;
        n0 n0Var = w9Var.f188867d;
        ga gaVarV = n0Var != null ? n0Var.v() : null;
        if (gaVarV == null || (dVar = (d74.d) gaVarV.f188966p) == null) {
            return;
        }
        float f17 = dVar.getF();
        wy4.p pVar = w9Var.f189110e;
        if (pVar == null || (map4 = pVar.f418206k) == null || (arrayList = (ArrayList) map4.get(Float.valueOf(f17))) == null) {
            arrayList = new ArrayList();
        }
        wy4.p pVar2 = w9Var.f189110e;
        if (pVar2 == null || (map3 = pVar2.f418207l) == null || (arrayList2 = (ArrayList) map3.get(Float.valueOf(f17))) == null) {
            arrayList2 = new ArrayList();
        }
        long currentPosition = dVar.getCurrentPosition() - w9Var.f189503z;
        w9Var.A += currentPosition;
        arrayList.add(Long.valueOf(currentPosition));
        wy4.p pVar3 = w9Var.f189110e;
        if (pVar3 != null && (map2 = pVar3.f418206k) != null) {
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j16 = jCurrentTimeMillis - w9Var.f189501x;
        w9Var.f189501x = jCurrentTimeMillis;
        arrayList2.add(Long.valueOf(j16));
        wy4.p pVar4 = w9Var.f189110e;
        if (pVar4 != null && (map = pVar4.f418207l) != null) {
        }
        w9Var.f189503z = dVar.getCurrentPosition();
        dVar.setVideoSpeedRatio(f16);
        float f18 = dVar.getF();
        RedesignVideoPlayerSeekBarWithAnimation redesignVideoPlayerSeekBarWithAnimation = this.f189200e;
        redesignVideoPlayerSeekBarWithAnimation.setSpeedRatio(f18);
        w9Var.f188867d.f189142g.e9(false);
        if (!w9Var.f188867d.f189142g.p8()) {
            w9Var.z(w9Var.f188867d.w(), w9Var.f188867d.f189142g.A7());
        }
        float f19 = 1.0f;
        if (f18 == 1.0f) {
            f19 = 1.5f;
        } else {
            if (f18 == 1.5f) {
                f19 = 2.0f;
            }
        }
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Xd(redesignVideoPlayerSeekBarWithAnimation.getSpeedRatioTextView(), ph5.c1.j(new oh5.l("before_speed_select", Float.valueOf(f18)), new oh5.l("speed_select", Float.valueOf(f19))));
    }
}
