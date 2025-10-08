package k83;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitalk.ui.MultiTalkMainUI;
import com.tencent.mm.ui.oj;

/* loaded from: classes10.dex */
public final class d2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ g3 f287345d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(g3 g3Var) {
        super(0);
        this.f287345d = g3Var;
    }

    @Override // di5.a
    public Object invoke() {
        g3 g3Var = this.f287345d;
        FrameLayout frameLayout = (FrameLayout) g3Var.f287392a.findViewById(R.id.jwt);
        MultiTalkMainUI multiTalkMainUI = g3Var.f287392a;
        multiTalkMainUI.getLayoutInflater().inflate(R.layout.c3f, (ViewGroup) frameLayout, true);
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        layoutParams2.topMargin += oj.p(multiTalkMainUI) + is4.a.b(multiTalkMainUI, 12);
        frameLayout.setLayoutParams(layoutParams2);
        return frameLayout;
    }
}
