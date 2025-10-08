package xq0;

import android.content.Context;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;

/* loaded from: classes6.dex */
public final class n8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f426584d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426585e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n8(Context context, ShootComposingPluginLayout shootComposingPluginLayout) {
        super(0);
        this.f426584d = context;
        this.f426585e = shootComposingPluginLayout;
    }

    @Override // di5.a
    public Object invoke() {
        ki3.x3 x3Var = new ki3.x3(this.f426584d);
        x3Var.f290317g = this.f426585e;
        return x3Var;
    }
}
