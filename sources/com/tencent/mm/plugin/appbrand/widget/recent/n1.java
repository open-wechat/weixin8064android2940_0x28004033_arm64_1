package com.tencent.mm.plugin.appbrand.widget.recent;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class n1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o1 f86745d;

    public n1(o1 o1Var) {
        this.f86745d = o1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        BaseAppBrandRecentView baseAppBrandRecentView;
        o1 o1Var;
        ((ArrayList) this.f86745d.f86753h.Y1).clear();
        ((ArrayList) this.f86745d.f86753h.f86651c2).clear();
        o1 o1Var2 = this.f86745d;
        ((ArrayList) o1Var2.f86753h.Y1).addAll(o1Var2.f86750e);
        o1 o1Var3 = this.f86745d;
        ((ArrayList) o1Var3.f86753h.f86651c2).addAll(o1Var3.f86751f);
        ((ArrayList) this.f86745d.f86750e).clear();
        ((ArrayList) this.f86745d.f86751f).clear();
        if (this.f86745d.f86753h.getRefreshListener() != null) {
            o1 o1Var4 = this.f86745d;
            if (o1Var4.f86752g) {
                o1Var4.f86753h.getRefreshListener().b(((ArrayList) this.f86745d.f86753h.Y1).size());
            }
        }
        o1 o1Var5 = this.f86745d;
        if (o1Var5.f86752g) {
            m2.j("MicroMsg.BaseAppBrandRecentView", "refresh done dispatch diffResult, mType: %s", o1Var5.f86753h.f86652d2);
            BaseAppBrandRecentView baseAppBrandRecentView2 = this.f86745d.f86753h;
            if (baseAppBrandRecentView2.f86652d2 == l0.RECENT_APP_BRAND) {
                baseAppBrandRecentView2.getAdapter().notifyDataSetChanged();
            } else {
                baseAppBrandRecentView2.getAdapter().notifyDataSetChanged();
            }
        }
        synchronized (this.f86745d.f86753h.f86653e2) {
            baseAppBrandRecentView = this.f86745d.f86753h;
            baseAppBrandRecentView.f86654f2 = false;
        }
        synchronized (baseAppBrandRecentView.f86653e2) {
            if (baseAppBrandRecentView.f86656h2.size() > 0 && (o1Var = (o1) baseAppBrandRecentView.f86656h2.poll()) != null) {
                baseAppBrandRecentView.f86655g2.postToWorker(o1Var);
            }
        }
    }
}
