package pv;

import com.tencent.mm.feature.brandservice.flutter.model.FlutterBizPlugin;
import com.tencent.pigeon.biz_base.BizBaseCallbackApi;

/* loaded from: classes12.dex */
public final class e1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FlutterBizPlugin f330859d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f330860e;

    public e1(FlutterBizPlugin flutterBizPlugin, String str) {
        this.f330859d = flutterBizPlugin;
        this.f330860e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BizBaseCallbackApi bizBaseCallbackApi = this.f330859d.f62145e;
        if (bizBaseCallbackApi != null) {
            String cardId = this.f330860e;
            kotlin.jvm.internal.o.f(cardId, "$cardId");
            bizBaseCallbackApi.deleteRecCard(cardId, d1.f330853d);
        }
    }
}
