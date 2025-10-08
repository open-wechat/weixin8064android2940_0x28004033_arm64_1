package er4;

import com.tencent.mars.mm.MMLogic;

/* loaded from: classes11.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f223291d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f223292e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g f223293f;

    public d(g gVar, int i16, int i17) {
        this.f223293f = gVar;
        this.f223291d = i16;
        this.f223292e = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        MMLogic.reportCGIServerError(this.f223291d, this.f223292e);
    }
}
