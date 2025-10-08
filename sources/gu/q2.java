package gu;

import com.tencent.mm.feature.brandecs.FlutterBrandEcsPlugin;
import com.tencent.pigeon.biz_base.BizBaseCallbackApi;

/* loaded from: classes12.dex */
public final class q2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FlutterBrandEcsPlugin f256008d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f256009e;

    public q2(FlutterBrandEcsPlugin flutterBrandEcsPlugin, String str) {
        this.f256008d = flutterBrandEcsPlugin;
        this.f256009e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BizBaseCallbackApi bizBaseCallbackApi = this.f256008d.f62087e;
        if (bizBaseCallbackApi != null) {
            String cardId = this.f256009e;
            kotlin.jvm.internal.o.f(cardId, "$cardId");
            bizBaseCallbackApi.deleteRecCard(cardId, p2.f256000d);
        }
    }
}
