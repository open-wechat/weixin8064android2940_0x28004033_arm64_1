package gi1;

import wq4.ad;

/* loaded from: classes9.dex */
public final class b extends ad {

    /* renamed from: t */
    public static final a f247256t = new a(null);

    public final String b() {
        return "AudioPanelPlayInfo{id: " + this.f394658n + ", bizType: " + this.f394651d + ", isPlaying: " + this.f394653f + ", showFloatingView: " + this.f394654g + ", title: " + this.f394655h + "}, subTitle: " + this.f394657m + ", cover: " + this.f394656i;
    }

    public boolean equals(Object obj) {
        return (obj instanceof b) && this.f394651d == ((b) obj).f394651d;
    }

    public int hashCode() {
        int i16 = (this.f394651d + 31) * 31;
        com.tencent.mm.protobuf.g gVar = this.f394652e;
        int iHashCode = (((((i16 + (gVar == null ? 0 : gVar.hashCode())) * 31) + (this.f394653f ? 1 : 0)) * 31) + (this.f394654g ? 1 : 0)) * 31;
        String str = this.f394655h;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f394657m;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f394656i;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "AudioPanelPlayInfo{isPlaying: " + this.f394653f + ", showFloatingView: " + this.f394654g + ", title: " + this.f394655h + '}';
    }
}
