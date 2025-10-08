package k15;

import com.tencent.mm.ui.halfscreen.custom.CircleToSearchHalfScreen;
import com.tencent.mm.ui.vas.VASActivity;
import dl.bu;

/* loaded from: classes9.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ bu f285713d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CircleToSearchHalfScreen f285714e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(bu buVar, CircleToSearchHalfScreen circleToSearchHalfScreen) {
        super(0);
        this.f285713d = buVar;
        this.f285714e = circleToSearchHalfScreen;
    }

    @Override // di5.a
    public Object invoke() {
        VASActivity vASActivity;
        if (this.f285713d.f212442b < 0.05d && (vASActivity = this.f285714e.D) != null) {
            vASActivity.finish();
        }
        return oh5.f0.f319900a;
    }
}
