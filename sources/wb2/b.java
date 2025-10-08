package wb2;

import com.tencent.mm.plugin.finder.live.view.kc;
import kotlin.jvm.internal.o;
import wq4.a62;
import y62.kt;

/* loaded from: classes3.dex */
public final class b extends g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(a plugin, a62 guideData) {
        super(plugin, guideData);
        o.g(plugin, "plugin");
        o.g(guideData, "guideData");
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    @Override // wb2.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a() {
        /*
            Method dump skipped, instructions count: 271
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wb2.b.a():boolean");
    }

    @Override // wb2.g
    public String e() {
        return "FollowGuide";
    }

    @Override // wb2.g
    public void i() {
        kc kcVar = ((kt) this.f390319a).f431135a.f208501e;
        aj0.c liveStatus = kcVar != null ? kcVar.getLiveStatus() : null;
        if (liveStatus != null) {
            liveStatus.statusChange(aj0.b.f3791o4, null);
        }
    }
}
