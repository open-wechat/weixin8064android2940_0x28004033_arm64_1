package pv;

import com.tencent.mm.autogen.events.BizRecommandMockCardEvent;
import com.tencent.mm.feature.brandservice.flutter.model.FlutterBizPlugin;
import com.tencent.pigeon.biz_base.BizBaseCallbackApi;
import com.tencent.pigeon.biz_base.MockCanvasModel;

/* loaded from: classes12.dex */
public final class m2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizRecommandMockCardEvent f330929d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FlutterBizPlugin f330930e;

    public m2(BizRecommandMockCardEvent bizRecommandMockCardEvent, FlutterBizPlugin flutterBizPlugin) {
        this.f330929d = bizRecommandMockCardEvent;
        this.f330930e = flutterBizPlugin;
    }

    @Override // java.lang.Runnable
    public final void run() {
        dl.b1 b1Var = this.f330929d.f51357g;
        MockCanvasModel mockCanvasModel = new MockCanvasModel(b1Var.f212358a, b1Var.f212359b);
        BizBaseCallbackApi bizBaseCallbackApi = this.f330930e.f62145e;
        if (bizBaseCallbackApi != null) {
            bizBaseCallbackApi.onInsertMockCanvasModel(0L, mockCanvasModel, l2.f330917d);
        }
    }
}
