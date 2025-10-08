package h62;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.live.view.FinderLiveVisitorPluginLayout;
import com.tencent.mm.plugin.finder.live.view.k0;
import com.tencent.mm.sdk.platformtools.m2;
import md2.k4;
import qb2.nc;
import wq4.ay1;
import wq4.c82;
import wq4.jp1;

/* loaded from: classes3.dex */
public final class a0 extends zd2.e {

    /* renamed from: f, reason: collision with root package name */
    public final String f259232f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f259233g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f259234h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f259235i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f259232f = "Finder.LiveVipSlice";
    }

    public final void A3(jp1 liveInfo, String str) {
        kotlin.jvm.internal.o.g(liveInfo, "liveInfo");
        c82 c82Var = (c82) liveInfo.getCustom(60);
        this.f259233g = c82Var != null ? c82Var.getBoolean(0) : false;
        ay1 ay1Var = (ay1) liveInfo.getCustom(28);
        this.f259234h = (ay1Var != null ? ay1Var.getInteger(8) : 0) > 0;
        this.f259235i = ah0.v.y(liveInfo.getInteger(37), 1048576);
        k0 k0Var = nc.f334687d;
        Context context = k0Var != null ? k0Var.getContext() : null;
        AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
        if (appCompatActivity != null) {
            if (this.f259235i && (nc.f334687d instanceof FinderLiveVisitorPluginLayout)) {
                k4.f304092a.W2(appCompatActivity, 8192, 8192);
            } else {
                k4.f304092a.G(appCompatActivity, 8192);
            }
        }
        m2.j(this.f259232f, "[refreshData] scene:" + str + ", isVisitorVip:" + this.f259233g + ", isChargeLiveVipFree:" + this.f259234h + ", isVipLive:" + this.f259235i, null);
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        this.f259233g = false;
        this.f259234h = false;
        this.f259235i = false;
    }
}
