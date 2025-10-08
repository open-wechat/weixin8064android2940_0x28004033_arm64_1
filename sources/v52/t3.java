package v52;

import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderLiveUninterestedEvent;
import com.tencent.mm.plugin.finder.live.FinderLiveViewCallback;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Iterator;
import tw4.u7;

/* loaded from: classes3.dex */
public final class t3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f378658d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLiveViewCallback f378659e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f378660f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderLiveUninterestedEvent f378661g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f378662h;

    public t3(ArrayList arrayList, FinderLiveViewCallback finderLiveViewCallback, kotlin.jvm.internal.f0 f0Var, FinderLiveUninterestedEvent finderLiveUninterestedEvent, long j16) {
        this.f378658d = arrayList;
        this.f378659e = finderLiveViewCallback;
        this.f378660f = f0Var;
        this.f378661g = finderLiveUninterestedEvent;
        this.f378662h = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.f378658d;
        Iterator it = arrayList.iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            } else {
                if (((xd2.m) it.next()).f422690d.f64551s == this.f378662h) {
                    break;
                } else {
                    i16++;
                }
            }
        }
        FinderLiveViewCallback finderLiveViewCallback = this.f378659e;
        if (i16 >= 0) {
            FinderLiveViewCallback.f(finderLiveViewCallback, i16, arrayList);
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveViewCallback", "FinderLiveUninterestedEvent: newCurIndex=" + i16 + ", curIndex=" + this.f378660f.f292775d, null);
        if (this.f378661g.f51646g.f212697b) {
            MMActivity mMActivity = finderLiveViewCallback.f105644f;
            u7.i(mMActivity, mMActivity.getResources().getString(R.string.f47693ea5), R.raw.icons_filled_done);
        }
    }
}
