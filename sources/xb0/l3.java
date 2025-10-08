package xb0;

import com.tencent.mm.autogen.events.WebSearchHalfScreenEnterFullScreenEvent;
import dz0.w6;
import pp2.f5;

/* loaded from: classes3.dex */
public final class l3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ yb0.n3 f422092d;

    /* renamed from: e */
    public final /* synthetic */ kotlin.jvm.internal.c0 f422093e;

    /* renamed from: f */
    public final /* synthetic */ int f422094f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l3(yb0.n3 n3Var, kotlin.jvm.internal.c0 c0Var, int i16) {
        super(0);
        this.f422092d = n3Var;
        this.f422093e = c0Var;
        this.f422094f = i16;
    }

    @Override // di5.a
    public Object invoke() {
        ((w6) ((f5) bv4.n0.c(f5.class))).zf(false, this.f422092d.f433552a.hashCode(), false);
        WebSearchHalfScreenEnterFullScreenEvent webSearchHalfScreenEnterFullScreenEvent = new WebSearchHalfScreenEnterFullScreenEvent();
        webSearchHalfScreenEnterFullScreenEvent.f52327g.f213569a = this.f422094f;
        webSearchHalfScreenEnterFullScreenEvent.e();
        this.f422093e.f292771d = true;
        return oh5.f0.f319900a;
    }
}
