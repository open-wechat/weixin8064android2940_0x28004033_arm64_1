package xj2;

import android.content.Intent;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class e1 implements ek2.d0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k1 f424122a;

    public e1(k1 k1Var) {
        this.f424122a = k1Var;
    }

    @Override // ek2.d0
    public void a(boolean z16) {
        k1 k1Var = this.f424122a;
        dk2.j jVar = (dk2.j) k1Var.e(dk2.j.class);
        int i16 = jVar != null ? jVar.f212128q : 0;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayService", "onPlayBtnClick start to play:" + z16 + ",offset:" + i16, null);
        if (z16) {
            k1.c(k1Var, i16);
        }
    }

    @Override // ek2.d0
    public void b() {
        k1 k1Var = this.f424122a;
        ek2.b0 b0Var = k1Var.f424166e;
        if (b0Var == null || b0Var.getUIContext() == null) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("PARAM_LIVE_MINI_WINDOW_GENERATE_TYPE", 2);
        k1Var.r(intent);
    }

    @Override // ek2.d0
    public void c(xb5.o mode) throws JSONException {
        kotlin.jvm.internal.o.g(mode, "mode");
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayService", "FullScreenUI onCloseClick mode:" + mode + '!', null);
        if (mode != xb5.o.f422299h) {
            k1 k1Var = this.f424122a;
            dk2.j jVar = (dk2.j) k1Var.e(dk2.j.class);
            k1Var.l(4, jVar != null ? jVar.B3() : 0L, true);
        }
    }
}
