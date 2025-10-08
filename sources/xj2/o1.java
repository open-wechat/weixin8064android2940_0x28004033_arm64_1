package xj2;

import com.tencent.mm.plugin.finder.replay.FinderLiveReplayViewCallback;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class o1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveReplayViewCallback f424207d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f424208e;

    public o1(FinderLiveReplayViewCallback finderLiveReplayViewCallback, long j16) {
        this.f424207d = finderLiveReplayViewCallback;
        this.f424208e = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderLiveReplayViewCallback finderLiveReplayViewCallback = this.f424207d;
        androidx.recyclerview.widget.c2 adapter = finderLiveReplayViewCallback.f117987h.getAdapter();
        j jVar = adapter instanceof j ? (j) adapter : null;
        if (jVar != null) {
            ArrayList arrayList = jVar.f424149d;
            int i16 = -1;
            long j16 = this.f424208e;
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                int i17 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (((xd2.m) it.next()).f422690d.f64540e == j16) {
                        i16 = i17;
                        break;
                    }
                    i17++;
                }
            }
            ArrayList arrayList2 = jVar.f424149d;
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayViewCallback", "delete deletePos:" + i16 + "(liveId:" + j16 + "),size:" + (arrayList2 != null ? arrayList2.size() : 0) + '!', null);
            zd2.v0 v0Var = (zd2.v0) k1.f424159r.a().e(zd2.v0.class);
            if (v0Var != null) {
                v0Var.E1 = false;
            }
            finderLiveReplayViewCallback.f117983d.finish();
        }
    }
}
