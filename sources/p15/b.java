package p15;

import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final b f323707d = new b("", "", "");

    /* renamed from: a, reason: collision with root package name */
    public final String f323708a;

    /* renamed from: b, reason: collision with root package name */
    public final String f323709b;

    /* renamed from: c, reason: collision with root package name */
    public final String f323710c;

    public b(String eggKey, String eggId, String sceneId) {
        o.g(eggKey, "eggKey");
        o.g(eggId, "eggId");
        o.g(sceneId, "sceneId");
        this.f323708a = eggKey;
        this.f323709b = eggId;
        this.f323710c = sceneId;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return o.b(this.f323708a, bVar.f323708a) && o.b(this.f323709b, bVar.f323709b) && o.b(this.f323710c, bVar.f323710c);
    }

    public int hashCode() {
        return (((this.f323708a.hashCode() * 31) + this.f323709b.hashCode()) * 31) + this.f323710c.hashCode();
    }

    public String toString() {
        return "MagicEmojiEggMeta(eggKey=" + this.f323708a + ", eggId=" + this.f323709b + ", sceneId=" + this.f323710c + ')';
    }
}
