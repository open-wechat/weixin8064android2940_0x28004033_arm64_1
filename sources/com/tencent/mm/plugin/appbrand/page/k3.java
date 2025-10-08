package com.tencent.mm.plugin.appbrand.page;

import java.util.Iterator;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class k3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f81702d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f81703e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ JSONObject f81704f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f81705g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ g3 f81706h;

    public k3(g3 g3Var, String str, int i16, JSONObject jSONObject, long j16) {
        this.f81706h = g3Var;
        this.f81702d = str;
        this.f81703e = i16;
        this.f81704f = jSONObject;
        this.f81705g = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        u2 u2Var;
        synchronized (this.f81706h.f81555o) {
            this.f81706h.s();
            u2 currentPage = this.f81706h.getCurrentPage();
            if (currentPage != null && (currentPage.getCurrentRenderPagesCount() > 1 || this.f81706h.t(currentPage) != null)) {
                if (this.f81703e <= currentPage.getCurrentRenderPagesCount() - 1) {
                    currentPage.p(this.f81703e, this.f81704f, true);
                    return;
                }
                int currentRenderPagesCount = this.f81703e;
                Iterator itH0 = this.f81706h.h0(false);
                while (true) {
                    e4 e4Var = (e4) itH0;
                    u2Var = (u2) e4Var.next();
                    if (currentRenderPagesCount <= 0) {
                        break;
                    }
                    if (currentRenderPagesCount < u2Var.getCurrentRenderPagesCount()) {
                        u2Var.p(currentRenderPagesCount, this.f81704f, false);
                        break;
                    } else {
                        currentRenderPagesCount -= u2Var.getCurrentRenderPagesCount();
                        if (!e4Var.hasNext()) {
                            break;
                        }
                    }
                }
                w4 w4VarF = this.f81706h.F(currentPage, u2Var);
                this.f81706h.i(currentPage, u2Var);
                this.f81706h.j0(this.f81705g, u2Var, currentPage, qd.NAVIGATE_BACK, w4VarF);
                return;
            }
            if (ym5.l.c("scene_jsapi_navigate_back", this.f81702d)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandPageContainer", "navigateBackImpl appId:%s, %s", this.f81706h.getAppId(), f51.h.f225976a);
            } else {
                com.tencent.mm.plugin.appbrand.x0.g(this.f81706h.f81549f, com.tencent.mm.plugin.appbrand.w0.BACK);
                this.f81706h.f81548e.n();
            }
        }
    }
}
