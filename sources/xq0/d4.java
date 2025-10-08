package xq0;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;

/* loaded from: classes6.dex */
public final class d4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f426295d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426296e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d4(Context context, ShootComposingPluginLayout shootComposingPluginLayout) {
        super(0);
        this.f426295d = context;
        this.f426296e = shootComposingPluginLayout;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.ui.widget.dialog.f0 f0Var = new com.tencent.mm.ui.widget.dialog.f0(this.f426295d);
        f0Var.d(R.string.m56);
        f0Var.f(R.string.f48903m55);
        f0Var.f198396b.E = new c4(this.f426296e);
        f0Var.e(R.string.m57);
        return f0Var.a();
    }
}
