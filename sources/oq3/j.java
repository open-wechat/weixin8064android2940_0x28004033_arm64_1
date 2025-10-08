package oq3;

import android.util.Base64;
import bv4.n0;
import com.tencent.mm.pluginsdk.ui.tools.r3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public class j implements r3 {

    /* renamed from: d */
    public final /* synthetic */ n f321427d;

    public j(n nVar) {
        this.f321427d = nVar;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void R4(int i16, int i17) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onCompletion() {
        n nVar = this.f321427d;
        nVar.f321432e.post(new i(this));
        nVar.f321431d.setLoop(true);
        if (nVar.f321431d.start()) {
            nVar.f321438n.c(nVar);
        } else {
            nVar.d();
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onError(int i16, int i17) {
        m2.e("MicroMsg.VideoPopupHelper", "on play video error, what %d extra %d", Integer.valueOf(i16), Integer.valueOf(i17));
        n nVar = this.f321427d;
        nVar.f321431d.stop();
        StringBuilder sb6 = new StringBuilder();
        ((n90.e) ((com.tencent.mm.feature.sight.api.o) n0.c(com.tencent.mm.feature.sight.api.o.class))).getClass();
        sb6.append(com.tencent.mm.plugin.sight.base.e.b());
        sb6.append("[SightPopupHelper] on play video error, what ");
        sb6.append(i16);
        sb6.append(" extra ");
        sb6.append(i17);
        sb6.append(", path=");
        String str = nVar.f321434g;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        sb6.append(str);
        vs4.c.b(Base64.encodeToString(sb6.toString().getBytes(), 2), "FullScreenPlaySight");
        x3.h(new h(this, null, nVar.f321434g));
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onPrepared() {
        eo.k.b();
        n nVar = this.f321427d;
        if (nVar.f321431d.start()) {
            nVar.f321438n.c(nVar);
        } else {
            nVar.d();
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public int p(int i16, int i17) {
        return 0;
    }
}
