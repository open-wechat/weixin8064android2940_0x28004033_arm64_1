package xm2;

import com.tencent.mm.plugin.finder.storage.FeedData;
import java.util.LinkedList;
import wq4.h24;

/* loaded from: classes2.dex */
public final class m7 {

    /* renamed from: a, reason: collision with root package name */
    public final FeedData f425061a;

    /* renamed from: b, reason: collision with root package name */
    public final String f425062b;

    /* renamed from: c, reason: collision with root package name */
    public final oe2.p4 f425063c;

    /* renamed from: d, reason: collision with root package name */
    public final int f425064d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f425065e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f425066f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f425067g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f425068h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f425069i;

    /* renamed from: j, reason: collision with root package name */
    public final h24 f425070j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f425071k;

    public m7(FeedData feed, String mediaId, oe2.p4 media, int i16, LinkedList mediaList, boolean z16, boolean z17, boolean z18, boolean z19, h24 h24Var, boolean z26, int i17, kotlin.jvm.internal.i iVar) {
        z18 = (i17 & 128) != 0 ? false : z18;
        z19 = (i17 & 256) != 0 ? false : z19;
        h24Var = (i17 & 512) != 0 ? null : h24Var;
        z26 = (i17 & 1024) != 0 ? false : z26;
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(media, "media");
        kotlin.jvm.internal.o.g(mediaList, "mediaList");
        this.f425061a = feed;
        this.f425062b = mediaId;
        this.f425063c = media;
        this.f425064d = i16;
        this.f425065e = mediaList;
        this.f425066f = z16;
        this.f425067g = z17;
        this.f425068h = z18;
        this.f425069i = z19;
        this.f425070j = h24Var;
        this.f425071k = z26;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m7)) {
            return false;
        }
        m7 m7Var = (m7) obj;
        return kotlin.jvm.internal.o.b(this.f425061a, m7Var.f425061a) && kotlin.jvm.internal.o.b(this.f425062b, m7Var.f425062b) && kotlin.jvm.internal.o.b(this.f425063c, m7Var.f425063c) && this.f425064d == m7Var.f425064d && kotlin.jvm.internal.o.b(this.f425065e, m7Var.f425065e) && this.f425066f == m7Var.f425066f && this.f425067g == m7Var.f425067g && this.f425068h == m7Var.f425068h && this.f425069i == m7Var.f425069i && kotlin.jvm.internal.o.b(this.f425070j, m7Var.f425070j) && this.f425071k == m7Var.f425071k;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((this.f425061a.hashCode() * 31) + this.f425062b.hashCode()) * 31) + this.f425063c.hashCode()) * 31) + Integer.hashCode(this.f425064d)) * 31) + this.f425065e.hashCode()) * 31) + Boolean.hashCode(this.f425066f)) * 31) + Boolean.hashCode(this.f425067g)) * 31) + Boolean.hashCode(this.f425068h)) * 31) + Boolean.hashCode(this.f425069i)) * 31;
        h24 h24Var = this.f425070j;
        return ((iHashCode + (h24Var == null ? 0 : h24Var.hashCode())) * 31) + Boolean.hashCode(this.f425071k);
    }

    public String toString() {
        return "PlayInfo(feed=" + this.f425061a + ", mediaId=" + this.f425062b + ", media=" + this.f425063c + ", position=" + this.f425064d + ", mediaList=" + this.f425065e + ", isLocal=" + this.f425066f + ", isFocusPlaying=" + this.f425067g + ", isSeekMode=" + this.f425068h + ", isHasPlayed=" + this.f425069i + ", cropInfo=" + this.f425070j + ", pauseWhenSeek=" + this.f425071k + ')';
    }
}
