package vt1;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes3.dex */
public final class k extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public static final k f386038d = new k();

    public k() {
        super(3);
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        m2.j("MicroMsg.VideoRenderViewController", "onError, errorCode: " + ((Number) obj2).intValue() + ", errorType=" + ((Number) obj3).intValue(), null);
        return f0.f319900a;
    }
}
