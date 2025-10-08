package k72;

import android.content.res.Resources;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.finder.live.widget.v6;
import com.tencent.mm.sdk.platformtools.m2;
import od2.o1;
import zd2.e6;
import zd2.v0;

/* loaded from: classes3.dex */
public final class e extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f286759d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar) {
        super(1);
        this.f286759d = fVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        int iIntValue = ((Number) obj).intValue();
        m2.e("FinderLiveAnchorMusicSingSongController", "showMusic loadMoreData incrementNum:" + iIntValue + '!', null);
        f fVar = this.f286759d;
        if (iIntValue <= 0) {
            v6 v6Var = fVar.f286764p;
            if (v6Var != null) {
                v6Var.R(true);
            }
        } else {
            if (((v0) fVar.business(v0.class)).W4()) {
                v6 v6Var2 = fVar.f286764p;
                if (v6Var2 != null && (frameLayout = v6Var2.f113396p0) != null) {
                    frameLayout.setVisibility(0);
                }
            } else {
                v6 v6Var3 = fVar.f286764p;
                if (v6Var3 != null && (frameLayout2 = v6Var3.f113396p0) != null) {
                    frameLayout2.setVisibility(8);
                }
            }
            v6 v6Var4 = fVar.f286764p;
            if (v6Var4 != null) {
                v6Var4.S(((e6) fVar.business(e6.class)).f443751f.f334879b);
            }
            o1 o1Var = fVar.f286761m;
            if (o1Var != null) {
                o1Var.A(true);
            }
        }
        return oh5.f0.f319900a;
    }
}
