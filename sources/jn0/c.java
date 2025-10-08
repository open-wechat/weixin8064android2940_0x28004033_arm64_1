package jn0;

import java.util.HashMap;
import java.util.HashSet;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f281386a;

    /* renamed from: b, reason: collision with root package name */
    public final HashSet f281387b;

    public c(HashMap sizeConfigStrategy, HashMap focusModeStrategy, HashMap fpsConfigStrategy, HashMap formatConfigStrategy, HashSet previewConfigStrategy, int i16) {
        o.g(sizeConfigStrategy, "sizeConfigStrategy");
        o.g(focusModeStrategy, "focusModeStrategy");
        o.g(fpsConfigStrategy, "fpsConfigStrategy");
        o.g(formatConfigStrategy, "formatConfigStrategy");
        o.g(previewConfigStrategy, "previewConfigStrategy");
        this.f281386a = fpsConfigStrategy;
        this.f281387b = previewConfigStrategy;
    }
}
