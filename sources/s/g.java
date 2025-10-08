package s;

import l.w;

/* loaded from: classes11.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f351241d;

    public g(h hVar, w wVar) {
        this.f351241d = wVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        x.e.c("HDNSLookupAsync", l.j.i(this.f351241d));
    }
}
