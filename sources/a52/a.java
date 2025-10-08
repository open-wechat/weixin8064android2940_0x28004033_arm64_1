package a52;

import di5.l;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final l f1220a;

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f1221b;

    public a(l condition) {
        o.g(condition, "condition");
        this.f1220a = condition;
        this.f1221b = new ConcurrentHashMap();
    }
}
