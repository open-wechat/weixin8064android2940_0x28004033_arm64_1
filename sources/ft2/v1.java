package ft2;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class v1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f233532d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f233533e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f233534f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ w1 f233535g;

    public v1(w1 w1Var, String str, int i16, long j16) {
        this.f233535g = w1Var;
        this.f233532d = str;
        this.f233533e = i16;
        this.f233534f = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        w1 w1Var = this.f233535g;
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaQueryService", "queryMediaItemsInAlbum Begin...", null);
            w1Var.f233542e.a(this.f233532d, this.f233533e, new u1(this), this.f233534f);
        } catch (SecurityException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MediaQueryService", e16, "", new Object[0]);
            w1.a(w1Var, new LinkedList(), this.f233534f, false);
        }
    }

    public String toString() {
        return super.toString() + "|queryMediaInAlbums";
    }
}
