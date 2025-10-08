package jc4;

import com.tencent.mm.plugin.vlog.ui.video.EditorVideoCompositionPluginLayout;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class p extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f279217d;

    /* renamed from: e, reason: collision with root package name */
    public Object f279218e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f279219f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ EditorVideoCompositionPluginLayout f279220g;

    /* renamed from: h, reason: collision with root package name */
    public int f279221h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(EditorVideoCompositionPluginLayout editorVideoCompositionPluginLayout, Continuation continuation) {
        super(continuation);
        this.f279220g = editorVideoCompositionPluginLayout;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f279219f = obj;
        this.f279221h |= Integer.MIN_VALUE;
        return EditorVideoCompositionPluginLayout.y(this.f279220g, this);
    }
}
