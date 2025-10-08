package qz0;

import com.tencent.mm.plugin.account.bind.ui.BindLinkedInUI;

/* loaded from: classes9.dex */
public class r implements y45.u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BindLinkedInUI f341118a;

    public r(BindLinkedInUI bindLinkedInUI) {
        this.f341118a = bindLinkedInUI;
    }

    @Override // y45.u1
    public void onStatusChange(boolean z16) {
        int i16 = BindLinkedInUI.F;
        this.f341118a.P6(z16, false);
    }
}
