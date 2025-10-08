package pv;

import com.tencent.pigeon.biz_base.FinderLivePlayInfo;

/* loaded from: classes12.dex */
public final class m3 {

    /* renamed from: a, reason: collision with root package name */
    public final xh0.w f330931a;

    /* renamed from: b, reason: collision with root package name */
    public final FinderLivePlayInfo f330932b;

    public m3(xh0.w player, FinderLivePlayInfo finderLivePlayInfo) {
        kotlin.jvm.internal.o.g(player, "player");
        kotlin.jvm.internal.o.g(finderLivePlayInfo, "finderLivePlayInfo");
        this.f330931a = player;
        this.f330932b = finderLivePlayInfo;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m3)) {
            return false;
        }
        m3 m3Var = (m3) obj;
        return kotlin.jvm.internal.o.b(this.f330931a, m3Var.f330931a) && kotlin.jvm.internal.o.b(this.f330932b, m3Var.f330932b);
    }

    public int hashCode() {
        return (this.f330931a.hashCode() * 31) + this.f330932b.hashCode();
    }

    public String toString() {
        return "LivePlayerWrapper(player=" + this.f330931a + ", finderLivePlayInfo=" + this.f330932b + ')';
    }
}
