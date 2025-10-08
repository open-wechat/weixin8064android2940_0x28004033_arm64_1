package xq0;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;

/* loaded from: classes6.dex */
public final class m5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426547d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m5(ShootComposingPluginLayout shootComposingPluginLayout) {
        super(0);
        this.f426547d = shootComposingPluginLayout;
    }

    @Override // di5.a
    public Object invoke() {
        ShootComposingPluginLayout shootComposingPluginLayout = this.f426547d;
        View viewFindViewById = shootComposingPluginLayout.findViewById(R.id.sum);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new l(viewFindViewById, shootComposingPluginLayout.f65472v);
    }
}
