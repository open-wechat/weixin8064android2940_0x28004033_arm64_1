package xm2;

import android.animation.Animator;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import org.json.JSONException;
import wq4.al2;

/* loaded from: classes.dex */
public final class m2 extends z22.z {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFullSeekBarLayout f425053d;

    public m2(FinderFullSeekBarLayout finderFullSeekBarLayout) {
        this.f425053d = finderFullSeekBarLayout;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) throws JSONException {
        kotlin.jvm.internal.o.g(animation, "animation");
        FinderFullSeekBarLayout finderFullSeekBarLayout = this.f425053d;
        BaseFinderFeed baseFinderFeed = finderFullSeekBarLayout.S;
        if (baseFinderFeed != null) {
            Context context = finderFullSeekBarLayout.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
            fk2.p5 p5Var = fk2.p5.f230556a;
            al2 al2Var = al2VarJ3;
            p5Var.c(al2Var, "pause_by_icon", true, baseFinderFeed.getItemId(), (48 & 16) != 0 ? null : null, (48 & 32) != 0 ? "" : null);
            p5Var.c(al2Var, "private_like", true, baseFinderFeed.getItemId(), (48 & 16) != 0 ? null : null, (48 & 32) != 0 ? "" : null);
        }
    }
}
