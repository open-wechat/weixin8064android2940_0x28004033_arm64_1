package q65;

import com.tencent.tavkit.composition.video.TAVVideoMixEffect;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public class b implements TAVVideoMixEffect {

    /* renamed from: a, reason: collision with root package name */
    public final a f333503a;

    public b(a filter) {
        o.g(filter, "filter");
        this.f333503a = filter;
    }

    @Override // com.tencent.tavkit.composition.video.TAVVideoMixEffect
    public TAVVideoMixEffect.Filter createFilter() {
        return this.f333503a;
    }

    @Override // com.tencent.tavkit.composition.video.TAVVideoMixEffect
    public String effectId() {
        return "CompositionMixEffect_" + hashCode();
    }
}
