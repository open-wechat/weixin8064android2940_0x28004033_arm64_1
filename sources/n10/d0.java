package n10;

import android.text.Editable;
import android.widget.FrameLayout;
import com.tencent.mm.pluginsdk.ui.a3;
import vr.d2;

/* loaded from: classes3.dex */
public final class d0 implements a3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i0 f308107a;

    public d0(i0 i0Var) {
        this.f308107a = i0Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.a3
    public void a() {
    }

    @Override // com.tencent.mm.pluginsdk.ui.a3
    public void b(int i16) {
        i0 i0Var = this.f308107a;
        Editable text = i0Var.L3().e().getText();
        if (text == null || wk5.n0.K(text)) {
            i0Var.L3().j().d(i16);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.a3
    public void c() {
        this.f308107a.N3();
    }

    @Override // com.tencent.mm.pluginsdk.ui.a3
    public void onHide() {
        this.f308107a.L3().k().setVisibility(8);
    }

    @Override // com.tencent.mm.pluginsdk.ui.a3
    public void onShow() {
        i0 i0Var = this.f308107a;
        i0Var.L3().k().setVisibility(0);
        d2 d2Var = (d2) bv4.n0.c(d2.class);
        FrameLayout frameLayoutK = i0Var.L3().k();
        kotlin.jvm.internal.o.f(frameLayoutK, "getSpeechInputContainer(...)");
        ((l50.m) d2Var).getClass();
        jw0.j.f284401a.b(frameLayoutK, 4, "");
    }
}
