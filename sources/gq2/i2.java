package gq2;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;

/* loaded from: classes10.dex */
public final class i2 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public String f255398d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f255399e;

    /* renamed from: f, reason: collision with root package name */
    public final androidx.lifecycle.j0 f255400f;

    /* renamed from: g, reason: collision with root package name */
    public final androidx.lifecycle.j0 f255401g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f255399e = oh5.h.a(z1.f255456d);
        this.f255400f = new androidx.lifecycle.j0();
        this.f255401g = new androidx.lifecycle.j0();
    }

    public final void B3(y1 y1Var) {
        this.f255400f.setValue(y1Var);
    }

    public final void C3(t1 t1Var) {
        this.f255401g.setValue(t1Var);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.wallet_core.ui.WalletBaseUI");
        ((WalletBaseUI) activity).addSceneEndListener(1586);
        AppCompatActivity activity2 = getActivity();
        kotlin.jvm.internal.o.e(activity2, "null cannot be cast to non-null type com.tencent.mm.wallet_core.ui.WalletBaseUI");
        ((WalletBaseUI) activity2).addSceneEndListener(1638);
        this.f255400f.observe(getActivity(), new e2(this));
        this.f255401g.observe(getActivity(), new a2(this));
        C3(n1.f255417a);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.wallet_core.ui.WalletBaseUI");
        ((WalletBaseUI) activity).removeSceneEndListener(1586);
        AppCompatActivity activity2 = getActivity();
        kotlin.jvm.internal.o.e(activity2, "null cannot be cast to non-null type com.tencent.mm.wallet_core.ui.WalletBaseUI");
        ((WalletBaseUI) activity2).removeSceneEndListener(1638);
        cq2.d2.IML.h();
        Object value = ((oh5.n) this.f255399e).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((e14.m) ((z00.q) value)).a();
    }
}
