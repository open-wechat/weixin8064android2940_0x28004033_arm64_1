package xq0;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes6.dex */
public final class u4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426755d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u4(ShootComposingPluginLayout shootComposingPluginLayout) {
        super(0);
        this.f426755d = shootComposingPluginLayout;
    }

    @Override // di5.a
    public Object invoke() {
        ShootComposingPluginLayout shootComposingPluginLayout = this.f426755d;
        View viewFindViewById = shootComposingPluginLayout.findViewById(R.id.bzo);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new c((WeImageView) viewFindViewById, shootComposingPluginLayout);
    }
}
