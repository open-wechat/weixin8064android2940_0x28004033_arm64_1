package l95;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final d f296903a;

    /* renamed from: b, reason: collision with root package name */
    public final d f296904b;

    /* renamed from: c, reason: collision with root package name */
    public final d f296905c;

    /* renamed from: d, reason: collision with root package name */
    public volatile boolean f296906d;

    /* renamed from: e, reason: collision with root package name */
    public final ReentrantLock f296907e;

    public c(h hVar, int i16, d yIGLTextureObject, d uIGLTextureObject, d vIGLTextureObject) {
        o.g(yIGLTextureObject, "yIGLTextureObject");
        o.g(uIGLTextureObject, "uIGLTextureObject");
        o.g(vIGLTextureObject, "vIGLTextureObject");
        this.f296903a = yIGLTextureObject;
        this.f296904b = uIGLTextureObject;
        this.f296905c = vIGLTextureObject;
        this.f296906d = true;
        this.f296907e = new ReentrantLock();
    }
}
