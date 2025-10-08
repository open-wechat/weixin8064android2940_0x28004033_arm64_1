package w11;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f388290d;

    public c(g gVar) {
        this.f388290d = gVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = this.f388290d.f388305n;
        this.f388290d.f388305n = false;
        m2.j("MicroMsg.DrawActionDelegateImpl", "preStae %b, hasChanged %b", Boolean.valueOf(z16), Boolean.valueOf(this.f388290d.f388298d));
        if (z16 && this.f388290d.f388298d) {
            this.f388290d.f388303i.b();
        }
    }
}
