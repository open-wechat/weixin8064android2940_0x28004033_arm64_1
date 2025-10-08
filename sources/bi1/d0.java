package bi1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final d0 f16252d = new d0();

    public d0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        f0 f0Var = f0.f16256a;
        Boolean boolValueOf = Boolean.valueOf(((Number) ((oh5.n) f0.f16257b).getValue()).intValue() == 2);
        m2.j("MicroMsg.AudioPanelTaskBarConfig", "tingConfig inAudioPanelBlackList: " + boolValueOf.booleanValue(), null);
        return boolValueOf;
    }
}
