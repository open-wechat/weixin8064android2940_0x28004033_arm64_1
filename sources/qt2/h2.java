package qt2;

import android.os.Handler;

/* loaded from: classes10.dex */
public class h2 implements com.tencent.mm.pluginsdk.ui.tools.r3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r2 f339848d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s2 f339849e;

    public h2(s2 s2Var, r2 r2Var) {
        this.f339849e = s2Var;
        this.f339848d = r2Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void R4(int i16, int i17) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onCompletion() {
        s2 s2Var = this.f339849e;
        r2 r2Var = this.f339848d;
        s2Var.n(r2Var);
        r2Var.f340003f.stop();
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onError(int i16, int i17) {
        this.f339849e.n(this.f339848d);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onPrepared() {
        r2 r2Var = this.f339848d;
        r2Var.f340003f.start();
        s2 s2Var = this.f339849e;
        s2Var.getClass();
        r2Var.f340003f.setVisibility(0);
        r2Var.f340001d.setVisibility(8);
        r2Var.f340000c.setVisibility(8);
        r2Var.f339999b.setVisibility(8);
        Handler handler = s2Var.f340025x;
        handler.sendMessageDelayed(handler.obtainMessage(1, r2Var), 500L);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public int p(int i16, int i17) {
        return 0;
    }
}
