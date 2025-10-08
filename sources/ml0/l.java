package ml0;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.tencent.mm.matrix.e0;
import com.tencent.mm.matrix.strategy.MatrixStrategyNotifyBroadcast;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ConcurrentLinkedQueue;
import yh.d0;
import yh.h0;

/* loaded from: classes11.dex */
public class l extends xh.a {

    /* renamed from: b, reason: collision with root package name */
    public final Context f305761b;

    /* renamed from: c, reason: collision with root package name */
    public final Long f305762c;

    /* renamed from: d, reason: collision with root package name */
    public final String f305763d;

    /* renamed from: e, reason: collision with root package name */
    public volatile boolean f305764e;

    /* renamed from: f, reason: collision with root package name */
    public final Long f305765f;

    /* renamed from: g, reason: collision with root package name */
    public final h0 f305766g;

    /* renamed from: h, reason: collision with root package name */
    public final ConcurrentHashMap f305767h;

    /* renamed from: i, reason: collision with root package name */
    public j f305768i;

    /* renamed from: j, reason: collision with root package name */
    public final ConcurrentLinkedDeque f305769j;

    public l(Context context, Long l16, String str, Boolean bool, Long l17) {
        super(context);
        this.f305766g = new h0();
        this.f305767h = new ConcurrentHashMap();
        new ConcurrentLinkedQueue();
        this.f305769j = new ConcurrentLinkedDeque();
        this.f305761b = context;
        this.f305762c = l16;
        this.f305763d = str;
        this.f305764e = bool.booleanValue();
        this.f305765f = l17;
        if (a3.q()) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        r4 r4Var = e0.f64702a;
        intentFilter.addAction("ENABLE_FPS");
        intentFilter.addAction("MODIFY_EVIL_THRESHOLD");
        intentFilter.addAction("ENABLE_METHOD_BEAT");
        intentFilter.addAction("ENABLE_ANR");
        intentFilter.addAction("ENABLE_START_UP");
        intentFilter.addAction("ENABLE_EVIL_METHOD");
        intentFilter.addAction("ENABLE_FPS_FLOAT");
        intentFilter.addAction("ENABLE_DEV_LOG");
        MatrixStrategyNotifyBroadcast matrixStrategyNotifyBroadcast = new MatrixStrategyNotifyBroadcast();
        try {
            if (eo.h.a(33)) {
                context.registerReceiver(matrixStrategyNotifyBroadcast, intentFilter, MatrixStrategyNotifyBroadcast.f64836a, null);
            } else {
                context.registerReceiver(matrixStrategyNotifyBroadcast, intentFilter, MatrixStrategyNotifyBroadcast.f64836a, null, 4);
            }
        } catch (Throwable unused) {
            context.unregisterReceiver(matrixStrategyNotifyBroadcast);
            if (eo.h.a(33)) {
                context.registerReceiver(matrixStrategyNotifyBroadcast, intentFilter, MatrixStrategyNotifyBroadcast.f64836a, null);
            } else {
                context.registerReceiver(matrixStrategyNotifyBroadcast, intentFilter, MatrixStrategyNotifyBroadcast.f64836a, null, 4);
            }
        }
    }

    @Override // xh.a, xh.c
    public void d(d0 d0Var) {
        i iVar = new i();
        iVar.f436679d = d0Var.f436679d;
        iVar.f436677b = d0Var.f436677b;
        xh.b bVar = d0Var.f436680e;
        iVar.f436680e = bVar;
        iVar.f436678c = d0Var.f436678c;
        iVar.f436676a = d0Var.f436676a;
        if (bVar instanceof ki.b) {
            ConcurrentLinkedDeque concurrentLinkedDeque = this.f305769j;
            concurrentLinkedDeque.addFirst(iVar);
            if (concurrentLinkedDeque.size() >= 30) {
                concurrentLinkedDeque.removeLast();
            }
        }
        try {
            j jVar = this.f305768i;
            if (jVar != null && ((h) jVar).a(iVar)) {
                m2.s("MicroMsg.MatrixReporter", "[reportJson] pass this report! tag=%s", iVar.f436677b);
                return;
            }
            k kVar = (k) this.f305767h.get(iVar.f436680e);
            if (kVar != null) {
                kVar.a(iVar);
            }
            try {
                if (a3.q()) {
                    e(iVar, null);
                    return;
                }
                Intent intent = new Intent();
                intent.setAction("action.matrix.deprecated-report");
                intent.putExtra("tag", iVar.f436677b);
                intent.putExtra("key", iVar.f436678c);
                intent.putExtra("type", iVar.f436676a);
                intent.putExtra("value", iVar.f436679d.toString());
                intent.putExtra(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, (String) null);
                vi.j.c("MicroMsg.MatrixReporter", "Matrix report with broadcast tag:%s", iVar.f436677b);
                this.f305761b.sendBroadcast(intent);
            } catch (Throwable th6) {
                vi.j.b("MicroMsg.MatrixReporter", "Matrix report occur error:" + th6, new Object[0]);
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.MatrixReporter", e16, "", new Object[0]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x05f2 A[Catch: Exception -> 0x0627, TryCatch #2 {Exception -> 0x0627, blocks: (B:163:0x05f2, B:165:0x05fc, B:167:0x0604, B:170:0x060d, B:133:0x0457, B:135:0x047c, B:136:0x047f, B:138:0x049c, B:139:0x04b8, B:141:0x04d5, B:142:0x04f1, B:144:0x050e, B:145:0x052a, B:147:0x0547, B:148:0x0563, B:150:0x0580, B:151:0x059c, B:155:0x05ad, B:157:0x05b8, B:159:0x05da), top: B:185:0x0071 }] */
    /* JADX WARN: Removed duplicated region for block: B:191:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e(yh.d0 r42, java.lang.String r43) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1602
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ml0.l.e(yh.d0, java.lang.String):void");
    }

    public String toString() {
        return "clientVersion=" + this.f305762c + " revision=" + this.f305763d + " isDebug=" + this.f305764e + " publishType" + this.f305765f;
    }
}
