package bg1;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.b4;
import java.util.function.Consumer;
import nt0.g9;
import r53.i3;
import rg0.j1;

/* loaded from: classes14.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f15385d;

    public a(d dVar, String str) {
        this.f15385d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        final e eVarJ = d.i().j();
        eVarJ.getClass();
        String url = this.f15385d;
        m2.s("MicroMsg.BackupMoveRecoverServer", "~~~~~~~~~~~~  start by url:%s", url);
        zf1.r.f444589a = zf1.q.f444586f;
        zf1.r.a(zf1.n.f444564f, zf1.p.f444580e, "scan qr code and get conn info");
        if (((b4) ((u1) ((i3) j1.s(i3.class))).ma()).q0()) {
            g9.a();
        }
        hg1.i.Y();
        Consumer consumer = new Consumer() { // from class: bg1.e$$a
            /* JADX WARN: Removed duplicated region for block: B:26:0x01b6  */
            @Override // java.util.function.Consumer
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void accept(java.lang.Object r23) {
                /*
                    Method dump skipped, instructions count: 604
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: bg1.e$$a.accept(java.lang.Object):void");
            }
        };
        kotlin.jvm.internal.o.g(url, "url");
        LifecycleScope lifecycleScope = j1.b().f345549g.f345451e;
        if (lifecycleScope != null) {
            kotlinx.coroutines.l.d(lifecycleScope, null, null, new hg1.v(url, consumer, null), 3, null);
        } else {
            consumer.accept(new hg1.j(null, 3, -1, "No account scope"));
        }
    }
}
