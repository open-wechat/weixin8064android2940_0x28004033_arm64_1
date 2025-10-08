package y45;

import com.tencent.mm.ui.widget.MMSwitchBtn;

/* loaded from: classes10.dex */
public class v1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w1 f429937d;

    public v1(w1 w1Var) {
        this.f429937d = w1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        MMSwitchBtn mMSwitchBtn = this.f429937d.f429953a.f429964g;
        u1 u1Var = mMSwitchBtn.N;
        if (u1Var != null) {
            u1Var.onStatusChange(mMSwitchBtn.f197967x);
        }
    }
}
