package tw0;

import com.tencent.mm.msgsubscription.SubscribeMsgRequestResult;

/* loaded from: classes13.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f367420d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f367421e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i f367422f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ SubscribeMsgRequestResult f367423g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f367424h;

    public g(int i16, int i17, i iVar, SubscribeMsgRequestResult subscribeMsgRequestResult, String str) {
        this.f367420d = i16;
        this.f367421e = i17;
        this.f367422f = iVar;
        this.f367423g = subscribeMsgRequestResult;
        this.f367424h = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = this.f367421e;
        i iVar = this.f367422f;
        int i17 = this.f367420d;
        if (i17 != 0 || i16 != 0) {
            mw0.j jVar = iVar.f367426e;
            if (jVar != null) {
                jVar.j(i17, i16, this.f367424h);
                return;
            }
            return;
        }
        mw0.j jVar2 = iVar.f367426e;
        if (jVar2 != null) {
            String str = iVar.f367406a;
            SubscribeMsgRequestResult subscribeMsgRequestResult = this.f367423g;
            kotlin.jvm.internal.o.d(subscribeMsgRequestResult);
            jVar2.a(str, subscribeMsgRequestResult);
        }
    }
}
