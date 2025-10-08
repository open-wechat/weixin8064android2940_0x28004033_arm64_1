package gm0;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes13.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ d0 f254309d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(d0 d0Var) {
        super(0);
        this.f254309d = d0Var;
    }

    @Override // di5.a
    public Object invoke() {
        d0 d0Var = this.f254309d;
        d0Var.getClass();
        m2.j("MicroMsg.MediaCodecAACCodec", "startCodec BackgroundDecoder", null);
        ((z) d0Var.f254332r).run();
        return f0.f319900a;
    }
}
