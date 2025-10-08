package hp1;

import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.i7;

/* loaded from: classes2.dex */
public class l extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i7 f263992d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f263993e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m mVar, i7 i7Var) {
        super(false);
        this.f263993e = mVar;
        this.f263992d = i7Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        i7 i7Var = this.f263992d;
        if (x8.K0(i7Var.f401385f)) {
            return;
        }
        com.tencent.mm.wallet_core.ui.r1.Y(this.f263993e.f264006d.getContext(), i7Var.f401385f, true);
    }
}
