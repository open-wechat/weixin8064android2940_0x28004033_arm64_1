package rt2;

import com.tencent.mm.repairer.config.albumpicker.RepairerConfigAlbumScrollbarAutoFadeCountdown;

/* loaded from: classes10.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ h0 f349522d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(h0 h0Var) {
        super(0);
        this.f349522d = h0Var;
    }

    @Override // di5.a
    public Object invoke() {
        Long lH = wk5.h0.h(v55.c1.f378898a.k(new RepairerConfigAlbumScrollbarAutoFadeCountdown()));
        long jLongValue = lH != null ? lH.longValue() : 3000L;
        String str = this.f349522d.f349442f;
        return Long.valueOf(jLongValue);
    }
}
