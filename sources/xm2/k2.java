package xm2;

import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class k2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFullSeekBarLayout f425016d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(FinderFullSeekBarLayout finderFullSeekBarLayout) {
        super(0);
        this.f425016d = finderFullSeekBarLayout;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        y0[] y0VarArr = y0.f425279d;
        FinderFullSeekBarLayout finderFullSeekBarLayout = this.f425016d;
        finderFullSeekBarLayout.v("onRewindViewDismissCallback");
        finderFullSeekBarLayout.setPendingExitMode(false);
        return oh5.f0.f319900a;
    }
}
