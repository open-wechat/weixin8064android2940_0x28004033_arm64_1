package x75;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import jt.q0;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final q0 f421358a;

    /* renamed from: b, reason: collision with root package name */
    public final ld4.b f421359b;

    public k(f4.a audioRouteConsumer) {
        o.g(audioRouteConsumer, "audioRouteConsumer");
        this.f421358a = new q0(audioRouteConsumer, 4);
        Context context = a3.f181960a;
        o.f(context, "getContext(...)");
        this.f421359b = new ld4.b(context);
    }
}
