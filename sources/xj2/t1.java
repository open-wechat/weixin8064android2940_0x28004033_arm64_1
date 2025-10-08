package xj2;

import com.tencent.mm.plugin.finder.live.view.FinderLiveLayoutManager;
import com.tencent.mm.plugin.finder.replay.FinderLiveReplayViewCallback;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class t1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveReplayViewCallback f424236d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f424237e;

    public t1(FinderLiveReplayViewCallback finderLiveReplayViewCallback, long j16) {
        this.f424236d = finderLiveReplayViewCallback;
        this.f424237e = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderLiveLayoutManager finderLiveLayoutManager;
        FinderLiveReplayViewCallback finderLiveReplayViewCallback = this.f424236d;
        int i16 = finderLiveReplayViewCallback.f117990n.f424243b;
        androidx.recyclerview.widget.c2 adapter = finderLiveReplayViewCallback.f117987h.getAdapter();
        kotlin.jvm.internal.o.e(adapter, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.replay.FinderLiveReplayAdapter");
        ArrayList arrayList = ((j) adapter).f424149d;
        boolean z16 = false;
        int size = arrayList != null ? arrayList.size() : 0;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayViewCallback", "restart curPos:" + i16 + "(liveId:" + this.f424237e + "),size:" + size + '!', null);
        if (i16 >= 0 && i16 < size) {
            z16 = true;
        }
        if (!z16 || (finderLiveLayoutManager = finderLiveReplayViewCallback.f117988i) == null) {
            return;
        }
        FinderLiveLayoutManager.Y(finderLiveLayoutManager, false, true, null, 5, null);
    }
}
