package cf4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.f2;

/* loaded from: classes10.dex */
public final class o implements f2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f23458a;

    public o(u uVar) {
        this.f23458a = uVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.f2
    public final void onDismiss() {
        m2.j("WeCoinConsumeLogic", "consume panel cancel", null);
        u.a(this.f23458a);
    }
}
