package uh3;

import com.tencent.mm.plugin.recordvideo.activity.FinderRedPacketCoverEditUI;

/* loaded from: classes10.dex */
public final class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f373026d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderRedPacketCoverEditUI f373027e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f373028f;

    public q(boolean z16, FinderRedPacketCoverEditUI finderRedPacketCoverEditUI, String str) {
        this.f373026d = z16;
        this.f373027e = finderRedPacketCoverEditUI;
        this.f373028f = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z16 = this.f373026d;
        FinderRedPacketCoverEditUI finderRedPacketCoverEditUI = this.f373027e;
        if (z16) {
            FinderRedPacketCoverEditUI.L6(finderRedPacketCoverEditUI, this.f373028f);
        } else {
            FinderRedPacketCoverEditUI.L6(finderRedPacketCoverEditUI, "");
        }
    }
}
