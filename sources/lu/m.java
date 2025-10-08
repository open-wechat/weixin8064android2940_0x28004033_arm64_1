package lu;

import com.tencent.pigeon.biz_base.FinderLivePlayInfo;
import kotlin.jvm.internal.o;
import xh0.w;

/* loaded from: classes12.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final w f300546a;

    /* renamed from: b, reason: collision with root package name */
    public final FinderLivePlayInfo f300547b;

    public m(w player, FinderLivePlayInfo finderLivePlayInfo) {
        o.g(player, "player");
        o.g(finderLivePlayInfo, "finderLivePlayInfo");
        this.f300546a = player;
        this.f300547b = finderLivePlayInfo;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return o.b(this.f300546a, mVar.f300546a) && o.b(this.f300547b, mVar.f300547b);
    }

    public int hashCode() {
        return (this.f300546a.hashCode() * 31) + this.f300547b.hashCode();
    }

    public String toString() {
        return "LivePlayerWrapper(player=" + this.f300546a + ", finderLivePlayInfo=" + this.f300547b + ')';
    }
}
