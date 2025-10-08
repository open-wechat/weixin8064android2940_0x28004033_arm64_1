package sh0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.xeffect.WeEffectRender;
import oh5.f0;
import wm4.h1;

/* loaded from: classes13.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f356103d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f356104e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(t tVar, boolean z16) {
        super(0);
        this.f356103d = tVar;
        this.f356104e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        h1 h1Var = (h1) this.f356103d.f356118c;
        boolean z16 = this.f356104e;
        h1Var.f393775j = z16;
        m2.j("MicroMsg.MakeUpSuitEffect", "setEnableSkinSeg enable=" + z16, null);
        long j16 = h1Var.f393766c;
        if (j16 != 0) {
            WeEffectRender.nEnableSkinSeg(j16, z16);
        }
        return f0.f319900a;
    }
}
