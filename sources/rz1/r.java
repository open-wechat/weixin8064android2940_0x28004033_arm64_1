package rz1;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class r implements b0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f351106a;

    public r(s sVar) {
        this.f351106a = sVar;
    }

    public void a() {
        m2.j("MicroMsg.FaceCheckActionMgr", "on record error", null);
        t tVar = this.f351106a.f351110g.f351122r;
        if (tVar != null) {
            ((sz1.j) tVar).a(2, -1, "", "", 1);
            g0.INSTANCE.idkeyStat(917L, 47L, 1L, false);
        }
    }
}
