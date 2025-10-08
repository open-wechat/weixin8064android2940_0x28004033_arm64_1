package uh3;

import com.tencent.mm.plugin.recordvideo.activity.MMRecordUI;
import com.tencent.mm.sdk.platformtools.m2;
import ho4.j0;

/* loaded from: classes13.dex */
public final class a0 implements ho4.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMRecordUI f373000d;

    public a0(MMRecordUI mMRecordUI) {
        this.f373000d = mMRecordUI;
    }

    @Override // ho4.f
    public void k(boolean z16) {
        vh3.h hVar;
        StringBuilder sb6 = new StringBuilder("lose audio focus & gain result:");
        MMRecordUI mMRecordUI = this.f373000d;
        j0 j0Var = mMRecordUI.f146419n;
        sb6.append(j0Var != null ? Boolean.valueOf(((io4.e) j0Var).f271784c) : null);
        m2.j("MicroMsg.MMRecordUI", sb6.toString(), null);
        j0 j0Var2 = mMRecordUI.f146419n;
        boolean z17 = false;
        if (j0Var2 != null && ((io4.e) j0Var2).f271784c) {
            z17 = true;
        }
        if (z17 || (hVar = mMRecordUI.f146417i) == null) {
            return;
        }
        hVar.d();
    }

    @Override // ho4.f
    public void onResume() {
        m2.j("MicroMsg.MMRecordUI", "gain audio focus", null);
        vh3.h hVar = this.f373000d.f146417i;
        if (hVar != null) {
            hVar.b();
        }
    }

    @Override // ho4.f
    public void onStop() {
    }
}
