package fk2;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.LinkedList;
import wq4.q04;

/* loaded from: classes2.dex */
public final class m5 extends h42.a {

    /* renamed from: d, reason: collision with root package name */
    public final long f230476d;

    /* renamed from: e, reason: collision with root package name */
    public final q04 f230477e;

    /* renamed from: f, reason: collision with root package name */
    public final String f230478f;

    /* renamed from: g, reason: collision with root package name */
    public final int f230479g;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f230480h;

    /* renamed from: i, reason: collision with root package name */
    public final BaseFinderFeed f230481i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f230482j;

    /* renamed from: k, reason: collision with root package name */
    public final LinkedList f230483k;

    public m5(long j16, q04 media, String objectNonceId, int i16, LinkedList mediaList, BaseFinderFeed feed, boolean z16, LinkedList linkedList) {
        kotlin.jvm.internal.o.g(media, "media");
        kotlin.jvm.internal.o.g(objectNonceId, "objectNonceId");
        kotlin.jvm.internal.o.g(mediaList, "mediaList");
        kotlin.jvm.internal.o.g(feed, "feed");
        this.f230476d = j16;
        this.f230477e = media;
        this.f230478f = objectNonceId;
        this.f230479g = i16;
        this.f230480h = mediaList;
        this.f230481i = feed;
        this.f230482j = z16;
        this.f230483k = linkedList;
    }

    public final long b() {
        return this.f230476d;
    }

    public final int c() {
        return this.f230479g;
    }

    public final q04 d() {
        return this.f230477e;
    }

    public final LinkedList e() {
        return this.f230483k;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m5)) {
            return false;
        }
        m5 m5Var = (m5) obj;
        return this.f230476d == m5Var.f230476d && kotlin.jvm.internal.o.b(this.f230477e, m5Var.f230477e) && kotlin.jvm.internal.o.b(this.f230478f, m5Var.f230478f) && this.f230479g == m5Var.f230479g && kotlin.jvm.internal.o.b(this.f230480h, m5Var.f230480h) && kotlin.jvm.internal.o.b(this.f230481i, m5Var.f230481i) && this.f230482j == m5Var.f230482j && kotlin.jvm.internal.o.b(this.f230483k, m5Var.f230483k);
    }

    public final boolean f() {
        return this.f230482j;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((Long.hashCode(this.f230476d) * 31) + this.f230477e.hashCode()) * 31) + this.f230478f.hashCode()) * 31) + Integer.hashCode(this.f230479g)) * 31) + this.f230480h.hashCode()) * 31) + this.f230481i.hashCode()) * 31) + Boolean.hashCode(this.f230482j)) * 31;
        LinkedList linkedList = this.f230483k;
        return iHashCode + (linkedList == null ? 0 : linkedList.hashCode());
    }

    public String toString() {
        return "PageChangeEvent(feedId=" + this.f230476d + ", media=" + this.f230477e + ", objectNonceId=" + this.f230478f + ", index=" + this.f230479g + ", mediaList=" + this.f230480h + ", feed=" + this.f230481i + ", isAuto=" + this.f230482j + ", viewInfos=" + this.f230483k + ')';
    }
}
