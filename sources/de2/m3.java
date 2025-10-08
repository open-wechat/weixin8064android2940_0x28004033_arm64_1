package de2;

import android.os.Bundle;
import com.tencent.mm.plugin.finder.assist.s8;
import com.tencent.mm.plugin.finder.assist.u8;
import com.tencent.mm.plugin.finder.assist.z8;
import com.tencent.soter.core.biometric.FaceManager;

/* loaded from: classes3.dex */
public final class m3 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k4 f210473a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f210474b;

    public m3(k4 k4Var, int i16) {
        this.f210473a = k4Var;
        this.f210474b = i16;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_FINDER_LIVE_LIVE_FINISH_MANUAL", true);
        k4 k4Var = this.f210473a;
        td2.a aVar = k4Var.f389172c;
        if (aVar != null) {
            aVar.statusChange(aj0.b.H, bundle);
        }
        u8 u8Var = u8.f97112a;
        s8.f97066b = 0;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.z(u8.f97115d, 1121L);
        z8.f97262a.b(k4Var.f389186a, FaceManager.FACE_ACQUIRED_MULTI_FACE, this.f210474b, "anchorErrorClose", "0-vBitrate:" + sh0.w.f356156c);
    }
}
