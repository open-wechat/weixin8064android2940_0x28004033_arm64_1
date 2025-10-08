package f12;

import com.tencent.mm.plugin.finder.extension.reddot.ra;
import dz0.w6;
import pp2.f5;
import wq4.lk2;

/* loaded from: classes.dex */
public final class c1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.extension.reddot.a f225471d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(com.tencent.mm.plugin.finder.extension.reddot.a aVar) {
        super(0);
        this.f225471d = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        String str;
        boolean z16;
        lk2 lk2Var;
        xc2.e eVar = xc2.e.f422337a;
        com.tencent.mm.plugin.finder.extension.reddot.a result = this.f225471d;
        kotlin.jvm.internal.o.g(result, "result");
        StringBuilder sb6 = new StringBuilder("notify path ");
        sb6.append(result.f99561e);
        sb6.append(", ctrInfo: ");
        ra raVar = result.f99559c;
        sb6.append(raVar);
        sb6.append(" show = ");
        sb6.append(result.f99557a);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveRedDotNotifier", sb6.toString(), null);
        eVar.g(result.f99561e).setValue(result);
        String str2 = result.f99561e;
        if (kotlin.jvm.internal.o.b(str2, "startlive.mode.audio") ? true : kotlin.jvm.internal.o.b(str2, "startlive.mode.audio.ktv")) {
            String str3 = result.f99561e;
            if (raVar == null || (lk2Var = raVar.field_ctrInfo) == null || (str = lk2Var.f404148u) == null) {
                str = "";
            }
            if (raVar != null) {
                z16 = true;
                for (String str4 : raVar.Q0()) {
                    boolean zH = xc2.e.f422337a.h(str4 == null ? "" : str4);
                    com.tencent.mm.sdk.platformtools.m2.j("FinderLiveRedDotNotifier", "checkClearCtrlInfoByGroupId groupId: " + str + " disposePath: " + str3 + " path: " + str4 + " hasReddot: " + zH, null);
                    if (zH) {
                        z16 = false;
                    }
                }
            } else {
                z16 = true;
            }
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveRedDotNotifier", "checkClearCtrlInfoByGroupId groupId: " + str + " isNeedClearGroup: " + z16, null);
            if (z16) {
                if (!(str.length() == 0)) {
                    ((w6) ((f5) bv4.n0.c(f5.class))).ke().f(str);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
