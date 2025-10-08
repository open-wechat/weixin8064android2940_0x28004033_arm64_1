package f83;

import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final String f227344a;

    /* renamed from: b, reason: collision with root package name */
    public final d f227345b;

    /* renamed from: c, reason: collision with root package name */
    public volatile boolean f227346c;

    /* renamed from: d, reason: collision with root package name */
    public final ReadWriteLock f227347d;

    /* renamed from: e, reason: collision with root package name */
    public e83.g f227348e;

    public f(j jVar, String username, d textureWrapper) {
        o.g(username, "username");
        o.g(textureWrapper, "textureWrapper");
        this.f227344a = username;
        this.f227345b = textureWrapper;
        this.f227346c = textureWrapper.f227336b;
        this.f227347d = new ReentrantReadWriteLock();
    }
}
