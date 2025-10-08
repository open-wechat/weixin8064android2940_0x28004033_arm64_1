package ij0;

import jj0.j;
import kj0.k;
import kotlin.jvm.internal.o;

/* loaded from: classes15.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public i f270448a;

    /* renamed from: b, reason: collision with root package name */
    public com.tencent.mm.loader.cache.memory.e f270449b;

    /* renamed from: c, reason: collision with root package name */
    public hj0.d f270450c;

    /* renamed from: d, reason: collision with root package name */
    public jj0.g f270451d;

    /* renamed from: e, reason: collision with root package name */
    public oj0.h f270452e;

    /* renamed from: f, reason: collision with root package name */
    public jj0.i f270453f;

    /* renamed from: g, reason: collision with root package name */
    public nj0.a f270454g;

    /* renamed from: h, reason: collision with root package name */
    public final j f270455h;

    /* renamed from: i, reason: collision with root package name */
    public final oj0.b f270456i;

    /* renamed from: j, reason: collision with root package name */
    public final oj0.f f270457j;

    public c() {
        h hVar = i.f270484o;
        this.f270448a = new f().a();
        this.f270449b = new com.tencent.mm.loader.cache.memory.c();
        this.f270452e = new kj0.a();
        this.f270455h = new kj0.i();
        this.f270456i = new kj0.d();
        this.f270457j = new k();
    }

    public final c a(nj0.d transcoder) {
        o.g(transcoder, "transcoder");
        nj0.a aVar = this.f270454g;
        if (aVar == null) {
            this.f270454g = new nj0.a(transcoder);
        } else if (aVar != null) {
            aVar.c(transcoder);
        }
        return this;
    }

    public final c b(i options) {
        o.g(options, "options");
        this.f270448a = options;
        return this;
    }
}
