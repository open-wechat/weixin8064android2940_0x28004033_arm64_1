package fj0;

import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.animation.Animation;
import com.tencent.mm.sdk.platformtools.a3;
import ij0.i;
import jj0.j;
import pj0.o;

/* loaded from: classes15.dex */
public final class h {

    /* renamed from: a */
    public final gj0.c f229625a;

    /* renamed from: b */
    public final i f229626b;

    /* renamed from: c */
    public final oj0.g f229627c;

    /* renamed from: d */
    public final oj0.e f229628d;

    /* renamed from: e */
    public final oj0.d f229629e;

    /* renamed from: f */
    public final oj0.f f229630f;

    /* renamed from: g */
    public final oj0.c f229631g;

    /* renamed from: h */
    public final jj0.g f229632h;

    /* renamed from: i */
    public final com.tencent.mm.loader.cache.memory.e f229633i;

    /* renamed from: j */
    public final hj0.d f229634j;

    /* renamed from: k */
    public final j f229635k;

    /* renamed from: l */
    public final jj0.i f229636l;

    /* renamed from: m */
    public final nj0.a f229637m;

    /* renamed from: n */
    public nj0.a f229638n;

    /* renamed from: o */
    public final oj0.a f229639o;

    /* renamed from: p */
    public o f229640p;

    /* renamed from: q */
    public final oj0.h f229641q;

    /* renamed from: r */
    public final int f229642r;

    /* renamed from: s */
    public final Animation f229643s;

    /* renamed from: t */
    public final Drawable f229644t;

    /* renamed from: u */
    public sj0.a f229645u;

    /* renamed from: v */
    public mj0.f f229646v;

    /* renamed from: w */
    public String f229647w;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [oj0.e] */
    public h(gj0.c builder, ij0.e mImageLoaderConfiguration) {
        Drawable drawable;
        kotlin.jvm.internal.o.g(builder, "builder");
        kotlin.jvm.internal.o.g(mImageLoaderConfiguration, "mImageLoaderConfiguration");
        this.f229625a = builder;
        kj0.j jVar = new kj0.j(null);
        i iVarE = builder.f247284c;
        iVarE = iVarE == null ? mImageLoaderConfiguration.e() : iVarE;
        this.f229626b = iVarE;
        this.f229627c = builder.f247289h;
        ?? r36 = builder.f247285d;
        this.f229628d = r36 != 0 ? r36 : jVar;
        this.f229629e = builder.f247286e;
        oj0.f fVar = builder.f247287f;
        this.f229630f = fVar == null ? mImageLoaderConfiguration.m() : fVar;
        this.f229631g = builder.f247288g;
        this.f229632h = mImageLoaderConfiguration.i();
        this.f229633i = mImageLoaderConfiguration.l();
        this.f229634j = mImageLoaderConfiguration.b();
        mImageLoaderConfiguration.j();
        if (builder.f247290i == null) {
            mImageLoaderConfiguration.a();
        }
        this.f229635k = mImageLoaderConfiguration.f();
        this.f229636l = mImageLoaderConfiguration.k();
        nj0.a aVar = builder.f247292k;
        this.f229637m = aVar == null ? mImageLoaderConfiguration.d() : aVar;
        this.f229638n = null;
        this.f229639o = builder.f247291j;
        this.f229640p = mImageLoaderConfiguration.h();
        mImageLoaderConfiguration.c();
        this.f229641q = mImageLoaderConfiguration.g();
        this.f229642r = iVarE.f270491g;
        this.f229643s = iVarE.f270494j;
        Resources resources = a3.f181964e;
        kotlin.jvm.internal.o.f(resources, "getResources(...)");
        int i16 = iVarE.f270492h;
        if (i16 != 0) {
            drawable = new ColorDrawable(resources.getColor(i16));
        } else {
            int i17 = iVarE.f270491g;
            drawable = i17 != 0 ? resources.getDrawable(i17) : iVarE.f270493i;
        }
        this.f229644t = drawable;
        this.f229645u = builder.f247282a;
        this.f229647w = "";
    }

    public final mj0.f a() {
        mj0.f fVar = this.f229646v;
        if (fVar != null) {
            return fVar;
        }
        kotlin.jvm.internal.o.o("target");
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b() {
        /*
            Method dump skipped, instructions count: 403
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fj0.h.b():void");
    }
}
