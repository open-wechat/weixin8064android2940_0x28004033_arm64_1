package xq0;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;

/* loaded from: classes6.dex */
public final class r8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426689d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r8(ShootComposingPluginLayout shootComposingPluginLayout) {
        super(0);
        this.f426689d = shootComposingPluginLayout;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f426689d.findViewById(R.id.q0y);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new j3((TextView) viewFindViewById);
    }
}
