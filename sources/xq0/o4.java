package xq0;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;

/* loaded from: classes6.dex */
public final class o4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426603d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o4(ShootComposingPluginLayout shootComposingPluginLayout) {
        super(0);
        this.f426603d = shootComposingPluginLayout;
    }

    @Override // di5.a
    public Object invoke() {
        return (ViewGroup) this.f426603d.findViewById(R.id.qh8);
    }
}
