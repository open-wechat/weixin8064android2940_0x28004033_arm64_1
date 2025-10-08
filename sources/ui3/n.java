package ui3;

import com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class n extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f373155d;

    /* renamed from: e, reason: collision with root package name */
    public Object f373156e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f373157f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ CameraKitPluginLayout f373158g;

    /* renamed from: h, reason: collision with root package name */
    public int f373159h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(CameraKitPluginLayout cameraKitPluginLayout, Continuation continuation) {
        super(continuation);
        this.f373158g = cameraKitPluginLayout;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f373157f = obj;
        this.f373159h |= Integer.MIN_VALUE;
        return CameraKitPluginLayout.B(this.f373158g, this);
    }
}
