package y62;

import android.text.TextUtils;
import wq4.wf1;

/* loaded from: classes9.dex */
public final class bq implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f430324d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f430325e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ qb2.h f430326f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ er f430327g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ wf1 f430328h;

    public bq(kotlin.jvm.internal.f0 f0Var, String str, qb2.h hVar, er erVar, wf1 wf1Var) {
        this.f430324d = f0Var;
        this.f430325e = str;
        this.f430326f = hVar;
        this.f430327g = erVar;
        this.f430328h = wf1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f430324d.f292775d == 1) {
            String str = this.f430325e;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            er erVar = this.f430327g;
            if (kotlin.jvm.internal.o.b(this.f430326f, erVar.f430562r)) {
                String str2 = er.V;
                com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePromoteBannerController", "need preload  webview", null);
                er.O3(erVar, str, this.f430328h);
            }
        }
    }
}
