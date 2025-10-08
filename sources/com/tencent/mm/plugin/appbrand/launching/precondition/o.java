package com.tencent.mm.plugin.appbrand.launching.precondition;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final o f80145d = new o();

    public o() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        IPCBoolean iPCBoolean = (IPCBoolean) com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, IPCVoid.f64407d, n.class);
        return Boolean.valueOf(iPCBoolean != null ? iPCBoolean.f64400d : false);
    }
}
