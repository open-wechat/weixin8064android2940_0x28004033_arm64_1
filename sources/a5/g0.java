package a5;

import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.z0;

/* loaded from: classes12.dex */
public final class g0 {

    /* renamed from: a, reason: collision with root package name */
    public final q2 f1043a;

    /* renamed from: b, reason: collision with root package name */
    public final x0 f1044b;

    /* renamed from: c, reason: collision with root package name */
    public final kotlinx.coroutines.flow.j f1045c;

    /* renamed from: d, reason: collision with root package name */
    public final di5.p f1046d;

    public g0(x0 scope, kotlinx.coroutines.flow.j src, di5.p sendUpsteamMessage) {
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(src, "src");
        kotlin.jvm.internal.o.g(sendUpsteamMessage, "sendUpsteamMessage");
        this.f1044b = scope;
        this.f1045c = src;
        this.f1046d = sendUpsteamMessage;
        this.f1043a = kotlinx.coroutines.l.d(scope, null, z0.LAZY, new e0(this, null), 1, null);
    }
}
