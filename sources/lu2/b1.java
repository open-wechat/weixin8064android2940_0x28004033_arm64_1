package lu2;

import com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo;

/* loaded from: classes9.dex */
public final class b1 {

    /* renamed from: a, reason: collision with root package name */
    public int f300613a;

    /* renamed from: b, reason: collision with root package name */
    public int f300614b;

    /* renamed from: c, reason: collision with root package name */
    public JumpInfo f300615c;

    /* renamed from: d, reason: collision with root package name */
    public String f300616d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f300617e;

    public b1(int i16, int i17, JumpInfo jumpInfo, String str, boolean z16, int i18, kotlin.jvm.internal.i iVar) {
        i16 = (i18 & 1) != 0 ? 0 : i16;
        i17 = (i18 & 2) != 0 ? 0 : i17;
        jumpInfo = (i18 & 4) != 0 ? null : jumpInfo;
        str = (i18 & 8) != 0 ? null : str;
        z16 = (i18 & 16) != 0 ? false : z16;
        this.f300613a = i16;
        this.f300614b = i17;
        this.f300615c = jumpInfo;
        this.f300616d = str;
        this.f300617e = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b1)) {
            return false;
        }
        b1 b1Var = (b1) obj;
        return this.f300613a == b1Var.f300613a && this.f300614b == b1Var.f300614b && kotlin.jvm.internal.o.b(this.f300615c, b1Var.f300615c) && kotlin.jvm.internal.o.b(this.f300616d, b1Var.f300616d) && this.f300617e == b1Var.f300617e;
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.f300613a) * 31) + Integer.hashCode(this.f300614b)) * 31;
        JumpInfo jumpInfo = this.f300615c;
        int iHashCode2 = (iHashCode + (jumpInfo == null ? 0 : jumpInfo.hashCode())) * 31;
        String str = this.f300616d;
        return ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.f300617e);
    }

    public String toString() {
        return "LinkBlock(start=" + this.f300613a + ", end=" + this.f300614b + ", jumpInfo=" + this.f300615c + ", userName=" + this.f300616d + ", canBeAt=" + this.f300617e + ')';
    }
}
