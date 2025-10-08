package np0;

import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.NarrationSegment;

/* loaded from: classes6.dex */
public final class y1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f313264d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f313265e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(String str, String str2) {
        super(1);
        this.f313264d = str;
        this.f313265e = str2;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        pq0.q vm6 = (pq0.q) obj;
        kotlin.jvm.internal.o.g(vm6, "vm");
        String roleName = this.f313265e;
        kotlin.jvm.internal.o.f(roleName, "$roleName");
        String roleID = this.f313264d;
        kotlin.jvm.internal.o.g(roleID, "roleID");
        NarrationSegment narrationSegment = vm6.f329842q;
        narrationSegment.getClass();
        Timeline timelineD = narrationSegment.D();
        if (timelineD != null) {
            NarrationSegment.A1(narrationSegment, roleID, roleName, timelineD);
        }
        return oh5.f0.f319900a;
    }
}
