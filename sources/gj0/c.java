package gj0;

import fj0.h;
import ij0.e;
import ij0.i;
import kotlin.jvm.internal.o;
import oj0.d;
import oj0.f;
import oj0.g;

/* loaded from: classes15.dex */
public abstract class c implements fj0.b {

    /* renamed from: a */
    public final sj0.a f247282a;

    /* renamed from: b */
    public final e f247283b;

    /* renamed from: c */
    public i f247284c;

    /* renamed from: d */
    public oj0.e f247285d;

    /* renamed from: e */
    public d f247286e;

    /* renamed from: f */
    public f f247287f;

    /* renamed from: g */
    public oj0.c f247288g;

    /* renamed from: h */
    public g f247289h;

    /* renamed from: i */
    public oj0.b f247290i;

    /* renamed from: j */
    public oj0.a f247291j;

    /* renamed from: k */
    public nj0.a f247292k;

    /* renamed from: l */
    public mj0.f f247293l;

    public c(sj0.a reqValue, e mImageLoaderConfiguration) {
        o.g(reqValue, "reqValue");
        o.g(mImageLoaderConfiguration, "mImageLoaderConfiguration");
        this.f247282a = reqValue;
        this.f247283b = mImageLoaderConfiguration;
    }

    @Override // fj0.b
    public void a() {
        this.f247293l = new mj0.a();
        f();
    }

    public void d() {
        this.f247293l = new mj0.a();
        h hVar = new h(this, this.f247283b);
        hVar.f229645u = hVar.f229625a.f247282a;
        hVar.b();
    }

    public Object e() {
        i iVar = this.f247284c;
        e eVar = this.f247283b;
        if (iVar == null) {
            eVar.e();
        }
        com.tencent.mm.loader.cache.memory.e eVarL = eVar.l();
        nj0.a aVarD = this.f247292k;
        if (aVarD == null) {
            aVarD = eVar.d();
        }
        rj0.g gVarA = eVarL.a(this.f247282a, aVarD);
        if (gVarA != null) {
            return gVarA.f346459a;
        }
        return null;
    }

    public void f() {
        h hVar = new h(this, this.f247283b);
        hVar.f229645u = hVar.f229625a.f247282a;
        hVar.b();
    }

    public fj0.b g(oj0.e imageLoaderListener) {
        o.g(imageLoaderListener, "imageLoaderListener");
        this.f247285d = imageLoaderListener;
        return this;
    }

    public fj0.b h(i options) {
        o.g(options, "options");
        this.f247284c = options;
        return this;
    }

    public final fj0.b i(nj0.d _transcoder) {
        o.g(_transcoder, "_transcoder");
        nj0.a aVar = this.f247292k;
        if (aVar == null) {
            this.f247292k = new nj0.a(_transcoder);
        } else if (aVar != null) {
            aVar.c(_transcoder);
        }
        return this;
    }
}
