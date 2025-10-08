package xf4;

import com.tencent.mm.ui.MMActivity;

/* loaded from: classes9.dex */
public class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h f423055d;

    public g(h hVar) {
        this.f423055d = hVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((MMActivity) this.f423055d.f423058a).hideVKB();
    }
}
