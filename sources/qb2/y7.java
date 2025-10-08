package qb2;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.live.api.LiveConfig;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import wq4.jp1;

/* loaded from: classes3.dex */
public final class y7 implements pp2.e5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k4 f335157a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LiveConfig f335158b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Intent f335159c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f335160d;

    public y7(k4 k4Var, LiveConfig liveConfig, Intent intent, Context context) {
        this.f335157a = k4Var;
        this.f335158b = liveConfig;
        this.f335159c = intent;
        this.f335160d = context;
    }

    @Override // pp2.e5
    public final void a(Object obj, int i16, int i17) {
        jp1 liveInfo;
        FinderItem finderItemH = cl2.k.f24702a.h(this.f335158b.f64551s);
        int integer = (finderItemH == null || (liveInfo = finderItemH.getLiveInfo()) == null) ? -1 : liveInfo.getInteger(21);
        k4 k4Var = this.f335157a;
        k4Var.f334545k = integer;
        if (k4Var.f334545k != -1) {
            f8.h(k4Var, this.f335159c, this.f335160d);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveJumpChecker", "config.secondaryDeviceFlag is not legal: " + k4Var.f334545k + " after getCommentDatail", null);
    }
}
