package xq0;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;

/* loaded from: classes.dex */
public final class d7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426302d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7(ShootComposingPluginLayout shootComposingPluginLayout) {
        super(0);
        this.f426302d = shootComposingPluginLayout;
    }

    @Override // di5.a
    public Object invoke() {
        ShootComposingPluginLayout shootComposingPluginLayout = this.f426302d;
        Context context = shootComposingPluginLayout.getContext();
        int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
        com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
        b4Var.f198353c = js4.m.a(shootComposingPluginLayout.getContext()).getText(R.string.m58);
        b4Var.c();
        return oh5.f0.f319900a;
    }
}
