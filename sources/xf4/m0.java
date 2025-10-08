package xf4;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class m0 implements com.tencent.mm.ui.widget.picker.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s0 f423090a;

    public m0(s0 s0Var) {
        this.f423090a = s0Var;
    }

    @Override // com.tencent.mm.ui.widget.picker.n
    public final void onResult(boolean z16, int i16, int i17, int i18) {
        if (z16) {
            m2.j("MicroMsg.WalletComplexDatePicker", "innerResultListener: " + i16 + ' ' + i17 + ' ' + i18, null);
            s0 s0Var = this.f423090a;
            s0Var.N = (i16 * 100) + i17;
            s0Var.n();
        }
    }
}
