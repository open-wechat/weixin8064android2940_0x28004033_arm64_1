package ht;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ k0 f264732d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(k0 k0Var) {
        super(0);
        this.f264732d = k0Var;
    }

    @Override // di5.a
    public Object invoke() {
        Boolean boolValueOf = Boolean.valueOf(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_biz_mp_audio_player_enable_new, 0) == 1);
        boolean zBooleanValue = boolValueOf.booleanValue();
        m2.j(this.f264732d.f264735d, "openFlutter " + zBooleanValue, null);
        return boolValueOf;
    }
}
