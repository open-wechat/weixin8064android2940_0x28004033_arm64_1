package y45;

/* loaded from: classes12.dex */
public class t implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ w f429925d;

    public t(w wVar) {
        this.f429925d = wVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        w wVar = this.f429925d;
        if (wVar.f429949l != null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.InputPanelHelper", "onKeyboardHideOnce not run in measure", null);
            wVar.f429949l.run();
            wVar.f429949l = null;
        }
    }
}
