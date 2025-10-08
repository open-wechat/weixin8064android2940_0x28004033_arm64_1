package ef4;

import android.view.View;

/* loaded from: classes10.dex */
public final class o implements com.tencent.mm.wallet_core.ui.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f221041a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f221042b;

    public o(s sVar, String str) {
        this.f221041a = sVar;
        this.f221042b = str;
    }

    @Override // com.tencent.mm.wallet_core.ui.z
    public final void onClick(View view) {
        s sVar = this.f221041a;
        sVar.f221082e.B3(8);
        com.tencent.mm.wallet_core.ui.r1.Y(sVar.f221078a, this.f221042b, true);
    }
}
