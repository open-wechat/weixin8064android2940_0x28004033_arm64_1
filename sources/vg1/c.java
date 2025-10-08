package vg1;

import aw0.t2;
import com.tencent.mm.storage.emotion.EmojiInfo;
import kotlin.jvm.internal.o;
import rn0.t;

/* loaded from: classes7.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public EmojiInfo f381501a;

    /* renamed from: b, reason: collision with root package name */
    public String f381502b;

    /* renamed from: c, reason: collision with root package name */
    public t2 f381503c;

    /* renamed from: d, reason: collision with root package name */
    public t2 f381504d;

    /* renamed from: e, reason: collision with root package name */
    public b f381505e;

    /* renamed from: f, reason: collision with root package name */
    public wn4.b f381506f;

    /* renamed from: g, reason: collision with root package name */
    public t f381507g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.pluginsdk.model.app.d f381508h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f381509i;

    /* renamed from: j, reason: collision with root package name */
    public long f381510j;

    public c(EmojiInfo emojiInfo, String str, t2 t2Var, t2 t2Var2, b bVar, wn4.b bVar2, t tVar, com.tencent.mm.pluginsdk.model.app.d dVar, boolean z16, long j16, int i16, kotlin.jvm.internal.i iVar) {
        emojiInfo = (i16 & 1) != 0 ? null : emojiInfo;
        str = (i16 & 2) != 0 ? null : str;
        t2Var = (i16 & 4) != 0 ? null : t2Var;
        t2Var2 = (i16 & 8) != 0 ? null : t2Var2;
        bVar = (i16 & 16) != 0 ? null : bVar;
        bVar2 = (i16 & 32) != 0 ? null : bVar2;
        tVar = (i16 & 64) != 0 ? null : tVar;
        dVar = (i16 & 128) != 0 ? null : dVar;
        z16 = (i16 & 256) != 0 ? false : z16;
        j16 = (i16 & 512) != 0 ? -1L : j16;
        this.f381501a = emojiInfo;
        this.f381502b = str;
        this.f381503c = t2Var;
        this.f381504d = t2Var2;
        this.f381505e = bVar;
        this.f381506f = bVar2;
        this.f381507g = tVar;
        this.f381508h = dVar;
        this.f381509i = z16;
        this.f381510j = j16;
    }

    public final com.tencent.mm.pluginsdk.model.app.d a() {
        return this.f381508h;
    }

    public final t b() {
        return this.f381507g;
    }

    public final EmojiInfo c() {
        return this.f381501a;
    }

    public final long d() {
        return this.f381510j;
    }

    public final wn4.b e() {
        return this.f381506f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return o.b(this.f381501a, cVar.f381501a) && o.b(this.f381502b, cVar.f381502b) && o.b(this.f381503c, cVar.f381503c) && o.b(this.f381504d, cVar.f381504d) && o.b(this.f381505e, cVar.f381505e) && o.b(this.f381506f, cVar.f381506f) && o.b(this.f381507g, cVar.f381507g) && o.b(this.f381508h, cVar.f381508h) && this.f381509i == cVar.f381509i && this.f381510j == cVar.f381510j;
    }

    public final String f() {
        return this.f381502b;
    }

    public final boolean g() {
        return this.f381509i;
    }

    public final t2 h() {
        return this.f381504d;
    }

    public int hashCode() {
        EmojiInfo emojiInfo = this.f381501a;
        int iHashCode = (emojiInfo == null ? 0 : emojiInfo.hashCode()) * 31;
        String str = this.f381502b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        t2 t2Var = this.f381503c;
        int iHashCode3 = (iHashCode2 + (t2Var == null ? 0 : t2Var.hashCode())) * 31;
        t2 t2Var2 = this.f381504d;
        int iHashCode4 = (iHashCode3 + (t2Var2 == null ? 0 : t2Var2.hashCode())) * 31;
        b bVar = this.f381505e;
        int iHashCode5 = (iHashCode4 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        wn4.b bVar2 = this.f381506f;
        int iHashCode6 = (iHashCode5 + (bVar2 == null ? 0 : bVar2.hashCode())) * 31;
        t tVar = this.f381507g;
        int iHashCode7 = (iHashCode6 + (tVar == null ? 0 : tVar.hashCode())) * 31;
        com.tencent.mm.pluginsdk.model.app.d dVar = this.f381508h;
        return ((((iHashCode7 + (dVar != null ? dVar.hashCode() : 0)) * 31) + Boolean.hashCode(this.f381509i)) * 31) + Long.hashCode(this.f381510j);
    }

    public final b i() {
        return this.f381505e;
    }

    public final t2 j() {
        return this.f381503c;
    }

    public final void k(String str) {
        this.f381502b = str;
    }

    public final void l(b bVar) {
        this.f381505e = bVar;
    }

    public String toString() {
        return "RecoverExtraInfo(emojiInfo=" + this.f381501a + ", msgKey=" + this.f381502b + ", videoInfo=" + this.f381503c + ", originVideoInfo=" + this.f381504d + ", recoverExtraImageInfo=" + this.f381505e + ", extCommonInfo=" + this.f381506f + ", appMessage=" + this.f381507g + ", appAttach=" + this.f381508h + ", needInsertWithMsgId=" + this.f381509i + ", existAppAttachRowId=" + this.f381510j + ')';
    }
}
