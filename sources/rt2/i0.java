package rt2;

import com.tencent.mm.repairer.config.albumpicker.RepairerConfigAlbumRecyclerPoolCacheSize;

/* loaded from: classes10.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ m0 f349465d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(m0 m0Var) {
        super(0);
        this.f349465d = m0Var;
    }

    @Override // di5.a
    public Object invoke() {
        Integer numG = wk5.h0.g(v55.c1.f378898a.k(new RepairerConfigAlbumRecyclerPoolCacheSize()));
        int iIntValue = numG != null ? numG.intValue() : 100;
        String str = this.f349465d.f349482f;
        return Integer.valueOf(iIntValue);
    }
}
