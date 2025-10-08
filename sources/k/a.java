package k;

import java.util.TimerTask;

/* loaded from: classes11.dex */
public class a extends TimerTask {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f285249d;

    public a(b bVar) {
        this.f285249d = bVar;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        b bVar = this.f285249d;
        bVar.f285250a = null;
        bVar.f285252c.run();
    }
}
