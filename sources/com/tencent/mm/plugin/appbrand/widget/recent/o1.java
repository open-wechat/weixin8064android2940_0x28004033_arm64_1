package com.tencent.mm.plugin.appbrand.widget.recent;

import com.tencent.mm.plugin.appbrand.appusage.LocalUsageInfo;
import com.tencent.mm.plugin.appbrand.appusage.a6;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class o1 extends de5.b {

    /* renamed from: e */
    public final List f86750e = new ArrayList();

    /* renamed from: f */
    public final List f86751f = new ArrayList();

    /* renamed from: g */
    public final boolean f86752g;

    /* renamed from: h */
    public final /* synthetic */ BaseAppBrandRecentView f86753h;

    public o1(BaseAppBrandRecentView baseAppBrandRecentView, boolean z16) {
        this.f86753h = baseAppBrandRecentView;
        this.f86752g = true;
        this.f86752g = z16;
    }

    @Override // de5.g
    public String getKey() {
        return "MicroMsg.BaseAppBrandRecentView";
    }

    @Override // java.lang.Runnable
    public void run() {
        BaseAppBrandRecentView baseAppBrandRecentView;
        List<LocalUsageInfo> listM0;
        synchronized (this.f86753h.f86653e2) {
            baseAppBrandRecentView = this.f86753h;
            baseAppBrandRecentView.f86654f2 = true;
        }
        i0 i0Var = baseAppBrandRecentView.f86657i2;
        if (i0Var != null) {
            int loadCount = baseAppBrandRecentView.getLoadCount();
            ((h1) i0Var).getClass();
            listM0 = ((a6) bv4.n0.c(a6.class)).m0(loadCount);
        } else {
            listM0 = null;
        }
        ((ArrayList) this.f86750e).clear();
        ((ArrayList) this.f86751f).clear();
        if (listM0 != null) {
            LocalUsageInfo scene = this.f86753h.getSceneFactory() != null ? this.f86753h.getSceneFactory().getScene() : null;
            for (LocalUsageInfo localUsageInfo : listM0) {
                if (scene == null || !localUsageInfo.f71954d.equals(scene.f71954d) || localUsageInfo.f71956f != scene.f71956f) {
                    if (((ArrayList) this.f86750e).size() < this.f86753h.getShowCount()) {
                        ((ArrayList) this.f86750e).add(new x(localUsageInfo));
                    }
                    if (this.f86753h.f86650b2) {
                        ((ArrayList) this.f86751f).add(new x(localUsageInfo));
                    }
                    String str = localUsageInfo.f71954d;
                    l0 l0Var = this.f86753h.f86652d2;
                }
            }
        }
        this.f86753h.getClass();
        m2.j("MicroMsg.BaseAppBrandRecentView", "[UpdateAppBrandRecentDataTask] type:%s preview size:%s, data size: %d, mType: %s", this.f86753h.getType(), Integer.valueOf(((ArrayList) this.f86753h.Y1).size()), Integer.valueOf(((ArrayList) this.f86753h.f86651c2).size()), this.f86753h.f86652d2);
        x3.h(new n1(this));
    }
}
