package ia1;

import java.util.concurrent.ConcurrentSkipListSet;

/* loaded from: classes8.dex */
public class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f268789d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f268790e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q f268791f;

    public m(q qVar, Runnable runnable, String str) {
        this.f268791f = qVar;
        this.f268789d = runnable;
        this.f268790e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = this.f268790e;
        q qVar = this.f268791f;
        try {
            this.f268789d.run();
        } finally {
            ((ConcurrentSkipListSet) qVar.f268811d).remove(str);
        }
    }
}
