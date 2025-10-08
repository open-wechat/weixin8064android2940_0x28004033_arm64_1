package io0;

import android.os.Looper;
import di5.l;
import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final l f271472a;

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f271473b;

    /* renamed from: c, reason: collision with root package name */
    public final c f271474c;

    public d(l progressBlock) {
        o.g(progressBlock, "progressBlock");
        this.f271472a = progressBlock;
        this.f271473b = new ConcurrentHashMap();
        this.f271474c = new c(this, Looper.getMainLooper());
    }

    public final void a() {
        Collection<b> collectionValues = this.f271473b.values();
        o.f(collectionValues, "<get-values>(...)");
        float f16 = 0.0f;
        for (b bVar : collectionValues) {
            f16 = f16 + (bVar.f271468a * 0.4f) + (bVar.f271469b * 0.6f);
        }
        float size = f16 / r0.size();
        if (size > 0.999f) {
            size = 0.999f;
        }
        this.f271472a.invoke(Float.valueOf(size));
    }
}
