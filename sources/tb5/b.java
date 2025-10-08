package tb5;

import com.tencent.plugin.finder.detector.api.detect.BaseEventDetector;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class b extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f363384d;

    /* renamed from: e, reason: collision with root package name */
    public Object f363385e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f363386f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ BaseEventDetector f363387g;

    /* renamed from: h, reason: collision with root package name */
    public int f363388h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(BaseEventDetector baseEventDetector, Continuation continuation) {
        super(continuation);
        this.f363387g = baseEventDetector;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f363386f = obj;
        this.f363388h |= Integer.MIN_VALUE;
        return this.f363387g.n(null, null, this);
    }
}
