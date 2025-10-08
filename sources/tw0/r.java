package tw0;

import com.tencent.mm.msgsubscription.SubscribeMsgRequestResult;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f367451d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f367452e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t f367453f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f367454g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ SubscribeMsgRequestResult f367455h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f367456i;

    public r(int i16, int i17, t tVar, String str, SubscribeMsgRequestResult subscribeMsgRequestResult, String str2) {
        this.f367451d = i16;
        this.f367452e = i17;
        this.f367453f = tVar;
        this.f367454g = str;
        this.f367455h = subscribeMsgRequestResult;
        this.f367456i = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = this.f367452e;
        t tVar = this.f367453f;
        int i17 = this.f367451d;
        if (i17 != 0 || i16 != 0) {
            m2.e("MicroMsg.UpdateSubscribeMsgListTask", "updateSubscribeMsgList failed", null);
            mw0.j jVar = tVar.f367458e;
            if (jVar != null) {
                jVar.j(i17, i16, this.f367456i);
                return;
            }
            return;
        }
        mw0.j jVar2 = tVar.f367458e;
        if (jVar2 != null) {
            SubscribeMsgRequestResult subscribeMsgRequestResult = this.f367455h;
            kotlin.jvm.internal.o.d(subscribeMsgRequestResult);
            jVar2.a(this.f367454g, subscribeMsgRequestResult);
        }
    }
}
