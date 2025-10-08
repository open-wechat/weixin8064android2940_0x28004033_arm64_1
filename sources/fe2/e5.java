package fe2;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.kb;

/* loaded from: classes.dex */
public final class e5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ td2.c f228078d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e5(td2.c cVar) {
        super(0);
        this.f228078d = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        td2.c cVar = this.f228078d;
        View viewFindViewById = cVar.findViewById(R.id.fpb);
        kotlin.jvm.internal.o.e(viewFindViewById, "null cannot be cast to non-null type android.widget.RelativeLayout");
        RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(12);
        layoutParams.leftMargin = relativeLayout.getContext().getResources().getDimensionPixelOffset(R.dimen.f36506cn);
        layoutParams.rightMargin = relativeLayout.getContext().getResources().getDimensionPixelOffset(R.dimen.f36506cn);
        FrameLayout frameLayout = new FrameLayout(relativeLayout.getContext());
        frameLayout.setId(R.id.eqw);
        relativeLayout.addView(frameLayout, layoutParams);
        frameLayout.setPadding(0, 0, 0, kb.f107153s);
        return new kb(frameLayout, cVar);
    }
}
