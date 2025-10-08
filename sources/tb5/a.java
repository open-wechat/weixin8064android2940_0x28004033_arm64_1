package tb5;

import com.tencent.plugin.finder.detector.api.detect.BaseEventDetector;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class a extends vh5.d {

    /* renamed from: d */
    public Object f363378d;

    /* renamed from: e */
    public Object f363379e;

    /* renamed from: f */
    public Object f363380f;

    /* renamed from: g */
    public /* synthetic */ Object f363381g;

    /* renamed from: h */
    public final /* synthetic */ BaseEventDetector f363382h;

    /* renamed from: i */
    public int f363383i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(BaseEventDetector baseEventDetector, Continuation continuation) {
        super(continuation);
        this.f363382h = baseEventDetector;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f363381g = obj;
        this.f363383i |= Integer.MIN_VALUE;
        return BaseEventDetector.b(this.f363382h, null, this);
    }
}
