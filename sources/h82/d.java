package h82;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f259817a;

    /* renamed from: b, reason: collision with root package name */
    public final String f259818b;

    /* renamed from: c, reason: collision with root package name */
    public final String f259819c;

    /* renamed from: d, reason: collision with root package name */
    public final String f259820d;

    /* renamed from: e, reason: collision with root package name */
    public final String f259821e;

    public d(String f_gifting_pag, String f_primary_pag, String f_sound_mp3, String d_primary_lua, String d_gifting_lua) {
        kotlin.jvm.internal.o.g(f_gifting_pag, "f_gifting_pag");
        kotlin.jvm.internal.o.g(f_primary_pag, "f_primary_pag");
        kotlin.jvm.internal.o.g(f_sound_mp3, "f_sound_mp3");
        kotlin.jvm.internal.o.g(d_primary_lua, "d_primary_lua");
        kotlin.jvm.internal.o.g(d_gifting_lua, "d_gifting_lua");
        this.f259817a = f_gifting_pag;
        this.f259818b = f_primary_pag;
        this.f259819c = f_sound_mp3;
        this.f259820d = d_primary_lua;
        this.f259821e = d_gifting_lua;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return kotlin.jvm.internal.o.b(this.f259817a, dVar.f259817a) && kotlin.jvm.internal.o.b(this.f259818b, dVar.f259818b) && kotlin.jvm.internal.o.b(this.f259819c, dVar.f259819c) && kotlin.jvm.internal.o.b(this.f259820d, dVar.f259820d) && kotlin.jvm.internal.o.b(this.f259821e, dVar.f259821e);
    }

    public int hashCode() {
        return (((((((this.f259817a.hashCode() * 31) + this.f259818b.hashCode()) * 31) + this.f259819c.hashCode()) * 31) + this.f259820d.hashCode()) * 31) + this.f259821e.hashCode();
    }

    public String toString() {
        return "ResourceStatus(f_gifting_pag=" + this.f259817a + ", f_primary_pag=" + this.f259818b + ", f_sound_mp3=" + this.f259819c + ", d_primary_lua=" + this.f259820d + ", d_gifting_lua=" + this.f259821e + ')';
    }
}
