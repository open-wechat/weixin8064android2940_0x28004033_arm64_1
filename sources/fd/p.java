package fd;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f227845d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t f227846e;

    public p(t tVar, String str) {
        this.f227846e = tVar;
        this.f227845d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f227846e.f227852c != null) {
            e eVar = this.f227846e.f227852c;
            String str = this.f227845d;
            if (eVar.f227831g) {
                eVar.b(str);
                return;
            }
            if (eVar.f227830f == null) {
                eVar.f227830f = new LinkedList();
            }
            eVar.f227830f.add(str);
        }
    }
}
