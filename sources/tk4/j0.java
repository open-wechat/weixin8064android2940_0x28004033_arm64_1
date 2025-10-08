package tk4;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.st2;

/* loaded from: classes13.dex */
public final class j0 implements com.tencent.mm.plugin.webview.model.l0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z0 f365252a;

    public j0(z0 z0Var) {
        this.f365252a = z0Var;
    }

    @Override // com.tencent.mm.plugin.webview.model.l0
    public void a(int i16, Bundle bundle) {
        byte[] byteArray;
        if (i16 == 2) {
            z0 z0Var = this.f365252a;
            if (bundle != null) {
                try {
                    byteArray = bundle.getByteArray("videoInfoForMp");
                } catch (Exception e16) {
                    m2.n(z0Var.x(), e16, "onExitFinderFullscreen exception", new Object[0]);
                    return;
                }
            } else {
                byteArray = null;
            }
            if (byteArray != null) {
                st2 st2Var = new st2();
                st2Var.parseFrom(byteArray);
                float f16 = bundle.getFloat("playbackTime", 0.0f);
                boolean z16 = true;
                m2.j(z0Var.x(), "onExitFinderFullscreen mLocalFeedId: " + z0Var.B + ", feedKey: %s, playBackTime: %s, cacheSize: %s, totalSize: %s, playBackTime: %sisMoovReady: %s, state: %s", st2Var.getString(20), Integer.valueOf(st2Var.getInteger(16)), Long.valueOf(st2Var.getLong(11)), Long.valueOf(st2Var.getLong(12)), Boolean.valueOf(st2Var.getBoolean(21)), Integer.valueOf(st2Var.getInteger(14)), Float.valueOf(f16));
                String str = z0Var.B;
                if (str != null && str.length() != 0) {
                    z16 = false;
                }
                if (z16 || !wk5.i0.o(z0Var.B, st2Var.getString(20), false, 2, null)) {
                    return;
                }
                z0Var.getClass();
                m71.e eVar = z0Var.f365315n;
                com.tencent.mm.plugin.appbrand.video.player.thumb.u uVar = eVar instanceof com.tencent.mm.plugin.appbrand.video.player.thumb.u ? (com.tencent.mm.plugin.appbrand.video.player.thumb.u) eVar : null;
                if (uVar != null) {
                    uVar.C(st2Var);
                }
            }
        }
    }
}
