package go3;

import android.app.Activity;
import android.content.Intent;
import java.lang.ref.WeakReference;

/* loaded from: classes9.dex */
public class s implements mq4.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f255030a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f255031b;

    public s(p pVar, int i16) {
        this.f255031b = pVar;
        this.f255030a = i16;
    }

    @Override // mq4.i
    public void onKindaBusinessCallback(Intent intent) {
        int intExtra = intent.getIntExtra("scan_continue", 0);
        p pVar = this.f255031b;
        if (intExtra != 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.QBarStringHandler", "WPHK finish scan", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1882, 117);
            pVar.p(true, null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.QBarStringHandler", "WPHK scan continue is 1\uff0ccall getA8key\uff0cmOriginQBarString is %s, codeType is %s, codeVersion is %s, getA8keyScene is %s, appId is %s, processOfflineScan is %s, mGetA8KeyRequestId is %s", pVar.f254986f, Integer.valueOf(pVar.f254988h), Integer.valueOf(pVar.f254989i), Integer.valueOf(this.f255030a), pVar.C, Boolean.valueOf(pVar.f254991n), Integer.valueOf(pVar.f254997t));
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1882, 116);
            WeakReference weakReference = pVar.f254984d;
            Activity activity = weakReference != null ? (Activity) weakReference.get() : null;
            p pVar2 = this.f255031b;
            pVar2.f(activity, pVar2.f254986f, pVar2.f254988h, pVar2.f254989i, this.f255030a, pVar2.C, pVar2.f254991n, pVar2.f254997t);
        }
    }
}
