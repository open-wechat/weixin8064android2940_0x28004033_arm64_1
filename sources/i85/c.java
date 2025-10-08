package i85;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final d f268372a;

    /* renamed from: b, reason: collision with root package name */
    public final d f268373b;

    /* renamed from: c, reason: collision with root package name */
    public final d f268374c;

    /* renamed from: d, reason: collision with root package name */
    public volatile boolean f268375d;

    /* renamed from: e, reason: collision with root package name */
    public final ReentrantLock f268376e;

    public c(h hVar, int i16, d yIGLTextureObject, d uIGLTextureObject, d vIGLTextureObject) {
        o.g(yIGLTextureObject, "yIGLTextureObject");
        o.g(uIGLTextureObject, "uIGLTextureObject");
        o.g(vIGLTextureObject, "vIGLTextureObject");
        this.f268372a = yIGLTextureObject;
        this.f268373b = uIGLTextureObject;
        this.f268374c = vIGLTextureObject;
        this.f268375d = true;
        this.f268376e = new ReentrantLock();
    }
}
