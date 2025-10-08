package gu;

import com.tencent.mm.feature.brandecs.FlutterBrandEcsPlugin;
import com.tencent.pigeon.biz_base.BizBaseCallbackApi;
import com.tencent.pigeon.biz_base.BizNotifyTipsInfo;

/* loaded from: classes12.dex */
public final class n2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FlutterBrandEcsPlugin f255979d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BizNotifyTipsInfo f255980e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2(FlutterBrandEcsPlugin flutterBrandEcsPlugin, BizNotifyTipsInfo bizNotifyTipsInfo) {
        super(0);
        this.f255979d = flutterBrandEcsPlugin;
        this.f255980e = bizNotifyTipsInfo;
    }

    @Override // di5.a
    public Object invoke() {
        BizBaseCallbackApi bizBaseCallbackApi = this.f255979d.f62087e;
        if (bizBaseCallbackApi != null) {
            bizBaseCallbackApi.onNotifyChange(this.f255980e, m2.f255970d);
        }
        return oh5.f0.f319900a;
    }
}
