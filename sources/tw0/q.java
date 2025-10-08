package tw0;

import com.tencent.mm.msgsubscription.SubscribeMsgRequestResult;
import java.util.ArrayList;
import kotlin.jvm.internal.c0;

/* loaded from: classes13.dex */
public final class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f367447d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t f367448e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f367449f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ SubscribeMsgRequestResult f367450g;

    public q(c0 c0Var, t tVar, String str, SubscribeMsgRequestResult subscribeMsgRequestResult) {
        this.f367447d = c0Var;
        this.f367448e = tVar;
        this.f367449f = str;
        this.f367450g = subscribeMsgRequestResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z16 = this.f367447d.f292771d;
        t tVar = this.f367448e;
        SubscribeMsgRequestResult subscribeMsgRequestResult = this.f367450g;
        if (!z16) {
            sw0.a aVar = tVar.f367459f;
            if (aVar != null) {
                ((sw0.h) aVar).f(this.f367449f, null, subscribeMsgRequestResult != null ? subscribeMsgRequestResult.f67669o : false, true, false);
                return;
            }
            return;
        }
        sw0.a aVar2 = tVar.f367459f;
        if (aVar2 != null) {
            String str = this.f367449f;
            ArrayList arrayList = subscribeMsgRequestResult != null ? subscribeMsgRequestResult.f67665h : null;
            kotlin.jvm.internal.o.d(arrayList);
            ((sw0.h) aVar2).f(str, arrayList, subscribeMsgRequestResult.f67669o, true, false);
        }
    }
}
