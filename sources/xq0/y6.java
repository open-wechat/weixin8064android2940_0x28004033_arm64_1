package xq0;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;

/* loaded from: classes6.dex */
public final class y6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426852d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f426853e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y6(ShootComposingPluginLayout shootComposingPluginLayout, boolean z16) {
        super(0);
        this.f426852d = shootComposingPluginLayout;
        this.f426853e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.ui.widget.dialog.c4 c4Var;
        l favoritePlugin = this.f426852d.getFavoritePlugin();
        favoritePlugin.f426499o = !favoritePlugin.f426499o;
        favoritePlugin.f();
        com.tencent.mm.ui.widget.dialog.c4 c4Var2 = favoritePlugin.f426501q;
        if ((c4Var2 != null && c4Var2.isShowing()) && (c4Var = favoritePlugin.f426501q) != null) {
            c4Var.hide();
        }
        int i16 = this.f426853e ? R.string.n1y : R.string.n29;
        View view = favoritePlugin.f426200d;
        Context context = view.getContext();
        int i17 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
        com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
        b4Var.f198353c = js4.m.a(view.getContext()).getText(i16);
        favoritePlugin.f426501q = b4Var.c();
        return oh5.f0.f319900a;
    }
}
