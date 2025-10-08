package xq0;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;

/* loaded from: classes6.dex */
public final class n6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426580d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n6(ShootComposingPluginLayout shootComposingPluginLayout) {
        super(0);
        this.f426580d = shootComposingPluginLayout;
    }

    @Override // di5.a
    public Object invoke() {
        ShootComposingPluginLayout shootComposingPluginLayout = this.f426580d;
        View viewFindViewById = shootComposingPluginLayout.findViewById(R.id.f40195hr1);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = shootComposingPluginLayout.findViewById(R.id.f41857qu1);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        return new o1(viewFindViewById, (ImageView) viewFindViewById2, shootComposingPluginLayout);
    }
}
