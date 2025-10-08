package fu2;

import com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo;
import com.tencent.mm.protobuf.f;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f233636a;

    /* renamed from: b, reason: collision with root package name */
    public final f f233637b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f233638c;

    /* renamed from: d, reason: collision with root package name */
    public String f233639d;

    /* renamed from: e, reason: collision with root package name */
    public JumpInfo f233640e;

    /* renamed from: f, reason: collision with root package name */
    public final d f233641f;

    public a(int i16, f fVar) {
        this(i16, fVar, false, null, null, null, 60, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f233636a == aVar.f233636a && o.b(this.f233637b, aVar.f233637b) && this.f233638c == aVar.f233638c && o.b(this.f233639d, aVar.f233639d) && o.b(this.f233640e, aVar.f233640e) && o.b(this.f233641f, aVar.f233641f);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f233636a) * 31;
        f fVar = this.f233637b;
        int iHashCode2 = (((iHashCode + (fVar == null ? 0 : fVar.hashCode())) * 31) + Boolean.hashCode(this.f233638c)) * 31;
        String str = this.f233639d;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        JumpInfo jumpInfo = this.f233640e;
        int iHashCode4 = (iHashCode3 + (jumpInfo == null ? 0 : jumpInfo.hashCode())) * 31;
        d dVar = this.f233641f;
        return iHashCode4 + (dVar != null ? dVar.hashCode() : 0);
    }

    public String toString() {
        return "ChatRoomInfo(itemType=" + this.f233636a + ", data=" + this.f233637b + ", isMoreList=" + this.f233638c + ", roomGroupTitle=" + this.f233639d + ", createRoomJumpInfo=" + this.f233640e + ", footerDataWrapper=" + this.f233641f + ')';
    }

    public a(int i16, f fVar, boolean z16, String str) {
        this(i16, fVar, z16, str, null, null, 48, null);
    }

    public a(int i16, f fVar, boolean z16, String str, JumpInfo jumpInfo, d dVar) {
        this.f233636a = i16;
        this.f233637b = fVar;
        this.f233638c = z16;
        this.f233639d = str;
        this.f233640e = jumpInfo;
        this.f233641f = dVar;
    }

    public /* synthetic */ a(int i16, f fVar, boolean z16, String str, JumpInfo jumpInfo, d dVar, int i17, i iVar) {
        this(i16, fVar, (i17 & 4) != 0 ? false : z16, (i17 & 8) != 0 ? null : str, (i17 & 16) != 0 ? null : jumpInfo, (i17 & 32) != 0 ? null : dVar);
    }
}
