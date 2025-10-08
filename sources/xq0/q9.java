package xq0;

import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import com.tencent.mm.mj_publisher.finder.shoot_composing.widget.ShootComposingCameraViewContainer;

/* loaded from: classes6.dex */
public final class q9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426664d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q9(ShootComposingPluginLayout shootComposingPluginLayout) {
        super(0);
        this.f426664d = shootComposingPluginLayout;
    }

    @Override // di5.a
    public Object invoke() {
        return (ShootComposingCameraViewContainer) this.f426664d.findViewById(R.id.o1i);
    }
}
