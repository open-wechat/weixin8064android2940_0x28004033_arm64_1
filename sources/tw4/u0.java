package tw4;

import com.tencent.mm.ui.MMActivity;

/* loaded from: classes9.dex */
public class u0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ v0 f367809d;

    public u0(v0 v0Var) {
        this.f367809d = v0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((MMActivity) this.f367809d.f367831f).hideVKB();
    }
}
