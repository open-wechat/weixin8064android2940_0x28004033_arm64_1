package md;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f303876d;

    public a(g gVar) {
        this.f303876d = gVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        g gVar = this.f303876d;
        gVar.f303883a = gVar.f303891i.size();
        m2.j("MicroMsg.MBNiReporter", "hy: onFirstFrameRendered picnum:%d", Integer.valueOf(gVar.f303883a));
    }
}
