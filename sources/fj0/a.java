package fj0;

import android.widget.ImageView;
import di5.p;
import ij0.i;
import kotlin.jvm.internal.o;

/* loaded from: classes15.dex */
public class a extends d {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(ij0.e configuration) {
        super(configuration);
        o.g(configuration, "configuration");
    }

    @Override // fj0.d
    public gj0.c b(Object obj, i options) {
        String url = (String) obj;
        o.g(url, "url");
        o.g(options, "options");
        gj0.b bVar = new gj0.b(new sj0.a(url), this.f229620a);
        if (options.f270495k) {
            nj0.e eVar = new nj0.e(true, 0.5f);
            eVar.f311842c = nj0.c.f311837e;
            bVar.i(new nj0.a(eVar));
        }
        bVar.f247284c = options;
        return bVar;
    }

    @Override // fj0.d
    public gj0.c d(Object obj) {
        String url = (String) obj;
        o.g(url, "url");
        return new gj0.b(new sj0.a(url), this.f229620a);
    }

    @Override // fj0.d
    /* renamed from: e */
    public gj0.c a(String url) {
        o.g(url, "url");
        return new gj0.b(new sj0.a(url), this.f229620a);
    }

    @Override // fj0.d
    /* renamed from: f */
    public void c(String url, ImageView view, i options) {
        o.g(url, "url");
        o.g(view, "view");
        o.g(options, "options");
        gj0.b bVar = new gj0.b(new sj0.a(url), this.f229620a);
        if (options.f270495k) {
            nj0.e eVar = new nj0.e(true, 0.5f);
            eVar.f311842c = nj0.c.f311837e;
            bVar.i(new nj0.a(eVar));
        }
        bVar.f247284c = options;
        bVar.c(view);
    }

    public final void g(String url, ImageView view, i options, p pVar) {
        o.g(url, "url");
        o.g(view, "view");
        o.g(options, "options");
        gj0.b bVar = new gj0.b(new sj0.a(url), this.f229620a);
        if (options.f270495k) {
            nj0.e eVar = new nj0.e(true, 0.5f);
            eVar.f311842c = nj0.c.f311837e;
            bVar.i(new nj0.a(eVar));
        }
        bVar.f247284c = options;
        bVar.j(view, pVar);
    }

    public gj0.c h(String filePath) {
        o.g(filePath, "filePath");
        return new gj0.b(new sj0.a(filePath, sj0.b.LOCAL_PATH), this.f229620a);
    }
}
