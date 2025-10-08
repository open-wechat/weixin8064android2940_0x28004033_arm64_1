package xq0;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes6.dex */
public final class q6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426661d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q6(ShootComposingPluginLayout shootComposingPluginLayout) {
        super(0);
        this.f426661d = shootComposingPluginLayout;
    }

    @Override // di5.a
    public Object invoke() {
        ShootComposingPluginLayout shootComposingPluginLayout = this.f426661d;
        View viewFindViewById = shootComposingPluginLayout.findViewById(R.id.pug);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = shootComposingPluginLayout.findViewById(R.id.r_t);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        return new r1(viewFindViewById, (WeImageView) viewFindViewById2, shootComposingPluginLayout);
    }
}
