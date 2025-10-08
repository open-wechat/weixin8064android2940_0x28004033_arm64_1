package lz1;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class j implements d4 {

    /* renamed from: d */
    public final /* synthetic */ l f301492d;

    public j(l lVar) {
        this.f301492d = lVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        if (!this.f301492d.f301500g) {
            m2.s("MicroMsg.NormalFaceMotion", "hy: already stopped", null);
            return false;
        }
        if (this.f301492d.j() == null) {
            return true;
        }
        this.f301492d.j().startAnimation(this.f301492d.f301501h);
        return true;
    }
}
