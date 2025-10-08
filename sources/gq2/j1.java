package gq2;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;

/* loaded from: classes10.dex */
public final class j1 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public String f255403d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f255404e;

    /* renamed from: f, reason: collision with root package name */
    public final androidx.lifecycle.j0 f255405f;

    /* renamed from: g, reason: collision with root package name */
    public final androidx.lifecycle.j0 f255406g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f255404e = oh5.h.a(z0.f255455d);
        this.f255405f = new androidx.lifecycle.j0();
        this.f255406g = new androidx.lifecycle.j0();
    }

    public final void B3(y0 y0Var) {
        this.f255405f.setValue(y0Var);
    }

    public final void C3(t0 t0Var) {
        this.f255406g.setValue(t0Var);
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
        this.f255405f.observe(getActivity(), new f1(this));
        this.f255406g.observe(getActivity(), new b1(this));
        C3(n0.f255416a);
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
        Object value = ((oh5.n) this.f255404e).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((e14.m) ((z00.q) value)).a();
    }
}
