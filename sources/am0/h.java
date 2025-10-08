package am0;

import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class h {

    /* renamed from: a */
    public final i f4307a;

    /* renamed from: b */
    public final c f4308b;

    /* renamed from: c */
    public final g f4309c;

    /* renamed from: d */
    public final b f4310d;

    public h(i iVar, c cVar, g gVar, b bVar) {
        this.f4307a = iVar;
        this.f4308b = cVar;
        this.f4309c = gVar;
        this.f4310d = bVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return o.b(this.f4307a, hVar.f4307a) && o.b(this.f4308b, hVar.f4308b) && o.b(this.f4309c, hVar.f4309c) && o.b(this.f4310d, hVar.f4310d);
    }

    public int hashCode() {
        i iVar = this.f4307a;
        int iHashCode = (iVar == null ? 0 : iVar.hashCode()) * 31;
        c cVar = this.f4308b;
        int iHashCode2 = (iHashCode + (cVar == null ? 0 : cVar.hashCode())) * 31;
        g gVar = this.f4309c;
        int iHashCode3 = (iHashCode2 + (gVar == null ? 0 : gVar.hashCode())) * 31;
        b bVar = this.f4310d;
        return iHashCode3 + (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "CameraKitSetting(uiSetting=" + this.f4307a + ", commonSetting=" + this.f4308b + ", reportSetting=" + this.f4309c + ", abilitySetting=" + this.f4310d + ')';
    }

    public /* synthetic */ h(i iVar, c cVar, g gVar, b bVar, int i16, kotlin.jvm.internal.i iVar2) {
        this((i16 & 1) != 0 ? null : iVar, (i16 & 2) != 0 ? null : cVar, (i16 & 4) != 0 ? null : gVar, (i16 & 8) != 0 ? null : bVar);
    }
}
