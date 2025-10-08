package tw0;

import com.tencent.mm.msgsubscription.SubscribeMsgRequestResult;

/* loaded from: classes13.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f367410d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f367411e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e f367412f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ SubscribeMsgRequestResult f367413g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f367414h;

    public c(int i16, int i17, e eVar, SubscribeMsgRequestResult subscribeMsgRequestResult, String str) {
        this.f367410d = i16;
        this.f367411e = i17;
        this.f367412f = eVar;
        this.f367413g = subscribeMsgRequestResult;
        this.f367414h = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = this.f367411e;
        e eVar = this.f367412f;
        int i17 = this.f367410d;
        if (i17 != 0 || i16 != 0) {
            mw0.j jVar = eVar.f367416e;
            if (jVar != null) {
                jVar.j(i17, i16, this.f367414h);
                return;
            }
            return;
        }
        mw0.j jVar2 = eVar.f367416e;
        if (jVar2 != null) {
            String str = eVar.f367406a;
            SubscribeMsgRequestResult subscribeMsgRequestResult = this.f367413g;
            kotlin.jvm.internal.o.d(subscribeMsgRequestResult);
            jVar2.a(str, subscribeMsgRequestResult);
        }
    }
}
