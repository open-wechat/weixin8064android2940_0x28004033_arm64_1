package l84;

import com.tencent.unit_rc.WeakPtr;
import gf5.gc0;

/* loaded from: classes9.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public final g84.c f296736a;

    /* renamed from: b, reason: collision with root package name */
    public final WeakPtr f296737b;

    /* renamed from: c, reason: collision with root package name */
    public final gc0 f296738c;

    public w(g84.c playAppConfig, WeakPtr playAppRef, gc0 playingInfo) {
        kotlin.jvm.internal.o.g(playAppConfig, "playAppConfig");
        kotlin.jvm.internal.o.g(playAppRef, "playAppRef");
        kotlin.jvm.internal.o.g(playingInfo, "playingInfo");
        this.f296736a = playAppConfig;
        this.f296737b = playAppRef;
        this.f296738c = playingInfo;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return kotlin.jvm.internal.o.b(this.f296736a, wVar.f296736a) && kotlin.jvm.internal.o.b(this.f296737b, wVar.f296737b) && kotlin.jvm.internal.o.b(this.f296738c, wVar.f296738c);
    }

    public int hashCode() {
        return (((this.f296736a.hashCode() * 31) + this.f296737b.hashCode()) * 31) + this.f296738c.hashCode();
    }

    public String toString() {
        return "LastInfo(playAppConfig=" + this.f296736a + ", playAppRef=" + this.f296737b + ", playingInfo=" + this.f296738c + ')';
    }
}
