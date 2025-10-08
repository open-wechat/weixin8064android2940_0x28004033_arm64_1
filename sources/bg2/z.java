package bg2;

import android.content.res.Resources;
import androidx.fragment.app.Fragment;
import com.tencent.mm.plugin.finder.nearby.live.square.NearbyLiveSquareUIC;
import wq4.i52;

/* loaded from: classes2.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f15669d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i52 f15670e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(v0 v0Var, i52 i52Var) {
        super(0);
        this.f15669d = v0Var;
        this.f15670e = i52Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        Fragment fragment = this.f15669d.f15647m;
        kotlin.jvm.internal.o.d(fragment);
        Fragment parentFragment = fragment.getParentFragment();
        kotlin.jvm.internal.o.d(parentFragment);
        ((NearbyLiveSquareUIC) d05.z.f207384a.b(parentFragment).a(NearbyLiveSquareUIC.class)).F3(this.f15670e.getInteger(0));
        return oh5.f0.f319900a;
    }
}
