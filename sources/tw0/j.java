package tw0;

import com.tencent.mm.msgsubscription.SubscribeMsgRequestResult;

/* loaded from: classes13.dex */
public final class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f367432d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f367433e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f367434f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ SubscribeMsgRequestResult f367435g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f367436h;

    public j(int i16, int i17, l lVar, SubscribeMsgRequestResult subscribeMsgRequestResult, String str) {
        this.f367432d = i16;
        this.f367433e = i17;
        this.f367434f = lVar;
        this.f367435g = subscribeMsgRequestResult;
        this.f367436h = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = this.f367433e;
        l lVar = this.f367434f;
        int i17 = this.f367432d;
        if (i17 != 0 || i16 != 0) {
            mw0.j jVar = lVar.f367438e;
            if (jVar != null) {
                jVar.j(i17, i16, this.f367436h);
                return;
            }
            return;
        }
        mw0.j jVar2 = lVar.f367438e;
        if (jVar2 != null) {
            String str = lVar.f367406a;
            SubscribeMsgRequestResult subscribeMsgRequestResult = this.f367435g;
            kotlin.jvm.internal.o.d(subscribeMsgRequestResult);
            jVar2.a(str, subscribeMsgRequestResult);
        }
    }
}
