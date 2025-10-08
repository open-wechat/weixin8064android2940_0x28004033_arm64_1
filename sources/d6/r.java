package d6;

import android.content.Context;
import androidx.work.ListenableWorker;
import t5.a0;

/* loaded from: classes11.dex */
public class r implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    public static final String f208266m = a0.e("WorkForegroundRunnable");

    /* renamed from: d, reason: collision with root package name */
    public final e6.m f208267d = new e6.m();

    /* renamed from: e, reason: collision with root package name */
    public final Context f208268e;

    /* renamed from: f, reason: collision with root package name */
    public final c6.w f208269f;

    /* renamed from: g, reason: collision with root package name */
    public final ListenableWorker f208270g;

    /* renamed from: h, reason: collision with root package name */
    public final t5.p f208271h;

    /* renamed from: i, reason: collision with root package name */
    public final f6.a f208272i;

    public r(Context context, c6.w wVar, ListenableWorker listenableWorker, t5.p pVar, f6.a aVar) {
        this.f208268e = context;
        this.f208269f = wVar;
        this.f208270g = listenableWorker;
        this.f208271h = pVar;
        this.f208272i = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!this.f208269f.f19758q || c4.b.b()) {
            this.f208267d.i(null);
            return;
        }
        e6.m mVar = new e6.m();
        f6.a aVar = this.f208272i;
        ((f6.b) ((f6.c) aVar).f226060c).execute(new p(this, mVar));
        mVar.addListener(new q(this, mVar), ((f6.c) aVar).f226060c);
    }
}
