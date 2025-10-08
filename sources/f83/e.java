package f83;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final d f227338a;

    /* renamed from: b, reason: collision with root package name */
    public final d f227339b;

    /* renamed from: c, reason: collision with root package name */
    public final d f227340c;

    /* renamed from: d, reason: collision with root package name */
    public volatile boolean f227341d;

    /* renamed from: e, reason: collision with root package name */
    public final ReentrantLock f227342e;

    /* renamed from: f, reason: collision with root package name */
    public e83.g f227343f;

    public e(j jVar, String username, d yGLTextureObject, d uGLTextureObject, d vGLTextureObject) {
        o.g(username, "username");
        o.g(yGLTextureObject, "yGLTextureObject");
        o.g(uGLTextureObject, "uGLTextureObject");
        o.g(vGLTextureObject, "vGLTextureObject");
        this.f227338a = yGLTextureObject;
        this.f227339b = uGLTextureObject;
        this.f227340c = vGLTextureObject;
        this.f227341d = true;
        this.f227342e = new ReentrantLock();
    }
}
