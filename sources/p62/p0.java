package p62;

import android.content.res.Resources;

/* loaded from: classes3.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f325030d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(p1 p1Var) {
        super(1);
        this.f325030d = p1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        int iIntValue = ((Number) obj).intValue();
        com.tencent.mm.sdk.platformtools.m2.e("FinderLiveAnchorMusicPresenter", "showMusic loadMoreData incrementNum:" + iIntValue + '!', null);
        p1 p1Var = this.f325030d;
        if (iIntValue <= 0) {
            k0 k0Var = p1Var.f325035h;
            if (k0Var != null) {
                ((q1) k0Var).a(false);
            }
        } else {
            k0 k0Var2 = p1Var.f325035h;
            if (k0Var2 != null) {
                ((q1) k0Var2).e(((zd2.v0) p1Var.f325032e.a(zd2.v0.class)).N3().f334755f);
            }
            od2.l lVar = p1Var.f325036i;
            if (lVar != null) {
                lVar.v(true);
            }
        }
        return oh5.f0.f319900a;
    }
}
