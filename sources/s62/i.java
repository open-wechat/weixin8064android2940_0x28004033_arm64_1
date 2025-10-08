package s62;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import md2.k4;
import org.json.JSONException;
import qb2.nc;
import wq4.iz3;
import wq4.je1;
import wq4.xa1;
import xj2.k1;

/* loaded from: classes3.dex */
public final class i extends r62.s {

    /* renamed from: c, reason: collision with root package name */
    public final String f352201c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f352201c = "LiveAudioBgInfoInterceptor";
    }

    @Override // r62.s
    public void d(LinkedList msgList) throws JSONException {
        kotlin.jvm.internal.o.g(msgList, "msgList");
        xa1 xa1Var = (xa1) ph5.n0.X(msgList);
        je1 je1Var = new je1();
        oh5.f0 f0Var = null;
        if (xa1Var != null) {
            if (!(xa1Var.getByteString(4) != null)) {
                xa1Var = null;
            }
            if (xa1Var != null) {
                com.tencent.mm.protobuf.g byteString = xa1Var.getByteString(4);
                je1Var.parseFrom(byteString != null ? byteString.g() : null);
            }
        }
        iz3 iz3Var = (iz3) je1Var.getCustom(0);
        tb2.e eVar = this.f342852a;
        boolean z16 = ((zd2.v0) eVar.a(zd2.v0.class)).Y3();
        boolean zA1 = k4.f304092a.A1();
        StringBuilder sb6 = new StringBuilder("receive audio bg info = ");
        sb6.append(iz3Var != null ? ah0.b0.g(iz3Var) : null);
        sb6.append(", isAudioModeNow = ");
        sb6.append(z16);
        sb6.append(", isAnchor = ");
        sb6.append(zA1);
        m2.j(this.f352201c, sb6.toString(), null);
        ((zd2.v0) eVar.a(zd2.v0.class)).f444197p1 = iz3Var;
        ((zd2.v0) eVar.a(zd2.v0.class)).A4 = null;
        if (zA1 || !z16) {
            return;
        }
        nc.f334681a.P();
        ek2.t tVar = k1.f424159r.a().f424167f;
        if (tVar != null) {
            tVar.n();
        }
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
        if (k0Var != null) {
            aj0.b bVar = aj0.b.T3;
            Bundle bundle = new Bundle();
            bundle.putBoolean("PARAM_FINDER_LIVE_AUDIO_MODE", true);
            k0Var.statusChange(bVar, bundle);
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            ((zd2.v0) eVar.a(zd2.v0.class)).f444209r1.postValue(iz3Var);
        }
    }

    @Override // r62.s
    public int[] g() {
        return new int[]{20071};
    }
}
