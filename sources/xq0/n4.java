package xq0;

import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;

/* loaded from: classes6.dex */
public final class n4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426577d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n4(ShootComposingPluginLayout shootComposingPluginLayout) {
        super(0);
        this.f426577d = shootComposingPluginLayout;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f426577d.getBottomMenuBarContainer().findViewById(R.id.pu7);
    }
}
