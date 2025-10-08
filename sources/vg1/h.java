package vg1;

import gf5.c0;
import gf5.d0;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final d0 f381528a;

    /* renamed from: b, reason: collision with root package name */
    public final c0 f381529b;

    public h(d0 msgItem, c0 mediaInfo) {
        o.g(msgItem, "msgItem");
        o.g(mediaInfo, "mediaInfo");
        this.f381528a = msgItem;
        this.f381529b = mediaInfo;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return o.b(this.f381528a, hVar.f381528a) && o.b(this.f381529b, hVar.f381529b);
    }

    public int hashCode() {
        return (this.f381528a.hashCode() * 31) + this.f381529b.hashCode();
    }

    public String toString() {
        return "RoamMediaMsgItem(msgItem=" + this.f381528a + ", mediaInfo=" + this.f381529b + ')';
    }
}
