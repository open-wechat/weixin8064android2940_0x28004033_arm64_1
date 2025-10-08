package u52;

import oh5.f0;
import ph5.c1;

/* loaded from: classes9.dex */
public final class x extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ c0 f370146d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(c0 c0Var) {
        super(1);
        this.f370146d = c0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        this.f370146d.c("audioModeChange", c1.k(new oh5.l("isAudioMode", Boolean.valueOf(((Boolean) obj).booleanValue()))));
        return f0.f319900a;
    }
}
