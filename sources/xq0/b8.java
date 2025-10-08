package xq0;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;

/* loaded from: classes.dex */
public final class b8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426253d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b8(ShootComposingPluginLayout shootComposingPluginLayout) {
        super(0);
        this.f426253d = shootComposingPluginLayout;
    }

    @Override // di5.a
    public Object invoke() {
        ShootComposingPluginLayout shootComposingPluginLayout = this.f426253d;
        View viewFindViewById = shootComposingPluginLayout.findViewById(R.id.puh);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = shootComposingPluginLayout.findViewById(R.id.pze);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        View viewFindViewById3 = shootComposingPluginLayout.findViewById(R.id.pzf);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        return new v2(viewFindViewById, viewFindViewById2, viewFindViewById3, shootComposingPluginLayout);
    }
}
