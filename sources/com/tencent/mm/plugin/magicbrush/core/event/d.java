package com.tencent.mm.plugin.magicbrush.core.event;

import com.tencent.mm.ipcinvoker.extension.l;
import com.tencent.mm.sdk.platformtools.z9;
import di5.p;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes3.dex */
public final class d extends q implements p {

    /* renamed from: d, reason: collision with root package name */
    public static final d f139179d = new d();

    public d() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String eventName = (String) obj;
        String data = (String) obj2;
        o.g(eventName, "eventName");
        o.g(data, "data");
        l.a(z9.f182655g, new MagicBrushServerEvent$RequestTypeForAppBrand(eventName, data), c.class, null);
        return f0.f319900a;
    }
}
