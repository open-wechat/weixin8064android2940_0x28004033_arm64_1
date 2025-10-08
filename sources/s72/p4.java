package s72;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderLivePlayView;

/* loaded from: classes2.dex */
public final class p4 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q4 f353217d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p4(q4 q4Var) {
        super(3);
        this.f353217d = q4Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        ViewGroup viewGroup;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        FinderLivePlayView playerView = (FinderLivePlayView) obj3;
        kotlin.jvm.internal.o.g(playerView, "playerView");
        c75.s0 s0Var = this.f353217d.f369882d.f369890i;
        if (s0Var != null && (viewGroup = (ViewGroup) s0Var.n(R.id.f41179ey0)) != null) {
            playerView.i(viewGroup, iIntValue, iIntValue2);
        }
        return oh5.f0.f319900a;
    }
}
