package b1;

import java.util.concurrent.CancellationException;

/* loaded from: classes12.dex */
public final class e extends CancellationException {

    /* renamed from: d, reason: collision with root package name */
    public final k f10634d;

    /* renamed from: e, reason: collision with root package name */
    public final v0.q f10635e;

    public e(k item, v0.q previousAnimation) {
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(previousAnimation, "previousAnimation");
        this.f10634d = item;
        this.f10635e = previousAnimation;
    }
}
