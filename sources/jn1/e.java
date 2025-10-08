package jn1;

import com.tencent.mm.plugin.cast.ui.CastUIC;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes7.dex */
public final class e extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ CastUIC f281392d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(CastUIC castUIC) {
        super(1);
        this.f281392d = castUIC;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            int i16 = CastUIC.f90099n;
            CastUIC castUIC = this.f281392d;
            m2.j((String) castUIC.f90104i.getValue(), "on drawerView invisible, finish", null);
            castUIC.finish();
        }
        return f0.f319900a;
    }
}
