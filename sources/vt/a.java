package vt;

import com.tencent.mm.sdk.platformtools.m2;
import f74.k8;
import f74.u7;
import vj.i9;

/* loaded from: classes9.dex */
public final class a implements l44.g0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f385913d;

    public a(b bVar) {
        this.f385913d = bVar;
    }

    @Override // l44.g0
    public final void onDataChanged() {
        boolean zIsTeenMode = ((m44.f) ((jp1.q) bv4.n0.c(jp1.q.class))).isTeenMode();
        b bVar = this.f385913d;
        if (zIsTeenMode != bVar.f385919g) {
            m2.j("MicroMsg.AudioPanelFeatureService", "onTeenModeChanged new: " + zIsTeenMode + ", old: " + bVar.f385919g, null);
            bVar.f385919g = zIsTeenMode;
            if (((bi1.a0) bVar.fa()).B1()) {
                wt.a0.r0(bVar.fa(), 0, null, 3, null);
            }
            ((u7) ((k8) ((i9) bv4.n0.c(i9.class))).Ka()).u(null);
        }
    }
}
