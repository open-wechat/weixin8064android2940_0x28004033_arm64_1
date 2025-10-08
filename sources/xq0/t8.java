package xq0;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;

/* loaded from: classes6.dex */
public final class t8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426744d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t8(ShootComposingPluginLayout shootComposingPluginLayout) {
        super(0);
        this.f426744d = shootComposingPluginLayout;
    }

    @Override // di5.a
    public Object invoke() {
        return (ConstraintLayout) this.f426744d.findViewById(R.id.root_view);
    }
}
