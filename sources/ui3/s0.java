package ui3;

import com.tencent.mm.plugin.recordvideo.plugin.parent.ImproveCameraKitPluginLayout;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class s0 extends vh5.d {

    /* renamed from: d */
    public Object f373186d;

    /* renamed from: e */
    public Object f373187e;

    /* renamed from: f */
    public /* synthetic */ Object f373188f;

    /* renamed from: g */
    public final /* synthetic */ ImproveCameraKitPluginLayout f373189g;

    /* renamed from: h */
    public int f373190h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(ImproveCameraKitPluginLayout improveCameraKitPluginLayout, Continuation continuation) {
        super(continuation);
        this.f373189g = improveCameraKitPluginLayout;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f373188f = obj;
        this.f373190h |= Integer.MIN_VALUE;
        return ImproveCameraKitPluginLayout.H(this.f373189g, this);
    }
}
