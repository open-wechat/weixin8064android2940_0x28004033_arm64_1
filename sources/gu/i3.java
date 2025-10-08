package gu;

import com.tencent.mm.autogen.events.EcsTLMockRecCanvasCardEvent;
import com.tencent.mm.feature.brandecs.FlutterBrandEcsPlugin;
import com.tencent.pigeon.biz_base.BizBaseCallbackApi;
import com.tencent.pigeon.biz_base.MockCanvasModel;
import dl.m4;

/* loaded from: classes12.dex */
public final class i3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EcsTLMockRecCanvasCardEvent f255946d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FlutterBrandEcsPlugin f255947e;

    public i3(EcsTLMockRecCanvasCardEvent ecsTLMockRecCanvasCardEvent, FlutterBrandEcsPlugin flutterBrandEcsPlugin) {
        this.f255946d = ecsTLMockRecCanvasCardEvent;
        this.f255947e = flutterBrandEcsPlugin;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m4 m4Var = this.f255946d.f51446g;
        MockCanvasModel mockCanvasModel = new MockCanvasModel(m4Var.f213571a, m4Var.f213572b);
        BizBaseCallbackApi bizBaseCallbackApi = this.f255947e.f62087e;
        if (bizBaseCallbackApi != null) {
            bizBaseCallbackApi.onInsertMockCanvasModel(0L, mockCanvasModel, h3.f255940d);
        }
    }
}
