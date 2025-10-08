package bh3;

import com.tencent.mm.plugin.qqmail.ui.ReadMailUI;

/* loaded from: classes6.dex */
public class t3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ u3 f16124d;

    public t3(u3 u3Var) {
        this.f16124d = u3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ReadMailUI readMailUI = this.f16124d.f16130d;
        String str = ReadMailUI.P;
        readMailUI.N6();
    }
}
