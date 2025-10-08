package xq0;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;

/* loaded from: classes.dex */
public final class r6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426684d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r6(ShootComposingPluginLayout shootComposingPluginLayout) {
        super(0);
        this.f426684d = shootComposingPluginLayout;
    }

    @Override // di5.a
    public Object invoke() {
        ShootComposingPluginLayout shootComposingPluginLayout = this.f426684d;
        View viewFindViewById = shootComposingPluginLayout.findViewById(R.id.qhg);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = shootComposingPluginLayout.findViewById(R.id.f42352qm0);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        View viewFindViewById3 = shootComposingPluginLayout.findViewById(R.id.f42353qm1);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        return new w1(viewFindViewById, viewFindViewById2, viewFindViewById3, shootComposingPluginLayout);
    }
}
