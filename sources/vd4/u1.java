package vd4;

import android.graphics.SurfaceTexture;
import com.tencent.mm.plugin.voip.model.v2protocal;

/* loaded from: classes13.dex */
public final class u1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final u1 f381134d = new u1();

    public u1() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SurfaceTexture surfaceTexture;
        o renderer = (o) obj;
        kotlin.jvm.internal.o.g(renderer, "renderer");
        if (v2protocal.f166779p2 == null && (surfaceTexture = renderer.f381075p) != null) {
            v2protocal.f166781r2 = surfaceTexture;
            v2protocal.f166780q2 = renderer.f381072m;
            v2protocal.f166779p2 = renderer.f381076q;
        }
        return oh5.f0.f319900a;
    }
}
