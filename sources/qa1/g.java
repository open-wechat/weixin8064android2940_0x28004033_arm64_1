package qa1;

import na1.h;

/* loaded from: classes8.dex */
public class g extends h {

    /* renamed from: d, reason: collision with root package name */
    public r11.f f334052d;

    @Override // na1.h
    public void a() {
        r11.h hVar;
        if (this.f334052d == null || this.f309532a.getRuntime() == null || (hVar = this.f309532a.getRuntime().M) == null) {
            return;
        }
        hVar.c(this.f334052d);
    }

    @Override // na1.h
    public void b() {
        this.f334052d = new f(this);
        this.f309532a.getRuntime().M.a(this.f334052d);
    }
}
