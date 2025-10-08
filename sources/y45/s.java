package y45;

/* loaded from: classes12.dex */
public class s implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ w f429921d;

    public s(w wVar) {
        this.f429921d = wVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        w wVar = this.f429921d;
        if (wVar.f429948k != null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.InputPanelHelper", "onKeyboardShowOnce not run in measure", null);
            wVar.f429948k.run();
            wVar.f429948k = null;
        }
    }
}
