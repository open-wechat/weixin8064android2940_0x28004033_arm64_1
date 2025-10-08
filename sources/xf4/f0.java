package xf4;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public final class f0 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f423052d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(s0 s0Var) {
        super(false);
        this.f423052d = s0Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) throws Resources.NotFoundException {
        m2.j("MicroMsg.WalletComplexDatePicker", "onClickSelectMonth on headerLayout", null);
        s0.d(this.f423052d);
    }
}
