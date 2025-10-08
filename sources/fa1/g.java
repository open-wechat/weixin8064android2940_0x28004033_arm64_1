package fa1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f227599d;

    public g(i iVar) {
        this.f227599d = iVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.s("MicroMsg.AppBrandMultiTaskLogic", "back release:" + this.f227599d.f227601d.f227602a, null);
        if (this.f227599d.f227601d.f227604c != null) {
            this.f227599d.f227601d.f227604c.getClass();
        }
        this.f227599d.f227601d.f227604c = null;
    }
}
