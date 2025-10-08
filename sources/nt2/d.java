package nt2;

import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.gallery.BaseMediaTabActivity;
import oh5.f0;

/* loaded from: classes9.dex */
public final class d extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ f f314616d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(f fVar) {
        super(1);
        this.f314616d = fVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View viewL6;
        BaseMediaTabActivity baseMediaTabActivity = (BaseMediaTabActivity) obj;
        m2.j("MicroMsg.MPFooterUIC", "getTabActivity:" + baseMediaTabActivity, null);
        f controller = this.f314616d;
        if (baseMediaTabActivity != null) {
            kotlin.jvm.internal.o.g(controller, "controller");
            baseMediaTabActivity.f195530e = controller;
        }
        if (baseMediaTabActivity != null && (viewL6 = baseMediaTabActivity.L6()) != null) {
            ((FrameLayout) ((oh5.n) controller.f314620h).getValue()).addView(viewL6);
        }
        return f0.f319900a;
    }
}
