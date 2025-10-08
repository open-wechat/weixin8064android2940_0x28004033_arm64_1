package fi;

/* loaded from: classes14.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    public final j f229428a;

    public j(j jVar) {
        this.f229428a = null;
        this.f229428a = jVar;
    }

    public void a() {
        j jVar = this.f229428a;
        if (jVar != null) {
            jVar.a();
        }
    }

    public void b(String str, int i16, long j16) {
        j jVar = this.f229428a;
        if (jVar != null) {
            jVar.b(str, i16, j16);
        }
    }

    public abstract h c(int i16, int i17, long j16);

    public void d(int i16, gi.b bVar, int i17, gi.b bVar2, int i18, long j16) {
        j jVar = this.f229428a;
        if (jVar != null) {
            jVar.d(i16, bVar, i17, bVar2, i18, j16);
        }
    }

    public void e(gi.b bVar, gi.b bVar2, gi.b bVar3, gi.b bVar4, int i16, int i17, int i18, long j16) {
        j jVar = this.f229428a;
        if (jVar != null) {
            jVar.e(bVar, bVar2, bVar3, bVar4, i16, i17, i18, j16);
        }
    }

    public void f(int i16, int i17, gi.b[] bVarArr, int i18, long j16) {
        j jVar = this.f229428a;
        if (jVar != null) {
            jVar.f(i16, i17, bVarArr, i18, j16);
        }
    }

    public void g(gi.b bVar, String str, int i16, long j16) {
        j jVar = this.f229428a;
        if (jVar != null) {
            jVar.g(bVar, str, i16, j16);
        }
    }

    public void h(int i16, int i17, long j16, byte[] bArr) {
        j jVar = this.f229428a;
        if (jVar != null) {
            jVar.h(i16, i17, j16, bArr);
        }
    }
}
