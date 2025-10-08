package fj0;

import android.widget.ImageView;
import ij0.i;
import kotlin.jvm.internal.o;

/* loaded from: classes15.dex */
public class c extends d {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(ij0.e configuration) {
        super(configuration);
        o.g(configuration, "configuration");
    }

    @Override // fj0.d
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public gj0.b a(sj0.c url) {
        o.g(url, "url");
        return new gj0.b(new sj0.a(url), this.f229620a);
    }

    @Override // fj0.d
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public gj0.c b(sj0.c url, i options) {
        o.g(url, "url");
        o.g(options, "options");
        gj0.b bVar = new gj0.b(new sj0.a(url), this.f229620a);
        bVar.f247284c = options;
        return bVar;
    }

    @Override // fj0.d
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public void c(sj0.c url, ImageView view, i options) {
        o.g(url, "url");
        o.g(view, "view");
        o.g(options, "options");
        gj0.b bVar = new gj0.b(new sj0.a(url), this.f229620a);
        bVar.f247284c = options;
        bVar.c(view);
    }

    @Override // fj0.d
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public gj0.b d(sj0.c url) {
        o.g(url, "url");
        return new gj0.b(new sj0.a(url), this.f229620a);
    }

    public gj0.b i(sj0.c url, i options) {
        o.g(url, "url");
        o.g(options, "options");
        gj0.b bVar = new gj0.b(new sj0.a(url), this.f229620a);
        bVar.f247284c = options;
        return bVar;
    }
}
