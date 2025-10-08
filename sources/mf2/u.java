package mf2;

import android.os.SystemClock;
import com.tencent.mm.plugin.finder.member.ui.FinderMemberQAVideoUI;
import pp2.k4;

/* loaded from: classes12.dex */
public final class u implements Runnable {

    /* renamed from: d */
    public int f304826d = -1;

    /* renamed from: e */
    public long f304827e = -1;

    /* renamed from: f */
    public final /* synthetic */ FinderMemberQAVideoUI f304828f;

    public u(FinderMemberQAVideoUI finderMemberQAVideoUI) {
        this.f304828f = finderMemberQAVideoUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f304827e = SystemClock.uptimeMillis();
        k4 k4Var = this.f304828f.f114486w;
        if (k4Var != null) {
            k4Var.a(this.f304826d, false);
        }
    }
}
